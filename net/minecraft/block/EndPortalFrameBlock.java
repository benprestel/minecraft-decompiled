/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.google.common.base.Predicates;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.pattern.BlockPattern;
/*     */ import net.minecraft.block.pattern.BlockPatternBuilder;
/*     */ import net.minecraft.block.pattern.CachedBlockPosition;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.predicate.block.BlockStatePredicate;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class EndPortalFrameBlock
/*     */   extends Block {
/*     */   public static final MapCodec<EndPortalFrameBlock> CODEC = createCodec(EndPortalFrameBlock::new);
/*     */   public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING;
/*     */   public static final BooleanProperty EYE = Properties.EYE;
/*     */   
/*     */   public MapCodec<EndPortalFrameBlock> getCodec() {
/*  34 */     return CODEC;
/*     */   }
/*     */   private static final VoxelShape FRAME_SHAPE = Block.createColumnShape(16.0D, 0.0D, 13.0D); private static final VoxelShape FRAME_WITH_EYE_SHAPE = VoxelShapes.union(FRAME_SHAPE, Block.createColumnShape(8.0D, 13.0D, 16.0D)); private static BlockPattern COMPLETED_FRAME;
/*     */   public EndPortalFrameBlock(AbstractBlock.Settings settings) {
/*  38 */     super(settings);
/*  39 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)EYE, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasSidedTransparency(BlockState state) {
/*  44 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  49 */     return ((Boolean)state.get((Property)EYE)).booleanValue() ? FRAME_WITH_EYE_SHAPE : FRAME_SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  54 */     return (BlockState)((BlockState)getDefaultState().with((Property)FACING, (Comparable)ctx.getHorizontalPlayerFacing().getOpposite())).with((Property)EYE, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/*  59 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/*  64 */     return ((Boolean)state.get((Property)EYE)).booleanValue() ? 15 : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/*  69 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/*  74 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/*  79 */     builder.add(new Property[] { (Property)FACING, (Property)EYE });
/*     */   }
/*     */   
/*     */   public static BlockPattern getCompletedFramePattern() {
/*  83 */     if (COMPLETED_FRAME == null)
/*     */     {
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
/*     */ 
/*     */       
/* 111 */       COMPLETED_FRAME = BlockPatternBuilder.start().aisle(new String[] { "?vvv?", ">???<", ">???<", ">???<", "?^^^?" }).where('?', CachedBlockPosition.matchesBlockState(BlockStatePredicate.ANY)).where('^', CachedBlockPosition.matchesBlockState((Predicate)BlockStatePredicate.forBlock(Blocks.END_PORTAL_FRAME).with((Property)EYE, (Predicate)Predicates.equalTo(Boolean.valueOf(true))).with((Property)FACING, (Predicate)Predicates.equalTo(Direction.SOUTH)))).where('>', CachedBlockPosition.matchesBlockState((Predicate)BlockStatePredicate.forBlock(Blocks.END_PORTAL_FRAME).with((Property)EYE, (Predicate)Predicates.equalTo(Boolean.valueOf(true))).with((Property)FACING, (Predicate)Predicates.equalTo(Direction.WEST)))).where('v', CachedBlockPosition.matchesBlockState((Predicate)BlockStatePredicate.forBlock(Blocks.END_PORTAL_FRAME).with((Property)EYE, (Predicate)Predicates.equalTo(Boolean.valueOf(true))).with((Property)FACING, (Predicate)Predicates.equalTo(Direction.NORTH)))).where('<', CachedBlockPosition.matchesBlockState((Predicate)BlockStatePredicate.forBlock(Blocks.END_PORTAL_FRAME).with((Property)EYE, (Predicate)Predicates.equalTo(Boolean.valueOf(true))).with((Property)FACING, (Predicate)Predicates.equalTo(Direction.EAST)))).build();
/*     */     }
/*     */     
/* 114 */     return COMPLETED_FRAME;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 119 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\EndPortalFrameBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */