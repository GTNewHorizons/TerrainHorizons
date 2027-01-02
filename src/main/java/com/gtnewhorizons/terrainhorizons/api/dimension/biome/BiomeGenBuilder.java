package com.gtnewhorizons.terrainhorizons.api.dimension.biome;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.world.biome.BiomeGenBase;

import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.StratificationFunction;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.feature.SurfaceFeature;
import com.gtnewhorizons.terrainhorizons.api.dimension.worldgen.feature.UndergroundFeature;

/**
 * The builder for biome generation
 */
public class BiomeGenBuilder {

    // Setting basic fields for generation
    private final int id;

    String name = "unset";
    BiomeGenBase.Height height = new BiomeGenBase.Height(0, 0);
    float temperature = 0.4F;
    float rainfall = 0.0F;
    List<SurfaceFeature> surfaceFeatures = new ArrayList<>();
    List<UndergroundFeature> undergroundFeatures = new ArrayList<>();
    StratificationFunction topBlocks;
    StratificationFunction soilBlocks;
    int surfaceThickness = 1;
    boolean enableRain = false;

    List<BiomeGenBase.FlowerEntry> flowers = List.of();
    List<BiomeGenBase.SpawnListEntry> mobsWater = List.of();
    List<BiomeGenBase.SpawnListEntry> mobsCave = List.of();
    List<BiomeGenBase.SpawnListEntry> mobsGeneral = List.of();
    List<BiomeGenBase.SpawnListEntry> mobsMonster = List.of();

    /**
     * Instantiates a builder for a given biome ID
     *
     * @param id The biome ID
     */
    public BiomeGenBuilder(int id) {
        this.id = id;
    }

    /**
     * Set name of biome in builder
     *
     * @param name The required biome name
     * @return Configured builder
     */
    public BiomeGenBuilder name(String name) {
        this.name = name;
        return this;
    }

    /**
     * Set the height of the biome
     *
     * @param low  The lowest point of the biome to generate
     * @param high The highest point of the biome to generate
     * @return Configured builder
     */
    public BiomeGenBuilder height(float low, float high) {
        this.height = new BiomeGenBase.Height(low, high);
        return this;
    }

    /**
     * Set the temperature of the biome
     *
     * @param temp The required temperature of the biome
     * @return Configured builder
     */
    public BiomeGenBuilder temperature(float temp) {
        this.temperature = temp;
        return this;
    }

    /**
     * Set the rainfall of the biome
     *
     * @param rain The required rainfall
     * @return Configured builder
     */
    public BiomeGenBuilder rainfall(float rain) {
        this.rainfall = rain;
        return this;
    }

    /**
     * Set the top block of the biome (Where the block has meta-data)
     *
     * @param topBlocks The required top block (with meta)
     * @return Configured builder
     */
    public BiomeGenBuilder topBlock(StratificationFunction topBlocks) {
        this.topBlocks = topBlocks;
        return this;
    }

    /**
     * Sets the soil block of the biome (ground cover blocks right below the surface)
     *
     * @param soilBlocks The required soil block
     * @return Configured builder
     */
    public BiomeGenBuilder soilBlock(StratificationFunction soilBlocks) {
        this.soilBlocks = soilBlocks;
        return this;
    }

    public BiomeGenBuilder surfaceFeature(SurfaceFeature feature) {
        surfaceFeatures.add(feature);
        return this;
    }

    public BiomeGenBuilder surfaceFeatures(List<SurfaceFeature> surfaceFeatureList) {
        surfaceFeatures.addAll(surfaceFeatureList);
        return this;
    }

    public BiomeGenBuilder undergroundFeature(UndergroundFeature feature) {
        undergroundFeatures.add(feature);
        return this;
    }

    public BiomeGenBuilder undergroundFeatures(List<UndergroundFeature> undergroundFeatureList) {
        undergroundFeatures.addAll(undergroundFeatureList);
        return this;
    }

    public BiomeGenBuilder surfaceThickness(int surfaceThickness) {
        this.surfaceThickness = surfaceThickness;
        return this;
    }

    /**
     * Sets the mobs able to spawn in this biome
     *
     * @param list The list of possible spawns
     * @return Configured builder
     */
    public BiomeGenBuilder mobsAll(List<BiomeGenBase.SpawnListEntry> list) {
        this.mobsGeneral = list;
        this.mobsMonster = list;
        this.mobsWater = list;
        this.mobsCave = list;
        return this;
    }

    /**
     * Sets the general (passive) mobs that can spawn in this biome
     *
     * @param list The list of general mobs that can spawn
     * @return Configured builder
     */
    public BiomeGenBuilder mobsGeneral(List<BiomeGenBase.SpawnListEntry> list) {
        this.mobsGeneral = list;
        return this;
    }

    /**
     * Sets the monster (hostile mobs) mobs that can spawn in this biome
     *
     * @param list The list of monster mobs that can spawn
     * @return Configured builder
     */
    public BiomeGenBuilder mobsMonster(List<BiomeGenBase.SpawnListEntry> list) {
        this.mobsMonster = list;
        return this;
    }

    /**
     * Sets the water (squids etc.) mobs that can spawn in this biome
     *
     * @param list The list of water mobs that can spawn
     * @return Configured builder
     */
    public BiomeGenBuilder mobsWater(List<BiomeGenBase.SpawnListEntry> list) {
        this.mobsWater = list;
        return this;
    }

    /**
     * Sets the cave (bats etc.) mobs that can spawn in this biome
     *
     * @param list The list of cave mobs that can spawn
     * @return Configured builder
     */
    public BiomeGenBuilder mobsCave(List<BiomeGenBase.SpawnListEntry> list) {
        this.mobsCave = list;
        return this;
    }

    /**
     * Sets the flowers that can spawn in this biome
     *
     * @param list The list of flowers that can spawn
     * @return Configured builder
     */
    public BiomeGenBuilder flowers(List<BiomeGenBase.FlowerEntry> list) {
        this.flowers = list;
        return this;
    }

    /**
     * Builds the BiomeGenSpace based on given fields
     *
     * @return BiomeGenSpace configured from previous chained methods
     */
    public BiomeGenTH build() {
        return new BiomeGenTH(id, this);
    }
}
