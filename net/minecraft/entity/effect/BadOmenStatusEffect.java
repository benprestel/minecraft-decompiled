/*    */ package net.minecraft.entity.effect;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.village.raid.Raid;
/*    */ import net.minecraft.world.Difficulty;
/*    */ 
/*    */ class BadOmenStatusEffect extends StatusEffect {
/*    */   protected BadOmenStatusEffect(StatusEffectCategory statusEffectCategory, int i) {
/* 11 */     super(statusEffectCategory, i);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canApplyUpdateEffect(int duration, int amplifier) {
/* 16 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) {
/* 21 */     if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity; if (!serverPlayerEntity.isSpectator())
/*    */       {
/* 23 */         if (world.getDifficulty() != Difficulty.PEACEFUL && world.isNearOccupiedPointOfInterest(serverPlayerEntity.getBlockPos())) {
/*    */           
/* 25 */           Raid raid = world.getRaidAt(serverPlayerEntity.getBlockPos());
/* 26 */           if (raid == null || raid.getBadOmenLevel() < raid.getMaxAcceptableBadOmenLevel()) {
/* 27 */             serverPlayerEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.RAID_OMEN, 600, amplifier));
/* 28 */             serverPlayerEntity.setStartRaidPos(serverPlayerEntity.getBlockPos());
/* 29 */             return false;
/*    */           } 
/*    */         }  }  }
/*    */     
/* 33 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\effect\BadOmenStatusEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */