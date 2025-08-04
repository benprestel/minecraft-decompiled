/*     */ package net.minecraft.world.biome.source.util;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function7;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import net.minecraft.util.math.MathHelper;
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
/*     */ public final class NoiseHypercube
/*     */   extends Record
/*     */ {
/*     */   private final MultiNoiseUtil.ParameterRange temperature;
/*     */   private final MultiNoiseUtil.ParameterRange humidity;
/*     */   private final MultiNoiseUtil.ParameterRange continentalness;
/*     */   private final MultiNoiseUtil.ParameterRange erosion;
/*     */   private final MultiNoiseUtil.ParameterRange depth;
/*     */   private final MultiNoiseUtil.ParameterRange weirdness;
/*     */   private final long offset;
/*     */   public static final Codec<NoiseHypercube> CODEC;
/*     */   
/*     */   static {
/* 261 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)MultiNoiseUtil.ParameterRange.CODEC.fieldOf("temperature").forGetter(()), (App)MultiNoiseUtil.ParameterRange.CODEC.fieldOf("humidity").forGetter(()), (App)MultiNoiseUtil.ParameterRange.CODEC.fieldOf("continentalness").forGetter(()), (App)MultiNoiseUtil.ParameterRange.CODEC.fieldOf("erosion").forGetter(()), (App)MultiNoiseUtil.ParameterRange.CODEC.fieldOf("depth").forGetter(()), (App)MultiNoiseUtil.ParameterRange.CODEC.fieldOf("weirdness").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("offset").xmap(MultiNoiseUtil::toLong, MultiNoiseUtil::toFloat).forGetter(())).apply((Applicative)instance, NoiseHypercube::new));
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
/*     */   long getSquaredDistance(MultiNoiseUtil.NoiseValuePoint point) {
/* 288 */     return MathHelper.square(this.temperature.getDistance(point.temperatureNoise)) + 
/* 289 */       MathHelper.square(this.humidity.getDistance(point.humidityNoise)) + 
/* 290 */       MathHelper.square(this.continentalness.getDistance(point.continentalnessNoise)) + 
/* 291 */       MathHelper.square(this.erosion.getDistance(point.erosionNoise)) + 
/* 292 */       MathHelper.square(this.depth.getDistance(point.depth)) + 
/* 293 */       MathHelper.square(this.weirdness.getDistance(point.weirdnessNoise)) + 
/* 294 */       MathHelper.square(this.offset);
/*     */   }
/*     */ 
/*     */   
/*     */   protected List<MultiNoiseUtil.ParameterRange> getParameters() {
/* 299 */     return (List<MultiNoiseUtil.ParameterRange>)ImmutableList.of(this.temperature, this.humidity, this.continentalness, this.erosion, this.depth, this.weirdness, new MultiNoiseUtil.ParameterRange(this.offset, this.offset));
/*     */   }
/*     */   
/*     */   public NoiseHypercube(MultiNoiseUtil.ParameterRange temperature, MultiNoiseUtil.ParameterRange humidity, MultiNoiseUtil.ParameterRange continentalness, MultiNoiseUtil.ParameterRange erosion, MultiNoiseUtil.ParameterRange depth, MultiNoiseUtil.ParameterRange weirdness, long l) {
/*     */     this.temperature = temperature;
/*     */     this.humidity = humidity;
/*     */     this.continentalness = continentalness;
/*     */     this.erosion = erosion;
/*     */     this.depth = depth;
/*     */     this.weirdness = weirdness;
/*     */     this.offset = l;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$NoiseHypercube;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$NoiseHypercube;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$NoiseHypercube;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$NoiseHypercube;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$NoiseHypercube;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$NoiseHypercube;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public MultiNoiseUtil.ParameterRange temperature() {
/*     */     return this.temperature;
/*     */   }
/*     */   
/*     */   public MultiNoiseUtil.ParameterRange humidity() {
/*     */     return this.humidity;
/*     */   }
/*     */   
/*     */   public MultiNoiseUtil.ParameterRange continentalness() {
/*     */     return this.continentalness;
/*     */   }
/*     */   
/*     */   public MultiNoiseUtil.ParameterRange erosion() {
/*     */     return this.erosion;
/*     */   }
/*     */   
/*     */   public MultiNoiseUtil.ParameterRange depth() {
/*     */     return this.depth;
/*     */   }
/*     */   
/*     */   public MultiNoiseUtil.ParameterRange weirdness() {
/*     */     return this.weirdness;
/*     */   }
/*     */   
/*     */   public long offset() {
/*     */     return this.offset;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\sourc\\util\MultiNoiseUtil$NoiseHypercube.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */