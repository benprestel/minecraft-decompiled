/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.conversion.EntityConversionContext;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class SkeletonEntity
/*     */   extends AbstractSkeletonEntity
/*     */ {
/*     */   private static final int TOTAL_CONVERSION_TIME = 300;
/*     */   private static final TrackedData<Boolean> CONVERTING = DataTracker.registerData(SkeletonEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   public static final String STRAY_CONVERSION_TIME_KEY = "StrayConversionTime";
/*     */   
/*     */   public SkeletonEntity(EntityType<? extends SkeletonEntity> entityType, World world) {
/*  28 */     super((EntityType)entityType, world);
/*     */   }
/*     */   private static final int DEFAULT_STRAY_CONVERSION_TIME = -1; private int inPowderSnowTime; private int conversionTime;
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  33 */     super.initDataTracker(builder);
/*  34 */     builder.add(CONVERTING, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isConverting() {
/*  41 */     return ((Boolean)getDataTracker().get(CONVERTING)).booleanValue();
/*     */   }
/*     */   
/*     */   public void setConverting(boolean converting) {
/*  45 */     this.dataTracker.set(CONVERTING, Boolean.valueOf(converting));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isShaking() {
/*  50 */     return isConverting();
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  55 */     if (!(getWorld()).isClient && isAlive() && !isAiDisabled()) {
/*  56 */       if (this.inPowderSnow) {
/*  57 */         if (isConverting()) {
/*  58 */           this.conversionTime--;
/*  59 */           if (this.conversionTime < 0) {
/*  60 */             convertToStray();
/*     */           }
/*     */         } else {
/*  63 */           this.inPowderSnowTime++;
/*  64 */           if (this.inPowderSnowTime >= 140) {
/*  65 */             setConversionTime(300);
/*     */           }
/*     */         } 
/*     */       } else {
/*  69 */         this.inPowderSnowTime = -1;
/*  70 */         setConverting(false);
/*     */       } 
/*     */     }
/*     */     
/*  74 */     super.tick();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  79 */     super.writeCustomData(view);
/*  80 */     view.putInt("StrayConversionTime", isConverting() ? this.conversionTime : -1);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  85 */     super.readCustomData(view);
/*  86 */     int i = view.getInt("StrayConversionTime", -1);
/*  87 */     if (i != -1) {
/*  88 */       setConversionTime(i);
/*     */     } else {
/*  90 */       setConverting(false);
/*     */     } 
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public void setConversionTime(int time) {
/*  96 */     this.conversionTime = time;
/*  97 */     setConverting(true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void convertToStray() {
/* 104 */     convertTo(EntityType.STRAY, EntityConversionContext.create(this, true, true), stray -> {
/*     */           if (!isSilent()) {
/*     */             getWorld().syncWorldEvent(null, 1048, getBlockPos(), 0);
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canFreeze() {
/* 113 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 118 */     return SoundEvents.ENTITY_SKELETON_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 123 */     return SoundEvents.ENTITY_SKELETON_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 128 */     return SoundEvents.ENTITY_SKELETON_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   SoundEvent getStepSound() {
/* 133 */     return SoundEvents.ENTITY_SKELETON_STEP;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void dropEquipment(ServerWorld world, DamageSource source, boolean causedByPlayer) {
/* 138 */     super.dropEquipment(world, source, causedByPlayer);
/* 139 */     Entity entity = source.getAttacker(); if (entity instanceof CreeperEntity) { CreeperEntity creeperEntity = (CreeperEntity)entity; if (creeperEntity.shouldDropHead()) {
/* 140 */         creeperEntity.onHeadDropped();
/* 141 */         dropItem(world, (ItemConvertible)Items.SKELETON_SKULL);
/*     */       }  }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\SkeletonEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */