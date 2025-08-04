/*    */ package net.minecraft.predicate.entity;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.projectile.FishingBobberEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class FishingHookPredicate extends Record implements EntitySubPredicate {
/*    */   private final Optional<Boolean> inOpenWater;
/* 16 */   public static final FishingHookPredicate ALL = new FishingHookPredicate(Optional.empty()); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.BOOL.optionalFieldOf("in_open_water").forGetter(FishingHookPredicate::inOpenWater)).apply((Applicative)instance, FishingHookPredicate::new)); }
/*    */   
/*    */   public static final MapCodec<FishingHookPredicate> CODEC;
/*    */   
/*    */   public static FishingHookPredicate of(boolean inOpenWater) {
/* 21 */     return new FishingHookPredicate(Optional.of(Boolean.valueOf(inOpenWater)));
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<FishingHookPredicate> getCodec() {
/* 26 */     return EntitySubPredicateTypes.FISHING_HOOK;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean test(Entity entity, ServerWorld world, @Nullable Vec3d pos) {
/* 31 */     if (this.inOpenWater.isEmpty()) {
/* 32 */       return true;
/*    */     }
/* 34 */     if (entity instanceof FishingBobberEntity) { FishingBobberEntity fishingBobberEntity = (FishingBobberEntity)entity; return (((Boolean)this.inOpenWater.get()).booleanValue() == fishingBobberEntity.isInOpenWater()); }  return false;
/*    */   }
/*    */   
/*    */   public FishingHookPredicate(Optional<Boolean> optional) {
/*    */     this.inOpenWater = optional;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/FishingHookPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/FishingHookPredicate;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/FishingHookPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/FishingHookPredicate;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/FishingHookPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/entity/FishingHookPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Optional<Boolean> inOpenWater() {
/*    */     return this.inOpenWater;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\FishingHookPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */