package com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.feature;

import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.FeatureGenerationHandler;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class VanillaSurfaceFeature implements SurfaceFeature {
    private final WorldGenerator vanillaFeature;
    private final int frequency;
    private final boolean invertFrequency;

    public VanillaSurfaceFeature(WorldGenerator vanillaFeature, int frequency) {
        this(vanillaFeature, frequency, false);
    }

    public VanillaSurfaceFeature(WorldGenerator vanillaFeature, int frequency, boolean invertFrequency) {
        this.vanillaFeature = vanillaFeature;
        this.frequency = frequency;
        this.invertFrequency = invertFrequency;
    }

    @Override
    public void generateSurfaceFeature(World world, FeatureGenerationHandler generator, int cx, int cz) {
        int x = cx << 4;
        int z = cz << 4;
        if (invertFrequency && world.rand.nextInt(frequency) == 0) {
            placeFeature(world, generator, x, z);
        } else if (!invertFrequency) {
            for (int i = 0; i < frequency; i++) {
                placeFeature(world, generator, x, z);
            }
        }
    }

    private void placeFeature(World world, FeatureGenerationHandler generator, int x, int z) {
        int randomX = x + world.rand.nextInt(16);
        int randomZ = z + world.rand.nextInt(16);
        vanillaFeature.generate(world, world.rand, randomX, generator.getHeightOracle().getColumnHeight(randomX, randomZ), randomZ);
    }
}
