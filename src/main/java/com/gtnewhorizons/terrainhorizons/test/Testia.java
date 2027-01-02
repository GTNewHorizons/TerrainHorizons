package com.gtnewhorizons.terrainhorizons.test;

import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.feature.SurfaceFeature;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.feature.VanillaSurfaceFeature;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.feature.VanillaUndergroundFeature;
import net.minecraft.init.Blocks;
import net.minecraft.world.biome.BiomeGenBase;

import com.gtnewhorizon.gtnhlib.util.data.BlockMeta;
import com.gtnewhorizons.terrainhorizons.api.dimension.DimensionTH;
import com.gtnewhorizons.terrainhorizons.api.dimension.biome.BiomeGenBuilder;
import com.gtnewhorizons.terrainhorizons.api.dimension.biome.BiomeIdOffsetter;
import com.gtnewhorizons.terrainhorizons.api.dimension.cave.CaveShapeCracks;
import com.gtnewhorizons.terrainhorizons.api.dimension.geology.GeoRegion;
import com.gtnewhorizons.terrainhorizons.api.dimension.geology.GeoRegionBuilder;
import com.gtnewhorizons.terrainhorizons.api.dimension.provider.WorldProviderBuilder;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.BasicTerrain;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.BiomeMatrixGenerator;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.StratificationFunction;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.TerrainConfiguration;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.modifier.TerrainModifier;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.pregen.TestiaGeoRegionDistributor;
import net.minecraft.world.gen.feature.WorldGenBigMushroom;
import net.minecraft.world.gen.feature.WorldGenBigTree;
import net.minecraft.world.gen.feature.WorldGenDesertWells;
import net.minecraft.world.gen.feature.WorldGenForest;
import net.minecraft.world.gen.feature.WorldGenIceSpike;
import net.minecraft.world.gen.feature.WorldGenLakes;
import net.minecraft.world.gen.feature.WorldGenMegaJungle;
import net.minecraft.world.gen.feature.WorldGenMelon;
import net.minecraft.world.gen.feature.WorldGenPumpkin;
import net.minecraft.world.gen.feature.WorldGenSavannaTree;
import net.minecraft.world.gen.feature.WorldGenShrub;
import net.minecraft.world.gen.feature.WorldGenTaiga1;
import net.minecraft.world.gen.feature.WorldGenTaiga2;
import net.minecraft.world.gen.feature.WorldGenTallGrass;
import net.minecraft.world.gen.feature.WorldGenTrees;

import java.util.LinkedList;
import java.util.List;

public class Testia {

    private static final int OCEAN_HEIGHT = 0;

    private Testia() {}

    /**
     * Configures the world provider to add the correct geologic regions and settings
     *
     * @param builder The world provider builder being configured
     */
    public static void configureWorldProvider(WorldProviderBuilder builder) {
        BlockMeta cobblestone = new BlockMeta(Blocks.cobblestone);
        BlockMeta stone = new BlockMeta(Blocks.stone);
        BlockMeta snow = new BlockMeta(Blocks.snow);
        BlockMeta ice = new BlockMeta(Blocks.ice);
        BlockMeta gravel = new BlockMeta(Blocks.gravel);
        BlockMeta sand = new BlockMeta(Blocks.sand);
        BlockMeta sandstone = new BlockMeta(Blocks.sandstone);
        GeoRegion border = createLavaGeoRegion(
            TerrainConfiguration.builder()
                .feature(BasicTerrain.MOUNTAIN_RANGES)
                .width(4)
                .height(32)
                .endFeature()
                .build());
        GeoRegion volcanoes = createLavaGeoRegion(
            TerrainConfiguration.builder()
                .feature(BasicTerrain.BASE_HEIGHT)
                .height(-32)
                .endFeature()
                .feature(BasicTerrain.SHIELD_VOLCANOES)
                .replacementBlock(Blocks.lava)
                .width(2)
                .height(48)
                .modifier(
                    TerrainModifier.WEIRDNESS,
                    TerrainModifier.WEIRDNESS.minimum,
                    TerrainModifier.WEIRDNESS.middle)
                .endFeature()
                .feature(BasicTerrain.SHIELD_VOLCANOES)
                .replacementBlock(Blocks.lava)
                .width(4)
                .height(64)
                .modifier(
                    TerrainModifier.WEIRDNESS,
                    TerrainModifier.WEIRDNESS.middle,
                    TerrainModifier.WEIRDNESS.maximum)
                .endFeature()
                .build());
        GeoRegion highlands = createLandGeoRegion(
            TerrainConfiguration.builder()
                .feature(BasicTerrain.BASE_HEIGHT)
                .height(8)
                .endFeature()
                .feature(BasicTerrain.MOUNTAIN_RANGES)
                .width(3)
                .height(24)
                .modifier(
                    TerrainModifier.WEIRDNESS,
                    TerrainModifier.WEIRDNESS.lowerExtreme,
                    TerrainModifier.WEIRDNESS.upperExtreme)
                .endFeature()
                .feature(BasicTerrain.MOUNTAIN_RANGES)
                .width(32)
                .height(192)
                .modifier(
                    TerrainModifier.WEIRDNESS,
                    TerrainModifier.WEIRDNESS.minimum,
                    TerrainModifier.WEIRDNESS.middle)
                .endFeature()
                .feature(BasicTerrain.CANYONS)
                .width(4)
                .height(16)
                .modifier(
                    TerrainModifier.WEIRDNESS,
                    TerrainModifier.WEIRDNESS.middle,
                    TerrainModifier.WEIRDNESS.maximum)
                .endFeature()
                .feature(BasicTerrain.CANYONS)
                .width(32)
                .height(32)
                .modifier(
                    TerrainModifier.WEIRDNESS,
                    TerrainModifier.WEIRDNESS.upperMiddle,
                    TerrainModifier.WEIRDNESS.maximum)
                .endFeature()
                .build());
        GeoRegion lowlands = createLandGeoRegion(
            TerrainConfiguration.builder()
                .feature(BasicTerrain.BASE_HEIGHT)
                .height(-40)
                .modifier(
                    TerrainModifier.WEIRDNESS,
                    TerrainModifier.WEIRDNESS.lowerExtreme,
                    TerrainModifier.WEIRDNESS.upperExtreme)
                .endFeature()
                .feature(BasicTerrain.MOUNTAIN_RANGES)
                .width(3)
                .height(40)
                .modifier(
                    TerrainModifier.WEIRDNESS,
                    TerrainModifier.WEIRDNESS.lowerExtreme,
                    TerrainModifier.WEIRDNESS.upperExtreme)
                .endFeature()
                .feature(BasicTerrain.MOUNTAIN_RANGES)
                .width(32)
                .height(32)
                .modifier(
                    TerrainModifier.WEIRDNESS,
                    TerrainModifier.WEIRDNESS.minimum,
                    TerrainModifier.WEIRDNESS.middle)
                .endFeature()
                .feature(BasicTerrain.CANYONS)
                .width(4)
                .height(16)
                .modifier(
                    TerrainModifier.WEIRDNESS,
                    TerrainModifier.WEIRDNESS.middle,
                    TerrainModifier.WEIRDNESS.maximum)
                .endFeature()
                .build());
        BiomeGenBase desert = createBiome("Testia Desert", height -> {
            if (height < 0) {
                return gravel;
            } else if (height < 64) {
                return sand;
            } else if (height < 128) {
                return cobblestone;
            }
            return stone;
        }, height -> {
            if (height < 0) {
                return gravel;
            } else if (height < 64) {
                return sandstone;
            } else if (height < 128) {
                return cobblestone;
            }
            return stone;
        }, 1, 0, new LinkedList<>() {
            {
                add(new VanillaSurfaceFeature(new WorldGenDesertWells(), 32, true));
            }
        });
        BiomeGenBase iceDesert = createBiome("Testia Ice Desert", height -> {
            if (height < 0) {
                return gravel;
            } else if (height < 4) {
                return sand;
            } else if (height < 64) {
                return snow;
            }
            return ice;
        }, height -> {
            if (height < 0) {
                return gravel;
            } else if (height < 4) {
                return sandstone;
            } else if (height < 64) {
                return snow;
            }
            return ice;
        }, 0, 0, new LinkedList<>() {
            {
                add(new VanillaSurfaceFeature(new WorldGenIceSpike(), 32, true));
            }
        });
        BiomeGenBase jungle = createGrassyBiome("Testia Jungle", 1, 1, new LinkedList<>() {
            {
                add(new VanillaSurfaceFeature(new WorldGenMegaJungle(false, 4, 24, 3, 3), 3));
                add(new VanillaSurfaceFeature(new WorldGenTrees(false, 6, 3, 3, true),4, true));
                add(new VanillaSurfaceFeature(new WorldGenShrub(0, 0), 1));
                add(new VanillaSurfaceFeature(new WorldGenMelon(), 8, true));
                add(new VanillaSurfaceFeature(new WorldGenTallGrass(Blocks.tallgrass, 2), 2, true));
            }
        });
        BiomeGenBase savanna = createGrassyBiome("Testia Savanna", 1, 0.5F, new LinkedList<>() {
            {
                add(new VanillaSurfaceFeature(new WorldGenSavannaTree(false), 3));
                add(new VanillaSurfaceFeature(new WorldGenTallGrass(Blocks.tallgrass, 1), 3, true));
            }
        });
        BiomeGenBase forest = createGrassyBiome("Testia Forest", 0.5F, 1, new LinkedList<>() {
            {
                add(new VanillaSurfaceFeature(new WorldGenTrees(false, 4, 0, 0, false), 2));
                add(new VanillaSurfaceFeature(new WorldGenBigTree(false), 2, true));
                add(new VanillaSurfaceFeature(new WorldGenForest(false, true), 8, true));
            }
        });
        BiomeGenBase plains = createGrassyBiome("Testia Plains", 0.5F, 0.5F, new LinkedList<>() {
            {
                add(new VanillaSurfaceFeature(new WorldGenTrees(false, 4, 0, 0, false), 16, true));
                add(new VanillaSurfaceFeature(new WorldGenTallGrass(Blocks.tallgrass, 1), 2));
                add(new VanillaSurfaceFeature(new WorldGenTallGrass(Blocks.red_flower, 0), 4, true));
                add(new VanillaSurfaceFeature(new WorldGenTallGrass(Blocks.yellow_flower, 0), 4, true));
            }
        });
        BiomeGenBase steppe = createGrassyBiome("Testia Steppe", 0.5F, 0, new LinkedList<>() {
            {
                add(new VanillaSurfaceFeature(new WorldGenTallGrass(Blocks.tallgrass, 1), 1));
                add(new VanillaSurfaceFeature(new WorldGenBigMushroom(), 8, true));
            }
        });
        BiomeGenBase taiga = createColdBiome("Testia Taiga", 1, new LinkedList<>() {
            {
                add(new VanillaSurfaceFeature(new WorldGenTaiga1(), 2));
                add(new VanillaSurfaceFeature(new WorldGenTaiga2(false), 2));
                add(new VanillaSurfaceFeature(new WorldGenTallGrass(Blocks.tallgrass, 2), 2, true));
            }
        });
        BiomeGenBase tundra = createColdBiome("Testia Tundra", 0.5F, new LinkedList<>() {
            {
                add(new VanillaSurfaceFeature(new WorldGenTaiga1(), 32, true));
                add(new VanillaSurfaceFeature(new WorldGenTaiga2(false), 32, true));
            }
        });
        builder.sky(true)
            .fog(0.4, 0.4, 0.4)
            .skyColor(0.3, 0.5, 0.5f)
            .avgGround(0)
            // Biome matrix
            .biomeMatrix(
                new BiomeMatrixGenerator(new String[] { "JSD", "FPM", "TUI" })
                    .addBiomeEntry('J', jungle)
                    .addBiomeEntry('S', savanna)
                    .addBiomeEntry('D', desert)
                    .addBiomeEntry('F', forest)
                    .addBiomeEntry('P', plains)
                    .addBiomeEntry('M', steppe)
                    .addBiomeEntry('T', taiga)
                    .addBiomeEntry('U', tundra)
                    .addBiomeEntry('I', iceDesert))
            // Geologic region distributor
            .geoRegionDistributor(
                new TestiaGeoRegionDistributor(new GeoRegion[] { volcanoes, border, lowlands, highlands }))
            // Finish
            .build(new DimensionTH(2, "Testia", "terrainhorizons.dimension.testia"));
    }

    protected static BiomeGenBase createColdBiome(String name, float rainfall, List<SurfaceFeature> surfaceFeatureList) {
        BlockMeta grass = new BlockMeta(Blocks.grass);
        BlockMeta snow = new BlockMeta(Blocks.snow);
        BlockMeta dirt = new BlockMeta(Blocks.dirt);
        BlockMeta ice = new BlockMeta(Blocks.ice);
        BlockMeta gravel = new BlockMeta(Blocks.gravel);
        BlockMeta sand = new BlockMeta(Blocks.sand);
        BlockMeta sandstone = new BlockMeta(Blocks.sandstone);
        return createBiome(name, height -> {
            if (height < 0) {
                return gravel;
            } else if (height < 4) {
                return sand;
            } else if (height < 32) {
                return grass;
            } else if (height < 128) {
                return snow;
            }
            return ice;
        }, height -> {
            if (height < 0) {
                return gravel;
            } else if (height < 4) {
                return sandstone;
            } else if (height < 32) {
                return dirt;
            } else if (height < 128) {
                return snow;
            }
            return ice;
        }, (float) 0, rainfall, surfaceFeatureList);
    }

    protected static BiomeGenBase createGrassyBiome(String name, float temperature, float rainfall, List<SurfaceFeature> surfaceFeatureList) {
        BlockMeta grass = new BlockMeta(Blocks.grass);
        BlockMeta snow = new BlockMeta(Blocks.snow);
        BlockMeta dirt = new BlockMeta(Blocks.dirt);
        BlockMeta ice = new BlockMeta(Blocks.ice);
        BlockMeta gravel = new BlockMeta(Blocks.gravel);
        BlockMeta sand = new BlockMeta(Blocks.sand);
        BlockMeta sandstone = new BlockMeta(Blocks.sandstone);
        surfaceFeatureList.add(new VanillaSurfaceFeature(new WorldGenPumpkin(), 32, true));
        return createBiome(name, height -> {
            if (height < 0) {
                return gravel;
            } else if (height < 4) {
                return sand;
            } else if (height < 64) {
                return grass;
            } else if (height < 128) {
                return snow;
            }
            return ice;
        }, height -> {
            if (height < 0) {
                return gravel;
            } else if (height < 4) {
                return sandstone;
            } else if (height < 64) {
                return dirt;
            } else if (height < 128) {
                return snow;
            }
            return ice;
        }, temperature, rainfall, surfaceFeatureList);
    }

    protected static BiomeGenBase createBiome(String name, StratificationFunction topBlock,
        StratificationFunction soilBlock, float temperature, float rainfall, List<SurfaceFeature> surfaceFeatureList) {
        return new BiomeGenBuilder(BiomeIdOffsetter.getBiomeId()).name(name)
            .topBlock(topBlock)
            .soilBlock(soilBlock)
            .temperature(temperature)
            .rainfall(rainfall)
            .surfaceThickness(4)
            .surfaceFeatures(surfaceFeatureList)
            .undergroundFeature(new VanillaUndergroundFeature(new WorldGenLakes(Blocks.water), 8, true))
            .build();
    }

    /**
     * Creates a biome generator with specific requirements
     *
     * @return The BiomeGenBase used to generated biomes of that type
     */
    protected static GeoRegion createLandGeoRegion(TerrainConfiguration terrainConfiguration) {
        BlockMeta andesite = new BlockMeta(Blocks.stone);
        BlockMeta anorthosite = new BlockMeta(Blocks.iron_ore);

        return new GeoRegionBuilder().fillerBlocks(height -> {
            if (height <= -32) return anorthosite;
            return andesite;
        })
            .terrain(terrainConfiguration)
            .ocean(Blocks.water, Blocks.water, OCEAN_HEIGHT)
            .caveShape(new CaveShapeCracks(128, -64))
            .build();
    }

    protected static GeoRegion createLavaGeoRegion(TerrainConfiguration terrainConfiguration) {
        BlockMeta basalt = new BlockMeta(Blocks.obsidian);
        BlockMeta gabbro = new BlockMeta(Blocks.stone);

        return new GeoRegionBuilder().fillerBlocks(height -> {
            if (height <= -32) return gabbro;
            return basalt;
        })
            .terrain(terrainConfiguration)
            .ocean(Blocks.lava, basalt.getBlock(), OCEAN_HEIGHT)
            .oceanCracks(0.3F, Blocks.air, 4)
            .build();
    }
}
