package com.gtnewhorizons.terrainhorizons.api.dimension.geology;

import net.minecraft.block.Block;

import com.gtnewhorizon.gtnhlib.util.data.BlockMeta;
import com.gtnewhorizon.gtnhlib.util.data.ImmutableBlockMeta;
import com.gtnewhorizons.terrainhorizons.api.dimension.cave.CaveShape;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.StratificationFunction;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.TerrainConfiguration;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.details.Terrain3D;

public class GeoRegionBuilder {

    private StratificationFunction fillerBlocks;
    private TerrainConfiguration terrain;
    private Terrain3D terrain3d;
    private int oceanHeight;
    private ImmutableBlockMeta oceanFiller;
    private ImmutableBlockMeta oceanSurface;
    private ImmutableBlockMeta oceanCrackBlock;
    private float oceanCrackThickness;
    private int oceanCrackComplexity;
    private CaveShape caveShape;

    public GeoRegionBuilder fillerBlocks(StratificationFunction fillerBlocks) {
        this.fillerBlocks = fillerBlocks;
        return this;
    }

    /**
     * Sets the required terrain configuration for the biome
     *
     * @param terrain The terrain configuration to use in the biome
     * @return Configured builder
     */
    public GeoRegionBuilder terrain(TerrainConfiguration terrain) {
        this.terrain = terrain;
        return this;
    }

    public GeoRegionBuilder terrain3d(Terrain3D terrain3d) {
        this.terrain3d = terrain3d;
        return this;
    }

    /**
     * Sets the ocean for the biome
     *
     * @param oceanFiller  The filler block for the ocean to use (with meta)
     * @param oceanSurface The surface block of the ocean (water, ice layer etc.) [with meta]
     * @param oceanHeight  The height of the ocean (sea-level)
     * @return Configured builder
     */
    public GeoRegionBuilder ocean(Block oceanFiller, Block oceanSurface, int oceanHeight) {
        this.oceanFiller = new BlockMeta(oceanFiller);
        this.oceanSurface = new BlockMeta(oceanSurface);
        this.oceanHeight = oceanHeight;
        return this;
    }

    public GeoRegionBuilder oceanCracks(float oceanCrackThickness, Block oceanCrackBlock, int oceanCrackComplexity) {
        this.oceanCrackThickness = oceanCrackThickness;
        this.oceanCrackBlock = new BlockMeta(oceanCrackBlock);
        this.oceanCrackComplexity = oceanCrackComplexity;
        return this;
    }

    public GeoRegionBuilder caveShape(CaveShape caveShape) {
        this.caveShape = caveShape;
        return this;
    }

    public GeoRegion build() {
        // Set terrain if there is one. If not, build a default
        if (terrain == null) {
            terrain = TerrainConfiguration.builder()
                .build();
        }
        return new GeoRegion(
            fillerBlocks,
            terrain,
            terrain3d,
            oceanHeight,
            oceanFiller,
            oceanSurface,
            oceanCrackBlock,
            oceanCrackThickness,
            oceanCrackComplexity,
            caveShape);
    }
}
