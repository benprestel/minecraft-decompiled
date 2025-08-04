/*    */ package net.minecraft.entity.ai.brain;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ 
/*    */ public class BlockPosLookTarget implements LookTarget {
/*    */   private final BlockPos blockPos;
/*    */   
/*    */   public BlockPosLookTarget(BlockPos blockPos) {
/* 12 */     this.blockPos = blockPos.toImmutable();
/* 13 */     this.pos = Vec3d.ofCenter((Vec3i)blockPos);
/*    */   }
/*    */   private final Vec3d pos;
/*    */   public BlockPosLookTarget(Vec3d pos) {
/* 17 */     this.blockPos = BlockPos.ofFloored((Position)pos);
/* 18 */     this.pos = pos;
/*    */   }
/*    */ 
/*    */   
/*    */   public Vec3d getPos() {
/* 23 */     return this.pos;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockPos getBlockPos() {
/* 28 */     return this.blockPos;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isSeenBy(LivingEntity entity) {
/* 33 */     return true;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 37 */     return "BlockPosTracker{blockPos=" + String.valueOf(this.blockPos) + ", centerPosition=" + String.valueOf(this.pos) + "}";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\BlockPosLookTarget.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */