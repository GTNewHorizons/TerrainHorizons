package com.gtnewhorizons.terrainhorizons.api.dimension.biome;

import com.gtnewhorizons.terrainhorizons.api.dimension.geology.GeoRegion;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.StratificationFunction;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.feature.SurfaceFeature;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.feature.UndergroundFeature;
import lombok.Getter;
import net.minecraft.world.biome.BiomeGenBase;

import java.util.List;

/**
 * The class holding all generation fields for Biome generation
 */
@Getter
public class BiomeGenTH extends BiomeGenBase implements BiomeBlockPalette {
    private final StratificationFunction topBlocks;
    private final StratificationFunction soilBlocks;
    private final List<SurfaceFeature> surfaceFeatures;
    private final List<UndergroundFeature> undergroundFeatures;
    private final int surfaceThickness;
    private final GeoRegion geoRegion;

    /**
     * Creates a biome generator and configures it based on the provided builder
     *
     * @param id The biome ID
     * @param b  The configured (hopefully) biome builder
     */
    public BiomeGenTH(int id, BiomeGenBuilder b) {
        super(id);

        // Configure the class based on builder fields
        this.setBiomeName(b.name);
        this.setHeight(b.height);
        this.setTemperatureRainfall(b.temperature, b.rainfall);
        this.enableRain = b.enableRain;

        this.surfaceThickness = b.surfaceThickness;
        this.topBlocks = b.topBlocks;
        this.soilBlocks = b.soilBlocks;

        this.spawnableCaveCreatureList = b.mobsCave;
        this.spawnableCreatureList = b.mobsGeneral;
        this.spawnableMonsterList = b.mobsMonster;
        this.spawnableWaterCreatureList = b.mobsWater;
        this.flowers = b.flowers;
        this.surfaceFeatures = b.surfaceFeatures;
        this.undergroundFeatures = b.undergroundFeatures;
        this.geoRegion = b.geoRegion;
    }
}
