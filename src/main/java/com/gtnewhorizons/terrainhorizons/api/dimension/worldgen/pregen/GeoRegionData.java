package com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.pregen;

import com.gtnewhorizons.terrainhorizons.api.dimension.geology.GeoRegion;

public record GeoRegionData(GeoRegion[] regions, double[][] significances, GeoRegion[] primaryRegions) {
}
