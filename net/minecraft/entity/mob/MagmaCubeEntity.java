/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ 
/*     */ public class MagmaCubeEntity extends SlimeEntity {
/*     */   public MagmaCubeEntity(EntityType<? extends MagmaCubeEntity> entityType, World world) {
/*  24 */     super((EntityType)entityType, world);
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createMagmaCubeAttributes() {
/*  28 */     return HostileEntity.createHostileAttributes().add(EntityAttributes.MOVEMENT_SPEED, 0.20000000298023224D);
/*     */   }
/*     */   
/*     */   public static boolean canMagmaCubeSpawn(EntityType<MagmaCubeEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/*  32 */     return (world.getDifficulty() != Difficulty.PEACEFUL);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSize(int size, boolean heal) {
/*  37 */     super.setSize(size, heal);
/*  38 */     getAttributeInstance(EntityAttributes.ARMOR).setBaseValue((size * 3));
/*     */   }
/*     */ 
/*     */   
/*     */   public float getBrightnessAtEyes() {
/*  43 */     return 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ParticleEffect getParticles() {
/*  48 */     return (ParticleEffect)ParticleTypes.FLAME;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isOnFire() {
/*  53 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getTicksUntilNextJump() {
/*  58 */     return super.getTicksUntilNextJump() * 4;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updateStretch() {
/*  63 */     this.targetStretch *= 0.9F;
/*     */   }
/*     */ 
/*     */   
/*     */   public void jump() {
/*  68 */     Vec3d vec3d = getVelocity();
/*  69 */     float f = getSize() * 0.1F;
/*  70 */     setVelocity(vec3d.x, (getJumpVelocity() + f), vec3d.z);
/*  71 */     this.velocityDirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void swimUpward(TagKey<Fluid> fluid) {
/*  76 */     if (fluid == FluidTags.LAVA) {
/*  77 */       Vec3d vec3d = getVelocity();
/*  78 */       setVelocity(vec3d.x, (0.22F + getSize() * 0.05F), vec3d.z);
/*  79 */       this.velocityDirty = true;
/*     */     } else {
/*  81 */       super.swimUpward(fluid);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canAttack() {
/*  87 */     return canActVoluntarily();
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getDamageAmount() {
/*  92 */     return super.getDamageAmount() + 2.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/*  97 */     return isSmall() ? SoundEvents.ENTITY_MAGMA_CUBE_HURT_SMALL : SoundEvents.ENTITY_MAGMA_CUBE_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 102 */     return isSmall() ? SoundEvents.ENTITY_MAGMA_CUBE_DEATH_SMALL : SoundEvents.ENTITY_MAGMA_CUBE_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getSquishSound() {
/* 107 */     return isSmall() ? SoundEvents.ENTITY_MAGMA_CUBE_SQUISH_SMALL : SoundEvents.ENTITY_MAGMA_CUBE_SQUISH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getJumpSound() {
/* 112 */     return SoundEvents.ENTITY_MAGMA_CUBE_JUMP;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\MagmaCubeEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */