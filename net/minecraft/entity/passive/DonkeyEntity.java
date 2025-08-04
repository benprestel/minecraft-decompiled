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
/*    */ public class DonkeyEntity extends AbstractDonkeyEntity {
/*    */   public DonkeyEntity(EntityType<? extends DonkeyEntity> entityType, World world) {
/* 14 */     super((EntityType)entityType, world);
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getAmbientSound() {
/* 19 */     return SoundEvents.ENTITY_DONKEY_AMBIENT;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getAngrySound() {
/* 24 */     return SoundEvents.ENTITY_DONKEY_ANGRY;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getDeathSound() {
/* 29 */     return SoundEvents.ENTITY_DONKEY_DEATH;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected SoundEvent getEatSound() {
/* 35 */     return SoundEvents.ENTITY_DONKEY_EAT;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getHurtSound(DamageSource source) {
/* 40 */     return SoundEvents.ENTITY_DONKEY_HURT;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canBreedWith(AnimalEntity other) {
/* 45 */     if (other == this) {
/* 46 */       return false;
/*    */     }
/* 48 */     return (other instanceof DonkeyEntity || other instanceof HorseEntity) ? ((canBreed() && ((AbstractHorseEntity)other).canBreed())) : false;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void playJumpSound() {
/* 54 */     playSound(SoundEvents.ENTITY_DONKEY_JUMP, 0.4F, 1.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
/* 60 */     EntityType<? extends AbstractHorseEntity> entityType = (entity instanceof HorseEntity) ? EntityType.MULE : EntityType.DONKEY;
/* 61 */     AbstractHorseEntity abstractHorseEntity = (AbstractHorseEntity)entityType.create((World)world, SpawnReason.BREEDING);
/* 62 */     if (abstractHorseEntity != null) {
/* 63 */       setChildAttributes(entity, abstractHorseEntity);
/*    */     }
/*    */     
/* 66 */     return abstractHorseEntity;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\DonkeyEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */