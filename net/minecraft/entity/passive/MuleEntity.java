/*    */ package net.minecraft.entity.passive;
/*    */ 
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.SpawnReason;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class MuleEntity extends AbstractDonkeyEntity {
/*    */   public MuleEntity(EntityType<? extends MuleEntity> entityType, World world) {
/* 14 */     super((EntityType)entityType, world);
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getAmbientSound() {
/* 19 */     return SoundEvents.ENTITY_MULE_AMBIENT;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getAngrySound() {
/* 24 */     return SoundEvents.ENTITY_MULE_ANGRY;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getDeathSound() {
/* 29 */     return SoundEvents.ENTITY_MULE_DEATH;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected SoundEvent getEatSound() {
/* 35 */     return SoundEvents.ENTITY_MULE_EAT;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getHurtSound(DamageSource source) {
/* 40 */     return SoundEvents.ENTITY_MULE_HURT;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void playJumpSound() {
/* 45 */     playSound(SoundEvents.ENTITY_MULE_JUMP, 0.4F, 1.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void playAddChestSound() {
/* 50 */     playSound(SoundEvents.ENTITY_MULE_CHEST, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
/* 56 */     return (PassiveEntity)EntityType.MULE.create((World)world, SpawnReason.BREEDING);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\MuleEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */