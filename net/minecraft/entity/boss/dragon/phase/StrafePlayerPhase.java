/*     */ package net.minecraft.entity.boss.dragon.phase;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.ai.pathing.PathNode;
/*     */ import net.minecraft.entity.boss.dragon.EnderDragonEntity;
/*     */ import net.minecraft.entity.projectile.DragonFireballEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class StrafePlayerPhase extends AbstractPhase {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int MINIMUM_TARGET_SPOT_AMOUNT = 5;
/*     */   private int seenTargetTimes;
/*     */   @Nullable
/*     */   private Path path;
/*     */   @Nullable
/*     */   private Vec3d pathTarget;
/*     */   @Nullable
/*     */   private LivingEntity target;
/*     */   private boolean shouldFindNewPath;
/*     */   
/*     */   public StrafePlayerPhase(EnderDragonEntity enderDragonEntity) {
/*  30 */     super(enderDragonEntity);
/*     */   }
/*     */ 
/*     */   
/*     */   public void serverTick(ServerWorld world) {
/*  35 */     if (this.target == null) {
/*  36 */       LOGGER.warn("Skipping player strafe phase because no player was found");
/*  37 */       this.dragon.getPhaseManager().setPhase(PhaseType.HOLDING_PATTERN); return;
/*     */     } 
/*  39 */     if (this.path != null && this.path.isFinished()) {
/*  40 */       double d1 = this.target.getX();
/*  41 */       double d2 = this.target.getZ();
/*  42 */       double f = d1 - this.dragon.getX();
/*  43 */       double g = d2 - this.dragon.getZ();
/*  44 */       double h = Math.sqrt(f * f + g * g);
/*  45 */       double i = Math.min(0.4000000059604645D + h / 80.0D - 1.0D, 10.0D);
/*  46 */       this.pathTarget = new Vec3d(d1, this.target.getY() + i, d2);
/*     */     } 
/*     */     
/*  49 */     double d = (this.pathTarget == null) ? 0.0D : this.pathTarget.squaredDistanceTo(this.dragon.getX(), this.dragon.getY(), this.dragon.getZ());
/*  50 */     if (d < 100.0D || d > 22500.0D) {
/*  51 */       updatePath();
/*     */     }
/*     */     
/*  54 */     double e = 64.0D;
/*  55 */     if (this.target.squaredDistanceTo((Entity)this.dragon) < 4096.0D) {
/*  56 */       if (this.dragon.canSee((Entity)this.target)) {
/*  57 */         this.seenTargetTimes++;
/*  58 */         Vec3d vec3d = (new Vec3d(this.target.getX() - this.dragon.getX(), 0.0D, this.target.getZ() - this.dragon.getZ())).normalize();
/*     */         
/*  60 */         Vec3d vec3d2 = (new Vec3d(MathHelper.sin(this.dragon.getYaw() * 0.017453292F), 0.0D, -MathHelper.cos(this.dragon.getYaw() * 0.017453292F))).normalize();
/*     */ 
/*     */         
/*  63 */         float j = (float)vec3d2.dotProduct(vec3d);
/*  64 */         float k = (float)(Math.acos(j) * 57.2957763671875D);
/*  65 */         k += 0.5F;
/*  66 */         if (this.seenTargetTimes >= 5 && k >= 0.0F && k < 10.0F) {
/*  67 */           double h = 1.0D;
/*  68 */           Vec3d vec3d3 = this.dragon.getRotationVec(1.0F);
/*  69 */           double l = this.dragon.head.getX() - vec3d3.x * 1.0D;
/*  70 */           double m = this.dragon.head.getBodyY(0.5D) + 0.5D;
/*  71 */           double n = this.dragon.head.getZ() - vec3d3.z * 1.0D;
/*  72 */           double o = this.target.getX() - l;
/*  73 */           double p = this.target.getBodyY(0.5D) - m;
/*  74 */           double q = this.target.getZ() - n;
/*  75 */           Vec3d vec3d4 = new Vec3d(o, p, q);
/*  76 */           if (!this.dragon.isSilent()) {
/*  77 */             world.syncWorldEvent(null, 1017, this.dragon.getBlockPos(), 0);
/*     */           }
/*     */           
/*  80 */           DragonFireballEntity dragonFireballEntity = new DragonFireballEntity((World)world, (LivingEntity)this.dragon, vec3d4.normalize());
/*  81 */           dragonFireballEntity.refreshPositionAndAngles(l, m, n, 0.0F, 0.0F);
/*  82 */           world.spawnEntity((Entity)dragonFireballEntity);
/*  83 */           this.seenTargetTimes = 0;
/*  84 */           if (this.path != null) {
/*  85 */             while (!this.path.isFinished()) {
/*  86 */               this.path.next();
/*     */             }
/*     */           }
/*     */           
/*  90 */           this.dragon.getPhaseManager().setPhase(PhaseType.HOLDING_PATTERN);
/*     */         } 
/*  92 */       } else if (this.seenTargetTimes > 0) {
/*  93 */         this.seenTargetTimes--;
/*     */       } 
/*  95 */     } else if (this.seenTargetTimes > 0) {
/*  96 */       this.seenTargetTimes--;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void updatePath() {
/* 102 */     if (this.path == null || this.path.isFinished()) {
/* 103 */       int i = this.dragon.getNearestPathNodeIndex();
/* 104 */       int j = i;
/* 105 */       if (this.dragon.getRandom().nextInt(8) == 0) {
/* 106 */         this.shouldFindNewPath = !this.shouldFindNewPath;
/* 107 */         j += 6;
/*     */       } 
/*     */       
/* 110 */       if (this.shouldFindNewPath) {
/* 111 */         j++;
/*     */       } else {
/* 113 */         j--;
/*     */       } 
/*     */       
/* 116 */       if (this.dragon.getFight() == null || this.dragon.getFight().getAliveEndCrystals() <= 0)
/*     */       
/*     */       { 
/*     */ 
/*     */ 
/*     */         
/* 122 */         j -= 12;
/* 123 */         j &= 0x7;
/* 124 */         j += 12; }
/*     */       else { j %= 12; if (j < 0)
/*     */           j += 12;  }
/* 127 */        this.path = this.dragon.findPath(i, j, null);
/* 128 */       if (this.path != null) {
/* 129 */         this.path.next();
/*     */       }
/*     */     } 
/*     */     
/* 133 */     followPath();
/*     */   }
/*     */   
/*     */   private void followPath() {
/* 137 */     if (this.path != null && !this.path.isFinished()) {
/* 138 */       double f; BlockPos blockPos = this.path.getCurrentNodePos();
/* 139 */       this.path.next();
/* 140 */       double d = blockPos.getX();
/* 141 */       double e = blockPos.getZ();
/*     */ 
/*     */       
/*     */       do {
/* 145 */         f = (blockPos.getY() + this.dragon.getRandom().nextFloat() * 20.0F);
/* 146 */       } while (f < blockPos.getY());
/*     */       
/* 148 */       this.pathTarget = new Vec3d(d, f, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void beginPhase() {
/* 154 */     this.seenTargetTimes = 0;
/* 155 */     this.pathTarget = null;
/* 156 */     this.path = null;
/* 157 */     this.target = null;
/*     */   }
/*     */   
/*     */   public void setTargetEntity(LivingEntity targetEntity) {
/* 161 */     this.target = targetEntity;
/* 162 */     int i = this.dragon.getNearestPathNodeIndex();
/* 163 */     int j = this.dragon.getNearestPathNodeIndex(this.target.getX(), this.target.getY(), this.target.getZ());
/* 164 */     int k = this.target.getBlockX();
/* 165 */     int l = this.target.getBlockZ();
/* 166 */     double d = k - this.dragon.getX();
/* 167 */     double e = l - this.dragon.getZ();
/* 168 */     double f = Math.sqrt(d * d + e * e);
/* 169 */     double g = Math.min(0.4000000059604645D + f / 80.0D - 1.0D, 10.0D);
/* 170 */     int m = MathHelper.floor(this.target.getY() + g);
/* 171 */     PathNode pathNode = new PathNode(k, m, l);
/* 172 */     this.path = this.dragon.findPath(i, j, pathNode);
/* 173 */     if (this.path != null) {
/* 174 */       this.path.next();
/* 175 */       followPath();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Vec3d getPathTarget() {
/* 182 */     return this.pathTarget;
/*     */   }
/*     */ 
/*     */   
/*     */   public PhaseType<StrafePlayerPhase> getType() {
/* 187 */     return PhaseType.STRAFE_PLAYER;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\phase\StrafePlayerPhase.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */