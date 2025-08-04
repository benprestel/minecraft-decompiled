/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Map;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.enums.BlockFace;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.particle.DustParticleEffect;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.block.OrientationHelper;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class LeverBlock extends WallMountedBlock {
/*     */   public static final MapCodec<LeverBlock> CODEC = createCodec(LeverBlock::new);
/*     */   
/*     */   public MapCodec<LeverBlock> getCodec() {
/*  41 */     return CODEC;
/*     */   }
/*     */   public static final BooleanProperty POWERED = Properties.POWERED; private final Function<BlockState, VoxelShape> shapeFunction;
/*     */   public LeverBlock(AbstractBlock.Settings settings) {
/*  45 */     super(settings);
/*  46 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)POWERED, Boolean.valueOf(false))).with((Property)FACE, (Comparable)BlockFace.WALL));
/*  47 */     this.shapeFunction = createShapeFunction();
/*     */   }
/*     */   
/*     */   private Function<BlockState, VoxelShape> createShapeFunction() {
/*  51 */     Map<BlockFace, Map<Direction, VoxelShape>> map = VoxelShapes.createBlockFaceHorizontalFacingShapeMap(Block.createCuboidZShape(6.0D, 8.0D, 10.0D, 16.0D));
/*  52 */     return createShapeFunction(state -> (VoxelShape)((Map)map.get(state.get((Property)FACE))).get(state.get((Property)FACING)), (Property<?>[])new Property[] { (Property)POWERED });
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  57 */     return this.shapeFunction.apply(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  62 */     if (world.isClient) {
/*  63 */       BlockState blockState = (BlockState)state.cycle((Property)POWERED);
/*  64 */       if (((Boolean)blockState.get((Property)POWERED)).booleanValue()) {
/*  65 */         spawnParticles(blockState, (WorldAccess)world, pos, 1.0F);
/*     */       }
/*     */     } else {
/*  68 */       togglePower(state, world, pos, (PlayerEntity)null);
/*     */     } 
/*     */     
/*  71 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onExploded(BlockState state, ServerWorld world, BlockPos pos, Explosion explosion, BiConsumer<ItemStack, BlockPos> stackMerger) {
/*  76 */     if (explosion.canTriggerBlocks()) {
/*  77 */       togglePower(state, (World)world, pos, (PlayerEntity)null);
/*     */     }
/*     */     
/*  80 */     super.onExploded(state, world, pos, explosion, stackMerger);
/*     */   }
/*     */   
/*     */   public void togglePower(BlockState state, World world, BlockPos pos, @Nullable PlayerEntity player) {
/*  84 */     state = (BlockState)state.cycle((Property)POWERED);
/*  85 */     world.setBlockState(pos, state, 3);
/*  86 */     updateNeighbors(state, world, pos);
/*  87 */     playClickSound(player, (WorldAccess)world, pos, state);
/*  88 */     world.emitGameEvent((Entity)player, ((Boolean)state.get((Property)POWERED)).booleanValue() ? (RegistryEntry)GameEvent.BLOCK_ACTIVATE : (RegistryEntry)GameEvent.BLOCK_DEACTIVATE, pos);
/*     */   }
/*     */   
/*     */   protected static void playClickSound(@Nullable PlayerEntity player, WorldAccess world, BlockPos pos, BlockState state) {
/*  92 */     float f = ((Boolean)state.get((Property)POWERED)).booleanValue() ? 0.6F : 0.5F;
/*  93 */     world.playSound((Entity)player, pos, SoundEvents.BLOCK_LEVER_CLICK, SoundCategory.BLOCKS, 0.3F, f);
/*     */   }
/*     */   
/*     */   private static void spawnParticles(BlockState state, WorldAccess world, BlockPos pos, float alpha) {
/*  97 */     Direction direction = ((Direction)state.get((Property)FACING)).getOpposite();
/*  98 */     Direction direction2 = getDirection(state).getOpposite();
/*  99 */     double d = pos.getX() + 0.5D + 0.1D * direction.getOffsetX() + 0.2D * direction2.getOffsetX();
/* 100 */     double e = pos.getY() + 0.5D + 0.1D * direction.getOffsetY() + 0.2D * direction2.getOffsetY();
/* 101 */     double f = pos.getZ() + 0.5D + 0.1D * direction.getOffsetZ() + 0.2D * direction2.getOffsetZ();
/* 102 */     world.addParticleClient((ParticleEffect)new DustParticleEffect(16711680, alpha), d, e, f, 0.0D, 0.0D, 0.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 107 */     if (((Boolean)state.get((Property)POWERED)).booleanValue() && random.nextFloat() < 0.25F) {
/* 108 */       spawnParticles(state, (WorldAccess)world, pos, 0.5F);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 114 */     if (!moved && ((Boolean)state.get((Property)POWERED)).booleanValue()) {
/* 115 */       updateNeighbors(state, (World)world, pos);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 121 */     return ((Boolean)state.get((Property)POWERED)).booleanValue() ? 15 : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 126 */     return (((Boolean)state.get((Property)POWERED)).booleanValue() && getDirection(state) == direction) ? 15 : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean emitsRedstonePower(BlockState state) {
/* 131 */     return true;
/*     */   }
/*     */   
/*     */   private void updateNeighbors(BlockState state, World world, BlockPos pos) {
/* 135 */     Direction direction = getDirection(state).getOpposite();
/*     */     
/* 137 */     WireOrientation wireOrientation = OrientationHelper.getEmissionOrientation(world, direction, direction.getAxis().isHorizontal() ? Direction.UP : (Direction)state.get((Property)FACING));
/*     */     
/* 139 */     world.updateNeighborsAlways(pos, this, wireOrientation);
/* 140 */     world.updateNeighborsAlways(pos.offset(direction), this, wireOrientation);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 145 */     builder.add(new Property[] { (Property)FACE, (Property)FACING, (Property)POWERED });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\LeverBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */