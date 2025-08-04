/*    */ package net.minecraft.entity.boss.dragon.phase;
/*    */ 
/*    */ import net.minecraft.entity.boss.dragon.EnderDragonEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class HoverPhase extends AbstractPhase {
/*    */   @Nullable
/*    */   private Vec3d target;
/*    */   
/*    */   public HoverPhase(EnderDragonEntity enderDragonEntity) {
/* 13 */     super(enderDragonEntity);
/*    */   }
/*    */ 
/*    */   
/*    */   public void serverTick(ServerWorld world) {
/* 18 */     if (this.target == null) {
/* 19 */       this.target = this.dragon.getPos();
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isSittingOrHovering() {
/* 25 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void beginPhase() {
/* 30 */     this.target = null;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getMaxYAcceleration() {
/* 35 */     return 1.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public Vec3d getPathTarget() {
/* 41 */     return this.target;
/*    */   }
/*    */ 
/*    */   
/*    */   public PhaseType<HoverPhase> getType() {
/* 46 */     return PhaseType.HOVER;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\phase\HoverPhase.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */