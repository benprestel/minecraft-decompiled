/*    */ package net.minecraft.entity.boss.dragon.phase;
/*    */ 
/*    */ import net.minecraft.entity.boss.dragon.EnderDragonEntity;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.gen.feature.EndPortalFeature;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class LandingPhase
/*    */   extends AbstractPhase {
/*    */   public LandingPhase(EnderDragonEntity enderDragonEntity) {
/* 17 */     super(enderDragonEntity);
/*    */   }
/*    */   @Nullable
/*    */   private Vec3d target;
/*    */   public void clientTick() {
/* 22 */     Vec3d vec3d = this.dragon.getRotationVectorFromPhase(1.0F).normalize();
/* 23 */     vec3d.rotateY(-0.7853982F);
/* 24 */     double d = this.dragon.head.getX();
/* 25 */     double e = this.dragon.head.getBodyY(0.5D);
/* 26 */     double f = this.dragon.head.getZ();
/*    */     
/* 28 */     for (int i = 0; i < 8; i++) {
/* 29 */       Random random = this.dragon.getRandom();
/* 30 */       double g = d + random.nextGaussian() / 2.0D;
/* 31 */       double h = e + random.nextGaussian() / 2.0D;
/* 32 */       double j = f + random.nextGaussian() / 2.0D;
/* 33 */       Vec3d vec3d2 = this.dragon.getVelocity();
/* 34 */       this.dragon.getWorld().addParticleClient((ParticleEffect)ParticleTypes.DRAGON_BREATH, g, h, j, -vec3d.x * 0.07999999821186066D + vec3d2.x, -vec3d.y * 0.30000001192092896D + vec3d2.y, -vec3d.z * 0.07999999821186066D + vec3d2.z);
/*    */ 
/*    */       
/* 37 */       vec3d.rotateY(0.19634955F);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void serverTick(ServerWorld world) {
/* 43 */     if (this.target == null) {
/* 44 */       this.target = Vec3d.ofBottomCenter((Vec3i)world.getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, EndPortalFeature.offsetOrigin(this.dragon.getFightOrigin())));
/*    */     }
/*    */ 
/*    */ 
/*    */     
/* 49 */     if (this.target.squaredDistanceTo(this.dragon.getX(), this.dragon.getY(), this.dragon.getZ()) < 1.0D) {
/* 50 */       ((SittingFlamingPhase)this.dragon.getPhaseManager().<SittingFlamingPhase>create(PhaseType.SITTING_FLAMING)).reset();
/* 51 */       this.dragon.getPhaseManager().setPhase(PhaseType.SITTING_SCANNING);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public float getMaxYAcceleration() {
/* 57 */     return 1.5F;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getYawAcceleration() {
/* 62 */     float f = (float)this.dragon.getVelocity().horizontalLength() + 1.0F;
/* 63 */     float g = Math.min(f, 40.0F);
/* 64 */     return g / f;
/*    */   }
/*    */ 
/*    */   
/*    */   public void beginPhase() {
/* 69 */     this.target = null;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public Vec3d getPathTarget() {
/* 75 */     return this.target;
/*    */   }
/*    */ 
/*    */   
/*    */   public PhaseType<LandingPhase> getType() {
/* 80 */     return PhaseType.LANDING;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\phase\LandingPhase.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */