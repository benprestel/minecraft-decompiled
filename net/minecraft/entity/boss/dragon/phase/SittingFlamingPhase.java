/*     */ package net.minecraft.entity.boss.dragon.phase;
/*     */ 
/*     */ import net.minecraft.entity.AreaEffectCloudEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.boss.dragon.EnderDragonEntity;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SittingFlamingPhase extends AbstractSittingPhase {
/*     */   private static final int DURATION = 200;
/*     */   private static final int MAX_TIMES_RUN = 4;
/*     */   private static final int DRAGON_BREATH_MAX_TICK = 10;
/*     */   
/*     */   public SittingFlamingPhase(EnderDragonEntity enderDragonEntity) {
/*  24 */     super(enderDragonEntity);
/*     */   }
/*     */   private int ticks; private int timesRun; @Nullable
/*     */   private AreaEffectCloudEntity dragonBreathEntity;
/*     */   public void clientTick() {
/*  29 */     this.ticks++;
/*  30 */     if (this.ticks % 2 == 0 && this.ticks < 10) {
/*  31 */       Vec3d vec3d = this.dragon.getRotationVectorFromPhase(1.0F).normalize();
/*  32 */       vec3d.rotateY(-0.7853982F);
/*  33 */       double d = this.dragon.head.getX();
/*  34 */       double e = this.dragon.head.getBodyY(0.5D);
/*  35 */       double f = this.dragon.head.getZ();
/*     */       
/*  37 */       for (int i = 0; i < 8; i++) {
/*  38 */         double g = d + this.dragon.getRandom().nextGaussian() / 2.0D;
/*  39 */         double h = e + this.dragon.getRandom().nextGaussian() / 2.0D;
/*  40 */         double j = f + this.dragon.getRandom().nextGaussian() / 2.0D;
/*     */         
/*  42 */         for (int k = 0; k < 6; k++) {
/*  43 */           this.dragon.getWorld().addParticleClient((ParticleEffect)ParticleTypes.DRAGON_BREATH, g, h, j, -vec3d.x * 0.07999999821186066D * k, -vec3d.y * 0.6000000238418579D, -vec3d.z * 0.07999999821186066D * k);
/*     */         }
/*     */         
/*  46 */         vec3d.rotateY(0.19634955F);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void serverTick(ServerWorld world) {
/*  53 */     this.ticks++;
/*  54 */     if (this.ticks >= 200) {
/*  55 */       if (this.timesRun >= 4) {
/*  56 */         this.dragon.getPhaseManager().setPhase(PhaseType.TAKEOFF);
/*     */       } else {
/*  58 */         this.dragon.getPhaseManager().setPhase(PhaseType.SITTING_SCANNING);
/*     */       } 
/*  60 */     } else if (this.ticks == 10) {
/*  61 */       Vec3d vec3d = (new Vec3d(this.dragon.head.getX() - this.dragon.getX(), 0.0D, this.dragon.head.getZ() - this.dragon.getZ())).normalize();
/*  62 */       float f = 5.0F;
/*  63 */       double d = this.dragon.head.getX() + vec3d.x * 5.0D / 2.0D;
/*  64 */       double e = this.dragon.head.getZ() + vec3d.z * 5.0D / 2.0D;
/*  65 */       double g = this.dragon.head.getBodyY(0.5D);
/*  66 */       double h = g;
/*  67 */       BlockPos.Mutable mutable = new BlockPos.Mutable(d, h, e);
/*     */       
/*  69 */       while (world.isAir((BlockPos)mutable)) {
/*  70 */         h--; if (h < 0.0D) {
/*  71 */           h = g;
/*     */           
/*     */           break;
/*     */         } 
/*  75 */         mutable.set(d, h, e);
/*     */       } 
/*     */       
/*  78 */       h = (MathHelper.floor(h) + 1);
/*  79 */       this.dragonBreathEntity = new AreaEffectCloudEntity((World)world, d, h, e);
/*  80 */       this.dragonBreathEntity.setOwner((LivingEntity)this.dragon);
/*  81 */       this.dragonBreathEntity.setRadius(5.0F);
/*  82 */       this.dragonBreathEntity.setDuration(200);
/*  83 */       this.dragonBreathEntity.setParticleType((ParticleEffect)ParticleTypes.DRAGON_BREATH);
/*  84 */       this.dragonBreathEntity.setPotionDurationScale(0.25F);
/*  85 */       this.dragonBreathEntity.addEffect(new StatusEffectInstance(StatusEffects.INSTANT_DAMAGE));
/*  86 */       world.spawnEntity((Entity)this.dragonBreathEntity);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void beginPhase() {
/*  92 */     this.ticks = 0;
/*  93 */     this.timesRun++;
/*     */   }
/*     */ 
/*     */   
/*     */   public void endPhase() {
/*  98 */     if (this.dragonBreathEntity != null) {
/*  99 */       this.dragonBreathEntity.discard();
/* 100 */       this.dragonBreathEntity = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public PhaseType<SittingFlamingPhase> getType() {
/* 106 */     return PhaseType.SITTING_FLAMING;
/*     */   }
/*     */   
/*     */   public void reset() {
/* 110 */     this.timesRun = 0;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\phase\SittingFlamingPhase.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */