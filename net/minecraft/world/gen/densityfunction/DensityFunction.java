/*     */ package net.minecraft.world.gen.densityfunction;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryElementCodec;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.dynamic.CodecHolder;
/*     */ import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
/*     */ import net.minecraft.world.gen.chunk.Blender;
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
/*     */ public interface DensityFunction
/*     */ {
/*     */   public static final Codec<DensityFunction> CODEC = DensityFunctionTypes.CODEC;
/*     */   public static final Codec<RegistryEntry<DensityFunction>> REGISTRY_ENTRY_CODEC = (Codec<RegistryEntry<DensityFunction>>)RegistryElementCodec.of(RegistryKeys.DENSITY_FUNCTION, CODEC);
/*     */   public static final Codec<DensityFunction> FUNCTION_CODEC;
/*     */   
/*     */   default DensityFunction clamp(double min, double max) {
/*  61 */     return new DensityFunctionTypes.Clamp(this, min, max);
/*     */   }
/*     */   
/*     */   default DensityFunction abs() {
/*  65 */     return DensityFunctionTypes.unary(this, DensityFunctionTypes.UnaryOperation.Type.ABS);
/*     */   }
/*     */   
/*     */   default DensityFunction square() {
/*  69 */     return DensityFunctionTypes.unary(this, DensityFunctionTypes.UnaryOperation.Type.SQUARE);
/*     */   }
/*     */   
/*     */   default DensityFunction cube() {
/*  73 */     return DensityFunctionTypes.unary(this, DensityFunctionTypes.UnaryOperation.Type.CUBE);
/*     */   }
/*     */   
/*     */   default DensityFunction halfNegative() {
/*  77 */     return DensityFunctionTypes.unary(this, DensityFunctionTypes.UnaryOperation.Type.HALF_NEGATIVE);
/*     */   }
/*     */   
/*     */   default DensityFunction quarterNegative() {
/*  81 */     return DensityFunctionTypes.unary(this, DensityFunctionTypes.UnaryOperation.Type.QUARTER_NEGATIVE);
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
/*     */   public static interface Base
/*     */     extends DensityFunction
/*     */   {
/*     */     default void fill(double[] densities, DensityFunction.EachApplier applier) {
/*  96 */       applier.fill(densities, this);
/*     */     }
/*     */ 
/*     */     
/*     */     default DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) {
/* 101 */       return visitor.apply(this);
/*     */     }
/*     */   }
/*     */   
/*     */   public static interface DensityFunctionVisitor {
/*     */     DensityFunction apply(DensityFunction param1DensityFunction);
/*     */     
/*     */     default DensityFunction.Noise apply(DensityFunction.Noise noiseDensityFunction) {
/* 109 */       return noiseDensityFunction;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final class Noise
/*     */     extends Record
/*     */   {
/*     */     private final RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseData;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @Nullable
/*     */     private final DoublePerlinNoiseSampler noise;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static final Codec<Noise> CODEC;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     static {
/* 144 */       CODEC = DoublePerlinNoiseSampler.NoiseParameters.REGISTRY_ENTRY_CODEC.xmap(noiseData -> new Noise(noiseData, null), Noise::noiseData);
/*     */     }
/*     */     public Noise(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseData) {
/* 147 */       this(noiseData, null);
/*     */     }
/*     */     
/*     */     public double sample(double x, double y, double z) {
/* 151 */       return (this.noise == null) ? 0.0D : this.noise.sample(x, y, z);
/*     */     }
/*     */     public Noise(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> registryEntry, @Nullable DoublePerlinNoiseSampler doublePerlinNoiseSampler) { this.noiseData = registryEntry;
/*     */       this.noise = doublePerlinNoiseSampler; }
/*     */     public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunction$Noise;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunction$Noise; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunction$Noise;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 155 */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunction$Noise; } public double getMaxValue() { return (this.noise == null) ? 2.0D : this.noise.getMaxValue(); }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunction$Noise;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunction$Noise;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     public RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseData() {
/*     */       return this.noiseData;
/*     */     }
/*     */     @Nullable
/*     */     public DoublePerlinNoiseSampler noise() {
/*     */       return this.noise;
/*     */     } }
/*     */   double sample(NoisePos paramNoisePos);
/*     */   void fill(double[] paramArrayOfdouble, EachApplier paramEachApplier);
/*     */   DensityFunction apply(DensityFunctionVisitor paramDensityFunctionVisitor);
/*     */   double minValue();
/*     */   
/*     */   default DensityFunction squeeze() {
/* 173 */     return DensityFunctionTypes.unary(this, DensityFunctionTypes.UnaryOperation.Type.SQUEEZE); } double maxValue(); CodecHolder<? extends DensityFunction> getCodecHolder(); static { FUNCTION_CODEC = REGISTRY_ENTRY_CODEC.xmap(RegistryEntryHolder::new, function -> { if (function instanceof DensityFunctionTypes.RegistryEntryHolder) { DensityFunctionTypes.RegistryEntryHolder registryEntryHolder = (DensityFunctionTypes.RegistryEntryHolder)function; return (Function)registryEntryHolder.function(); }  return (Function)new RegistryEntry.Direct(function); }); } public static interface NoisePos { default Blender getBlender() { return Blender.getNoBlending(); }
/*     */ 
/*     */     
/*     */     int blockX();
/*     */     
/*     */     int blockY();
/*     */     
/*     */     int blockZ(); }
/*     */ 
/*     */   
/*     */   public static final class UnblendedNoisePos extends Record implements NoisePos {
/*     */     private final int blockX;
/*     */     private final int blockY;
/*     */     private final int blockZ;
/*     */     
/*     */     public UnblendedNoisePos(int i, int j, int k) {
/*     */       this.blockX = i;
/*     */       this.blockY = j;
/*     */       this.blockZ = k;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunction$UnblendedNoisePos;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunction$UnblendedNoisePos;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunction$UnblendedNoisePos;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunction$UnblendedNoisePos;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunction$UnblendedNoisePos;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunction$UnblendedNoisePos;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public int blockX() {
/*     */       return this.blockX;
/*     */     }
/*     */     
/*     */     public int blockY() {
/*     */       return this.blockY;
/*     */     }
/*     */     
/*     */     public int blockZ() {
/*     */       return this.blockZ;
/*     */     }
/*     */   }
/*     */   
/*     */   public static interface EachApplier {
/*     */     DensityFunction.NoisePos at(int param1Int);
/*     */     
/*     */     void fill(double[] param1ArrayOfdouble, DensityFunction param1DensityFunction);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\densityfunction\DensityFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */