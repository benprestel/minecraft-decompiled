/*    */ package net.minecraft.entity.effect;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.projectile.AbstractWindChargeEntity;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ 
/*    */ class WindChargedStatusEffect extends StatusEffect {
/*    */   protected WindChargedStatusEffect(StatusEffectCategory statusEffectCategory, int i) {
/* 13 */     super(statusEffectCategory, i, (ParticleEffect)ParticleTypes.SMALL_GUST);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onEntityRemoval(ServerWorld world, LivingEntity entity, int amplifier, Entity.RemovalReason reason) {
/* 18 */     if (reason == Entity.RemovalReason.KILLED) {
/* 19 */       double d = entity.getX();
/* 20 */       double e = entity.getY() + (entity.getHeight() / 2.0F);
/* 21 */       double f = entity.getZ();
/* 22 */       float g = 3.0F + entity.getRandom().nextFloat() * 2.0F;
/* 23 */       world.createExplosion((Entity)entity, null, AbstractWindChargeEntity.EXPLOSION_BEHAVIOR, d, e, f, g, false, World.ExplosionSourceType.TRIGGER, (ParticleEffect)ParticleTypes.GUST_EMITTER_SMALL, (ParticleEffect)ParticleTypes.GUST_EMITTER_LARGE, (RegistryEntry)SoundEvents.ENTITY_BREEZE_WIND_BURST);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\effect\WindChargedStatusEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */