package com.gtnewhorizons.terrainhorizons.api.dimension.worldgen;

import java.util.Arrays;
import java.util.Random;

import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.NoiseGeneratorOctaves;

import com.gtnewhorizon.gtnhlib.hash.Fnv1a64;
import com.gtnewhorizon.gtnhlib.util.StdLCG;
import com.gtnewhorizon.gtnhlib.util.data.BlockMeta;
import com.gtnewhorizon.gtnhlib.util.data.ImmutableBlockMeta;
import com.gtnewhorizons.terrainhorizons.api.dimension.DimensionTH;
import com.gtnewhorizons.terrainhorizons.api.dimension.biome.BiomeGenTH;
import com.gtnewhorizons.terrainhorizons.api.dimension.geology.GeoRegion;
import com.gtnewhorizons.terrainhorizons.api.dimension.provider.WorldChunkManagerTH;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.modifier.ModifierHandler;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.pregen.GeoRegionData;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.pregen.GeoRegionDistributor;

import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;

/// Handles biome detection, biome blending, height map calculations, and surface block detection.
/// This is the core of the terrain generator; it provides the rough shape.
/// Note that the height for a given column is the first air block, not the top-most block.
public final class HeightOracle {

    private static final int CHUNK_AREA = 256;
    private static final int MAX_CACHED_CHUNKS = 256;

    private static final int CHUNK_WIDTH = 16;
    public static final int HEIGHT_LIMIT = 256;
    private static final double ALLOWED_DIVERGENCE = 0.25;

    private final World world;
    private final WorldChunkManagerTH wcm;
    private final DimensionTH dimension;
    private final GeoRegionDistributor geoRegionDistributor;
    private final ModifierHandler modifierHandler;

    private final boolean clampHeight;

    private final Long2ObjectLinkedOpenHashMap<ChunkData> cache = new Long2ObjectLinkedOpenHashMap<>();

    private final StdLCG rand = new StdLCG();
    private final NoiseGeneratorOctaves terrainNoise;

    public HeightOracle(World world, DimensionTH dimension, boolean clampHeight, ModifierHandler modifierHandler,
        GeoRegionDistributor geoRegionDistributor) {
        this.world = world;
        this.wcm = (WorldChunkManagerTH) world.getWorldChunkManager();
        this.dimension = dimension;
        this.clampHeight = clampHeight;

        this.terrainNoise = new NoiseGeneratorOctaves(new StdLCG(world.getSeed()), 4);
        this.modifierHandler = modifierHandler;
        this.geoRegionDistributor = geoRegionDistributor;
    }

    public static final class ChunkData {

        public final double[] heightmap = new double[CHUNK_AREA];
        public double heightMin, heightMax;
        public final ImmutableBlockMeta[] surfaceBlocks = new ImmutableBlockMeta[CHUNK_AREA];
        public final BiomeGenBase[] biomes = new BiomeGenBase[CHUNK_AREA];
        public final GeoRegion[] primaryRegions = new GeoRegion[CHUNK_AREA];
    }

    public ChunkData getOrCompute(int cx, int cz) {
        long key = ((long) cx << 32) | (cz & 0xFFFFFFFFL);
        ChunkData data = cache.getAndMoveToLast(key);
        if (data != null) return data;

        data = new ChunkData();

        this.computeChunkData(cx, cz, data.heightmap, data.surfaceBlocks, data.biomes, data.primaryRegions);

        data.heightMin = Double.MAX_VALUE;
        data.heightMax = Double.MIN_VALUE;

        for (double height : data.heightmap) {
            data.heightMin = Math.min(data.heightMin, height);
            data.heightMax = Math.max(data.heightMax, height);
        }

        cache.putAndMoveToLast(key, data);
        while (cache.size() > MAX_CACHED_CHUNKS) {
            cache.removeFirst();
        }
        return data;
    }

    public int getColumnHeight(int worldX, int worldZ) {
        ChunkData data = getOrCompute(worldX >> 4, worldZ >> 4);
        return (int) data.heightmap[(worldX & 15) + ((worldZ & 15) << 4)];
    }

    public boolean isAir(int worldX, int worldY, int worldZ) {
        ChunkData data = getOrCompute(worldX >> 4, worldZ >> 4);
        int local = (worldX & 15) + ((worldZ & 15) << 4);
        int h = (int) data.heightmap[local];
        if (worldY < h) return false;
        GeoRegion geoRegion = data.primaryRegions[local];
        if (geoRegion != null) {
            int oceanHeight = geoRegion.oceanHeight();
            if (worldY <= oceanHeight) return false;
        }
        return true;
    }

    private static final ImmutableBlockMeta STONE = new BlockMeta(Blocks.stone);
    private static final ImmutableBlockMeta AIR = new BlockMeta(Blocks.air);

    public ImmutableBlockMeta getPredictedBlock(int worldX, int worldY, int worldZ) {
        ChunkData data = getOrCompute(worldX >> 4, worldZ >> 4);
        int local = (worldX & 15) + ((worldZ & 15) << 4);
        int h = (int) data.heightmap[local];
        BiomeGenBase b = data.biomes[local];
        GeoRegion geoRegion = data.primaryRegions[local];
        if (worldY < h) {
            if (worldY == h - 1) {
                ImmutableBlockMeta surf = data.surfaceBlocks[local];
                if (surf != null) return surf;

                if (b instanceof BiomeGenTH bgs) {
                    return bgs.getTopBlocks()
                        .getStrataBlock(worldY);
                }
                return STONE;
            }
            if (geoRegion != null) {
                return geoRegion.fillerBlocks()
                    .getStrataBlock(worldY);
            }
            return STONE;
        }
        if (geoRegion != null) {
            int oceanHeight = geoRegion.oceanHeight();
            if (worldY <= oceanHeight) return geoRegion.oceanFiller();
        }
        return AIR;
    }

    private Random withSeed(int chunkX, int chunkZ, int index, int nonce) {
        long seed = Fnv1a64.initialState();
        seed = Fnv1a64.hashStep(seed, world.getSeed());
        seed = Fnv1a64.hashStep(seed, chunkX);
        seed = Fnv1a64.hashStep(seed, chunkZ);
        seed = Fnv1a64.hashStep(seed, index);
        seed = Fnv1a64.hashStep(seed, nonce);

        rand.setSeed(seed);
        return rand;
    }

    public void computeChunkData(int cx, int cz, double[] outHeightMap, ImmutableBlockMeta[] outSurfaceBlocks,
        BiomeGenBase[] outBiomes, GeoRegion[] primaryRegions) {
        Arrays.fill(outSurfaceBlocks, null);
        Arrays.fill(outBiomes, null);
        Arrays.fill(primaryRegions, null);

        // Fetch biomes
        for (int x = 0; x < CHUNK_WIDTH; x++) {
            for (int z = 0; z < CHUNK_WIDTH; z++) {
                outBiomes[x + (z << 4)] = wcm.getBiomeGenAt((cx << 4) + x, (cz << 4) + z);
            }
        }

        // Grab geologic region data
        geoRegionDistributor.updateLocation(cx, cz);
        GeoRegionData geoRegionData = geoRegionDistributor.getLocalRegionData(cx, cz);
        GeoRegion[] regions = geoRegionData.regions();
        System.arraycopy(geoRegionData.primaryRegions(), 0, primaryRegions, 0, CHUNK_AREA);

        // Stack terrain features on top of each other
        for (int regionIndex = 0; regionIndex < regions.length; regionIndex++) {
            double[] terrainRelevance = geoRegionData.significances()[regionIndex];
            GeoRegion geoRegion = regions[regionIndex];
            TerrainConfiguration terrain;
            if (geoRegion != null) {
                terrain = geoRegion.terrain();
            } else {
                terrain = TerrainConfiguration.builder()
                    .build();
            }

            int i = 0;

            for (TerrainFeature f : terrain.getMacroFeatures()) {
                TerrainFeatureApplier.applyToHeightmap(
                    f,
                    outHeightMap,
                    outSurfaceBlocks,
                    cx,
                    cz,
                    withSeed(cx, cz, i++, 5),
                    terrainRelevance,
                    terrainNoise,
                    modifierHandler);
            }

            i = 0;

            for (TerrainFeature f : terrain.getMesoFeatures()) {
                TerrainFeatureApplier.applyToHeightmap(
                    f,
                    outHeightMap,
                    outSurfaceBlocks,
                    cx,
                    cz,
                    withSeed(cx, cz, i++, 10),
                    terrainRelevance,
                    terrainNoise,
                    modifierHandler);
            }
        }

        if (clampHeight) {
            for (int i = 0; i < CHUNK_AREA; i++) {
                outHeightMap[i] = Math.clamp(outHeightMap[i], 1, HEIGHT_LIMIT);
            }
        }
    }
}
