/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.LightType;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SnowBlock extends Block {
/*  25 */   public static final MapCodec<SnowBlock> CODEC = createCodec(SnowBlock::new); public static final int MAX_LAYERS = 8; public static final IntProperty LAYERS = Properties.LAYERS; private static final VoxelShape[] SHAPES_BY_LAYERS; static { SHAPES_BY_LAYERS = Block.createShapeArray(8, layers -> Block.createColumnShape(16.0D, 0.0D, (layers * 2))); }
/*     */   
/*     */   public static final int field_31248 = 5;
/*     */   
/*     */   public MapCodec<SnowBlock> getCodec() {
/*  30 */     return CODEC;
/*     */   }
/*     */   
/*     */   public SnowBlock(AbstractBlock.Settings settings) {
/*  34 */     super(settings);
/*  35 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)LAYERS, Integer.valueOf(1)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/*  40 */     return (type == NavigationType.LAND) ? ((((Integer)state.get((Property)LAYERS)).intValue() < 5)) : false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  45 */     return SHAPES_BY_LAYERS[((Integer)state.get((Property)LAYERS)).intValue()];
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  50 */     return SHAPES_BY_LAYERS[((Integer)state.get((Property)LAYERS)).intValue() - 1];
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getSidesShape(BlockState state, BlockView world, BlockPos pos) {
/*  55 */     return SHAPES_BY_LAYERS[((Integer)state.get((Property)LAYERS)).intValue()];
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCameraCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  60 */     return SHAPES_BY_LAYERS[((Integer)state.get((Property)LAYERS)).intValue()];
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasSidedTransparency(BlockState state) {
/*  65 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
/*  70 */     return (((Integer)state.get((Property)LAYERS)).intValue() == 8) ? 0.2F : 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  75 */     BlockState blockState = world.getBlockState(pos.down());
/*  76 */     if (blockState.isIn(BlockTags.SNOW_LAYER_CANNOT_SURVIVE_ON)) {
/*  77 */       return false;
/*     */     }
/*  79 */     if (blockState.isIn(BlockTags.SNOW_LAYER_CAN_SURVIVE_ON))
/*  80 */       return true; 
/*  81 */     return (Block.isFaceFullSquare(blockState.getCollisionShape((BlockView)world, pos.down()), Direction.UP) || (blockState.isOf(this) && ((Integer)blockState.get((Property)LAYERS)).intValue() == 8));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/*  96 */     if (!state.canPlaceAt(world, pos))
/*  97 */       return Blocks.AIR.getDefaultState(); 
/*  98 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 103 */     if (world.getLightLevel(LightType.BLOCK, pos) > 11) {
/* 104 */       dropStacks(state, (World)world, pos);
/* 105 */       world.removeBlock(pos, false);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canReplace(BlockState state, ItemPlacementContext context) {
/* 111 */     int i = ((Integer)state.get((Property)LAYERS)).intValue();
/* 112 */     if (context.getStack().isOf(asItem()) && i < 8)
/*     */     {
/*     */       
/* 115 */       return context.canReplaceExisting() ? ((context.getSide() == Direction.UP)) : true;
/*     */     }
/*     */     return (i == 1);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 122 */     BlockState blockState = ctx.getWorld().getBlockState(ctx.getBlockPos());
/* 123 */     if (blockState.isOf(this)) {
/* 124 */       int i = ((Integer)blockState.get((Property)LAYERS)).intValue();
/* 125 */       return (BlockState)blockState.with((Property)LAYERS, Integer.valueOf(Math.min(8, i + 1)));
/*     */     } 
/* 127 */     return super.getPlacementState(ctx);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 133 */     builder.add(new Property[] { (Property)LAYERS });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SnowBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */