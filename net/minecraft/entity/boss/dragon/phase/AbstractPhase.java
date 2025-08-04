/*    */ package net.minecraft.entity.boss.dragon.phase;
/*    */ 
/*    */ import net.minecraft.entity.boss.dragon.EnderDragonEntity;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.entity.decoration.EndCrystalEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public abstract class AbstractPhase implements Phase {
/*    */   protected final EnderDragonEntity dragon;
/*    */   
/*    */   public AbstractPhase(EnderDragonEntity dragon) {
/* 16 */     this.dragon = dragon;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isSittingOrHovering() {
/* 21 */     return false;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void clientTick() {}
/*    */ 
/*    */ 
/*    */   
/*    */   public void serverTick(ServerWorld world) {}
/*    */ 
/*    */ 
/*    */   
/*    */   public void crystalDestroyed(EndCrystalEntity crystal, BlockPos pos, DamageSource source, @Nullable PlayerEntity player) {}
/*    */ 
/*    */ 
/*    */   
/*    */   public void beginPhase() {}
/*    */ 
/*    */ 
/*    */   
/*    */   public void endPhase() {}
/*    */ 
/*    */   
/*    */   public float getMaxYAcceleration() {
/* 46 */     return 0.6F;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public Vec3d getPathTarget() {
/* 52 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public float modifyDamageTaken(DamageSource damageSource, float damage) {
/* 57 */     return damage;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getYawAcceleration() {
/* 62 */     float f = (float)this.dragon.getVelocity().horizontalLength() + 1.0F;
/* 63 */     float g = Math.min(f, 40.0F);
/* 64 */     return 0.7F / g / f;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\phase\AbstractPhase.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */