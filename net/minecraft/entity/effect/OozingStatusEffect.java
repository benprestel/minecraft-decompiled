/*    */ package net.minecraft.entity.effect;
/*    */ 
/*    */ import com.google.common.annotations.VisibleForTesting;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.function.ToIntFunction;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.SpawnReason;
/*    */ import net.minecraft.entity.mob.SlimeEntity;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.TypeFilter;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.GameRules;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ class OozingStatusEffect extends StatusEffect {
/*    */   private static final int field_51373 = 2;
/*    */   
/*    */   protected OozingStatusEffect(StatusEffectCategory category, int color, ToIntFunction<Random> slimeCountFunction) {
/* 25 */     super(category, color, (ParticleEffect)ParticleTypes.ITEM_SLIME);
/* 26 */     this.slimeCountFunction = slimeCountFunction;
/*    */   }
/*    */   public static final int field_51372 = 2; private final ToIntFunction<Random> slimeCountFunction;
/*    */   @VisibleForTesting
/*    */   protected static int getSlimesToSpawn(int maxEntityCramming, SlimeCounter slimeCounter, int potentialSlimes) {
/* 31 */     return (maxEntityCramming < 1) ? potentialSlimes : MathHelper.clamp(0, maxEntityCramming - slimeCounter.count(maxEntityCramming), potentialSlimes);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onEntityRemoval(ServerWorld world, LivingEntity entity, int amplifier, Entity.RemovalReason reason) {
/* 36 */     if (reason != Entity.RemovalReason.KILLED)
/* 37 */       return;  int i = this.slimeCountFunction.applyAsInt(entity.getRandom());
/* 38 */     int j = world.getGameRules().getInt(GameRules.MAX_ENTITY_CRAMMING);
/* 39 */     int k = getSlimesToSpawn(j, SlimeCounter.around(entity), i);
/*    */     
/* 41 */     for (int l = 0; l < k; l++) {
/* 42 */       spawnSlime(entity.getWorld(), entity.getX(), entity.getY() + 0.5D, entity.getZ());
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   private void spawnSlime(World world, double x, double y, double z) {
/* 48 */     SlimeEntity slimeEntity = (SlimeEntity)EntityType.SLIME.create(world, SpawnReason.TRIGGERED);
/* 49 */     if (slimeEntity == null)
/* 50 */       return;  slimeEntity.setSize(2, true);
/* 51 */     slimeEntity.refreshPositionAndAngles(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
/* 52 */     world.spawnEntity((Entity)slimeEntity);
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   protected static interface SlimeCounter
/*    */   {
/*    */     int count(int param1Int);
/*    */     
/*    */     static SlimeCounter around(LivingEntity entity) {
/* 61 */       return limit -> {
/*    */           List<SlimeEntity> list = new ArrayList<>();
/*    */           livingEntity.getWorld().collectEntitiesByType((TypeFilter)EntityType.SLIME, livingEntity.getBoundingBox().expand(2.0D), (), list, limit);
/*    */           return list.size();
/*    */         };
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\effect\OozingStatusEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */