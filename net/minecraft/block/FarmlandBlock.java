/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.FluidTags;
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
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class FarmlandBlock extends Block {
/*     */   public static final MapCodec<FarmlandBlock> CODEC = createCodec(FarmlandBlock::new);
/*     */   public static final IntProperty MOISTURE = Properties.MOISTURE;
/*     */   private static final VoxelShape SHAPE = Block.createColumnShape(16.0D, 0.0D, 15.0D);
/*     */   public static final int MAX_MOISTURE = 7;
/*     */   
/*     */   public MapCodec<FarmlandBlock> getCodec() {
/*  35 */     return CODEC;
/*     */   }
/*     */   
/*     */   public FarmlandBlock(AbstractBlock.Settings settings) {
/*  39 */     super(settings);
/*  40 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)MOISTURE, Integer.valueOf(0)));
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
/*  54 */     if (direction == Direction.UP && !state.canPlaceAt(world, pos)) {
/*  55 */       tickView.scheduleBlockTick(pos, this, 1);
/*     */     }
/*     */     
/*  58 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  63 */     BlockState blockState = world.getBlockState(pos.up());
/*  64 */     return (!blockState.isSolid() || blockState.getBlock() instanceof FenceGateBlock || blockState.getBlock() instanceof PistonExtensionBlock);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  69 */     return !getDefaultState().canPlaceAt((WorldView)ctx.getWorld(), ctx.getBlockPos()) ? Blocks.DIRT.getDefaultState() : super.getPlacementState(ctx);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasSidedTransparency(BlockState state) {
/*  74 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  79 */     return SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  84 */     if (!state.canPlaceAt((WorldView)world, pos)) {
/*  85 */       setToDirt((Entity)null, state, (World)world, pos);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  91 */     int i = ((Integer)state.get((Property)MOISTURE)).intValue();
/*  92 */     if (isWaterNearby((WorldView)world, pos) || world.hasRain(pos.up())) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  98 */       if (i < 7)
/*  99 */         world.setBlockState(pos, (BlockState)state.with((Property)MOISTURE, Integer.valueOf(7)), 2); 
/*     */     } else if (i > 0) {
/*     */       world.setBlockState(pos, (BlockState)state.with((Property)MOISTURE, Integer.valueOf(i - 1)), 2);
/*     */     } else if (!hasCrop((BlockView)world, pos)) {
/*     */       setToDirt((Entity)null, state, (World)world, pos);
/*     */     }  } public void onLandedUpon(World world, BlockState state, BlockPos pos, Entity entity, double fallDistance) {
/* 105 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (world.random.nextFloat() < fallDistance - 0.5D && entity instanceof net.minecraft.entity.LivingEntity)
/*     */       {
/*     */         
/* 108 */         if ((entity instanceof net.minecraft.entity.player.PlayerEntity || serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) && 
/* 109 */           entity.getWidth() * entity.getWidth() * entity.getHeight() > 0.512F)
/* 110 */           setToDirt(entity, state, world, pos); 
/*     */       } }
/*     */     
/* 113 */     super.onLandedUpon(world, state, pos, entity, fallDistance);
/*     */   }
/*     */   
/*     */   public static void setToDirt(@Nullable Entity entity, BlockState state, World world, BlockPos pos) {
/* 117 */     BlockState blockState = pushEntitiesUpBeforeBlockChange(state, Blocks.DIRT.getDefaultState(), (WorldAccess)world, pos);
/* 118 */     world.setBlockState(pos, blockState);
/* 119 */     world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(entity, blockState));
/*     */   }
/*     */   
/*     */   private static boolean hasCrop(BlockView world, BlockPos pos) {
/* 123 */     return world.getBlockState(pos.up()).isIn(BlockTags.MAINTAINS_FARMLAND);
/*     */   }
/*     */   
/*     */   private static boolean isWaterNearby(WorldView world, BlockPos pos) {
/* 127 */     for (BlockPos blockPos : BlockPos.iterate(pos.add(-4, 0, -4), pos.add(4, 1, 4))) {
/* 128 */       if (world.getFluidState(blockPos).isIn(FluidTags.WATER)) {
/* 129 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 133 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 138 */     builder.add(new Property[] { (Property)MOISTURE });
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 143 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\FarmlandBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */