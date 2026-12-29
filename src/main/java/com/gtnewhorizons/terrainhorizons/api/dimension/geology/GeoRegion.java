package com.gtnewhorizons.terrainhorizons.api.dimension.geology;

import com.gtnewhorizon.gtnhlib.util.data.ImmutableBlockMeta;
import com.gtnewhorizons.terrainhorizons.api.dimension.cave.CaveShape;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.StratificationFunction;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.TerrainConfiguration;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.details.Terrain3D;

/**
 * A geologic region containing rules for calculating the terrain shape
 */
public record GeoRegion(StratificationFunction fillerBlocks, TerrainConfiguration terrain, Terrain3D terrain3d,
                        int oceanHeight, ImmutableBlockMeta oceanFiller, ImmutableBlockMeta oceanSurface,
                        ImmutableBlockMeta oceanCrackBlock, float oceanCrackThickness, int oceanCrackComplexity, CaveShape caveShape) {
}
