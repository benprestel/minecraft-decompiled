/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.ai.pathing.NavigationType;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.util.shape.VoxelShapes;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ 
/*    */ public class SoulSandBlock
/*    */   extends Block {
/*    */   public static final MapCodec<SoulSandBlock> CODEC = createCodec(SoulSandBlock::new);
/*    */   
/*    */   public MapCodec<SoulSandBlock> getCodec() {
/* 23 */     return CODEC;
/*    */   }
/*    */   private static final VoxelShape COLLISION_SHAPE = Block.createColumnShape(16.0D, 0.0D, 14.0D); private static final int SCHEDULED_TICK_DELAY = 20;
/*    */   public SoulSandBlock(AbstractBlock.Settings settings) {
/* 27 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 32 */     return COLLISION_SHAPE;
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getSidesShape(BlockState state, BlockView world, BlockPos pos) {
/* 37 */     return VoxelShapes.fullCube();
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getCameraCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 42 */     return VoxelShapes.fullCube();
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 47 */     BubbleColumnBlock.update((WorldAccess)world, pos.up(), state);
/*    */   }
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
/*    */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/* 61 */     if (direction == Direction.UP && neighborState.isOf(Blocks.WATER)) {
/* 62 */       tickView.scheduleBlockTick(pos, this, 20);
/*    */     }
/*    */     
/* 65 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 70 */     world.scheduleBlockTick(pos, this, 20);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 75 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   protected float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
/* 80 */     return 0.2F;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SoulSandBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */