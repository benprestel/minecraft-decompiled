/*    */ package net.minecraft.predicate.entity;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ public final class DistancePredicate extends Record {
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)NumberRange.DoubleRange.CODEC.optionalFieldOf("x", NumberRange.DoubleRange.ANY).forGetter(DistancePredicate::x), (App)NumberRange.DoubleRange.CODEC.optionalFieldOf("y", NumberRange.DoubleRange.ANY).forGetter(DistancePredicate::y), (App)NumberRange.DoubleRange.CODEC.optionalFieldOf("z", NumberRange.DoubleRange.ANY).forGetter(DistancePredicate::z), (App)NumberRange.DoubleRange.CODEC.optionalFieldOf("horizontal", NumberRange.DoubleRange.ANY).forGetter(DistancePredicate::horizontal), (App)NumberRange.DoubleRange.CODEC.optionalFieldOf("absolute", NumberRange.DoubleRange.ANY).forGetter(DistancePredicate::absolute)).apply((Applicative)instance, DistancePredicate::new));
/*    */   }
/*    */   
/*    */   private final NumberRange.DoubleRange x;
/*    */   private final NumberRange.DoubleRange y;
/*    */   private final NumberRange.DoubleRange z;
/*    */   private final NumberRange.DoubleRange horizontal;
/*    */   private final NumberRange.DoubleRange absolute;
/*    */   public static final Codec<DistancePredicate> CODEC;
/*    */   
/*    */   public static DistancePredicate horizontal(NumberRange.DoubleRange horizontal) {
/* 23 */     return new DistancePredicate(NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, horizontal, NumberRange.DoubleRange.ANY);
/*    */   }
/*    */   
/*    */   public static DistancePredicate y(NumberRange.DoubleRange y) {
/* 27 */     return new DistancePredicate(NumberRange.DoubleRange.ANY, y, NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY);
/*    */   }
/*    */   
/*    */   public static DistancePredicate absolute(NumberRange.DoubleRange absolute) {
/* 31 */     return new DistancePredicate(NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, absolute);
/*    */   }
/*    */   
/*    */   public boolean test(double x0, double y0, double z0, double x1, double y1, double z1) {
/* 35 */     float f = (float)(x0 - x1);
/* 36 */     float g = (float)(y0 - y1);
/* 37 */     float h = (float)(z0 - z1);
/* 38 */     if (!this.x.test(MathHelper.abs(f)) || !this.y.test(MathHelper.abs(g)) || !this.z.test(MathHelper.abs(h))) {
/* 39 */       return false;
/*    */     }
/* 41 */     return !this.horizontal.testSqrt((f * f + h * h)) ? false : (!!this.absolute.testSqrt((f * f + g * g + h * h)));
/*    */   }
/*    */   
/*    */   public DistancePredicate(NumberRange.DoubleRange x, NumberRange.DoubleRange y, NumberRange.DoubleRange z, NumberRange.DoubleRange horizontal, NumberRange.DoubleRange absolute) {
/*    */     this.x = x;
/*    */     this.y = y;
/*    */     this.z = z;
/*    */     this.horizontal = horizontal;
/*    */     this.absolute = absolute;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/DistancePredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/DistancePredicate;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/DistancePredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/DistancePredicate;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/DistancePredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/entity/DistancePredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public NumberRange.DoubleRange x() {
/*    */     return this.x;
/*    */   }
/*    */   
/*    */   public NumberRange.DoubleRange y() {
/*    */     return this.y;
/*    */   }
/*    */   
/*    */   public NumberRange.DoubleRange z() {
/*    */     return this.z;
/*    */   }
/*    */   
/*    */   public NumberRange.DoubleRange horizontal() {
/*    */     return this.horizontal;
/*    */   }
/*    */   
/*    */   public NumberRange.DoubleRange absolute() {
/*    */     return this.absolute;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\DistancePredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */