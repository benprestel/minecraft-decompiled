/*    */ package net.minecraft.entity.boss.dragon.phase;
/*    */ 
/*    */ import net.minecraft.entity.ai.pathing.Path;
/*    */ import net.minecraft.entity.boss.dragon.EnderDragonEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.gen.feature.EndPortalFeature;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class TakeoffPhase extends AbstractPhase {
/*    */   private boolean shouldFindNewPath;
/*    */   @Nullable
/*    */   private Path path;
/*    */   @Nullable
/*    */   private Vec3d pathTarget;
/*    */   
/*    */   public TakeoffPhase(EnderDragonEntity enderDragonEntity) {
/* 21 */     super(enderDragonEntity);
/*    */   }
/*    */ 
/*    */   
/*    */   public void serverTick(ServerWorld world) {
/* 26 */     if (this.shouldFindNewPath || this.path == null) {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 32 */       this.shouldFindNewPath = false;
/* 33 */       updatePath();
/*    */     } else {
/*    */       BlockPos blockPos = world.getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, EndPortalFeature.offsetOrigin(this.dragon.getFightOrigin()));
/*    */       if (!blockPos.isWithinDistance((Position)this.dragon.getPos(), 10.0D))
/*    */         this.dragon.getPhaseManager().setPhase(PhaseType.HOLDING_PATTERN); 
/*    */     }  } public void beginPhase() {
/* 39 */     this.shouldFindNewPath = true;
/* 40 */     this.path = null;
/* 41 */     this.pathTarget = null;
/*    */   }
/*    */   
/*    */   private void updatePath() {
/* 45 */     int i = this.dragon.getNearestPathNodeIndex();
/* 46 */     Vec3d vec3d = this.dragon.getRotationVectorFromPhase(1.0F);
/* 47 */     int j = this.dragon.getNearestPathNodeIndex(-vec3d.x * 40.0D, 105.0D, -vec3d.z * 40.0D);
/* 48 */     if (this.dragon.getFight() == null || this.dragon.getFight().getAliveEndCrystals() <= 0)
/*    */     
/*    */     { 
/*    */ 
/*    */ 
/*    */       
/* 54 */       j -= 12;
/* 55 */       j &= 0x7;
/* 56 */       j += 12; }
/*    */     else { j %= 12; if (j < 0)
/*    */         j += 12;  }
/* 59 */      this.path = this.dragon.findPath(i, j, null);
/* 60 */     followPath();
/*    */   }
/*    */   
/*    */   private void followPath() {
/* 64 */     if (this.path != null) {
/* 65 */       this.path.next();
/* 66 */       if (!this.path.isFinished()) {
/* 67 */         double d; BlockPos blockPos = this.path.getCurrentNodePos();
/* 68 */         this.path.next();
/*    */ 
/*    */         
/*    */         do {
/* 72 */           d = (blockPos.getY() + this.dragon.getRandom().nextFloat() * 20.0F);
/* 73 */         } while (d < blockPos.getY());
/*    */         
/* 75 */         this.pathTarget = new Vec3d(blockPos.getX(), d, blockPos.getZ());
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public Vec3d getPathTarget() {
/* 83 */     return this.pathTarget;
/*    */   }
/*    */ 
/*    */   
/*    */   public PhaseType<TakeoffPhase> getType() {
/* 88 */     return PhaseType.TAKEOFF;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\phase\TakeoffPhase.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */