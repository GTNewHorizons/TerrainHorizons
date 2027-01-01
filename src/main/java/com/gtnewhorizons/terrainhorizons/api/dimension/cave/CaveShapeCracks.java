package com.gtnewhorizons.terrainhorizons.api.dimension.cave;

import java.util.Random;

import net.minecraft.world.gen.NoiseGeneratorOctaves;

/**
 * Cave generator for continuous networks of cracks
 */
public class CaveShapeCracks implements CaveShape {

    private static final int CHUNK_WIDTH = 16;
    private static final int DEFAULT_HEIGHT = 256;
    private static final double HORIZONTAL_CAVE_STRETCH = 0.1;
    private static final double VERTICAL_CAVE_STRETCH = 0.1;
    private static final int CHUNK_AREA = 256;

    private final double[][] caveCache;
    private final int heightLimit;
    private final int lowerLimit;

    private static NoiseGeneratorOctaves caveNoise;

    private boolean preparedCaveCache = false;
    private int cacheX;
    private int cacheZ;

    /**
     * Simple constructor for a generator with 256 blocks in height range
     */
    public CaveShapeCracks() {
        this(DEFAULT_HEIGHT);
    }

    /**
     * Specific constructor with configurable height range for the generator
     *
     * @param height Amount of vertical space for the generator to use
     */
    public CaveShapeCracks(int height) {
        this(height, 0);
    }

    /**
     * Specific constructor with configurable height range for the generator
     *
     * @param height Amount of vertical space for the generator to use
     */
    public CaveShapeCracks(int height, int lowerLimit) {
        this.heightLimit = height;
        this.lowerLimit = lowerLimit;
        caveCache = new double[CHUNK_AREA][height];
    }

    @Override
    public void prepareCaveShape(Random random) {
        caveNoise = new NoiseGeneratorOctaves(random, 4);
    }

    @Override
    public boolean needsSetup() {
        return caveNoise == null;
    }

    @Override
    public void prepareCaveCache(int chunkX, int chunkZ) {
        double[] horizontalLayer = caveNoise.generateNoiseOctaves(
            new double[CHUNK_AREA],
            chunkZ * CHUNK_WIDTH,
            chunkX * CHUNK_WIDTH,
            CHUNK_WIDTH,
            CHUNK_WIDTH,
            HORIZONTAL_CAVE_STRETCH,
            HORIZONTAL_CAVE_STRETCH,
            0);
        for (int i = 0; i < horizontalLayer.length; i++) {
            double noise = horizontalLayer[i];
            noise += 8;
            noise /= 16;
            caveCache[i][0] = noise;
        }
        double[] verticalSlice = caveNoise.generateNoiseOctaves(
            new double[heightLimit],
            chunkZ,
            chunkX,
            heightLimit,
            1,
            VERTICAL_CAVE_STRETCH,
            VERTICAL_CAVE_STRETCH,
            0);
        for (int i = 0; i < verticalSlice.length; i++) {
            double noise = verticalSlice[i];
            noise += 8;
            noise /= 16;
            verticalSlice[i] = noise;
        }
        for (int i = 0; i < caveCache.length; i++) {
            double baseNoise = caveCache[i][0];
            for (int j = 1; j < verticalSlice.length; j++) {
                caveCache[i][j] = (baseNoise + verticalSlice[j]) / 2;
            }
        }
        preparedCaveCache = true;
        cacheX = chunkX;
        cacheZ = chunkZ;
    }

    @Override
    public boolean needsCaching(int chunkX, int chunkZ) {
        return !preparedCaveCache || chunkX != cacheX || chunkZ != cacheZ;
    }

    @Override
    public boolean isInCave(int localX, int localY, int localZ, int terrainHeight) {
        if (localY < lowerLimit || localY >= heightLimit + lowerLimit) {
            return false;
        }
        double localNoise = caveCache[localX + localZ * CHUNK_WIDTH][localY - lowerLimit];

        int ceilingDistance = Math.min(terrainHeight - localY + 1, (heightLimit + lowerLimit) - localY);

        double boundTightening = 0;

        if (ceilingDistance > 0 && ceilingDistance < 16) {
            boundTightening = 1d / ceilingDistance;
        } else if (localY <= lowerLimit + 4) {
            boundTightening = 1d / Math.max(localY - lowerLimit - 1, 1);
        }

        double lowerBound = 0.45;
        double upperBound = 0.5 - 0.05 * boundTightening;

        return localNoise < upperBound && localNoise > lowerBound;
    }
}
