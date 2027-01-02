package com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.feature;

import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.FeatureGenerationHandler;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class VanillaSurfaceFeature implements SurfaceFeature {
    private final WorldGenerator vanillaFeature;
    private final int frequency;

    public VanillaSurfaceFeature(WorldGenerator vanillaFeature, int frequency) {
        this.vanillaFeature = vanillaFeature;
        this.frequency = frequency;
    }

    @Override
    public void generateSurfaceFeature(World world, FeatureGenerationHandler generator, int cx, int cz) {
        int x = cx << 4;
        int z = cz << 4;
        for (int i = 0; i < frequency; i++) {
            int randomX = x + world.rand.nextInt(16);
            int randomZ = z + world.rand.nextInt(16);
            vanillaFeature.generate(world, world.rand, randomX, generator.getHeightOracle().getColumnHeight(randomX, randomZ), randomZ);
        }
    }
}
