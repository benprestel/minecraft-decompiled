/*    */ package net.minecraft.predicate.entity;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.mob.SlimeEntity;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ 
/*    */ public final class SlimePredicate extends Record implements EntitySubPredicate {
/*    */   private final NumberRange.IntRange size;
/*    */   
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)NumberRange.IntRange.CODEC.optionalFieldOf("size", NumberRange.IntRange.ANY).forGetter(SlimePredicate::size)).apply((Applicative)instance, SlimePredicate::new));
/*    */   }
/*    */   public static final MapCodec<SlimePredicate> CODEC;
/*    */   
/*    */   public static SlimePredicate of(NumberRange.IntRange size) {
/* 19 */     return new SlimePredicate(size);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean test(Entity entity, ServerWorld world, @Nullable Vec3d pos) {
/* 24 */     if (entity instanceof SlimeEntity) { SlimeEntity slimeEntity = (SlimeEntity)entity; return this.size.test(slimeEntity.getSize()); }  return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<SlimePredicate> getCodec() {
/* 29 */     return EntitySubPredicateTypes.SLIME;
/*    */   }
/*    */   
/*    */   public SlimePredicate(NumberRange.IntRange size) {
/*    */     this.size = size;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/SlimePredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/SlimePredicate;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/SlimePredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/SlimePredicate;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/SlimePredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/entity/SlimePredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public NumberRange.IntRange size() {
/*    */     return this.size;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\SlimePredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */