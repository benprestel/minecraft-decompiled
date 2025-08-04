/*    */ package net.minecraft.util.hit;
/*    */ 
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public class BlockHitResult extends HitResult {
/*    */   private final Direction side;
/*    */   private final BlockPos blockPos;
/*    */   private final boolean missed;
/*    */   private final boolean insideBlock;
/*    */   private final boolean againstWorldBorder;
/*    */   
/*    */   public static BlockHitResult createMissed(Vec3d pos, Direction side, BlockPos blockPos) {
/* 15 */     return new BlockHitResult(true, pos, side, blockPos, false, false);
/*    */   }
/*    */   
/*    */   public BlockHitResult(Vec3d pos, Direction side, BlockPos blockPos, boolean insideBlock) {
/* 19 */     this(false, pos, side, blockPos, insideBlock, false);
/*    */   }
/*    */   
/*    */   public BlockHitResult(Vec3d pos, Direction side, BlockPos blockPos, boolean insideBlock, boolean againstWorldBorder) {
/* 23 */     this(false, pos, side, blockPos, insideBlock, againstWorldBorder);
/*    */   }
/*    */   
/*    */   private BlockHitResult(boolean missed, Vec3d pos, Direction side, BlockPos blockPos, boolean insideBlock, boolean againstWorldBorder) {
/* 27 */     super(pos);
/* 28 */     this.missed = missed;
/* 29 */     this.side = side;
/* 30 */     this.blockPos = blockPos;
/* 31 */     this.insideBlock = insideBlock;
/* 32 */     this.againstWorldBorder = againstWorldBorder;
/*    */   }
/*    */   
/*    */   public BlockHitResult withSide(Direction side) {
/* 36 */     return new BlockHitResult(this.missed, this.pos, side, this.blockPos, this.insideBlock, this.againstWorldBorder);
/*    */   }
/*    */   
/*    */   public BlockHitResult withBlockPos(BlockPos blockPos) {
/* 40 */     return new BlockHitResult(this.missed, this.pos, this.side, blockPos, this.insideBlock, this.againstWorldBorder);
/*    */   }
/*    */   
/*    */   public BlockHitResult againstWorldBorder() {
/* 44 */     return new BlockHitResult(this.missed, this.pos, this.side, this.blockPos, this.insideBlock, true);
/*    */   }
/*    */   
/*    */   public BlockPos getBlockPos() {
/* 48 */     return this.blockPos;
/*    */   }
/*    */   
/*    */   public Direction getSide() {
/* 52 */     return this.side;
/*    */   }
/*    */ 
/*    */   
/*    */   public HitResult.Type getType() {
/* 57 */     return this.missed ? HitResult.Type.MISS : HitResult.Type.BLOCK;
/*    */   }
/*    */   
/*    */   public boolean isInsideBlock() {
/* 61 */     return this.insideBlock;
/*    */   }
/*    */   
/*    */   public boolean isAgainstWorldBorder() {
/* 65 */     return this.againstWorldBorder;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\hit\BlockHitResult.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */