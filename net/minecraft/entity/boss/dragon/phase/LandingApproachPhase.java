/*    */ package net.minecraft.entity.boss.dragon.phase;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.TargetPredicate;
/*    */ import net.minecraft.entity.ai.pathing.Path;
/*    */ import net.minecraft.entity.ai.pathing.PathNode;
/*    */ import net.minecraft.entity.boss.dragon.EnderDragonEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.gen.feature.EndPortalFeature;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class LandingApproachPhase extends AbstractPhase {
/*    */   private static final TargetPredicate PLAYERS_IN_RANGE_PREDICATE = TargetPredicate.createAttackable().ignoreVisibility();
/*    */   @Nullable
/*    */   private Path path;
/*    */   @Nullable
/*    */   private Vec3d pathTarget;
/*    */   
/*    */   public LandingApproachPhase(EnderDragonEntity enderDragonEntity) {
/* 24 */     super(enderDragonEntity);
/*    */   }
/*    */ 
/*    */   
/*    */   public PhaseType<LandingApproachPhase> getType() {
/* 29 */     return PhaseType.LANDING_APPROACH;
/*    */   }
/*    */ 
/*    */   
/*    */   public void beginPhase() {
/* 34 */     this.path = null;
/* 35 */     this.pathTarget = null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void serverTick(ServerWorld world) {
/* 40 */     double d = (this.pathTarget == null) ? 0.0D : this.pathTarget.squaredDistanceTo(this.dragon.getX(), this.dragon.getY(), this.dragon.getZ());
/* 41 */     if (d < 100.0D || d > 22500.0D || this.dragon.horizontalCollision || this.dragon.verticalCollision) {
/* 42 */       updatePath(world);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public Vec3d getPathTarget() {
/* 49 */     return this.pathTarget;
/*    */   }
/*    */   
/*    */   private void updatePath(ServerWorld world) {
/* 53 */     if (this.path == null || this.path.isFinished()) {
/* 54 */       int j, i = this.dragon.getNearestPathNodeIndex();
/* 55 */       BlockPos blockPos = world.getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, EndPortalFeature.offsetOrigin(this.dragon.getFightOrigin()));
/* 56 */       PlayerEntity playerEntity = world.getClosestPlayer(PLAYERS_IN_RANGE_PREDICATE, (LivingEntity)this.dragon, blockPos.getX(), blockPos.getY(), blockPos.getZ());
/*    */       
/* 58 */       if (playerEntity != null) {
/* 59 */         Vec3d vec3d = (new Vec3d(playerEntity.getX(), 0.0D, playerEntity.getZ())).normalize();
/* 60 */         j = this.dragon.getNearestPathNodeIndex(-vec3d.x * 40.0D, 105.0D, -vec3d.z * 40.0D);
/*    */       } else {
/* 62 */         j = this.dragon.getNearestPathNodeIndex(40.0D, blockPos.getY(), 0.0D);
/*    */       } 
/*    */       
/* 65 */       PathNode pathNode = new PathNode(blockPos.getX(), blockPos.getY(), blockPos.getZ());
/* 66 */       this.path = this.dragon.findPath(i, j, pathNode);
/* 67 */       if (this.path != null) {
/* 68 */         this.path.next();
/*    */       }
/*    */     } 
/*    */     
/* 72 */     followPath();
/* 73 */     if (this.path != null && this.path.isFinished()) {
/* 74 */       this.dragon.getPhaseManager().setPhase(PhaseType.LANDING);
/*    */     }
/*    */   }
/*    */   
/*    */   private void followPath() {
/* 79 */     if (this.path != null && !this.path.isFinished()) {
/* 80 */       double f; BlockPos blockPos = this.path.getCurrentNodePos();
/* 81 */       this.path.next();
/* 82 */       double d = blockPos.getX();
/* 83 */       double e = blockPos.getZ();
/*    */ 
/*    */       
/*    */       do {
/* 87 */         f = (blockPos.getY() + this.dragon.getRandom().nextFloat() * 20.0F);
/* 88 */       } while (f < blockPos.getY());
/*    */       
/* 90 */       this.pathTarget = new Vec3d(d, f, e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\phase\LandingApproachPhase.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */