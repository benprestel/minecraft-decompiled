/*     */ package net.minecraft.world.gen.densityfunction;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class BinaryOperation
/*     */   extends Record
/*     */   implements DensityFunctionTypes.BinaryOperationLike
/*     */ {
/*     */   private final DensityFunctionTypes.BinaryOperationLike.Type type;
/*     */   private final DensityFunction argument1;
/*     */   private final DensityFunction argument2;
/*     */   private final double minValue;
/*     */   private final double maxValue;
/*     */   
/*     */   BinaryOperation(DensityFunctionTypes.BinaryOperationLike.Type type, DensityFunction densityFunction, DensityFunction densityFunction2, double d, double e) {
/*     */     this.type = type;
/*     */     this.argument1 = densityFunction;
/*     */     this.argument2 = densityFunction2;
/*     */     this.minValue = d;
/*     */     this.maxValue = e;
/*     */   }
/*     */   
/*     */   public double sample(DensityFunction.NoisePos pos) {
/* 328 */     double d = this.argument1.sample(pos);
/*     */     
/* 330 */     switch (this.type.ordinal()) { default: throw new MatchException(null, null);case 0: case 1: return 
/*     */           
/* 332 */           (d == 0.0D) ? 0.0D : (d * this.argument2.sample(pos));
/* 333 */       case 2: return (d < this.argument2.minValue()) ? d : Math.min(d, this.argument2.sample(pos));
/* 334 */       case 3: break; }  return (d > this.argument2.maxValue()) ? d : Math.max(d, this.argument2.sample(pos));
/*     */   } public void fill(double[] densities, DensityFunction.EachApplier applier) {
/*     */     double[] ds;
/*     */     int j;
/*     */     double e;
/*     */     int i, k;
/* 340 */     this.argument1.fill(densities, applier);
/* 341 */     switch (this.type.ordinal()) {
/*     */       case 0:
/* 343 */         ds = new double[densities.length];
/* 344 */         this.argument2.fill(ds, applier);
/*     */         
/* 346 */         for (i = 0; i < densities.length; i++) {
/* 347 */           densities[i] = densities[i] + ds[i];
/*     */         }
/*     */         break;
/*     */       case 1:
/* 351 */         for (j = 0; j < densities.length; j++) {
/* 352 */           double d = densities[j];
/* 353 */           densities[j] = (d == 0.0D) ? 0.0D : (d * this.argument2.sample(applier.at(j)));
/*     */         } 
/*     */         break;
/*     */       case 2:
/* 357 */         e = this.argument2.minValue();
/*     */         
/* 359 */         for (k = 0; k < densities.length; k++) {
/* 360 */           double f = densities[k];
/* 361 */           densities[k] = (f < e) ? f : Math.min(f, this.argument2.sample(applier.at(k)));
/*     */         } 
/*     */         break;
/*     */       case 3:
/* 365 */         e = this.argument2.maxValue();
/*     */         
/* 367 */         for (k = 0; k < densities.length; k++) {
/* 368 */           double f = densities[k];
/* 369 */           densities[k] = (f > e) ? f : Math.max(f, this.argument2.sample(applier.at(k)));
/*     */         } 
/*     */         break;
/*     */     } 
/*     */   }
/*     */   
/*     */   public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) {
/* 376 */     return visitor.apply(DensityFunctionTypes.BinaryOperationLike.create(this.type, this.argument1.apply(visitor), this.argument2.apply(visitor)));
/*     */   }
/*     */   
/*     */   public double minValue() {
/*     */     return this.minValue;
/*     */   }
/*     */   
/*     */   public double maxValue() {
/*     */     return this.maxValue;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$BinaryOperation;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$BinaryOperation;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$BinaryOperation;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$BinaryOperation;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$BinaryOperation;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$BinaryOperation;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public DensityFunctionTypes.BinaryOperationLike.Type type() {
/*     */     return this.type;
/*     */   }
/*     */   
/*     */   public DensityFunction argument1() {
/*     */     return this.argument1;
/*     */   }
/*     */   
/*     */   public DensityFunction argument2() {
/*     */     return this.argument2;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\densityfunction\DensityFunctionTypes$BinaryOperation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */