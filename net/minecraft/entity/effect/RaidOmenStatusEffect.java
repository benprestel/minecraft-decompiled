/*    */ package net.minecraft.entity.effect;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ class RaidOmenStatusEffect extends StatusEffect {
/*    */   protected RaidOmenStatusEffect(StatusEffectCategory statusEffectCategory, int i, ParticleEffect particleEffect) {
/* 11 */     super(statusEffectCategory, i, particleEffect);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canApplyUpdateEffect(int duration, int amplifier) {
/* 16 */     return (duration == 1);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) {
/* 21 */     if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity; if (!entity.isSpectator()) {
/* 22 */         BlockPos blockPos = serverPlayerEntity.getStartRaidPos();
/* 23 */         if (blockPos != null) {
/* 24 */           world.getRaidManager().startRaid(serverPlayerEntity, blockPos);
/* 25 */           serverPlayerEntity.clearStartRaidPos();
/* 26 */           return false;
/*    */         } 
/*    */       }  }
/*    */     
/* 30 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\effect\RaidOmenStatusEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */