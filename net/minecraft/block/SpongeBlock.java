/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Consumer;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.registry.tag.FluidTags;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.block.WireOrientation;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class SpongeBlock extends Block {
/*    */   public static final MapCodec<SpongeBlock> CODEC = createCodec(SpongeBlock::new);
/*    */   public static final int ABSORB_RADIUS = 6;
/*    */   public static final int ABSORB_LIMIT = 64;
/*    */   private static final Direction[] DIRECTIONS = Direction.values();
/*    */   
/*    */   public MapCodec<SpongeBlock> getCodec() {
/* 23 */     return CODEC;
/*    */   }
/*    */   
/*    */   public SpongeBlock(AbstractBlock.Settings settings) {
/* 27 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 32 */     if (oldState.isOf(state.getBlock()))
/* 33 */       return;  update(world, pos);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/* 39 */     update(world, pos);
/* 40 */     super.neighborUpdate(state, world, pos, sourceBlock, wireOrientation, notify);
/*    */   }
/*    */   
/*    */   protected void update(World world, BlockPos pos) {
/* 44 */     if (absorbWater(world, pos)) {
/* 45 */       world.setBlockState(pos, Blocks.WET_SPONGE.getDefaultState(), 2);
/* 46 */       world.playSound(null, pos, SoundEvents.BLOCK_SPONGE_ABSORB, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*    */     } 
/*    */   }
/*    */   
/*    */   private boolean absorbWater(World world, BlockPos pos) {
/* 51 */     return (BlockPos.iterateRecursively(pos, 6, 65, (currentPos, queuer) -> { for (Direction direction : DIRECTIONS) queuer.accept(currentPos.offset(direction));  }currentPos -> { if (currentPos.equals(blockPos)) return BlockPos.IterationState.ACCEPT;  BlockState blockState = world.getBlockState(currentPos); FluidState fluidState = world.getFluidState(currentPos); if (!fluidState.isIn(FluidTags.WATER)) return BlockPos.IterationState.SKIP;  Block block = blockState.getBlock(); if (block instanceof FluidDrainable) { FluidDrainable fluidDrainable = (FluidDrainable)block; if (!fluidDrainable.tryDrainFluid(null, (WorldAccess)world, currentPos, blockState).isEmpty()) return BlockPos.IterationState.ACCEPT;  }  if (blockState.getBlock() instanceof FluidBlock) { world.setBlockState(currentPos, Blocks.AIR.getDefaultState(), 3); } else if (blockState.isOf(Blocks.KELP) || blockState.isOf(Blocks.KELP_PLANT) || blockState.isOf(Blocks.SEAGRASS) || blockState.isOf(Blocks.TALL_SEAGRASS)) { BlockEntity blockEntity = blockState.hasBlockEntity() ? world.getBlockEntity(currentPos) : null; dropStacks(blockState, (WorldAccess)world, currentPos, blockEntity); world.setBlockState(currentPos, Blocks.AIR.getDefaultState(), 3); } else { return BlockPos.IterationState.SKIP; }  return BlockPos.IterationState.ACCEPT; }) > 1);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SpongeBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */