/*     */ package net.minecraft.block;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class CandleCakeBlock extends AbstractCandleBlock {
/*  32 */   public static final BooleanProperty LIT = AbstractCandleBlock.LIT; public static final MapCodec<CandleCakeBlock> CODEC; private static final VoxelShape SHAPE = VoxelShapes.union(Block.createColumnShape(2.0D, 8.0D, 14.0D), Block.createColumnShape(14.0D, 0.0D, 8.0D)); private static final Map<CandleBlock, CandleCakeBlock> CANDLES_TO_CANDLE_CAKES = Maps.newHashMap(); private static final Iterable<Vec3d> PARTICLE_OFFSETS = List.of((new Vec3d(8.0D, 16.0D, 8.0D)).multiply(0.0625D)); private final CandleBlock candle; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Registries.BLOCK.getCodec().fieldOf("candle").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, CandleCakeBlock::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapCodec<CandleCakeBlock> getCodec() {
/*  43 */     return CODEC;
/*     */   }
/*     */   
/*     */   public CandleCakeBlock(Block candle, AbstractBlock.Settings settings) {
/*  47 */     super(settings); CandleBlock candleBlock;
/*  48 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)LIT, Boolean.valueOf(false)));
/*  49 */     if (candle instanceof CandleBlock) { candleBlock = (CandleBlock)candle; }
/*     */     
/*     */     else
/*     */     
/*  53 */     { throw new IllegalArgumentException("Expected block to be of " + String.valueOf(CandleBlock.class) + " was " + String.valueOf(candle.getClass())); }
/*     */     
/*     */     CANDLES_TO_CANDLE_CAKES.put(candleBlock, this);
/*     */     this.candle = candleBlock;
/*     */   }
/*     */   protected Iterable<Vec3d> getParticleOffsets(BlockState state) {
/*  59 */     return PARTICLE_OFFSETS;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  64 */     return SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/*  69 */     if (stack.isOf(Items.FLINT_AND_STEEL) || stack.isOf(Items.FIRE_CHARGE))
/*  70 */       return (ActionResult)ActionResult.PASS; 
/*  71 */     if (isHittingCandle(hit) && stack.isEmpty() && ((Boolean)state.get((Property)LIT)).booleanValue()) {
/*  72 */       extinguish(player, state, (WorldAccess)world, pos);
/*  73 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/*  75 */     return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  81 */     ActionResult actionResult = CakeBlock.tryEat((WorldAccess)world, pos, Blocks.CAKE.getDefaultState(), player);
/*  82 */     if (actionResult.isAccepted()) {
/*  83 */       dropStacks(state, world, pos);
/*     */     }
/*     */     
/*  86 */     return actionResult;
/*     */   }
/*     */   
/*     */   private static boolean isHittingCandle(BlockHitResult hitResult) {
/*  90 */     return ((hitResult.getPos()).y - hitResult.getBlockPos().getY() > 0.5D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/*  95 */     builder.add(new Property[] { (Property)LIT });
/*     */   }
/*     */ 
/*     */   
/*     */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/* 100 */     return new ItemStack(Blocks.CAKE);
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
/* 114 */     if (direction == Direction.DOWN && !state.canPlaceAt(world, pos))
/* 115 */       return Blocks.AIR.getDefaultState(); 
/* 116 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 121 */     return world.getBlockState(pos.down()).isSolid();
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/* 126 */     return CakeBlock.DEFAULT_COMPARATOR_OUTPUT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/* 131 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 136 */     return false;
/*     */   }
/*     */   
/*     */   public static BlockState getCandleCakeFromCandle(CandleBlock candle) {
/* 140 */     return ((CandleCakeBlock)CANDLES_TO_CANDLE_CAKES.get(candle)).getDefaultState();
/*     */   }
/*     */   
/*     */   public static boolean canBeLit(BlockState state) {
/* 144 */     return state.isIn(BlockTags.CANDLE_CAKES, statex -> (statex.contains((Property)LIT) && !((Boolean)blockState.get((Property)LIT)).booleanValue()));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CandleCakeBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */