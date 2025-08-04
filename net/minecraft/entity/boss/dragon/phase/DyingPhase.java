/*    */ package net.minecraft.entity.boss.dragon.phase;
/*    */ import net.minecraft.entity.boss.dragon.EnderDragonEntity;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.gen.feature.EndPortalFeature;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class DyingPhase extends AbstractPhase {
/*    */   @Nullable
/*    */   private Vec3d target;
/*    */   
/*    */   public DyingPhase(EnderDragonEntity enderDragonEntity) {
/* 18 */     super(enderDragonEntity);
/*    */   }
/*    */   private int ticks;
/*    */   
/*    */   public void clientTick() {
/* 23 */     if (this.ticks++ % 10 == 0) {
/* 24 */       float f = (this.dragon.getRandom().nextFloat() - 0.5F) * 8.0F;
/* 25 */       float g = (this.dragon.getRandom().nextFloat() - 0.5F) * 4.0F;
/* 26 */       float h = (this.dragon.getRandom().nextFloat() - 0.5F) * 8.0F;
/* 27 */       this.dragon.getWorld().addParticleClient((ParticleEffect)ParticleTypes.EXPLOSION_EMITTER, this.dragon.getX() + f, this.dragon.getY() + 2.0D + g, this.dragon.getZ() + h, 0.0D, 0.0D, 0.0D);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void serverTick(ServerWorld world) {
/* 35 */     this.ticks++;
/* 36 */     if (this.target == null) {
/* 37 */       BlockPos blockPos = world.getTopPosition(Heightmap.Type.MOTION_BLOCKING, EndPortalFeature.offsetOrigin(this.dragon.getFightOrigin()));
/* 38 */       this.target = Vec3d.ofBottomCenter((Vec3i)blockPos);
/*    */     } 
/*    */     
/* 41 */     double d = this.target.squaredDistanceTo(this.dragon.getX(), this.dragon.getY(), this.dragon.getZ());
/* 42 */     if (d < 100.0D || d > 22500.0D || this.dragon.horizontalCollision || this.dragon.verticalCollision) {
/*    */ 
/*    */       
/* 45 */       this.dragon.setHealth(0.0F);
/*    */     } else {
/*    */       this.dragon.setHealth(1.0F);
/*    */     } 
/*    */   }
/*    */   public void beginPhase() {
/* 51 */     this.target = null;
/* 52 */     this.ticks = 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getMaxYAcceleration() {
/* 57 */     return 3.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public Vec3d getPathTarget() {
/* 63 */     return this.target;
/*    */   }
/*    */ 
/*    */   
/*    */   public PhaseType<DyingPhase> getType() {
/* 68 */     return PhaseType.DYING;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\phase\DyingPhase.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */