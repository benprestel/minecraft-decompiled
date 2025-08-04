/*    */ package net.minecraft.entity.mob;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import net.minecraft.entity.EntityAttachmentType;
/*    */ import net.minecraft.entity.EntityAttachments;
/*    */ import net.minecraft.entity.EntityDimensions;
/*    */ import net.minecraft.entity.EntityPose;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.SpawnReason;
/*    */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*    */ import net.minecraft.entity.attribute.EntityAttributes;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.entity.passive.AbstractHorseEntity;
/*    */ import net.minecraft.entity.passive.AnimalEntity;
/*    */ import net.minecraft.entity.passive.PassiveEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.BlockRenderView;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ZombieHorseEntity
/*    */   extends AbstractHorseEntity {
/*    */   private static final EntityDimensions BABY_BASE_DIMENSIONS = EntityType.ZOMBIE_HORSE.getDimensions().withAttachments(EntityAttachments.builder().add(EntityAttachmentType.PASSENGER, 0.0F, EntityType.ZOMBIE_HORSE.getHeight() - 0.03125F, 0.0F)).scaled(0.5F);
/*    */   
/*    */   public ZombieHorseEntity(EntityType<? extends ZombieHorseEntity> entityType, World world) {
/* 34 */     super(entityType, world);
/*    */   }
/*    */   
/*    */   public static DefaultAttributeContainer.Builder createZombieHorseAttributes() {
/* 38 */     return createBaseHorseAttributes().add(EntityAttributes.MAX_HEALTH, 15.0D).add(EntityAttributes.MOVEMENT_SPEED, 0.20000000298023224D);
/*    */   }
/*    */   
/*    */   public static boolean canSpawn(EntityType<? extends AnimalEntity> type, WorldAccess world, SpawnReason reason, BlockPos pos, Random random) {
/* 42 */     if (SpawnReason.isAnySpawner(reason))
/*    */     {
/* 44 */       return (SpawnReason.isTrialSpawner(reason) || isLightLevelValidForNaturalSpawn((BlockRenderView)world, pos)); } 
/*    */     return AnimalEntity.isValidNaturalSpawn(type, world, reason, pos, random);
/*    */   }
/*    */   
/*    */   protected void initAttributes(Random random) {
/* 49 */     Objects.requireNonNull(random); getAttributeInstance(EntityAttributes.JUMP_STRENGTH).setBaseValue(getChildJumpStrengthBonus(random::nextDouble));
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getAmbientSound() {
/* 54 */     return SoundEvents.ENTITY_ZOMBIE_HORSE_AMBIENT;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getDeathSound() {
/* 59 */     return SoundEvents.ENTITY_ZOMBIE_HORSE_DEATH;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getHurtSound(DamageSource source) {
/* 64 */     return SoundEvents.ENTITY_ZOMBIE_HORSE_HURT;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
/* 70 */     return (PassiveEntity)EntityType.ZOMBIE_HORSE.create((World)world, SpawnReason.BREEDING);
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 75 */     return (ActionResult)(!isTame() ? ActionResult.PASS : super.interactMob(player, hand));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void initCustomGoals() {}
/*    */ 
/*    */   
/*    */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/* 84 */     return isBaby() ? BABY_BASE_DIMENSIONS : super.getBaseDimensions(pose);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\ZombieHorseEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */