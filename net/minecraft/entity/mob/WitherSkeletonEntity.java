/*     */ package net.minecraft.entity.mob;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.projectile.PersistentProjectileEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class WitherSkeletonEntity extends AbstractSkeletonEntity {
/*     */   public WitherSkeletonEntity(EntityType<? extends WitherSkeletonEntity> entityType, World world) {
/*  32 */     super((EntityType)entityType, world);
/*  33 */     setPathfindingPenalty(PathNodeType.LAVA, 8.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  38 */     this.targetSelector.add(3, (Goal)new ActiveTargetGoal(this, AbstractPiglinEntity.class, true));
/*  39 */     super.initGoals();
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/*  44 */     return SoundEvents.ENTITY_WITHER_SKELETON_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/*  49 */     return SoundEvents.ENTITY_WITHER_SKELETON_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/*  54 */     return SoundEvents.ENTITY_WITHER_SKELETON_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   SoundEvent getStepSound() {
/*  59 */     return SoundEvents.ENTITY_WITHER_SKELETON_STEP;
/*     */   }
/*     */ 
/*     */   
/*     */   public TagKey<Item> getPreferredWeapons() {
/*  64 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canPickupItem(ItemStack stack) {
/*  69 */     return (!stack.isIn(ItemTags.WITHER_SKELETON_DISLIKED_WEAPONS) && super.canPickupItem(stack));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void dropEquipment(ServerWorld world, DamageSource source, boolean causedByPlayer) {
/*  74 */     super.dropEquipment(world, source, causedByPlayer);
/*  75 */     Entity entity = source.getAttacker(); if (entity instanceof CreeperEntity) { CreeperEntity creeperEntity = (CreeperEntity)entity; if (creeperEntity.shouldDropHead()) {
/*  76 */         creeperEntity.onHeadDropped();
/*  77 */         dropItem(world, (ItemConvertible)Items.WITHER_SKELETON_SKULL);
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   protected void initEquipment(Random random, LocalDifficulty localDifficulty) {
/*  83 */     equipStack(EquipmentSlot.MAINHAND, new ItemStack((ItemConvertible)Items.STONE_SWORD));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void updateEnchantments(ServerWorldAccess world, Random random, LocalDifficulty localDifficulty) {}
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/*  93 */     EntityData entityData2 = super.initialize(world, difficulty, spawnReason, entityData);
/*  94 */     getAttributeInstance(EntityAttributes.ATTACK_DAMAGE).setBaseValue(4.0D);
/*  95 */     updateAttackType();
/*  96 */     return entityData2;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean tryAttack(ServerWorld world, Entity target) {
/* 101 */     if (!super.tryAttack(world, target)) {
/* 102 */       return false;
/*     */     }
/* 104 */     if (target instanceof LivingEntity) {
/* 105 */       ((LivingEntity)target).addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, 200), (Entity)this);
/*     */     }
/*     */     
/* 108 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected PersistentProjectileEntity createArrowProjectile(ItemStack arrow, float damageModifier, @Nullable ItemStack shotFrom) {
/* 114 */     PersistentProjectileEntity persistentProjectileEntity = super.createArrowProjectile(arrow, damageModifier, shotFrom);
/* 115 */     persistentProjectileEntity.setOnFireFor(100.0F);
/* 116 */     return persistentProjectileEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canHaveStatusEffect(StatusEffectInstance effect) {
/* 121 */     return effect.equals(StatusEffects.WITHER) ? false : super.canHaveStatusEffect(effect);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\WitherSkeletonEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */