/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.Shearable;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.ArrowEntity;
/*     */ import net.minecraft.entity.projectile.PersistentProjectileEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BoggedEntity extends AbstractSkeletonEntity implements Shearable {
/*     */   private static final int HARD_ATTACK_INTERVAL = 50;
/*     */   private static final int REGULAR_ATTACK_INTERVAL = 70;
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createBoggedAttributes() {
/*  39 */     return AbstractSkeletonEntity.createAbstractSkeletonAttributes().add(EntityAttributes.MAX_HEALTH, 16.0D);
/*     */   }
/*     */   private static final TrackedData<Boolean> SHEARED = DataTracker.registerData(BoggedEntity.class, TrackedDataHandlerRegistry.BOOLEAN); private static final String SHEARED_KEY = "sheared"; private static final boolean DEFAULT_SHEARED = false;
/*     */   public BoggedEntity(EntityType<? extends BoggedEntity> entityType, World world) {
/*  43 */     super((EntityType)entityType, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  48 */     super.initDataTracker(builder);
/*  49 */     builder.add(SHEARED, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  54 */     super.writeCustomData(view);
/*  55 */     view.putBoolean("sheared", isSheared());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  60 */     super.readCustomData(view);
/*  61 */     setSheared(view.getBoolean("sheared", false));
/*     */   }
/*     */   
/*     */   public boolean isSheared() {
/*  65 */     return ((Boolean)this.dataTracker.get(SHEARED)).booleanValue();
/*     */   }
/*     */   
/*     */   public void setSheared(boolean sheared) {
/*  69 */     this.dataTracker.set(SHEARED, Boolean.valueOf(sheared));
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult interactMob(PlayerEntity player, Hand hand) {
/*  74 */     ItemStack itemStack = player.getStackInHand(hand);
/*  75 */     if (itemStack.isOf(Items.SHEARS) && isShearable()) {
/*  76 */       World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  77 */         sheared(serverWorld, SoundCategory.PLAYERS, itemStack);
/*  78 */         emitGameEvent((RegistryEntry)GameEvent.SHEAR, (Entity)player);
/*  79 */         itemStack.damage(1, (LivingEntity)player, getSlotForHand(hand)); }
/*     */ 
/*     */       
/*  82 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/*  84 */     return super.interactMob(player, hand);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/*  90 */     return SoundEvents.ENTITY_BOGGED_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/*  95 */     return SoundEvents.ENTITY_BOGGED_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 100 */     return SoundEvents.ENTITY_BOGGED_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getStepSound() {
/* 105 */     return SoundEvents.ENTITY_BOGGED_STEP;
/*     */   }
/*     */ 
/*     */   
/*     */   protected PersistentProjectileEntity createArrowProjectile(ItemStack arrow, float damageModifier, @Nullable ItemStack shotFrom) {
/* 110 */     PersistentProjectileEntity persistentProjectileEntity = super.createArrowProjectile(arrow, damageModifier, shotFrom);
/* 111 */     if (persistentProjectileEntity instanceof ArrowEntity) { ArrowEntity arrowEntity = (ArrowEntity)persistentProjectileEntity;
/* 112 */       arrowEntity.addEffect(new StatusEffectInstance(StatusEffects.POISON, 100)); }
/*     */ 
/*     */     
/* 115 */     return persistentProjectileEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getHardAttackInterval() {
/* 120 */     return 50;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getRegularAttackInterval() {
/* 125 */     return 70;
/*     */   }
/*     */ 
/*     */   
/*     */   public void sheared(ServerWorld world, SoundCategory shearedSoundCategory, ItemStack shears) {
/* 130 */     world.playSoundFromEntity(null, (Entity)this, SoundEvents.ENTITY_BOGGED_SHEAR, shearedSoundCategory, 1.0F, 1.0F);
/* 131 */     dropShearedItems(world, shears);
/* 132 */     setSheared(true);
/*     */   }
/*     */   
/*     */   private void dropShearedItems(ServerWorld world, ItemStack shears) {
/* 136 */     forEachShearedItem(world, LootTables.BOGGED_SHEARING, shears, (worldx, stack) -> dropStack(worldx, stack, getHeight()));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isShearable() {
/* 141 */     return (!isSheared() && isAlive());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\BoggedEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */