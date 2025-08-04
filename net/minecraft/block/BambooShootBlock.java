/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.enums.BambooLeaves;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ 
/*    */ public class BambooShootBlock extends Block implements Fertilizable {
/*    */   public static final MapCodec<BambooShootBlock> CODEC = createCodec(BambooShootBlock::new);
/*    */   
/*    */   public MapCodec<BambooShootBlock> getCodec() {
/* 24 */     return CODEC;
/*    */   }
/*    */   private static final VoxelShape SHAPE = Block.createColumnShape(8.0D, 0.0D, 12.0D);
/*    */   public BambooShootBlock(AbstractBlock.Settings settings) {
/* 28 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 33 */     return SHAPE.offset(state.getModelOffset(pos));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 38 */     if (random.nextInt(3) == 0 && world.isAir(pos.up()) && world.getBaseLightLevel(pos.up(), 0) >= 9) {
/* 39 */       grow((World)world, pos);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 45 */     return world.getBlockState(pos.down()).isIn(BlockTags.BAMBOO_PLANTABLE_ON);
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
/* 59 */     if (!state.canPlaceAt(world, pos)) {
/* 60 */       return Blocks.AIR.getDefaultState();
/*    */     }
/* 62 */     if (direction == Direction.UP && neighborState.isOf(Blocks.BAMBOO))
/* 63 */       return Blocks.BAMBOO.getDefaultState(); 
/* 64 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/* 70 */     return new ItemStack((ItemConvertible)Items.BAMBOO);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 75 */     return world.getBlockState(pos.up()).isAir();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 80 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 85 */     grow((World)world, pos);
/*    */   }
/*    */   
/*    */   protected void grow(World world, BlockPos pos) {
/* 89 */     world.setBlockState(pos.up(), (BlockState)Blocks.BAMBOO.getDefaultState().with((Property)BambooBlock.LEAVES, (Comparable)BambooLeaves.SMALL), 3);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BambooShootBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */