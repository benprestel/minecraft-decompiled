/*    */ package net.minecraft.entity.boss.dragon.phase;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import net.minecraft.entity.boss.dragon.EnderDragonEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class ChargingPlayerPhase extends AbstractPhase {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private static final int DURATION = 10;
/*    */   @Nullable
/*    */   private Vec3d pathTarget;
/*    */   private int chargingTicks;
/*    */   
/*    */   public ChargingPlayerPhase(EnderDragonEntity enderDragonEntity) {
/* 18 */     super(enderDragonEntity);
/*    */   }
/*    */ 
/*    */   
/*    */   public void serverTick(ServerWorld world) {
/* 23 */     if (this.pathTarget == null) {
/* 24 */       LOGGER.warn("Aborting charge player as no target was set.");
/* 25 */       this.dragon.getPhaseManager().setPhase(PhaseType.HOLDING_PATTERN); return;
/* 26 */     }  if (this.chargingTicks > 0 && this.chargingTicks++ >= 10) {
/* 27 */       this.dragon.getPhaseManager().setPhase(PhaseType.HOLDING_PATTERN); return;
/*    */     } 
/* 29 */     double d = this.pathTarget.squaredDistanceTo(this.dragon.getX(), this.dragon.getY(), this.dragon.getZ());
/* 30 */     if (d < 100.0D || d > 22500.0D || this.dragon.horizontalCollision || this.dragon.verticalCollision) {
/* 31 */       this.chargingTicks++;
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void beginPhase() {
/* 38 */     this.pathTarget = null;
/* 39 */     this.chargingTicks = 0;
/*    */   }
/*    */   
/*    */   public void setPathTarget(Vec3d pathTarget) {
/* 43 */     this.pathTarget = pathTarget;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getMaxYAcceleration() {
/* 48 */     return 3.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public Vec3d getPathTarget() {
/* 54 */     return this.pathTarget;
/*    */   }
/*    */ 
/*    */   
/*    */   public PhaseType<ChargingPlayerPhase> getType() {
/* 59 */     return PhaseType.CHARGING_PLAYER;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\phase\ChargingPlayerPhase.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */