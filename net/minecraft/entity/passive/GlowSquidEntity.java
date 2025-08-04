/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class GlowSquidEntity extends SquidEntity {
/*     */   private static final TrackedData<Integer> DARK_TICKS_REMAINING = DataTracker.registerData(GlowSquidEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final int DEFAULT_DARK_TICKS_REMAINING = 0;
/*     */   
/*     */   public GlowSquidEntity(EntityType<? extends GlowSquidEntity> entityType, World world) {
/*  29 */     super((EntityType)entityType, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ParticleEffect getInkParticle() {
/*  34 */     return (ParticleEffect)ParticleTypes.GLOW_SQUID_INK;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  39 */     super.initDataTracker(builder);
/*  40 */     builder.add(DARK_TICKS_REMAINING, Integer.valueOf(0));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
/*  46 */     return (PassiveEntity)EntityType.GLOW_SQUID.create((World)world, SpawnReason.BREEDING);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getSquirtSound() {
/*  51 */     return SoundEvents.ENTITY_GLOW_SQUID_SQUIRT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/*  56 */     return SoundEvents.ENTITY_GLOW_SQUID_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/*  61 */     return SoundEvents.ENTITY_GLOW_SQUID_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/*  66 */     return SoundEvents.ENTITY_GLOW_SQUID_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  71 */     super.writeCustomData(view);
/*  72 */     view.putInt("DarkTicksRemaining", getDarkTicksRemaining());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  77 */     super.readCustomData(view);
/*  78 */     setDarkTicksRemaining(view.getInt("DarkTicksRemaining", 0));
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/*  83 */     super.tickMovement();
/*  84 */     int i = getDarkTicksRemaining();
/*  85 */     if (i > 0) {
/*  86 */       setDarkTicksRemaining(i - 1);
/*     */     }
/*     */     
/*  89 */     getWorld().addParticleClient((ParticleEffect)ParticleTypes.GLOW, getParticleX(0.6D), getRandomBodyY(), getParticleZ(0.6D), 0.0D, 0.0D, 0.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/*  94 */     boolean bl = super.damage(world, source, amount);
/*  95 */     if (bl) {
/*  96 */       setDarkTicksRemaining(100);
/*     */     }
/*     */     
/*  99 */     return bl;
/*     */   }
/*     */   
/*     */   private void setDarkTicksRemaining(int ticks) {
/* 103 */     this.dataTracker.set(DARK_TICKS_REMAINING, Integer.valueOf(ticks));
/*     */   }
/*     */   
/*     */   public int getDarkTicksRemaining() {
/* 107 */     return ((Integer)this.dataTracker.get(DARK_TICKS_REMAINING)).intValue();
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<? extends LivingEntity> type, ServerWorldAccess world, SpawnReason reason, BlockPos pos, Random random) {
/* 111 */     return (pos.getY() <= world.getSeaLevel() - 33 && world.getBaseLightLevel(pos, 0) == 0 && world.getBlockState(pos).isOf(Blocks.WATER));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\GlowSquidEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */