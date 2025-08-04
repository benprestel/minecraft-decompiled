/*     */ package net.minecraft.world.biome;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function14;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import java.util.OptionalInt;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.sound.BiomeAdditionsSound;
/*     */ import net.minecraft.sound.BiomeMoodSound;
/*     */ import net.minecraft.sound.MusicSound;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.util.collection.Pool;
/*     */ 
/*     */ public class BiomeEffects {
/*     */   static {
/*  18 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.INT.fieldOf("fog_color").forGetter(()), (App)Codec.INT.fieldOf("water_color").forGetter(()), (App)Codec.INT.fieldOf("water_fog_color").forGetter(()), (App)Codec.INT.fieldOf("sky_color").forGetter(()), (App)Codec.INT.optionalFieldOf("foliage_color").forGetter(()), (App)Codec.INT.optionalFieldOf("dry_foliage_color").forGetter(()), (App)Codec.INT.optionalFieldOf("grass_color").forGetter(()), (App)GrassColorModifier.CODEC.optionalFieldOf("grass_color_modifier", GrassColorModifier.NONE).forGetter(()), (App)BiomeParticleConfig.CODEC.optionalFieldOf("particle").forGetter(()), (App)SoundEvent.ENTRY_CODEC.optionalFieldOf("ambient_sound").forGetter(()), (App)BiomeMoodSound.CODEC.optionalFieldOf("mood_sound").forGetter(()), (App)BiomeAdditionsSound.CODEC.optionalFieldOf("additions_sound").forGetter(()), (App)Pool.createCodec(MusicSound.CODEC).optionalFieldOf("music").forGetter(()), (App)Codec.FLOAT.fieldOf("music_volume").orElse(Float.valueOf(1.0F)).forGetter(())).apply((Applicative)instance, BiomeEffects::new));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final Codec<BiomeEffects> CODEC;
/*     */ 
/*     */   
/*     */   private final int fogColor;
/*     */ 
/*     */   
/*     */   private final int waterColor;
/*     */ 
/*     */   
/*     */   private final int waterFogColor;
/*     */ 
/*     */   
/*     */   private final int skyColor;
/*     */ 
/*     */   
/*     */   private final Optional<Integer> foliageColor;
/*     */ 
/*     */   
/*     */   private final Optional<Integer> dryFoliageColor;
/*     */ 
/*     */   
/*     */   private final Optional<Integer> grassColor;
/*     */ 
/*     */   
/*     */   private final GrassColorModifier grassColorModifier;
/*     */ 
/*     */   
/*     */   private final Optional<BiomeParticleConfig> particleConfig;
/*     */ 
/*     */   
/*     */   private final Optional<RegistryEntry<SoundEvent>> loopSound;
/*     */ 
/*     */   
/*     */   private final Optional<BiomeMoodSound> moodSound;
/*     */ 
/*     */   
/*     */   private final Optional<BiomeAdditionsSound> additionsSound;
/*     */ 
/*     */   
/*     */   private final Optional<Pool<MusicSound>> music;
/*     */ 
/*     */   
/*     */   private final float musicVolume;
/*     */ 
/*     */   
/*     */   BiomeEffects(int fogColor, int waterColor, int waterFogColor, int skyColor, Optional<Integer> foliageColor, Optional<Integer> dryFoliageColor, Optional<Integer> grassColor, GrassColorModifier grassColorModifier, Optional<BiomeParticleConfig> particleConfig, Optional<RegistryEntry<SoundEvent>> loopSound, Optional<BiomeMoodSound> moodSound, Optional<BiomeAdditionsSound> additionsSound, Optional<Pool<MusicSound>> music, float musicVolume) {
/*  69 */     this.fogColor = fogColor;
/*  70 */     this.waterColor = waterColor;
/*  71 */     this.waterFogColor = waterFogColor;
/*  72 */     this.skyColor = skyColor;
/*  73 */     this.foliageColor = foliageColor;
/*  74 */     this.dryFoliageColor = dryFoliageColor;
/*  75 */     this.grassColor = grassColor;
/*  76 */     this.grassColorModifier = grassColorModifier;
/*  77 */     this.particleConfig = particleConfig;
/*  78 */     this.loopSound = loopSound;
/*  79 */     this.moodSound = moodSound;
/*  80 */     this.additionsSound = additionsSound;
/*  81 */     this.music = music;
/*  82 */     this.musicVolume = musicVolume;
/*     */   }
/*     */   
/*     */   public int getFogColor() {
/*  86 */     return this.fogColor;
/*     */   }
/*     */   
/*     */   public int getWaterColor() {
/*  90 */     return this.waterColor;
/*     */   }
/*     */   
/*     */   public int getWaterFogColor() {
/*  94 */     return this.waterFogColor;
/*     */   }
/*     */   
/*     */   public int getSkyColor() {
/*  98 */     return this.skyColor;
/*     */   }
/*     */   
/*     */   public Optional<Integer> getFoliageColor() {
/* 102 */     return this.foliageColor;
/*     */   }
/*     */   
/*     */   public Optional<Integer> getDryFoliageColor() {
/* 106 */     return this.dryFoliageColor;
/*     */   }
/*     */   
/*     */   public Optional<Integer> getGrassColor() {
/* 110 */     return this.grassColor;
/*     */   }
/*     */   
/*     */   public GrassColorModifier getGrassColorModifier() {
/* 114 */     return this.grassColorModifier;
/*     */   }
/*     */   
/*     */   public Optional<BiomeParticleConfig> getParticleConfig() {
/* 118 */     return this.particleConfig;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<RegistryEntry<SoundEvent>> getLoopSound() {
/* 128 */     return this.loopSound;
/*     */   }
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
/*     */   
/*     */   public Optional<BiomeMoodSound> getMoodSound() {
/* 142 */     return this.moodSound;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<BiomeAdditionsSound> getAdditionsSound() {
/* 152 */     return this.additionsSound;
/*     */   }
/*     */   
/*     */   public Optional<Pool<MusicSound>> getMusic() {
/* 156 */     return this.music;
/*     */   }
/*     */   
/*     */   public float getMusicVolume() {
/* 160 */     return this.musicVolume;
/*     */   }
/*     */   
/*     */   public static class Builder {
/*     */     private OptionalInt fogColor = OptionalInt.empty();
/*     */     private OptionalInt waterColor = OptionalInt.empty();
/*     */     private OptionalInt waterFogColor = OptionalInt.empty();
/*     */     private OptionalInt skyColor = OptionalInt.empty();
/*     */     private Optional<Integer> foliageColor = Optional.empty();
/*     */     private Optional<Integer> dryFoliageColor = Optional.empty();
/*     */     private Optional<Integer> grassColor = Optional.empty();
/*     */     private BiomeEffects.GrassColorModifier grassColorModifier = BiomeEffects.GrassColorModifier.NONE;
/*     */     private Optional<BiomeParticleConfig> particleConfig = Optional.empty();
/*     */     private Optional<RegistryEntry<SoundEvent>> loopSound = Optional.empty();
/*     */     private Optional<BiomeMoodSound> moodSound = Optional.empty();
/*     */     private Optional<BiomeAdditionsSound> additionsSound = Optional.empty();
/*     */     private Optional<Pool<MusicSound>> music = Optional.empty();
/*     */     private float musicVolume = 1.0F;
/*     */     
/*     */     public Builder fogColor(int fogColor) {
/* 180 */       this.fogColor = OptionalInt.of(fogColor);
/* 181 */       return this;
/*     */     }
/*     */     
/*     */     public Builder waterColor(int waterColor) {
/* 185 */       this.waterColor = OptionalInt.of(waterColor);
/* 186 */       return this;
/*     */     }
/*     */     
/*     */     public Builder waterFogColor(int waterFogColor) {
/* 190 */       this.waterFogColor = OptionalInt.of(waterFogColor);
/* 191 */       return this;
/*     */     }
/*     */     
/*     */     public Builder skyColor(int skyColor) {
/* 195 */       this.skyColor = OptionalInt.of(skyColor);
/* 196 */       return this;
/*     */     }
/*     */     
/*     */     public Builder foliageColor(int foliageColor) {
/* 200 */       this.foliageColor = Optional.of(Integer.valueOf(foliageColor));
/* 201 */       return this;
/*     */     }
/*     */     
/*     */     public Builder dryFoliageColor(int dryFoliageColor) {
/* 205 */       this.dryFoliageColor = Optional.of(Integer.valueOf(dryFoliageColor));
/* 206 */       return this;
/*     */     }
/*     */     
/*     */     public Builder grassColor(int grassColor) {
/* 210 */       this.grassColor = Optional.of(Integer.valueOf(grassColor));
/* 211 */       return this;
/*     */     }
/*     */     
/*     */     public Builder grassColorModifier(BiomeEffects.GrassColorModifier grassColorModifier) {
/* 215 */       this.grassColorModifier = grassColorModifier;
/* 216 */       return this;
/*     */     }
/*     */     
/*     */     public Builder particleConfig(BiomeParticleConfig particleConfig) {
/* 220 */       this.particleConfig = Optional.of(particleConfig);
/* 221 */       return this;
/*     */     }
/*     */     
/*     */     public Builder loopSound(RegistryEntry<SoundEvent> loopSound) {
/* 225 */       this.loopSound = Optional.of(loopSound);
/* 226 */       return this;
/*     */     }
/*     */     
/*     */     public Builder moodSound(BiomeMoodSound moodSound) {
/* 230 */       this.moodSound = Optional.of(moodSound);
/* 231 */       return this;
/*     */     }
/*     */     
/*     */     public Builder additionsSound(BiomeAdditionsSound additionsSound) {
/* 235 */       this.additionsSound = Optional.of(additionsSound);
/* 236 */       return this;
/*     */     }
/*     */     
/*     */     public Builder music(@Nullable MusicSound music) {
/* 240 */       if (music == null) {
/* 241 */         this.music = Optional.empty();
/* 242 */         return this;
/*     */       } 
/* 244 */       this.music = Optional.of(Pool.of(music));
/* 245 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Builder noMusic() {
/* 250 */       return music(Pool.empty()).musicVolume(0.0F);
/*     */     }
/*     */     
/*     */     public Builder music(Pool<MusicSound> music) {
/* 254 */       this.music = Optional.of(music);
/* 255 */       return this;
/*     */     }
/*     */     
/*     */     public Builder musicVolume(float musicVolume) {
/* 259 */       this.musicVolume = musicVolume;
/* 260 */       return this;
/*     */     }
/*     */     
/*     */     public BiomeEffects build() {
/* 264 */       return new BiomeEffects(this.fogColor
/* 265 */           .orElseThrow(() -> new IllegalStateException("Missing 'fog' color.")), this.waterColor
/* 266 */           .orElseThrow(() -> new IllegalStateException("Missing 'water' color.")), this.waterFogColor
/* 267 */           .orElseThrow(() -> new IllegalStateException("Missing 'water fog' color.")), this.skyColor
/* 268 */           .orElseThrow(() -> new IllegalStateException("Missing 'sky' color.")), this.foliageColor, this.dryFoliageColor, this.grassColor, this.grassColorModifier, this.particleConfig, this.loopSound, this.moodSound, this.additionsSound, this.music, this.musicVolume);
/*     */     }
/*     */   }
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
/*     */   public enum GrassColorModifier
/*     */     implements StringIdentifiable
/*     */   {
/*     */     NONE("none")
/*     */     {
/*     */       public int getModifiedGrassColor(double x, double z, int color) {
/* 287 */         return color;
/*     */       }
/*     */     },
/*     */     DARK_FOREST("dark_forest")
/*     */     {
/*     */       public int getModifiedGrassColor(double x, double z, int color) {
/* 293 */         return (color & 0xFEFEFE) + 2634762 >> 1;
/*     */       }
/*     */     },
/*     */     SWAMP("swamp")
/*     */     {
/*     */       public int getModifiedGrassColor(double x, double z, int color) {
/* 299 */         double d = Biome.FOLIAGE_NOISE.sample(x * 0.0225D, z * 0.0225D, false);
/* 300 */         return (d < -0.1D) ? 5011004 : 6975545;
/*     */       }
/*     */     };
/*     */     
/*     */     private final String name;
/*     */     public static final Codec<GrassColorModifier> CODEC = (Codec<GrassColorModifier>)StringIdentifiable.createCodec(GrassColorModifier::values);
/*     */     
/*     */     public abstract int getModifiedGrassColor(double param1Double1, double param1Double2, int param1Int);
/*     */     
/*     */     GrassColorModifier(String name) {
/* 310 */       this.name = name;
/*     */     }
/*     */     
/*     */     public String getName() {
/* 314 */       return this.name;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 319 */       return this.name;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     }
/*     */   }
/*     */   
/*     */   enum null {
/*     */     public int getModifiedGrassColor(double x, double z, int color) {
/*     */       return color;
/*     */     }
/*     */   }
/*     */   
/*     */   enum null {
/*     */     public int getModifiedGrassColor(double x, double z, int color) {
/*     */       return (color & 0xFEFEFE) + 2634762 >> 1;
/*     */     }
/*     */   }
/*     */   
/*     */   enum null {
/*     */     public int getModifiedGrassColor(double x, double z, int color) {
/*     */       double d = Biome.FOLIAGE_NOISE.sample(x * 0.0225D, z * 0.0225D, false);
/*     */       return (d < -0.1D) ? 5011004 : 6975545;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\BiomeEffects.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */