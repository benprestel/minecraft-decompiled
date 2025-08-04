/*    */ package net.minecraft.entity.ai.brain;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public class WalkTarget
/*    */ {
/*    */   private final LookTarget lookTarget;
/*    */   
/*    */   public WalkTarget(BlockPos pos, float speed, int completionRange) {
/* 13 */     this(new BlockPosLookTarget(pos), speed, completionRange);
/*    */   }
/*    */   private final float speed; private final int completionRange;
/*    */   public WalkTarget(Vec3d pos, float speed, int completionRange) {
/* 17 */     this(new BlockPosLookTarget(BlockPos.ofFloored((Position)pos)), speed, completionRange);
/*    */   }
/*    */   
/*    */   public WalkTarget(Entity entity, float speed, int completionRange) {
/* 21 */     this(new EntityLookTarget(entity, false), speed, completionRange);
/*    */   }
/*    */   
/*    */   public WalkTarget(LookTarget lookTarget, float speed, int completionRange) {
/* 25 */     this.lookTarget = lookTarget;
/* 26 */     this.speed = speed;
/* 27 */     this.completionRange = completionRange;
/*    */   }
/*    */   
/*    */   public LookTarget getLookTarget() {
/* 31 */     return this.lookTarget;
/*    */   }
/*    */   
/*    */   public float getSpeed() {
/* 35 */     return this.speed;
/*    */   }
/*    */   
/*    */   public int getCompletionRange() {
/* 39 */     return this.completionRange;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\WalkTarget.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */