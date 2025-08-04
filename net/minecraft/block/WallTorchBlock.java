/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.particle.SimpleParticleType;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class WallTorchBlock extends TorchBlock {
/*  26 */   public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING; public static final MapCodec<WallTorchBlock> CODEC; private static final Map<Direction, VoxelShape> SHAPES_BY_DIRECTION = VoxelShapes.createHorizontalFacingShapeMap(Block.createCuboidZShape(5.0D, 3.0D, 13.0D, 11.0D, 16.0D)); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)PARTICLE_TYPE_CODEC.forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, WallTorchBlock::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapCodec<WallTorchBlock> getCodec() {
/*  35 */     return CODEC;
/*     */   }
/*     */   
/*     */   public WallTorchBlock(SimpleParticleType simpleParticleType, AbstractBlock.Settings settings) {
/*  39 */     super(simpleParticleType, settings);
/*  40 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  45 */     return getBoundingShape(state);
/*     */   }
/*     */   
/*     */   public static VoxelShape getBoundingShape(BlockState state) {
/*  49 */     return SHAPES_BY_DIRECTION.get(state.get((Property)FACING));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  54 */     return canPlaceAt(world, pos, (Direction)state.get((Property)FACING));
/*     */   }
/*     */   
/*     */   public static boolean canPlaceAt(WorldView world, BlockPos pos, Direction facing) {
/*  58 */     BlockPos blockPos = pos.offset(facing.getOpposite());
/*  59 */     BlockState blockState = world.getBlockState(blockPos);
/*  60 */     return blockState.isSideSolidFullSquare((BlockView)world, blockPos, facing);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  66 */     BlockState blockState = getDefaultState();
/*  67 */     World world = ctx.getWorld();
/*  68 */     BlockPos blockPos = ctx.getBlockPos();
/*  69 */     Direction[] directions = ctx.getPlacementDirections();
/*     */     
/*  71 */     for (Direction direction : directions) {
/*  72 */       if (direction.getAxis().isHorizontal()) {
/*  73 */         Direction direction2 = direction.getOpposite();
/*  74 */         blockState = (BlockState)blockState.with((Property)FACING, (Comparable)direction2);
/*  75 */         if (blockState.canPlaceAt((WorldView)world, blockPos)) {
/*  76 */           return blockState;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  81 */     return null;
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
/*     */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/*  95 */     return (direction.getOpposite() == state.get((Property)FACING) && !state.canPlaceAt(world, pos)) ? Blocks.AIR.getDefaultState() : state;
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 100 */     Direction direction = (Direction)state.get((Property)FACING);
/* 101 */     double d = pos.getX() + 0.5D;
/* 102 */     double e = pos.getY() + 0.7D;
/* 103 */     double f = pos.getZ() + 0.5D;
/* 104 */     double g = 0.22D;
/* 105 */     double h = 0.27D;
/* 106 */     Direction direction2 = direction.getOpposite();
/* 107 */     world.addParticleClient((ParticleEffect)ParticleTypes.SMOKE, d + 0.27D * direction2.getOffsetX(), e + 0.22D, f + 0.27D * direction2.getOffsetZ(), 0.0D, 0.0D, 0.0D);
/* 108 */     world.addParticleClient((ParticleEffect)this.particle, d + 0.27D * direction2.getOffsetX(), e + 0.22D, f + 0.27D * direction2.getOffsetZ(), 0.0D, 0.0D, 0.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 113 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 118 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 123 */     builder.add(new Property[] { (Property)FACING });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\WallTorchBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */