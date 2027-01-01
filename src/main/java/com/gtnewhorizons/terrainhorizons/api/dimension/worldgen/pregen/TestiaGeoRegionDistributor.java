package com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.pregen;

import com.gtnewhorizons.terrainhorizons.api.dimension.geology.GeoRegion;

public class TestiaGeoRegionDistributor implements GeoRegionDistributor {

    private static final int REGION_SIZE = 8;
    private static final int REGION_WIDTH = 2 << REGION_SIZE;

    private final GeoRegion[] regions;

    private int regionStartX, regionStartZ;
    private boolean initialized = false;

    public TestiaGeoRegionDistributor(GeoRegion[] regions) {
        this.regions = regions;
    }

    @Override
    public void updateLocation(int chunkX, int chunkZ) {
        int x = chunkX >> 4;
        int z = chunkZ >> 4;
        int currentX = x >> REGION_SIZE;
        currentX = currentX << REGION_SIZE;
        int currentZ = z >> REGION_SIZE;
        currentZ = currentZ << REGION_SIZE;
        if (initialized && regionStartX == currentX && regionStartZ == currentZ) {
            return;
        }
        initialized = true;
        regionStartX = currentX;
        regionStartZ = currentZ;
    }

    @Override
    public GeoRegionData getLocalRegionData(int chunkX, int chunkZ) {
        int regionCount = regions.length;
        int segmentWidth = REGION_WIDTH / regionCount;
        double[][] significanceValues = new double[regionCount][];
        GeoRegion[] primaryGeoRegions = new GeoRegion[256];
        for (int i = 0; i < significanceValues.length; i++) {
            significanceValues[i] = new double[256];
        }
        int x = chunkX << 4;
        for (int localX = 0; localX < 16; localX++) {
            int absoluteX = x + localX;
            for (int localZ = 0; localZ < 16; localZ++) {
                int currentSegment = Math.min(Math.abs(absoluteX / segmentWidth), regionCount - 1);
                int segmentDistance = Math.abs(absoluteX) - currentSegment * segmentWidth;
                double secondarySignificance = (double) segmentDistance / segmentWidth;
                double primarySignificance = 1 - secondarySignificance;
                int nextSegment = currentSegment + 1;
                if (nextSegment >= regionCount) {
                    nextSegment = 0;
                }
                int coordinateIndex = localX + (localZ << 4);
                significanceValues[currentSegment][coordinateIndex] = primarySignificance;
                significanceValues[nextSegment][coordinateIndex] = secondarySignificance;
                if (primarySignificance > secondarySignificance) {
                    primaryGeoRegions[coordinateIndex] = regions[currentSegment];
                } else {
                    primaryGeoRegions[coordinateIndex] = regions[nextSegment];
                }
            }
        }
        return new GeoRegionData(regions, significanceValues, primaryGeoRegions);
    }
}
