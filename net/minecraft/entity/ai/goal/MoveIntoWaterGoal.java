/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.registry.tag.FluidTags;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ public class MoveIntoWaterGoal extends Goal {
/*    */   private final PathAwareEntity mob;
/*    */   
/*    */   public MoveIntoWaterGoal(PathAwareEntity mob) {
/* 12 */     this.mob = mob;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 17 */     return (this.mob.isOnGround() && !this.mob.getWorld().getFluidState(this.mob.getBlockPos()).isIn(FluidTags.WATER));
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 22 */     BlockPos blockPos = null;
/*    */     
/* 24 */     Iterable<BlockPos> iterable = BlockPos.iterate(MathHelper.floor(this.mob.getX() - 2.0D), MathHelper.floor(this.mob.getY() - 2.0D), MathHelper.floor(this.mob.getZ() - 2.0D), MathHelper.floor(this.mob.getX() + 2.0D), this.mob.getBlockY(), MathHelper.floor(this.mob.getZ() + 2.0D)); for (BlockPos blockPos2 : iterable) {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 32 */       if (this.mob.getWorld().getFluidState(blockPos2).isIn(FluidTags.WATER)) {
/* 33 */         blockPos = blockPos2;
/*    */         
/*    */         break;
/*    */       } 
/*    */     } 
/* 38 */     if (blockPos != null)
/* 39 */       this.mob.getMoveControl().moveTo(blockPos.getX(), blockPos.getY(), blockPos.getZ(), 1.0D); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\MoveIntoWaterGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */