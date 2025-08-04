/*     */ package net.minecraft.entity.projectile;
/*     */ 
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.PotionContentsComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.particle.TintedParticleEffect;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ArrowEntity extends PersistentProjectileEntity {
/*     */   private static final int MAX_POTION_DURATION_TICKS = 600;
/*     */   private static final int NO_POTION_COLOR = -1;
/*     */   
/*     */   public ArrowEntity(EntityType<? extends ArrowEntity> entityType, World world) {
/*  26 */     super((EntityType)entityType, world);
/*     */   }
/*     */   private static final TrackedData<Integer> COLOR = DataTracker.registerData(ArrowEntity.class, TrackedDataHandlerRegistry.INTEGER); private static final byte PARTICLE_EFFECT_STATUS = 0;
/*     */   public ArrowEntity(World world, double x, double y, double z, ItemStack stack, @Nullable ItemStack shotFrom) {
/*  30 */     super(EntityType.ARROW, x, y, z, world, stack, shotFrom);
/*  31 */     initColor();
/*     */   }
/*     */   
/*     */   public ArrowEntity(World world, LivingEntity owner, ItemStack stack, @Nullable ItemStack shotFrom) {
/*  35 */     super(EntityType.ARROW, owner, world, stack, shotFrom);
/*  36 */     initColor();
/*     */   }
/*     */   
/*     */   private PotionContentsComponent getPotionContents() {
/*  40 */     return (PotionContentsComponent)getItemStack().getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT);
/*     */   }
/*     */   
/*     */   private float getPotionDurationScale() {
/*  44 */     return ((Float)getItemStack().getOrDefault(DataComponentTypes.POTION_DURATION_SCALE, Float.valueOf(1.0F))).floatValue();
/*     */   }
/*     */   
/*     */   private void setPotionContents(PotionContentsComponent potionContentsComponent) {
/*  48 */     getItemStack().set(DataComponentTypes.POTION_CONTENTS, potionContentsComponent);
/*  49 */     initColor();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setStack(ItemStack stack) {
/*  54 */     super.setStack(stack);
/*  55 */     initColor();
/*     */   }
/*     */   
/*     */   private void initColor() {
/*  59 */     PotionContentsComponent potionContentsComponent = getPotionContents();
/*  60 */     this.dataTracker.set(COLOR, Integer.valueOf(potionContentsComponent.equals(PotionContentsComponent.DEFAULT) ? -1 : potionContentsComponent.getColor()));
/*     */   }
/*     */   
/*     */   public void addEffect(StatusEffectInstance effect) {
/*  64 */     setPotionContents(getPotionContents().with(effect));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  69 */     super.initDataTracker(builder);
/*  70 */     builder.add(COLOR, Integer.valueOf(-1));
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  75 */     super.tick();
/*  76 */     if ((getWorld()).isClient) {
/*  77 */       if (isInGround()) {
/*  78 */         if (this.inGroundTime % 5 == 0) {
/*  79 */           spawnParticles(1);
/*     */         }
/*     */       } else {
/*  82 */         spawnParticles(2);
/*     */       } 
/*  84 */     } else if (isInGround() && this.inGroundTime != 0 && !getPotionContents().equals(PotionContentsComponent.DEFAULT) && this.inGroundTime >= 600) {
/*  85 */       getWorld().sendEntityStatus(this, (byte)0);
/*  86 */       setStack(new ItemStack((ItemConvertible)Items.ARROW));
/*     */     } 
/*     */   }
/*     */   
/*     */   private void spawnParticles(int amount) {
/*  91 */     int i = getColor();
/*  92 */     if (i == -1 || amount <= 0)
/*  93 */       return;  for (int j = 0; j < amount; j++) {
/*  94 */       getWorld().addParticleClient((ParticleEffect)TintedParticleEffect.create(ParticleTypes.ENTITY_EFFECT, i), getParticleX(0.5D), getRandomBodyY(), getParticleZ(0.5D), 0.0D, 0.0D, 0.0D);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getColor() {
/* 103 */     return ((Integer)this.dataTracker.get(COLOR)).intValue();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onHit(LivingEntity target) {
/* 108 */     super.onHit(target);
/* 109 */     Entity entity = getEffectCause();
/* 110 */     PotionContentsComponent potionContentsComponent = getPotionContents();
/* 111 */     float f = getPotionDurationScale();
/* 112 */     potionContentsComponent.forEachEffect(effect -> livingEntity.addStatusEffect(effect, entity), f);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ItemStack getDefaultItemStack() {
/* 117 */     return new ItemStack((ItemConvertible)Items.ARROW);
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 122 */     if (status == 0) {
/* 123 */       int i = getColor();
/* 124 */       if (i != -1) {
/* 125 */         float f = (i >> 16 & 0xFF) / 255.0F;
/* 126 */         float g = (i >> 8 & 0xFF) / 255.0F;
/* 127 */         float h = (i >> 0 & 0xFF) / 255.0F;
/*     */         
/* 129 */         for (int j = 0; j < 20; j++) {
/* 130 */           getWorld().addParticleClient((ParticleEffect)TintedParticleEffect.create(ParticleTypes.ENTITY_EFFECT, f, g, h), getParticleX(0.5D), getRandomBodyY(), getParticleZ(0.5D), 0.0D, 0.0D, 0.0D);
/*     */         }
/*     */       }
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 137 */       super.handleStatus(status);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\ArrowEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */