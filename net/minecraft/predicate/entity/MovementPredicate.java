/*    */ package net.minecraft.predicate.entity;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function7;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ 
/*    */ public final class MovementPredicate extends Record {
/*    */   private final NumberRange.DoubleRange x;
/*    */   private final NumberRange.DoubleRange y;
/*    */   private final NumberRange.DoubleRange z;
/*    */   private final NumberRange.DoubleRange speed;
/*    */   private final NumberRange.DoubleRange horizontalSpeed;
/*    */   private final NumberRange.DoubleRange verticalSpeed;
/*    */   private final NumberRange.DoubleRange fallDistance;
/*    */   public static final Codec<MovementPredicate> CODEC;
/*    */   
/*    */   static {
/* 18 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)NumberRange.DoubleRange.CODEC.optionalFieldOf("x", NumberRange.DoubleRange.ANY).forGetter(MovementPredicate::x), (App)NumberRange.DoubleRange.CODEC.optionalFieldOf("y", NumberRange.DoubleRange.ANY).forGetter(MovementPredicate::y), (App)NumberRange.DoubleRange.CODEC.optionalFieldOf("z", NumberRange.DoubleRange.ANY).forGetter(MovementPredicate::z), (App)NumberRange.DoubleRange.CODEC.optionalFieldOf("speed", NumberRange.DoubleRange.ANY).forGetter(MovementPredicate::speed), (App)NumberRange.DoubleRange.CODEC.optionalFieldOf("horizontal_speed", NumberRange.DoubleRange.ANY).forGetter(MovementPredicate::horizontalSpeed), (App)NumberRange.DoubleRange.CODEC.optionalFieldOf("vertical_speed", NumberRange.DoubleRange.ANY).forGetter(MovementPredicate::verticalSpeed), (App)NumberRange.DoubleRange.CODEC.optionalFieldOf("fall_distance", NumberRange.DoubleRange.ANY).forGetter(MovementPredicate::fallDistance)).apply((Applicative)instance, MovementPredicate::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static MovementPredicate speed(NumberRange.DoubleRange speed) {
/* 32 */     return new MovementPredicate(NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, speed, NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static MovementPredicate horizontalSpeed(NumberRange.DoubleRange horizontalSpeed) {
/* 44 */     return new MovementPredicate(NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, horizontalSpeed, NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static MovementPredicate verticalSpeed(NumberRange.DoubleRange verticalSpeed) {
/* 56 */     return new MovementPredicate(NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, verticalSpeed, NumberRange.DoubleRange.ANY);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static MovementPredicate fallDistance(NumberRange.DoubleRange fallDistance) {
/* 68 */     return new MovementPredicate(NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, NumberRange.DoubleRange.ANY, fallDistance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean test(double x, double y, double z, double fallDistance) {
/* 79 */     if (!this.x.test(x) || !this.y.test(y) || !this.z.test(z))
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 93 */       return false; }  double d = MathHelper.squaredMagnitude(x, y, z); if (!this.speed.testSqrt(d)) return false;  double e = MathHelper.squaredHypot(x, z); if (!this.horizontalSpeed.testSqrt(e)) return false;  double f = Math.abs(y); if (!this.verticalSpeed.test(f)) return false;  return !!this.fallDistance.test(fallDistance);
/*    */   }
/*    */   
/*    */   public MovementPredicate(NumberRange.DoubleRange doubleRange, NumberRange.DoubleRange doubleRange2, NumberRange.DoubleRange doubleRange3, NumberRange.DoubleRange doubleRange4, NumberRange.DoubleRange doubleRange5, NumberRange.DoubleRange doubleRange6, NumberRange.DoubleRange doubleRange7) {
/*    */     this.x = doubleRange;
/*    */     this.y = doubleRange2;
/*    */     this.z = doubleRange3;
/*    */     this.speed = doubleRange4;
/*    */     this.horizontalSpeed = doubleRange5;
/*    */     this.verticalSpeed = doubleRange6;
/*    */     this.fallDistance = doubleRange7;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/MovementPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/MovementPredicate;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/MovementPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/MovementPredicate;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/MovementPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/entity/MovementPredicate;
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
/*    */   public NumberRange.DoubleRange speed() {
/*    */     return this.speed;
/*    */   }
/*    */   
/*    */   public NumberRange.DoubleRange horizontalSpeed() {
/*    */     return this.horizontalSpeed;
/*    */   }
/*    */   
/*    */   public NumberRange.DoubleRange verticalSpeed() {
/*    */     return this.verticalSpeed;
/*    */   }
/*    */   
/*    */   public NumberRange.DoubleRange fallDistance() {
/*    */     return this.fallDistance;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\MovementPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */