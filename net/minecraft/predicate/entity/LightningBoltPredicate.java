/*    */ package net.minecraft.predicate.entity;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LightningEntity;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public final class LightningBoltPredicate extends Record implements EntitySubPredicate {
/*    */   static {
/* 15 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)NumberRange.IntRange.CODEC.optionalFieldOf("blocks_set_on_fire", NumberRange.IntRange.ANY).forGetter(LightningBoltPredicate::blocksSetOnFire), (App)EntityPredicate.CODEC.optionalFieldOf("entity_struck").forGetter(LightningBoltPredicate::entityStruck)).apply((Applicative)instance, LightningBoltPredicate::new));
/*    */   }
/*    */   
/*    */   private final NumberRange.IntRange blocksSetOnFire;
/*    */   private final Optional<EntityPredicate> entityStruck;
/*    */   public static final MapCodec<LightningBoltPredicate> CODEC;
/*    */   
/*    */   public static LightningBoltPredicate of(NumberRange.IntRange blocksSetOnFire) {
/* 23 */     return new LightningBoltPredicate(blocksSetOnFire, Optional.empty());
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<LightningBoltPredicate> getCodec() {
/* 28 */     return EntitySubPredicateTypes.LIGHTNING;
/*    */   }
/*    */   
/*    */   public boolean test(Entity entity, ServerWorld world, @Nullable Vec3d pos) {
/*    */     LightningEntity lightningEntity;
/* 33 */     if (entity instanceof LightningEntity) { lightningEntity = (LightningEntity)entity; }
/* 34 */     else { return false; }
/* 35 */      return (this.blocksSetOnFire.test(lightningEntity.getBlocksSetOnFire()) && (this.entityStruck
/*    */ 
/*    */       
/* 38 */       .isEmpty() || lightningEntity.getStruckEntities().anyMatch(struckEntity -> ((EntityPredicate)this.entityStruck.get()).test(serverWorld, vec3d, struckEntity))));
/*    */   }
/*    */   
/*    */   public LightningBoltPredicate(NumberRange.IntRange blocksSetOnFire, Optional<EntityPredicate> optional) {
/*    */     this.blocksSetOnFire = blocksSetOnFire;
/*    */     this.entityStruck = optional;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/LightningBoltPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/LightningBoltPredicate;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/LightningBoltPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/LightningBoltPredicate;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/LightningBoltPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/entity/LightningBoltPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public NumberRange.IntRange blocksSetOnFire() {
/*    */     return this.blocksSetOnFire;
/*    */   }
/*    */   
/*    */   public Optional<EntityPredicate> entityStruck() {
/*    */     return this.entityStruck;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\LightningBoltPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */