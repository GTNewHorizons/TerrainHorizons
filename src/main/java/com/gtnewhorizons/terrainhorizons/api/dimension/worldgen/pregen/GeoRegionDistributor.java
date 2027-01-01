package com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.pregen;

/**
 * Prepares the world generation with a layout of geologic regions
 */
public interface GeoRegionDistributor {

    void updateLocation(int chunkX, int chunkZ);

    GeoRegionData getLocalRegionData(int chunkX, int chunkZ);
}
