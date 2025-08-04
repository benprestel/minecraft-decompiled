/*     */ package net.minecraft.entity.boss.dragon.phase;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.boss.dragon.EnderDragonEntity;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.decoration.EndCrystalEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.gen.feature.EndPortalFeature;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class HoldingPatternPhase extends AbstractPhase {
/*     */   private static final TargetPredicate PLAYERS_IN_RANGE_PREDICATE = TargetPredicate.createAttackable().ignoreVisibility();
/*     */   @Nullable
/*     */   private Path path;
/*     */   @Nullable
/*     */   private Vec3d pathTarget;
/*     */   private boolean shouldFindNewPath;
/*     */   
/*     */   public HoldingPatternPhase(EnderDragonEntity enderDragonEntity) {
/*  26 */     super(enderDragonEntity);
/*     */   }
/*     */ 
/*     */   
/*     */   public PhaseType<HoldingPatternPhase> getType() {
/*  31 */     return PhaseType.HOLDING_PATTERN;
/*     */   }
/*     */ 
/*     */   
/*     */   public void serverTick(ServerWorld world) {
/*  36 */     double d = (this.pathTarget == null) ? 0.0D : this.pathTarget.squaredDistanceTo(this.dragon.getX(), this.dragon.getY(), this.dragon.getZ());
/*  37 */     if (d < 100.0D || d > 22500.0D || this.dragon.horizontalCollision || this.dragon.verticalCollision) {
/*  38 */       tickInRange(world);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void beginPhase() {
/*  44 */     this.path = null;
/*  45 */     this.pathTarget = null;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Vec3d getPathTarget() {
/*  51 */     return this.pathTarget;
/*     */   }
/*     */   
/*     */   private void tickInRange(ServerWorld world) {
/*  55 */     if (this.path != null && this.path.isFinished()) {
/*  56 */       double d; BlockPos blockPos = world.getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, EndPortalFeature.offsetOrigin(this.dragon.getFightOrigin()));
/*  57 */       int i = (this.dragon.getFight() == null) ? 0 : this.dragon.getFight().getAliveEndCrystals();
/*  58 */       if (this.dragon.getRandom().nextInt(i + 3) == 0) {
/*  59 */         this.dragon.getPhaseManager().setPhase(PhaseType.LANDING_APPROACH);
/*     */         
/*     */         return;
/*     */       } 
/*  63 */       PlayerEntity playerEntity = world.getClosestPlayer(PLAYERS_IN_RANGE_PREDICATE, (LivingEntity)this.dragon, blockPos.getX(), blockPos.getY(), blockPos.getZ());
/*     */       
/*  65 */       if (playerEntity != null) {
/*  66 */         d = blockPos.getSquaredDistance((Position)playerEntity.getPos()) / 512.0D;
/*     */       } else {
/*  68 */         d = 64.0D;
/*     */       } 
/*     */       
/*  71 */       if (playerEntity != null && (this.dragon.getRandom().nextInt((int)(d + 2.0D)) == 0 || this.dragon.getRandom().nextInt(i + 2) == 0)) {
/*  72 */         strafePlayer(playerEntity);
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/*  77 */     if (this.path == null || this.path.isFinished()) {
/*  78 */       int j = this.dragon.getNearestPathNodeIndex();
/*  79 */       int i = j;
/*  80 */       if (this.dragon.getRandom().nextInt(8) == 0) {
/*  81 */         this.shouldFindNewPath = !this.shouldFindNewPath;
/*  82 */         i += 6;
/*     */       } 
/*     */       
/*  85 */       if (this.shouldFindNewPath) {
/*  86 */         i++;
/*     */       } else {
/*  88 */         i--;
/*     */       } 
/*     */       
/*  91 */       if (this.dragon.getFight() == null || this.dragon.getFight().getAliveEndCrystals() < 0)
/*     */       
/*     */       { 
/*     */ 
/*     */ 
/*     */         
/*  97 */         i -= 12;
/*  98 */         i &= 0x7;
/*  99 */         i += 12; }
/*     */       else { i %= 12; if (i < 0)
/*     */           i += 12;  }
/* 102 */        this.path = this.dragon.findPath(j, i, null);
/* 103 */       if (this.path != null) {
/* 104 */         this.path.next();
/*     */       }
/*     */     } 
/*     */     
/* 108 */     followPath();
/*     */   }
/*     */   
/*     */   private void strafePlayer(PlayerEntity player) {
/* 112 */     this.dragon.getPhaseManager().setPhase(PhaseType.STRAFE_PLAYER);
/* 113 */     ((StrafePlayerPhase)this.dragon.getPhaseManager().<StrafePlayerPhase>create(PhaseType.STRAFE_PLAYER)).setTargetEntity((LivingEntity)player);
/*     */   }
/*     */   
/*     */   private void followPath() {
/* 117 */     if (this.path != null && !this.path.isFinished()) {
/* 118 */       double f; BlockPos blockPos = this.path.getCurrentNodePos();
/* 119 */       this.path.next();
/* 120 */       double d = blockPos.getX();
/* 121 */       double e = blockPos.getZ();
/*     */ 
/*     */       
/*     */       do {
/* 125 */         f = (blockPos.getY() + this.dragon.getRandom().nextFloat() * 20.0F);
/* 126 */       } while (f < blockPos.getY());
/*     */       
/* 128 */       this.pathTarget = new Vec3d(d, f, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void crystalDestroyed(EndCrystalEntity crystal, BlockPos pos, DamageSource source, @Nullable PlayerEntity player) {
/* 134 */     if (player != null && this.dragon.canTarget((LivingEntity)player))
/* 135 */       strafePlayer(player); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\phase\HoldingPatternPhase.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */