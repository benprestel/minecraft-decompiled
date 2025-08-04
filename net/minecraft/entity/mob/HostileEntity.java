/*     */ package net.minecraft.entity.mob;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.item.RangedWeaponItem;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.LightType;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.dimension.DimensionType;
/*     */ 
/*     */ public abstract class HostileEntity extends PathAwareEntity implements Monster {
/*     */   protected HostileEntity(EntityType<? extends HostileEntity> entityType, World world) {
/*  30 */     super((EntityType)entityType, world);
/*  31 */     this.experiencePoints = 5;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundCategory getSoundCategory() {
/*  36 */     return SoundCategory.HOSTILE;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/*  41 */     tickHandSwing();
/*  42 */     updateDespawnCounter();
/*  43 */     super.tickMovement();
/*     */   }
/*     */   
/*     */   protected void updateDespawnCounter() {
/*  47 */     float f = getBrightnessAtEyes();
/*  48 */     if (f > 0.5F) {
/*  49 */       this.despawnCounter += 2;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isDisallowedInPeaceful() {
/*  55 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getSwimSound() {
/*  60 */     return SoundEvents.ENTITY_HOSTILE_SWIM;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getSplashSound() {
/*  65 */     return SoundEvents.ENTITY_HOSTILE_SPLASH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/*  70 */     return SoundEvents.ENTITY_HOSTILE_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/*  75 */     return SoundEvents.ENTITY_HOSTILE_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   public LivingEntity.FallSounds getFallSounds() {
/*  80 */     return new LivingEntity.FallSounds(SoundEvents.ENTITY_HOSTILE_SMALL_FALL, SoundEvents.ENTITY_HOSTILE_BIG_FALL);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPathfindingFavor(BlockPos pos, WorldView world) {
/*  85 */     return -world.getPhototaxisFavor(pos);
/*     */   }
/*     */   
/*     */   public static boolean isSpawnDark(ServerWorldAccess world, BlockPos pos, Random random) {
/*  89 */     if (world.getLightLevel(LightType.SKY, pos) > random.nextInt(32)) {
/*  90 */       return false;
/*     */     }
/*  92 */     DimensionType dimensionType = world.getDimension();
/*  93 */     int i = dimensionType.monsterSpawnBlockLightLimit();
/*  94 */     if (i < 15 && world.getLightLevel(LightType.BLOCK, pos) > i) {
/*  95 */       return false;
/*     */     }
/*  97 */     int j = world.toServerWorld().isThundering() ? world.getLightLevel(pos, 10) : world.getLightLevel(pos);
/*  98 */     return (j <= dimensionType.monsterSpawnLightTest().get(random));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean canSpawnInDark(EntityType<? extends HostileEntity> type, ServerWorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 104 */     return (world.getDifficulty() != Difficulty.PEACEFUL && (
/* 105 */       SpawnReason.isTrialSpawner(spawnReason) || isSpawnDark(world, pos, random)) && 
/* 106 */       canMobSpawn((EntityType)type, (WorldAccess)world, spawnReason, pos, random));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean canSpawnIgnoreLightLevel(EntityType<? extends HostileEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 112 */     return (world.getDifficulty() != Difficulty.PEACEFUL && canMobSpawn((EntityType)type, world, spawnReason, pos, random));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createHostileAttributes() {
/* 116 */     return MobEntity.createMobAttributes().add(EntityAttributes.ATTACK_DAMAGE);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldDropExperience() {
/* 121 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean shouldDropLoot() {
/* 126 */     return true;
/*     */   }
/*     */   
/*     */   public boolean isAngryAt(ServerWorld world, PlayerEntity player) {
/* 130 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getProjectileType(ItemStack stack) {
/* 135 */     if (stack.getItem() instanceof RangedWeaponItem) {
/* 136 */       Predicate<ItemStack> predicate = ((RangedWeaponItem)stack.getItem()).getHeldProjectiles();
/* 137 */       ItemStack itemStack = RangedWeaponItem.getHeldProjectile(this, predicate);
/* 138 */       return itemStack.isEmpty() ? new ItemStack((ItemConvertible)Items.ARROW) : itemStack;
/*     */     } 
/* 140 */     return ItemStack.EMPTY;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\HostileEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */