package com.gtnewhorizons.terrainhorizons.api.dimension.cave;

import java.util.Random;

/**
 * Interface for cave generation on Galaxia planets. Used both for crust and mantle layers
 */
public interface CaveShape {

    /**
     * Provides important data to set up noise objects
     *
     * @param random Randomizer for noise
     */
    void prepareCaveShape(Random random);

    /**
     * Checks if the cave shape needs to be set up
     *
     * @return Status of setup necessity
     */
    boolean needsSetup();

    /**
     * Prepares a cache to prevent duplicate calculations
     *
     * @param chunkX x coordinate of the current chunk
     * @param chunkZ z coordinate of the current chunk
     */
    void prepareCaveCache(int chunkX, int chunkZ);

    /**
     * Checks if a cache needs to be prepared for a given chunk
     *
     * @param chunkX x coordinate of the current chunk
     * @param chunkZ z coordinate of the current chunk
     * @return Status of need for preparation
     */
    boolean needsCaching(int chunkX, int chunkZ);

    /**
     * Checks if a specific block is within a cave
     *
     * @param localX        x coordinate within the chunk
     * @param localY        y coordinate within the chunk
     * @param localZ        z coordinate within the chunk
     * @param terrainHeight Local terrain height
     * @return Whether the block is within a cave
     */
    boolean isInCave(int localX, int localY, int localZ, int terrainHeight);
}
