/*    */ package net.minecraft.entity.mob;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*    */ import net.minecraft.entity.attribute.EntityAttributes;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.entity.effect.StatusEffectInstance;
/*    */ import net.minecraft.entity.effect.StatusEffectUtil;
/*    */ import net.minecraft.entity.effect.StatusEffects;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class ElderGuardianEntity
/*    */   extends GuardianEntity {
/*    */   public static final float SCALE = EntityType.ELDER_GUARDIAN.getWidth() / EntityType.GUARDIAN.getWidth();
/*    */   private static final int field_38119 = 1200;
/*    */   private static final int AFFECTED_PLAYER_RANGE = 50;
/*    */   
/*    */   public ElderGuardianEntity(EntityType<? extends ElderGuardianEntity> entityType, World world) {
/* 27 */     super((EntityType)entityType, world);
/* 28 */     setPersistent();
/* 29 */     if (this.wanderGoal != null)
/* 30 */       this.wanderGoal.setChance(400); 
/*    */   }
/*    */   private static final int MINING_FATIGUE_DURATION = 6000; private static final int MINING_FATIGUE_AMPLIFIER = 2; private static final int field_38118 = 1200;
/*    */   
/*    */   public static DefaultAttributeContainer.Builder createElderGuardianAttributes() {
/* 35 */     return GuardianEntity.createGuardianAttributes()
/* 36 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.30000001192092896D)
/* 37 */       .add(EntityAttributes.ATTACK_DAMAGE, 8.0D)
/* 38 */       .add(EntityAttributes.MAX_HEALTH, 80.0D);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWarmupTime() {
/* 43 */     return 60;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getAmbientSound() {
/* 48 */     return isTouchingWater() ? SoundEvents.ENTITY_ELDER_GUARDIAN_AMBIENT : SoundEvents.ENTITY_ELDER_GUARDIAN_AMBIENT_LAND;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getHurtSound(DamageSource source) {
/* 53 */     return isTouchingWater() ? SoundEvents.ENTITY_ELDER_GUARDIAN_HURT : SoundEvents.ENTITY_ELDER_GUARDIAN_HURT_LAND;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getDeathSound() {
/* 58 */     return isTouchingWater() ? SoundEvents.ENTITY_ELDER_GUARDIAN_DEATH : SoundEvents.ENTITY_ELDER_GUARDIAN_DEATH_LAND;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getFlopSound() {
/* 63 */     return SoundEvents.ENTITY_ELDER_GUARDIAN_FLOP;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void mobTick(ServerWorld world) {
/* 68 */     super.mobTick(world);
/* 69 */     if ((this.age + getId()) % 1200 == 0) {
/* 70 */       StatusEffectInstance statusEffectInstance = new StatusEffectInstance(StatusEffects.MINING_FATIGUE, 6000, 2);
/* 71 */       List<ServerPlayerEntity> list = StatusEffectUtil.addEffectToPlayersWithinDistance(world, (Entity)this, getPos(), 50.0D, statusEffectInstance, 1200);
/*    */       
/* 73 */       list.forEach(player -> player.networkHandler.sendPacket((Packet)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.ELDER_GUARDIAN_EFFECT, isSilent() ? 0.0F : 1.0F)));
/*    */     } 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 80 */     if (!hasPositionTarget())
/* 81 */       setPositionTarget(getBlockPos(), 16); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\ElderGuardianEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */