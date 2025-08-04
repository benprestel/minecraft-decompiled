/*    */ package net.minecraft.entity.passive;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.entity.EntityDimensions;
/*    */ import net.minecraft.entity.EntityPose;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.ai.goal.AnimalMateGoal;
/*    */ import net.minecraft.entity.ai.goal.EscapeDangerGoal;
/*    */ import net.minecraft.entity.ai.goal.FollowParentGoal;
/*    */ import net.minecraft.entity.ai.goal.Goal;
/*    */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*    */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*    */ import net.minecraft.entity.ai.goal.SwimGoal;
/*    */ import net.minecraft.entity.ai.goal.TemptGoal;
/*    */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*    */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*    */ import net.minecraft.entity.attribute.EntityAttributes;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.ItemUsage;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.registry.tag.ItemTags;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public abstract class AbstractCowEntity extends AnimalEntity {
/*    */   public AbstractCowEntity(EntityType<? extends AbstractCowEntity> entityType, World world) {
/* 34 */     super((EntityType)entityType, world);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void initGoals() {
/* 39 */     this.goalSelector.add(0, (Goal)new SwimGoal((MobEntity)this));
/* 40 */     this.goalSelector.add(1, (Goal)new EscapeDangerGoal(this, 2.0D));
/* 41 */     this.goalSelector.add(2, (Goal)new AnimalMateGoal(this, 1.0D));
/* 42 */     this.goalSelector.add(3, (Goal)new TemptGoal(this, 1.25D, stack -> stack.isIn(ItemTags.COW_FOOD), false));
/* 43 */     this.goalSelector.add(4, (Goal)new FollowParentGoal(this, 1.25D));
/* 44 */     this.goalSelector.add(5, (Goal)new WanderAroundFarGoal(this, 1.0D));
/* 45 */     this.goalSelector.add(6, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 6.0F));
/* 46 */     this.goalSelector.add(7, (Goal)new LookAroundGoal((MobEntity)this));
/*    */   }
/*    */   private static final EntityDimensions BABY_BASE_DIMENSIONS = EntityType.COW.getDimensions().scaled(0.5F).withEyeHeight(0.665F);
/*    */   
/*    */   public boolean isBreedingItem(ItemStack stack) {
/* 51 */     return stack.isIn(ItemTags.COW_FOOD);
/*    */   }
/*    */   
/*    */   public static DefaultAttributeContainer.Builder createCowAttributes() {
/* 55 */     return AnimalEntity.createAnimalAttributes().add(EntityAttributes.MAX_HEALTH, 10.0D).add(EntityAttributes.MOVEMENT_SPEED, 0.20000000298023224D);
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getAmbientSound() {
/* 60 */     return SoundEvents.ENTITY_COW_AMBIENT;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getHurtSound(DamageSource source) {
/* 65 */     return SoundEvents.ENTITY_COW_HURT;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getDeathSound() {
/* 70 */     return SoundEvents.ENTITY_COW_DEATH;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 75 */     playSound(SoundEvents.ENTITY_COW_STEP, 0.15F, 1.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   protected float getSoundVolume() {
/* 80 */     return 0.4F;
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 85 */     ItemStack itemStack = player.getStackInHand(hand);
/* 86 */     if (itemStack.isOf(Items.BUCKET) && !isBaby()) {
/* 87 */       player.playSound(SoundEvents.ENTITY_COW_MILK, 1.0F, 1.0F);
/* 88 */       ItemStack itemStack2 = ItemUsage.exchangeStack(itemStack, player, Items.MILK_BUCKET.getDefaultStack());
/* 89 */       player.setStackInHand(hand, itemStack2);
/* 90 */       return (ActionResult)ActionResult.SUCCESS;
/*    */     } 
/* 92 */     return super.interactMob(player, hand);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/* 98 */     return isBaby() ? BABY_BASE_DIMENSIONS : super.getBaseDimensions(pose);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\AbstractCowEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */