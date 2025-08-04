/*    */ package net.minecraft.predicate.entity;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.raid.RaiderEntity;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class RaiderPredicate extends Record implements EntitySubPredicate {
/*    */   private final boolean hasRaid;
/* 14 */   public static final RaiderPredicate CAPTAIN_WITHOUT_RAID = new RaiderPredicate(false, true); private final boolean isCaptain; public static final MapCodec<RaiderPredicate> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.BOOL.optionalFieldOf("has_raid", Boolean.valueOf(false)).forGetter(RaiderPredicate::hasRaid), (App)Codec.BOOL.optionalFieldOf("is_captain", Boolean.valueOf(false)).forGetter(RaiderPredicate::isCaptain)).apply((Applicative)instance, RaiderPredicate::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MapCodec<RaiderPredicate> getCodec() {
/* 24 */     return EntitySubPredicateTypes.RAIDER;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean test(Entity entity, ServerWorld world, @Nullable Vec3d pos) {
/* 29 */     if (entity instanceof RaiderEntity) { RaiderEntity raiderEntity = (RaiderEntity)entity; return (raiderEntity.hasRaid() == this.hasRaid && raiderEntity.isCaptain() == this.isCaptain); }  return false;
/*    */   }
/*    */   
/*    */   public RaiderPredicate(boolean bl, boolean bl2) {
/*    */     this.hasRaid = bl;
/*    */     this.isCaptain = bl2;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/RaiderPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/RaiderPredicate;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/RaiderPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/RaiderPredicate;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/RaiderPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/entity/RaiderPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public boolean hasRaid() {
/*    */     return this.hasRaid;
/*    */   }
/*    */   
/*    */   public boolean isCaptain() {
/*    */     return this.isCaptain;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\RaiderPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */