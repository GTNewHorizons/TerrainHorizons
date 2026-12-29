package com.gtnewhorizons.terrainhorizons.api.dimension.biome;

import com.gtnewhorizons.terrainhorizons.api.dimension.geology.GeoRegion;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.StratificationFunction;

public interface BiomeBlockPalette {

    StratificationFunction getTopBlocks();

    StratificationFunction getSoilBlocks();

    int getSurfaceThickness();

    GeoRegion getGeoRegion();
}
