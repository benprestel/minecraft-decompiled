/*    */ package net.minecraft.entity.boss.dragon.phase;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.TargetPredicate;
/*    */ import net.minecraft.entity.boss.dragon.EnderDragonEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ 
/*    */ public class SittingScanningPhase
/*    */   extends AbstractSittingPhase
/*    */ {
/*    */   private static final int DURATION = 100;
/*    */   private static final int MAX_HEIGHT_CLOSE_PLAYER_RANGE = 10;
/*    */   private static final int MAX_HORIZONTAL_CLOSE_PLAYER_RANGE = 20;
/*    */   
/*    */   public SittingScanningPhase(EnderDragonEntity enderDragonEntity) {
/* 20 */     super(enderDragonEntity);
/*    */ 
/*    */     
/* 23 */     this.CLOSE_PLAYER_PREDICATE = TargetPredicate.createAttackable().setBaseMaxDistance(20.0D).setPredicate((player, world) -> (Math.abs(player.getY() - enderDragonEntity.getY()) <= 10.0D));
/*    */   }
/*    */   private static final int MAX_PLAYER_RANGE = 150; private static final TargetPredicate PLAYER_WITHIN_RANGE_PREDICATE = TargetPredicate.createAttackable().setBaseMaxDistance(150.0D); private final TargetPredicate CLOSE_PLAYER_PREDICATE; private int ticks;
/*    */   
/*    */   public void serverTick(ServerWorld world) {
/* 28 */     this.ticks++;
/* 29 */     PlayerEntity playerEntity = world.getClosestPlayer(this.CLOSE_PLAYER_PREDICATE, (LivingEntity)this.dragon, this.dragon.getX(), this.dragon.getY(), this.dragon.getZ());
/* 30 */     if (playerEntity != null) {
/* 31 */       if (this.ticks > 25) {
/* 32 */         this.dragon.getPhaseManager().setPhase(PhaseType.SITTING_ATTACKING);
/*    */       } else {
/* 34 */         Vec3d vec3d = (new Vec3d(playerEntity.getX() - this.dragon.getX(), 0.0D, playerEntity.getZ() - this.dragon.getZ())).normalize();
/*    */         
/* 36 */         Vec3d vec3d2 = (new Vec3d(MathHelper.sin(this.dragon.getYaw() * 0.017453292F), 0.0D, -MathHelper.cos(this.dragon.getYaw() * 0.017453292F))).normalize();
/*    */ 
/*    */         
/* 39 */         float f = (float)vec3d2.dotProduct(vec3d);
/* 40 */         float g = (float)(Math.acos(f) * 57.2957763671875D) + 0.5F;
/* 41 */         if (g < 0.0F || g > 10.0F) {
/* 42 */           double d = playerEntity.getX() - this.dragon.head.getX();
/* 43 */           double e = playerEntity.getZ() - this.dragon.head.getZ();
/* 44 */           double h = MathHelper.clamp(MathHelper.wrapDegrees(180.0D - MathHelper.atan2(d, e) * 57.2957763671875D - this.dragon.getYaw()), -100.0D, 100.0D);
/* 45 */           this.dragon.yawAcceleration *= 0.8F;
/* 46 */           float i = (float)Math.sqrt(d * d + e * e) + 1.0F;
/* 47 */           float j = i;
/* 48 */           if (i > 40.0F) {
/* 49 */             i = 40.0F;
/*    */           }
/*    */           
/* 52 */           this.dragon.yawAcceleration += (float)h * 0.7F / i / j;
/* 53 */           this.dragon.setYaw(this.dragon.getYaw() + this.dragon.yawAcceleration);
/*    */         } 
/*    */       } 
/* 56 */     } else if (this.ticks >= 100) {
/* 57 */       playerEntity = world.getClosestPlayer(PLAYER_WITHIN_RANGE_PREDICATE, (LivingEntity)this.dragon, this.dragon.getX(), this.dragon.getY(), this.dragon.getZ());
/* 58 */       this.dragon.getPhaseManager().setPhase(PhaseType.TAKEOFF);
/* 59 */       if (playerEntity != null) {
/* 60 */         this.dragon.getPhaseManager().setPhase(PhaseType.CHARGING_PLAYER);
/* 61 */         ((ChargingPlayerPhase)this.dragon.getPhaseManager().<ChargingPlayerPhase>create(PhaseType.CHARGING_PLAYER)).setPathTarget(new Vec3d(playerEntity.getX(), playerEntity.getY(), playerEntity.getZ()));
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void beginPhase() {
/* 68 */     this.ticks = 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public PhaseType<SittingScanningPhase> getType() {
/* 73 */     return PhaseType.SITTING_SCANNING;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\phase\SittingScanningPhase.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */