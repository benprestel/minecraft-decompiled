/*    */ package net.minecraft.world.gen.noise;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function15;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.world.gen.densityfunction.DensityFunction;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class NoiseRouter
/*    */   extends Record
/*    */ {
/*    */   private final DensityFunction barrierNoise;
/*    */   private final DensityFunction fluidLevelFloodednessNoise;
/*    */   private final DensityFunction fluidLevelSpreadNoise;
/*    */   private final DensityFunction lavaNoise;
/*    */   private final DensityFunction temperature;
/*    */   private final DensityFunction vegetation;
/*    */   private final DensityFunction continents;
/*    */   private final DensityFunction erosion;
/*    */   
/*    */   static {
/* 26 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)field("barrier", NoiseRouter::barrierNoise), (App)field("fluid_level_floodedness", NoiseRouter::fluidLevelFloodednessNoise), (App)field("fluid_level_spread", NoiseRouter::fluidLevelSpreadNoise), (App)field("lava", NoiseRouter::lavaNoise), (App)field("temperature", NoiseRouter::temperature), (App)field("vegetation", NoiseRouter::vegetation), (App)field("continents", NoiseRouter::continents), (App)field("erosion", NoiseRouter::erosion), (App)field("depth", NoiseRouter::depth), (App)field("ridges", NoiseRouter::ridges), (App)field("initial_density_without_jaggedness", NoiseRouter::initialDensityWithoutJaggedness), (App)field("final_density", NoiseRouter::finalDensity), (App)field("vein_toggle", NoiseRouter::veinToggle), (App)field("vein_ridged", NoiseRouter::veinRidged), (App)field("vein_gap", NoiseRouter::veinGap)).apply((Applicative)instance, NoiseRouter::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final DensityFunction depth;
/*    */   
/*    */   private final DensityFunction ridges;
/*    */   
/*    */   private final DensityFunction initialDensityWithoutJaggedness;
/*    */   
/*    */   private final DensityFunction finalDensity;
/*    */   
/*    */   private final DensityFunction veinToggle;
/*    */   
/*    */   private final DensityFunction veinRidged;
/*    */   
/*    */   private final DensityFunction veinGap;
/*    */   
/*    */   public static final Codec<NoiseRouter> CODEC;
/*    */   
/*    */   private static RecordCodecBuilder<NoiseRouter, DensityFunction> field(String name, Function<NoiseRouter, DensityFunction> getter) {
/* 47 */     return DensityFunction.FUNCTION_CODEC.fieldOf(name).forGetter(getter);
/*    */   }
/*    */   
/*    */   public NoiseRouter apply(DensityFunction.DensityFunctionVisitor visitor) {
/* 51 */     return new NoiseRouter(this.barrierNoise
/* 52 */         .apply(visitor), this.fluidLevelFloodednessNoise
/* 53 */         .apply(visitor), this.fluidLevelSpreadNoise
/* 54 */         .apply(visitor), this.lavaNoise
/* 55 */         .apply(visitor), this.temperature
/* 56 */         .apply(visitor), this.vegetation
/* 57 */         .apply(visitor), this.continents
/* 58 */         .apply(visitor), this.erosion
/* 59 */         .apply(visitor), this.depth
/* 60 */         .apply(visitor), this.ridges
/* 61 */         .apply(visitor), this.initialDensityWithoutJaggedness
/* 62 */         .apply(visitor), this.finalDensity
/* 63 */         .apply(visitor), this.veinToggle
/* 64 */         .apply(visitor), this.veinRidged
/* 65 */         .apply(visitor), this.veinGap
/* 66 */         .apply(visitor));
/*    */   }
/*    */   
/*    */   public NoiseRouter(DensityFunction densityFunction, DensityFunction densityFunction2, DensityFunction densityFunction3, DensityFunction densityFunction4, DensityFunction densityFunction5, DensityFunction densityFunction6, DensityFunction densityFunction7, DensityFunction densityFunction8, DensityFunction densityFunction9, DensityFunction densityFunction10, DensityFunction densityFunction11, DensityFunction densityFunction12, DensityFunction densityFunction13, DensityFunction densityFunction14, DensityFunction densityFunction15) {
/*    */     this.barrierNoise = densityFunction;
/*    */     this.fluidLevelFloodednessNoise = densityFunction2;
/*    */     this.fluidLevelSpreadNoise = densityFunction3;
/*    */     this.lavaNoise = densityFunction4;
/*    */     this.temperature = densityFunction5;
/*    */     this.vegetation = densityFunction6;
/*    */     this.continents = densityFunction7;
/*    */     this.erosion = densityFunction8;
/*    */     this.depth = densityFunction9;
/*    */     this.ridges = densityFunction10;
/*    */     this.initialDensityWithoutJaggedness = densityFunction11;
/*    */     this.finalDensity = densityFunction12;
/*    */     this.veinToggle = densityFunction13;
/*    */     this.veinRidged = densityFunction14;
/*    */     this.veinGap = densityFunction15;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/noise/NoiseRouter;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/noise/NoiseRouter;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/noise/NoiseRouter;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/noise/NoiseRouter;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/noise/NoiseRouter;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/gen/noise/NoiseRouter;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public DensityFunction barrierNoise() {
/*    */     return this.barrierNoise;
/*    */   }
/*    */   
/*    */   public DensityFunction fluidLevelFloodednessNoise() {
/*    */     return this.fluidLevelFloodednessNoise;
/*    */   }
/*    */   
/*    */   public DensityFunction fluidLevelSpreadNoise() {
/*    */     return this.fluidLevelSpreadNoise;
/*    */   }
/*    */   
/*    */   public DensityFunction lavaNoise() {
/*    */     return this.lavaNoise;
/*    */   }
/*    */   
/*    */   public DensityFunction temperature() {
/*    */     return this.temperature;
/*    */   }
/*    */   
/*    */   public DensityFunction vegetation() {
/*    */     return this.vegetation;
/*    */   }
/*    */   
/*    */   public DensityFunction continents() {
/*    */     return this.continents;
/*    */   }
/*    */   
/*    */   public DensityFunction erosion() {
/*    */     return this.erosion;
/*    */   }
/*    */   
/*    */   public DensityFunction depth() {
/*    */     return this.depth;
/*    */   }
/*    */   
/*    */   public DensityFunction ridges() {
/*    */     return this.ridges;
/*    */   }
/*    */   
/*    */   public DensityFunction initialDensityWithoutJaggedness() {
/*    */     return this.initialDensityWithoutJaggedness;
/*    */   }
/*    */   
/*    */   public DensityFunction finalDensity() {
/*    */     return this.finalDensity;
/*    */   }
/*    */   
/*    */   public DensityFunction veinToggle() {
/*    */     return this.veinToggle;
/*    */   }
/*    */   
/*    */   public DensityFunction veinRidged() {
/*    */     return this.veinRidged;
/*    */   }
/*    */   
/*    */   public DensityFunction veinGap() {
/*    */     return this.veinGap;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\noise\NoiseRouter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */