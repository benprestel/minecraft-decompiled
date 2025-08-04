/*    */ package net.minecraft.entity;
/*    */ 
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.BlockView;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface Requirements
/*    */ {
/*    */   @Deprecated
/*    */   public static final Requirements IRON_GOLEM;
/*    */   public static final Requirements WARDEN;
/*    */   public static final Requirements CREAKING;
/*    */   
/*    */   static {
/* 75 */     IRON_GOLEM = ((world, pos, state, abovePos, aboveState) -> (state.isOf(Blocks.COBWEB) || state.isOf(Blocks.CACTUS) || state.isOf(Blocks.GLASS_PANE) || state.getBlock() instanceof net.minecraft.block.StainedGlassPaneBlock || state.getBlock() instanceof net.minecraft.block.StainedGlassBlock || state.getBlock() instanceof net.minecraft.block.LeavesBlock || state.isOf(Blocks.CONDUIT) || state.isOf(Blocks.ICE) || state.isOf(Blocks.TNT) || state.isOf(Blocks.GLOWSTONE) || state.isOf(Blocks.BEACON) || state.isOf(Blocks.SEA_LANTERN) || state.isOf(Blocks.FROSTED_ICE) || state.isOf(Blocks.TINTED_GLASS) || state.isOf(Blocks.GLASS)) ? false : (
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 90 */       ((aboveState.isAir() || aboveState.isLiquid()) && (state.isSolid() || state.isOf(Blocks.POWDER_SNOW)))));
/*    */     
/* 92 */     WARDEN = ((world, pos, state, abovePos, aboveState) -> (aboveState.getCollisionShape((BlockView)world, abovePos).isEmpty() && Block.isFaceFullSquare(state.getCollisionShape((BlockView)world, pos), Direction.UP)));
/*    */     
/* 94 */     CREAKING = ((world, pos, state, abovePos, aboveState) -> (aboveState.getCollisionShape((BlockView)world, abovePos).isEmpty() && !state.isIn(BlockTags.LEAVES) && Block.isFaceFullSquare(state.getCollisionShape((BlockView)world, pos), Direction.UP)));
/*    */   }
/*    */   
/*    */   boolean canSpawnOn(ServerWorld paramServerWorld, BlockPos paramBlockPos1, BlockState paramBlockState1, BlockPos paramBlockPos2, BlockState paramBlockState2);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\LargeEntitySpawnHelper$Requirements.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */