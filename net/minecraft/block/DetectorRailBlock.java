/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.List;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.enums.RailShape;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.entity.vehicle.AbstractMinecartEntity;
/*     */ import net.minecraft.entity.vehicle.CommandBlockMinecartEntity;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ 
/*     */ public class DetectorRailBlock
/*     */   extends AbstractRailBlock {
/*     */   public static final MapCodec<DetectorRailBlock> CODEC = createCodec(DetectorRailBlock::new);
/*     */   public static final EnumProperty<RailShape> SHAPE = Properties.STRAIGHT_RAIL_SHAPE;
/*     */   
/*     */   public MapCodec<DetectorRailBlock> getCodec() {
/*  37 */     return CODEC;
/*     */   }
/*     */   public static final BooleanProperty POWERED = Properties.POWERED; private static final int SCHEDULED_TICK_DELAY = 20;
/*     */   public DetectorRailBlock(AbstractBlock.Settings settings) {
/*  41 */     super(true, settings);
/*  42 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)POWERED, Boolean.valueOf(false))).with((Property)SHAPE, (Comparable)RailShape.NORTH_SOUTH)).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean emitsRedstonePower(BlockState state) {
/*  47 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/*  52 */     if (world.isClient)
/*  53 */       return;  if (((Boolean)state.get((Property)POWERED)).booleanValue())
/*  54 */       return;  updatePoweredStatus(world, pos, state);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  61 */     if (!((Boolean)state.get((Property)POWERED)).booleanValue())
/*  62 */       return;  updatePoweredStatus((World)world, pos, state);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/*  68 */     return ((Boolean)state.get((Property)POWERED)).booleanValue() ? 15 : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/*  73 */     if (!((Boolean)state.get((Property)POWERED)).booleanValue()) {
/*  74 */       return 0;
/*     */     }
/*  76 */     return (direction == Direction.UP) ? 15 : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private void updatePoweredStatus(World world, BlockPos pos, BlockState state) {
/*  81 */     if (!canPlaceAt(state, (WorldView)world, pos))
/*  82 */       return;  boolean bl = ((Boolean)state.get((Property)POWERED)).booleanValue();
/*  83 */     boolean bl2 = false;
/*  84 */     List<AbstractMinecartEntity> list = getCarts(world, pos, AbstractMinecartEntity.class, entity -> true);
/*  85 */     if (!list.isEmpty()) {
/*  86 */       bl2 = true;
/*     */     }
/*     */     
/*  89 */     if (bl2 && !bl) {
/*  90 */       BlockState blockState = (BlockState)state.with((Property)POWERED, Boolean.valueOf(true));
/*  91 */       world.setBlockState(pos, blockState, 3);
/*  92 */       updateNearbyRails(world, pos, blockState, true);
/*  93 */       world.updateNeighbors(pos, this);
/*  94 */       world.updateNeighbors(pos.down(), this);
/*  95 */       world.scheduleBlockRerenderIfNeeded(pos, state, blockState);
/*     */     } 
/*     */     
/*  98 */     if (!bl2 && bl) {
/*  99 */       BlockState blockState = (BlockState)state.with((Property)POWERED, Boolean.valueOf(false));
/* 100 */       world.setBlockState(pos, blockState, 3);
/* 101 */       updateNearbyRails(world, pos, blockState, false);
/* 102 */       world.updateNeighbors(pos, this);
/* 103 */       world.updateNeighbors(pos.down(), this);
/* 104 */       world.scheduleBlockRerenderIfNeeded(pos, state, blockState);
/*     */     } 
/*     */     
/* 107 */     if (bl2) {
/* 108 */       world.scheduleBlockTick(pos, this, 20);
/*     */     }
/*     */     
/* 111 */     world.updateComparators(pos, this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updateNearbyRails(World world, BlockPos pos, BlockState state, boolean unpowering) {
/* 116 */     RailPlacementHelper railPlacementHelper = new RailPlacementHelper(world, pos, state);
/*     */     
/* 118 */     List<BlockPos> list = railPlacementHelper.getNeighbors(); for (BlockPos blockPos : list) {
/* 119 */       BlockState blockState = world.getBlockState(blockPos);
/* 120 */       world.updateNeighbor(blockState, blockPos, blockState.getBlock(), null, false);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 126 */     if (oldState.isOf(state.getBlock()))
/* 127 */       return;  BlockState blockState = updateCurves(state, world, pos, notify);
/* 128 */     updatePoweredStatus(world, pos, blockState);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Property<RailShape> getShapeProperty() {
/* 134 */     return (Property<RailShape>)SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/* 139 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/* 144 */     if (((Boolean)state.get((Property)POWERED)).booleanValue()) {
/* 145 */       List<CommandBlockMinecartEntity> list = getCarts(world, pos, CommandBlockMinecartEntity.class, cart -> true);
/* 146 */       if (!list.isEmpty()) {
/* 147 */         return ((CommandBlockMinecartEntity)list.get(0)).getCommandExecutor().getSuccessCount();
/*     */       }
/*     */       
/* 150 */       List<AbstractMinecartEntity> list2 = getCarts(world, pos, AbstractMinecartEntity.class, EntityPredicates.VALID_INVENTORIES);
/* 151 */       if (!list2.isEmpty()) {
/* 152 */         return ScreenHandler.calculateComparatorOutput((Inventory)list2.get(0));
/*     */       }
/*     */     } 
/*     */     
/* 156 */     return 0;
/*     */   }
/*     */   
/*     */   private <T extends AbstractMinecartEntity> List<T> getCarts(World world, BlockPos pos, Class<T> entityClass, Predicate<Entity> entityPredicate) {
/* 160 */     return world.getEntitiesByClass(entityClass, getCartDetectionBox(pos), entityPredicate);
/*     */   }
/*     */   
/*     */   private Box getCartDetectionBox(BlockPos pos) {
/* 164 */     double d = 0.2D;
/* 165 */     return new Box(pos.getX() + 0.2D, pos.getY(), pos.getZ() + 0.2D, (pos.getX() + 1) - 0.2D, (pos.getY() + 1) - 0.2D, (pos.getZ() + 1) - 0.2D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 170 */     RailShape railShape = (RailShape)state.get((Property)SHAPE);
/* 171 */     RailShape railShape2 = rotateShape(railShape, rotation);
/* 172 */     return (BlockState)state.with((Property)SHAPE, (Comparable)railShape2);
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 177 */     RailShape railShape = (RailShape)state.get((Property)SHAPE);
/* 178 */     RailShape railShape2 = mirrorShape(railShape, mirror);
/* 179 */     return (BlockState)state.with((Property)SHAPE, (Comparable)railShape2);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 184 */     builder.add(new Property[] { (Property)SHAPE, (Property)POWERED, (Property)WATERLOGGED });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\DetectorRailBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */