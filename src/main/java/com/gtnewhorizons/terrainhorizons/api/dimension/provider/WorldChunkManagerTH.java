package com.gtnewhorizons.terrainhorizons.api.dimension.provider;

import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.world.gen.NoiseGeneratorOctaves;

import java.util.Random;

/**
 * A specific implementation of the WorldChunkManager to be used on Galaxia planets
 */
public class WorldChunkManagerTH extends WorldChunkManager {

    private BiomeGenBase[][] biomeGeneratorMatrix;
    private NoiseGeneratorOctaves xBiomeNoise;
    private NoiseGeneratorOctaves zBiomeNoise;

    private boolean cacheCreated = false;
    private int cacheX = 0;
    private int cacheZ = 0;
    private int cacheBiomeIndexX = 0;
    private int cacheBiomeIndexZ = 0;
    private double xStretch = 0;
    private double zStretch = 0;
    private boolean cachedStretching = false;

    /**
     * Assigns the seed to generate specific noise outputs
     *
     * @param seed The seed with which to generate
     */
    public void assignSeed(long seed) {
        // Ignore if no required noise
        if (xBiomeNoise != null) {
            return;
        }
        xBiomeNoise = new NoiseGeneratorOctaves(new Random(seed), 4);
        zBiomeNoise = new NoiseGeneratorOctaves(new Random(seed + 1), 4);
    }

    /**
     * Provides the matrix of biomes to the manager
     *
     * @param biomes The matrix of biome gen bases to be used
     */
    public void provideBiomes(BiomeGenBase[][] biomes) {
        if (biomeGeneratorMatrix != null) {
            return;
        }
        biomeGeneratorMatrix = biomes;
    }

    /**
     * Returns the BiomeGenBase related to the given x, z coordinates in world
     *
     * @param x The checked x coordinate
     * @param z The checked z coordinate
     * @return The BiomeGenBase at that coordinate point on planet
     */
    public BiomeGenBase getBiomeGenAt(int x, int z) {
        if (!(cacheCreated && x == cacheX && z == cacheZ)) {
            if (biomeGeneratorMatrix.length == 1 && biomeGeneratorMatrix[0].length == 1) {
                cacheX = x;
                cacheZ = z;
                cacheCreated = true;
                cacheBiomeIndexX = 0;
                cacheBiomeIndexZ = 0;
                return biomeGeneratorMatrix[cacheBiomeIndexX][cacheBiomeIndexZ];
            }
            cacheBiomeIndexX = getBiomeIndex(x, z, biomeGeneratorMatrix.length, xBiomeNoise);
            cacheBiomeIndexZ = getBiomeIndex(x, z, biomeGeneratorMatrix[0].length, zBiomeNoise);
            cacheX = x;
            cacheZ = z;
            cacheCreated = true;
        }
        return biomeGeneratorMatrix[cacheBiomeIndexX][cacheBiomeIndexZ];
    }

    /**
     * Gets the index of the biome in the matrix given indices to check
     *
     * @param x              The x index of the matrix to check
     * @param z              The z index of the matrix to check
     * @param matrixLength   The size of the matrix (i.e. 3 for a 3x3)
     * @param noiseGenerator The noise generator used for biome distribution
     * @return The index of the biome in the matrix
     */
    private int getBiomeIndex(int x, int z, int matrixLength, NoiseGeneratorOctaves noiseGenerator) {
        if (!cachedStretching) {
            xStretch = 0.075 / biomeGeneratorMatrix.length;
            zStretch = 0.075 / biomeGeneratorMatrix[0].length;
            cachedStretching = true;
        }
        double noise = noiseGenerator.generateNoiseOctaves(null, z, x, 1, 1, xStretch, zStretch, 0)[0];
        // normalize
        noise = (noise + 8) / 16;
        noise *= matrixLength;
        int flooredNoise = (int) Math.floor(noise);
        if (flooredNoise < 0) {
            flooredNoise = 0;
        } else if (flooredNoise >= matrixLength) {
            flooredNoise = matrixLength - 1;
        }
        return flooredNoise;
    }
}
