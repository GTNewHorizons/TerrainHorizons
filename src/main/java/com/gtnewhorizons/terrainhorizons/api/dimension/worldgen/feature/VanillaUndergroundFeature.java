package com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.feature;

import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.FeatureGenerationHandler;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class VanillaUndergroundFeature implements UndergroundFeature {
    private final WorldGenerator vanillaFeature;
    private final int frequency;
    private final boolean invertFrequency;

    public VanillaUndergroundFeature(WorldGenerator vanillaFeature, int frequency) {
        this(vanillaFeature, frequency, false);
    }

    public VanillaUndergroundFeature(WorldGenerator vanillaFeature, int frequency, boolean invertFrequency) {
        this.vanillaFeature = vanillaFeature;
        this.frequency = frequency;
        this.invertFrequency = invertFrequency;
    }

    @Override
    public void generateUndergroundFeature(World world, FeatureGenerationHandler generator, int cx, int cy, int cz) {
        int x = cx << 4;
        int y = cy << 4;
        int z = cz << 4;
        if (invertFrequency && world.rand.nextInt(frequency) == 0) {
            placeFeature(world, x, y, z);
        } else if (!invertFrequency) {
            for (int i = 0; i < frequency; i++) {
                placeFeature(world, x, y, z);
            }
        }
    }

    private void placeFeature(World world, int x, int y, int z) {
        int randomX = x + world.rand.nextInt(16);
        int randomY = y + world.rand.nextInt(16);
        int randomZ = z + world.rand.nextInt(16);
        vanillaFeature.generate(world, world.rand, randomX, randomY, randomZ);
    }
}
