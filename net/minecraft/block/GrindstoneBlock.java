/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.enums.BlockFace;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.screen.GrindstoneScreenHandler;
/*     */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.screen.ScreenHandlerContext;
/*     */ import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.DirectionTransformation;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ 
/*     */ public class GrindstoneBlock extends WallMountedBlock {
/*     */   public static final MapCodec<GrindstoneBlock> CODEC = createCodec(GrindstoneBlock::new);
/*     */   
/*     */   public MapCodec<GrindstoneBlock> getCodec() {
/*  36 */     return CODEC;
/*     */   }
/*     */   private static final Text TITLE = (Text)Text.translatable("container.grindstone_title"); private final Function<BlockState, VoxelShape> shapeFunction;
/*     */   public GrindstoneBlock(AbstractBlock.Settings settings) {
/*  40 */     super(settings);
/*  41 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)FACE, (Comparable)BlockFace.WALL));
/*  42 */     this.shapeFunction = createShapeFunction();
/*     */   }
/*     */   
/*     */   private Function<BlockState, VoxelShape> createShapeFunction() {
/*  46 */     VoxelShape voxelShape = VoxelShapes.union(Block.createCuboidShape(2.0D, 6.0D, 7.0D, 4.0D, 10.0D, 16.0D), Block.createCuboidShape(2.0D, 5.0D, 3.0D, 4.0D, 11.0D, 9.0D));
/*  47 */     VoxelShape voxelShape2 = VoxelShapes.transform(voxelShape, DirectionTransformation.INVERT_X);
/*  48 */     VoxelShape voxelShape3 = VoxelShapes.union(Block.createCuboidZShape(8.0D, 2.0D, 14.0D, 0.0D, 12.0D), new VoxelShape[] { voxelShape, voxelShape2 });
/*  49 */     Map<BlockFace, Map<Direction, VoxelShape>> map = VoxelShapes.createBlockFaceHorizontalFacingShapeMap(voxelShape3);
/*  50 */     return createShapeFunction(state -> (VoxelShape)((Map)map.get(state.get((Property)FACE))).get(state.get((Property)FACING)));
/*     */   }
/*     */   
/*     */   private VoxelShape getShape(BlockState state) {
/*  54 */     return this.shapeFunction.apply(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  59 */     return getShape(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  64 */     return getShape(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  69 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  74 */     if (!world.isClient) {
/*  75 */       player.openHandledScreen(state.createScreenHandlerFactory(world, pos));
/*  76 */       player.incrementStat(Stats.INTERACT_WITH_GRINDSTONE);
/*     */     } 
/*     */     
/*  79 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected NamedScreenHandlerFactory createScreenHandlerFactory(BlockState state, World world, BlockPos pos) {
/*  85 */     return (NamedScreenHandlerFactory)new SimpleNamedScreenHandlerFactory((syncId, inventory, player) -> new GrindstoneScreenHandler(syncId, inventory, ScreenHandlerContext.create(world, blockPos)), TITLE);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/*  91 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/*  96 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 101 */     builder.add(new Property[] { (Property)FACING, (Property)FACE });
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 106 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\GrindstoneBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */