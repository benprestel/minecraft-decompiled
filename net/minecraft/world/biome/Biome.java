/*     */ package net.minecraft.world.biome;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.registry.RegistryCodecs;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryElementCodec;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.sound.BiomeMoodSound;
/*     */ import net.minecraft.sound.MusicSound;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.noise.OctaveSimplexNoiseSampler;
/*     */ import net.minecraft.util.math.random.CheckedRandom;
/*     */ import net.minecraft.util.math.random.ChunkRandom;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.LightType;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class Biome {
/*     */   public static final Codec<Biome> CODEC;
/*     */   public static final Codec<Biome> NETWORK_CODEC;
/*     */   
/*  37 */   static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Weather.CODEC.forGetter(()), (App)BiomeEffects.CODEC.fieldOf("effects").forGetter(()), (App)GenerationSettings.CODEC.forGetter(()), (App)SpawnSettings.CODEC.forGetter(())).apply((Applicative)instance, Biome::new));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  46 */     NETWORK_CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Weather.CODEC.forGetter(()), (App)BiomeEffects.CODEC.fieldOf("effects").forGetter(())).apply((Applicative)instance, ())); } public static final Codec<RegistryEntry<Biome>> REGISTRY_CODEC = (Codec<RegistryEntry<Biome>>)RegistryElementCodec.of(RegistryKeys.BIOME, CODEC); public static final Codec<RegistryEntryList<Biome>> REGISTRY_ENTRY_LIST_CODEC = RegistryCodecs.entryList(RegistryKeys.BIOME, CODEC); private static final OctaveSimplexNoiseSampler TEMPERATURE_NOISE = new OctaveSimplexNoiseSampler((Random)new ChunkRandom((Random)new CheckedRandom(1234L)), (List)ImmutableList.of(Integer.valueOf(0))); static final OctaveSimplexNoiseSampler FROZEN_OCEAN_NOISE = new OctaveSimplexNoiseSampler((Random)new ChunkRandom((Random)new CheckedRandom(3456L)), (List)ImmutableList.of(Integer.valueOf(-2), Integer.valueOf(-1), Integer.valueOf(0))); @Deprecated(forRemoval = true) public static final OctaveSimplexNoiseSampler FOLIAGE_NOISE = new OctaveSimplexNoiseSampler((Random)new ChunkRandom((Random)new CheckedRandom(2345L)), (List)ImmutableList.of(Integer.valueOf(0)));
/*     */ 
/*     */   
/*     */   private static final int MAX_TEMPERATURE_CACHE_SIZE = 1024;
/*     */ 
/*     */   
/*     */   private final Weather weather;
/*     */ 
/*     */   
/*     */   private final GenerationSettings generationSettings;
/*     */ 
/*     */   
/*     */   private final SpawnSettings spawnSettings;
/*     */   
/*     */   private final BiomeEffects effects;
/*     */   
/*     */   private final ThreadLocal<Long2FloatLinkedOpenHashMap> temperatureCache;
/*     */ 
/*     */   
/*     */   Biome(Weather weather, BiomeEffects effects, GenerationSettings generationSettings, SpawnSettings spawnSettings) {
/*  66 */     this.temperatureCache = ThreadLocal.withInitial(() -> (Long2FloatLinkedOpenHashMap)Util.make(()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  77 */     this.weather = weather;
/*  78 */     this.generationSettings = generationSettings;
/*  79 */     this.spawnSettings = spawnSettings;
/*  80 */     this.effects = effects;
/*     */   }
/*     */   
/*     */   public int getSkyColor() {
/*  84 */     return this.effects.getSkyColor();
/*     */   }
/*     */   
/*     */   public SpawnSettings getSpawnSettings() {
/*  88 */     return this.spawnSettings;
/*     */   }
/*     */   
/*     */   public boolean hasPrecipitation() {
/*  92 */     return this.weather.hasPrecipitation();
/*     */   }
/*     */   
/*     */   public Precipitation getPrecipitation(BlockPos pos, int seaLevel) {
/*  96 */     if (!hasPrecipitation()) {
/*  97 */       return Precipitation.NONE;
/*     */     }
/*  99 */     return isCold(pos, seaLevel) ? Precipitation.SNOW : Precipitation.RAIN;
/*     */   }
/*     */ 
/*     */   
/*     */   private float computeTemperature(BlockPos pos, int seaLevel) {
/* 104 */     float f = this.weather.temperatureModifier.getModifiedTemperature(pos, getTemperature());
/* 105 */     int i = seaLevel + 17;
/* 106 */     if (pos.getY() > i) {
/* 107 */       float g = (float)(TEMPERATURE_NOISE.sample((pos.getX() / 8.0F), (pos.getZ() / 8.0F), false) * 8.0D);
/* 108 */       return f - (g + pos.getY() - i) * 0.05F / 40.0F;
/*     */     } 
/* 110 */     return f;
/*     */   }
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   private float getTemperature(BlockPos blockPos, int seaLevel) {
/* 116 */     long l = blockPos.asLong();
/* 117 */     Long2FloatLinkedOpenHashMap long2FloatLinkedOpenHashMap = this.temperatureCache.get();
/* 118 */     float f = long2FloatLinkedOpenHashMap.get(l);
/* 119 */     if (!Float.isNaN(f)) {
/* 120 */       return f;
/*     */     }
/* 122 */     float g = computeTemperature(blockPos, seaLevel);
/* 123 */     if (long2FloatLinkedOpenHashMap.size() == 1024) {
/* 124 */       long2FloatLinkedOpenHashMap.removeFirstFloat();
/*     */     }
/*     */     
/* 127 */     long2FloatLinkedOpenHashMap.put(l, g);
/* 128 */     return g;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canSetIce(WorldView world, BlockPos blockPos) {
/* 133 */     return canSetIce(world, blockPos, true);
/*     */   }
/*     */   
/*     */   public boolean canSetIce(WorldView world, BlockPos pos, boolean doWaterCheck) {
/* 137 */     if (doesNotSnow(pos, world.getSeaLevel())) {
/* 138 */       return false;
/*     */     }
/* 140 */     if (world.isInHeightLimit(pos.getY()) && world.getLightLevel(LightType.BLOCK, pos) < 10) {
/* 141 */       BlockState blockState = world.getBlockState(pos);
/* 142 */       FluidState fluidState = world.getFluidState(pos);
/* 143 */       if (fluidState.getFluid() == Fluids.WATER && blockState.getBlock() instanceof net.minecraft.block.FluidBlock) {
/* 144 */         if (!doWaterCheck) {
/* 145 */           return true;
/*     */         }
/*     */         
/* 148 */         boolean bl = (world.isWater(pos.west()) && world.isWater(pos.east()) && world.isWater(pos.north()) && world.isWater(pos.south()));
/* 149 */         if (!bl) {
/* 150 */           return true;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 155 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isCold(BlockPos pos, int seaLevel) {
/* 160 */     return !doesNotSnow(pos, seaLevel);
/*     */   }
/*     */   
/*     */   public boolean doesNotSnow(BlockPos pos, int seaLevel) {
/* 164 */     return (getTemperature(pos, seaLevel) >= 0.15F);
/*     */   }
/*     */   
/*     */   public boolean shouldGenerateLowerFrozenOceanSurface(BlockPos pos, int seaLevel) {
/* 168 */     return (getTemperature(pos, seaLevel) > 0.1F);
/*     */   }
/*     */   
/*     */   public boolean canSetSnow(WorldView world, BlockPos pos) {
/* 172 */     if (doesNotSnow(pos, world.getSeaLevel())) {
/* 173 */       return false;
/*     */     }
/* 175 */     if (world.isInHeightLimit(pos.getY()) && world.getLightLevel(LightType.BLOCK, pos) < 10) {
/* 176 */       BlockState blockState = world.getBlockState(pos);
/* 177 */       if ((blockState.isAir() || blockState.isOf(Blocks.SNOW)) && Blocks.SNOW.getDefaultState().canPlaceAt(world, pos)) {
/* 178 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 182 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public GenerationSettings getGenerationSettings() {
/* 187 */     return this.generationSettings;
/*     */   }
/*     */   
/*     */   public int getFogColor() {
/* 191 */     return this.effects.getFogColor();
/*     */   }
/*     */   
/*     */   public int getGrassColorAt(double x, double z) {
/* 195 */     int i = getGrassColor();
/* 196 */     return this.effects.getGrassColorModifier().getModifiedGrassColor(x, z, i);
/*     */   }
/*     */   
/*     */   private int getGrassColor() {
/* 200 */     Optional<Integer> optional = this.effects.getGrassColor();
/* 201 */     return optional.isPresent() ? ((Integer)optional.get()).intValue() : getDefaultGrassColor();
/*     */   }
/*     */   
/*     */   private int getDefaultGrassColor() {
/* 205 */     double d = MathHelper.clamp(this.weather.temperature, 0.0F, 1.0F);
/* 206 */     double e = MathHelper.clamp(this.weather.downfall, 0.0F, 1.0F);
/* 207 */     return GrassColors.getColor(d, e);
/*     */   }
/*     */   
/*     */   public int getFoliageColor() {
/* 211 */     return ((Integer)this.effects.getFoliageColor().orElseGet(this::getDefaultFoliageColor)).intValue();
/*     */   }
/*     */   
/*     */   private int getDefaultFoliageColor() {
/* 215 */     double d = MathHelper.clamp(this.weather.temperature, 0.0F, 1.0F);
/* 216 */     double e = MathHelper.clamp(this.weather.downfall, 0.0F, 1.0F);
/* 217 */     return FoliageColors.getColor(d, e);
/*     */   }
/*     */   
/*     */   public int getDryFoliageColor() {
/* 221 */     return ((Integer)this.effects.getDryFoliageColor().orElseGet(this::getDefaultDryFoliageColor)).intValue();
/*     */   }
/*     */   
/*     */   private int getDefaultDryFoliageColor() {
/* 225 */     double d = MathHelper.clamp(this.weather.temperature, 0.0F, 1.0F);
/* 226 */     double e = MathHelper.clamp(this.weather.downfall, 0.0F, 1.0F);
/* 227 */     return DryFoliageColors.getColor(d, e);
/*     */   }
/*     */   
/*     */   public float getTemperature() {
/* 231 */     return this.weather.temperature;
/*     */   }
/*     */   
/*     */   public BiomeEffects getEffects() {
/* 235 */     return this.effects;
/*     */   }
/*     */   
/*     */   public int getWaterColor() {
/* 239 */     return this.effects.getWaterColor();
/*     */   }
/*     */   
/*     */   public int getWaterFogColor() {
/* 243 */     return this.effects.getWaterFogColor();
/*     */   }
/*     */   
/*     */   public Optional<BiomeParticleConfig> getParticleConfig() {
/* 247 */     return this.effects.getParticleConfig();
/*     */   }
/*     */   
/*     */   public Optional<RegistryEntry<SoundEvent>> getLoopSound() {
/* 251 */     return this.effects.getLoopSound();
/*     */   }
/*     */   
/*     */   public Optional<BiomeMoodSound> getMoodSound() {
/* 255 */     return this.effects.getMoodSound();
/*     */   }
/*     */   
/*     */   public Optional<BiomeAdditionsSound> getAdditionsSound() {
/* 259 */     return this.effects.getAdditionsSound();
/*     */   }
/*     */   
/*     */   public Optional<Pool<MusicSound>> getMusic() {
/* 263 */     return this.effects.getMusic();
/*     */   }
/*     */   
/*     */   public float getMusicVolume() {
/* 267 */     return this.effects.getMusicVolume();
/*     */   }
/*     */   
/*     */   public static class Builder {
/*     */     private boolean precipitation = true;
/*     */     @Nullable
/*     */     private Float temperature;
/*     */     private Biome.TemperatureModifier temperatureModifier = Biome.TemperatureModifier.NONE;
/*     */     @Nullable
/*     */     private Float downfall;
/*     */     @Nullable
/*     */     private BiomeEffects specialEffects;
/*     */     @Nullable
/*     */     private SpawnSettings spawnSettings;
/*     */     @Nullable
/*     */     private GenerationSettings generationSettings;
/*     */     
/*     */     public Builder precipitation(boolean precipitation) {
/* 285 */       this.precipitation = precipitation;
/* 286 */       return this;
/*     */     }
/*     */     
/*     */     public Builder temperature(float temperature) {
/* 290 */       this.temperature = Float.valueOf(temperature);
/* 291 */       return this;
/*     */     }
/*     */     
/*     */     public Builder downfall(float downfall) {
/* 295 */       this.downfall = Float.valueOf(downfall);
/* 296 */       return this;
/*     */     }
/*     */     
/*     */     public Builder effects(BiomeEffects effects) {
/* 300 */       this.specialEffects = effects;
/* 301 */       return this;
/*     */     }
/*     */     
/*     */     public Builder spawnSettings(SpawnSettings spawnSettings) {
/* 305 */       this.spawnSettings = spawnSettings;
/* 306 */       return this;
/*     */     }
/*     */     
/*     */     public Builder generationSettings(GenerationSettings generationSettings) {
/* 310 */       this.generationSettings = generationSettings;
/* 311 */       return this;
/*     */     }
/*     */     
/*     */     public Builder temperatureModifier(Biome.TemperatureModifier temperatureModifier) {
/* 315 */       this.temperatureModifier = temperatureModifier;
/* 316 */       return this;
/*     */     }
/*     */     
/*     */     public Biome build() {
/* 320 */       if (this.temperature == null || this.downfall == null || this.specialEffects == null || this.spawnSettings == null || this.generationSettings == null)
/*     */       {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 328 */         throw new IllegalStateException("You are missing parameters to build a proper biome\n" + String.valueOf(this));
/*     */       }
/*     */       return new Biome(new Biome.Weather(this.precipitation, this.temperature.floatValue(), this.temperatureModifier, this.downfall.floatValue()), this.specialEffects, this.generationSettings, this.spawnSettings);
/*     */     }
/*     */     
/*     */     public String toString() {
/* 334 */       return "BiomeBuilder{\nhasPrecipitation=" + this.precipitation + ",\ntemperature=" + this.temperature + ",\ntemperatureModifier=" + String.valueOf(this.temperatureModifier) + ",\ndownfall=" + this.downfall + ",\nspecialEffects=" + String.valueOf(this.specialEffects) + ",\nmobSpawnSettings=" + String.valueOf(this.spawnSettings) + ",\ngenerationSettings=" + String.valueOf(this.generationSettings) + ",\n}";
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public enum Precipitation
/*     */     implements StringIdentifiable
/*     */   {
/*     */     NONE("none"),
/*     */     RAIN("rain"),
/*     */     SNOW("snow");
/*     */ 
/*     */ 
/*     */     
/*     */     public static final Codec<Precipitation> CODEC = (Codec<Precipitation>)StringIdentifiable.createCodec(Precipitation::values);
/*     */ 
/*     */ 
/*     */     
/*     */     private final String name;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     Precipitation(String name) {
/* 360 */       this.name = name;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 365 */       return this.name;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     } }
/*     */   
/*     */   public enum TemperatureModifier implements StringIdentifiable { NONE("none") { public float getModifiedTemperature(BlockPos pos, float temperature) {
/* 373 */         return temperature;
/*     */       } }
/*     */     ,
/*     */     FROZEN("frozen")
/*     */     {
/*     */       public float getModifiedTemperature(BlockPos pos, float temperature) {
/* 379 */         double d = Biome.FROZEN_OCEAN_NOISE.sample(pos.getX() * 0.05D, pos.getZ() * 0.05D, false) * 7.0D;
/* 380 */         double e = Biome.FOLIAGE_NOISE.sample(pos.getX() * 0.2D, pos.getZ() * 0.2D, false);
/* 381 */         double f = d + e;
/* 382 */         if (f < 0.3D) {
/* 383 */           double g = Biome.FOLIAGE_NOISE.sample(pos.getX() * 0.09D, pos.getZ() * 0.09D, false);
/* 384 */           if (g < 0.8D) {
/* 385 */             return 0.2F;
/*     */           }
/*     */         } 
/*     */         
/* 389 */         return temperature;
/*     */       }
/*     */     };
/*     */     
/*     */     private final String name;
/*     */     public static final Codec<TemperatureModifier> CODEC = (Codec<TemperatureModifier>)StringIdentifiable.createCodec(TemperatureModifier::values);
/*     */     
/*     */     public abstract float getModifiedTemperature(BlockPos param1BlockPos, float param1Float);
/*     */     
/*     */     TemperatureModifier(String name) {
/* 399 */       this.name = name;
/*     */     }
/*     */     
/*     */     public String getName() {
/* 403 */       return this.name;
/*     */     }
/*     */     static {
/*     */     
/*     */     }
/* 408 */     public String asString() { return this.name; } }
/*     */    enum null { public float getModifiedTemperature(BlockPos pos, float temperature) { return temperature; } } enum null {
/*     */     public float getModifiedTemperature(BlockPos pos, float temperature) { double d = Biome.FROZEN_OCEAN_NOISE.sample(pos.getX() * 0.05D, pos.getZ() * 0.05D, false) * 7.0D; double e = Biome.FOLIAGE_NOISE.sample(pos.getX() * 0.2D, pos.getZ() * 0.2D, false); double f = d + e; if (f < 0.3D) { double g = Biome.FOLIAGE_NOISE.sample(pos.getX() * 0.09D, pos.getZ() * 0.09D, false); if (g < 0.8D)
/*     */           return 0.2F;  }
/*     */        return temperature; }
/*     */   } private static final class Weather extends Record {
/* 414 */     static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.BOOL.fieldOf("has_precipitation").forGetter(()), (App)Codec.FLOAT.fieldOf("temperature").forGetter(()), (App)Biome.TemperatureModifier.CODEC.optionalFieldOf("temperature_modifier", Biome.TemperatureModifier.NONE).forGetter(()), (App)Codec.FLOAT.fieldOf("downfall").forGetter(())).apply((Applicative)instance, Weather::new)); }
/*     */ 
/*     */     
/*     */     private final boolean hasPrecipitation;
/*     */     final float temperature;
/*     */     final Biome.TemperatureModifier temperatureModifier;
/*     */     final float downfall;
/*     */     public static final MapCodec<Weather> CODEC;
/*     */     
/*     */     Weather(boolean bl, float temperature, Biome.TemperatureModifier temperatureModifier, float downfall) {
/*     */       this.hasPrecipitation = bl;
/*     */       this.temperature = temperature;
/*     */       this.temperatureModifier = temperatureModifier;
/*     */       this.downfall = downfall;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/biome/Biome$Weather;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/biome/Biome$Weather;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/biome/Biome$Weather;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/biome/Biome$Weather;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/biome/Biome$Weather;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/biome/Biome$Weather;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public boolean hasPrecipitation() {
/*     */       return this.hasPrecipitation;
/*     */     }
/*     */     
/*     */     public float temperature() {
/*     */       return this.temperature;
/*     */     }
/*     */     
/*     */     public Biome.TemperatureModifier temperatureModifier() {
/*     */       return this.temperatureModifier;
/*     */     }
/*     */     
/*     */     public float downfall() {
/*     */       return this.downfall;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\Biome.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */