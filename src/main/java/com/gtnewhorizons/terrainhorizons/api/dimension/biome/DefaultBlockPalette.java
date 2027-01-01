package com.gtnewhorizons.terrainhorizons.api.dimension.biome;

import net.minecraft.init.Blocks;

import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.StratificationFunction;

public class DefaultBlockPalette implements BiomeBlockPalette {

    private final StratificationFunction topBlock = StratificationFunction.of(Blocks.stone);
    private final StratificationFunction soilBlock = StratificationFunction.of(Blocks.stone);

    @Override
    public StratificationFunction getTopBlocks() {
        return topBlock;
    }

    @Override
    public StratificationFunction getSoilBlocks() {
        return soilBlock;
    }

    @Override
    public int getSurfaceThickness() {
        return 1;
    }
}
