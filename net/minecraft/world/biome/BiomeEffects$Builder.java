/*     */ package net.minecraft.world.biome;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import java.util.OptionalInt;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.sound.BiomeAdditionsSound;
/*     */ import net.minecraft.sound.BiomeMoodSound;
/*     */ import net.minecraft.sound.MusicSound;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.util.collection.Pool;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Builder
/*     */ {
/*     */   private OptionalInt fogColor = OptionalInt.empty();
/*     */   private OptionalInt waterColor = OptionalInt.empty();
/*     */   private OptionalInt waterFogColor = OptionalInt.empty();
/*     */   private OptionalInt skyColor = OptionalInt.empty();
/*     */   private Optional<Integer> foliageColor = Optional.empty();
/*     */   private Optional<Integer> dryFoliageColor = Optional.empty();
/*     */   private Optional<Integer> grassColor = Optional.empty();
/*     */   private BiomeEffects.GrassColorModifier grassColorModifier = BiomeEffects.GrassColorModifier.NONE;
/*     */   private Optional<BiomeParticleConfig> particleConfig = Optional.empty();
/*     */   private Optional<RegistryEntry<SoundEvent>> loopSound = Optional.empty();
/*     */   private Optional<BiomeMoodSound> moodSound = Optional.empty();
/*     */   private Optional<BiomeAdditionsSound> additionsSound = Optional.empty();
/*     */   private Optional<Pool<MusicSound>> music = Optional.empty();
/*     */   private float musicVolume = 1.0F;
/*     */   
/*     */   public Builder fogColor(int fogColor) {
/* 180 */     this.fogColor = OptionalInt.of(fogColor);
/* 181 */     return this;
/*     */   }
/*     */   
/*     */   public Builder waterColor(int waterColor) {
/* 185 */     this.waterColor = OptionalInt.of(waterColor);
/* 186 */     return this;
/*     */   }
/*     */   
/*     */   public Builder waterFogColor(int waterFogColor) {
/* 190 */     this.waterFogColor = OptionalInt.of(waterFogColor);
/* 191 */     return this;
/*     */   }
/*     */   
/*     */   public Builder skyColor(int skyColor) {
/* 195 */     this.skyColor = OptionalInt.of(skyColor);
/* 196 */     return this;
/*     */   }
/*     */   
/*     */   public Builder foliageColor(int foliageColor) {
/* 200 */     this.foliageColor = Optional.of(Integer.valueOf(foliageColor));
/* 201 */     return this;
/*     */   }
/*     */   
/*     */   public Builder dryFoliageColor(int dryFoliageColor) {
/* 205 */     this.dryFoliageColor = Optional.of(Integer.valueOf(dryFoliageColor));
/* 206 */     return this;
/*     */   }
/*     */   
/*     */   public Builder grassColor(int grassColor) {
/* 210 */     this.grassColor = Optional.of(Integer.valueOf(grassColor));
/* 211 */     return this;
/*     */   }
/*     */   
/*     */   public Builder grassColorModifier(BiomeEffects.GrassColorModifier grassColorModifier) {
/* 215 */     this.grassColorModifier = grassColorModifier;
/* 216 */     return this;
/*     */   }
/*     */   
/*     */   public Builder particleConfig(BiomeParticleConfig particleConfig) {
/* 220 */     this.particleConfig = Optional.of(particleConfig);
/* 221 */     return this;
/*     */   }
/*     */   
/*     */   public Builder loopSound(RegistryEntry<SoundEvent> loopSound) {
/* 225 */     this.loopSound = Optional.of(loopSound);
/* 226 */     return this;
/*     */   }
/*     */   
/*     */   public Builder moodSound(BiomeMoodSound moodSound) {
/* 230 */     this.moodSound = Optional.of(moodSound);
/* 231 */     return this;
/*     */   }
/*     */   
/*     */   public Builder additionsSound(BiomeAdditionsSound additionsSound) {
/* 235 */     this.additionsSound = Optional.of(additionsSound);
/* 236 */     return this;
/*     */   }
/*     */   
/*     */   public Builder music(@Nullable MusicSound music) {
/* 240 */     if (music == null) {
/* 241 */       this.music = Optional.empty();
/* 242 */       return this;
/*     */     } 
/* 244 */     this.music = Optional.of(Pool.of(music));
/* 245 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Builder noMusic() {
/* 250 */     return music(Pool.empty()).musicVolume(0.0F);
/*     */   }
/*     */   
/*     */   public Builder music(Pool<MusicSound> music) {
/* 254 */     this.music = Optional.of(music);
/* 255 */     return this;
/*     */   }
/*     */   
/*     */   public Builder musicVolume(float musicVolume) {
/* 259 */     this.musicVolume = musicVolume;
/* 260 */     return this;
/*     */   }
/*     */   
/*     */   public BiomeEffects build() {
/* 264 */     return new BiomeEffects(this.fogColor
/* 265 */         .orElseThrow(() -> new IllegalStateException("Missing 'fog' color.")), this.waterColor
/* 266 */         .orElseThrow(() -> new IllegalStateException("Missing 'water' color.")), this.waterFogColor
/* 267 */         .orElseThrow(() -> new IllegalStateException("Missing 'water fog' color.")), this.skyColor
/* 268 */         .orElseThrow(() -> new IllegalStateException("Missing 'sky' color.")), this.foliageColor, this.dryFoliageColor, this.grassColor, this.grassColorModifier, this.particleConfig, this.loopSound, this.moodSound, this.additionsSound, this.music, this.musicVolume);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\BiomeEffects$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */