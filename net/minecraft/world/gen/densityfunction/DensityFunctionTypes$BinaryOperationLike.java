/*     */ package net.minecraft.world.gen.densityfunction;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.dynamic.CodecHolder;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ interface BinaryOperationLike
/*     */   extends DensityFunction
/*     */ {
/*     */   public static final Logger LOGGER = LogUtils.getLogger();
/*     */   
/*     */   static BinaryOperationLike create(Type type, DensityFunction argument1, DensityFunction argument2) {
/* 386 */     double d = argument1.minValue();
/* 387 */     double e = argument2.minValue();
/* 388 */     double f = argument1.maxValue();
/* 389 */     double g = argument2.maxValue();
/* 390 */     if (type == Type.MIN || type == Type.MAX) {
/* 391 */       boolean bl = (d >= g);
/* 392 */       boolean bl2 = (e >= f);
/* 393 */       if (bl || bl2) {
/* 394 */         LOGGER.warn("Creating a " + String.valueOf(type) + " function between two non-overlapping inputs: " + String.valueOf(argument1) + " and " + String.valueOf(argument2));
/*     */       }
/*     */     } 
/* 397 */     switch (type.ordinal()) { default: throw new MatchException(null, null);case 0: case 3: 
/*     */       case 2: 
/* 399 */       case 1: if (d > 0.0D && e > 0.0D); if (f < 0.0D && g < 0.0D); break; }  double h = Math.min(d * g, f * e);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 404 */     switch (type.ordinal()) { default: throw new MatchException(null, null);case 0: case 3: 
/*     */       case 2: 
/* 406 */       case 1: if (d > 0.0D && e > 0.0D); if (f < 0.0D && g < 0.0D); break; }  double i = Math.max(d * e, f * g);
/*     */ 
/*     */ 
/*     */     
/* 410 */     if (type == Type.MUL || type == Type.ADD) {
/* 411 */       if (argument1 instanceof DensityFunctionTypes.Constant) { DensityFunctionTypes.Constant constant = (DensityFunctionTypes.Constant)argument1;
/*     */         
/* 413 */         return new DensityFunctionTypes.LinearOperation((type == Type.ADD) ? DensityFunctionTypes.LinearOperation.SpecificType.ADD : DensityFunctionTypes.LinearOperation.SpecificType.MUL, argument2, h, i, constant.value); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 423 */       if (argument2 instanceof DensityFunctionTypes.Constant) { DensityFunctionTypes.Constant constant = (DensityFunctionTypes.Constant)argument2;
/*     */         
/* 425 */         return new DensityFunctionTypes.LinearOperation((type == Type.ADD) ? DensityFunctionTypes.LinearOperation.SpecificType.ADD : DensityFunctionTypes.LinearOperation.SpecificType.MUL, argument1, h, i, constant.value); }
/*     */     
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 436 */     return new DensityFunctionTypes.BinaryOperation(type, argument1, argument2, h, i);
/*     */   }
/*     */ 
/*     */   
/*     */   Type type();
/*     */   
/*     */   DensityFunction argument1();
/*     */   
/*     */   DensityFunction argument2();
/*     */   
/*     */   default CodecHolder<? extends DensityFunction> getCodecHolder() {
/* 447 */     return (CodecHolder)(type()).codecHolder;
/*     */   }
/*     */ 
/*     */   
/*     */   public enum Type
/*     */     implements StringIdentifiable
/*     */   {
/*     */     ADD("add"),
/*     */     MUL("mul"),
/*     */     MIN("min"),
/*     */     MAX("max");
/*     */     
/*     */     final CodecHolder<DensityFunctionTypes.BinaryOperationLike> codecHolder;
/*     */     
/*     */     private final String name;
/*     */     
/*     */     Type(String name) {
/* 464 */       this.codecHolder = DensityFunctionTypes.holderOf((densityFunction, densityFunction2) -> DensityFunctionTypes.BinaryOperationLike.create(this, densityFunction, densityFunction2), DensityFunctionTypes.BinaryOperationLike::argument1, DensityFunctionTypes.BinaryOperationLike::argument2); this.name = name;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 469 */       return this.name;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\densityfunction\DensityFunctionTypes$BinaryOperationLike.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */