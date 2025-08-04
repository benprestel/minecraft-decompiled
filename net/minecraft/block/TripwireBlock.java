/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class TripwireBlock extends Block {
/*  32 */   public static final BooleanProperty POWERED = Properties.POWERED; public static final MapCodec<TripwireBlock> CODEC; public static final BooleanProperty ATTACHED = Properties.ATTACHED; public static final BooleanProperty DISARMED = Properties.DISARMED; public static final BooleanProperty NORTH = ConnectingBlock.NORTH; public static final BooleanProperty EAST = ConnectingBlock.EAST; public static final BooleanProperty SOUTH = ConnectingBlock.SOUTH; public static final BooleanProperty WEST = ConnectingBlock.WEST; private static final Map<Direction, BooleanProperty> FACING_PROPERTIES = HorizontalConnectingBlock.FACING_PROPERTIES; private static final VoxelShape ATTACHED_SHAPE = Block.createColumnShape(16.0D, 1.0D, 2.5D); private static final VoxelShape UNATTACHED_SHAPE = Block.createColumnShape(16.0D, 0.0D, 8.0D); private static final int SCHEDULED_TICK_DELAY = 10; private final Block hookBlock; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Registries.BLOCK.getCodec().fieldOf("hook").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, TripwireBlock::new)); }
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
/*     */   public MapCodec<TripwireBlock> getCodec() {
/*  50 */     return CODEC;
/*     */   }
/*     */   
/*     */   public TripwireBlock(Block hookBlock, AbstractBlock.Settings settings) {
/*  54 */     super(settings);
/*  55 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)POWERED, Boolean.valueOf(false))).with((Property)ATTACHED, Boolean.valueOf(false))).with((Property)DISARMED, Boolean.valueOf(false))).with((Property)NORTH, Boolean.valueOf(false))).with((Property)EAST, Boolean.valueOf(false))).with((Property)SOUTH, Boolean.valueOf(false))).with((Property)WEST, Boolean.valueOf(false)));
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
/*  66 */     this.hookBlock = hookBlock;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  71 */     return ((Boolean)state.get((Property)ATTACHED)).booleanValue() ? ATTACHED_SHAPE : UNATTACHED_SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  76 */     World world = ctx.getWorld();
/*  77 */     BlockPos blockPos = ctx.getBlockPos();
/*  78 */     return (BlockState)((BlockState)((BlockState)((BlockState)getDefaultState()
/*  79 */       .with((Property)NORTH, Boolean.valueOf(shouldConnectTo(world.getBlockState(blockPos.north()), Direction.NORTH))))
/*  80 */       .with((Property)EAST, Boolean.valueOf(shouldConnectTo(world.getBlockState(blockPos.east()), Direction.EAST))))
/*  81 */       .with((Property)SOUTH, Boolean.valueOf(shouldConnectTo(world.getBlockState(blockPos.south()), Direction.SOUTH))))
/*  82 */       .with((Property)WEST, Boolean.valueOf(shouldConnectTo(world.getBlockState(blockPos.west()), Direction.WEST)));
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
/*  96 */     if (direction.getAxis().isHorizontal())
/*  97 */       return (BlockState)state.with((Property)FACING_PROPERTIES.get(direction), Boolean.valueOf(shouldConnectTo(neighborState, direction))); 
/*  98 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 103 */     if (oldState.isOf(state.getBlock()))
/* 104 */       return;  update(world, pos, state);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 110 */     if (!moved) {
/* 111 */       update((World)world, pos, (BlockState)state.with((Property)POWERED, Boolean.valueOf(true)));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
/* 117 */     if (!world.isClient && !player.getMainHandStack().isEmpty() && player.getMainHandStack().isOf(Items.SHEARS)) {
/* 118 */       world.setBlockState(pos, (BlockState)state.with((Property)DISARMED, Boolean.valueOf(true)), 260);
/* 119 */       world.emitGameEvent((Entity)player, (RegistryEntry)GameEvent.SHEAR, pos);
/*     */     } 
/*     */     
/* 122 */     return super.onBreak(world, pos, state, player);
/*     */   }
/*     */   
/*     */   private void update(World world, BlockPos pos, BlockState state) {
/* 126 */     for (Direction direction : new Direction[] { Direction.SOUTH, Direction.WEST }) {
/* 127 */       for (int i = 1; i < 42; i++) {
/* 128 */         BlockPos blockPos = pos.offset(direction, i);
/* 129 */         BlockState blockState = world.getBlockState(blockPos);
/* 130 */         if (blockState.isOf(this.hookBlock)) {
/* 131 */           if (blockState.get((Property)TripwireHookBlock.FACING) == direction.getOpposite()) {
/* 132 */             TripwireHookBlock.update(world, blockPos, blockState, false, true, i, state);
/*     */           }
/*     */           
/*     */           break;
/*     */         } 
/* 137 */         if (!blockState.isOf(this)) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getInsideCollisionShape(BlockState state, BlockView world, BlockPos pos, Entity entity) {
/* 146 */     return state.getOutlineShape(world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/* 151 */     if (world.isClient)
/* 152 */       return;  if (((Boolean)state.get((Property)POWERED)).booleanValue())
/* 153 */       return;  updatePowered(world, pos, List.of(entity));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 160 */     if (!((Boolean)world.getBlockState(pos).get((Property)POWERED)).booleanValue())
/* 161 */       return;  updatePowered((World)world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   private void updatePowered(World world, BlockPos pos) {
/* 166 */     BlockState blockState = world.getBlockState(pos);
/* 167 */     List<? extends Entity> list = world.getOtherEntities(null, blockState.getOutlineShape((BlockView)world, pos).getBoundingBox().offset(pos));
/* 168 */     updatePowered(world, pos, list);
/*     */   }
/*     */   
/*     */   private void updatePowered(World world, BlockPos pos, List<? extends Entity> entities) {
/* 172 */     BlockState blockState = world.getBlockState(pos);
/* 173 */     boolean bl = ((Boolean)blockState.get((Property)POWERED)).booleanValue();
/* 174 */     boolean bl2 = false;
/* 175 */     if (!entities.isEmpty()) {
/* 176 */       for (Entity entity : entities) {
/* 177 */         if (!entity.canAvoidTraps()) {
/* 178 */           bl2 = true;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     }
/* 184 */     if (bl2 != bl) {
/* 185 */       blockState = (BlockState)blockState.with((Property)POWERED, Boolean.valueOf(bl2));
/* 186 */       world.setBlockState(pos, blockState, 3);
/* 187 */       update(world, pos, blockState);
/*     */     } 
/*     */     
/* 190 */     if (bl2) {
/* 191 */       world.scheduleBlockTick(new BlockPos((Vec3i)pos), this, 10);
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean shouldConnectTo(BlockState state, Direction facing) {
/* 196 */     return state.isOf(this.hookBlock) ? ((state.get((Property)TripwireHookBlock.FACING) == facing.getOpposite())) : state.isOf(this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 201 */     switch (null.field_11685[rotation.ordinal()]) {
/*     */       case 1:
/* 203 */         return (BlockState)((BlockState)((BlockState)((BlockState)state.with((Property)NORTH, state.get((Property)SOUTH))).with((Property)EAST, state.get((Property)WEST))).with((Property)SOUTH, state.get((Property)NORTH))).with((Property)WEST, state.get((Property)EAST));
/*     */ 
/*     */ 
/*     */       
/*     */       case 2:
/* 208 */         return (BlockState)((BlockState)((BlockState)((BlockState)state.with((Property)NORTH, state.get((Property)EAST))).with((Property)EAST, state.get((Property)SOUTH))).with((Property)SOUTH, state.get((Property)WEST))).with((Property)WEST, state.get((Property)NORTH));
/*     */ 
/*     */ 
/*     */       
/*     */       case 3:
/* 213 */         return (BlockState)((BlockState)((BlockState)((BlockState)state.with((Property)NORTH, state.get((Property)WEST))).with((Property)EAST, state.get((Property)NORTH))).with((Property)SOUTH, state.get((Property)EAST))).with((Property)WEST, state.get((Property)SOUTH));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 218 */     return state;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 224 */     switch (null.field_11684[mirror.ordinal()]) {
/*     */       case 1:
/* 226 */         return (BlockState)((BlockState)state.with((Property)NORTH, state.get((Property)SOUTH))).with((Property)SOUTH, state.get((Property)NORTH));
/*     */       case 2:
/* 228 */         return (BlockState)((BlockState)state.with((Property)EAST, state.get((Property)WEST))).with((Property)WEST, state.get((Property)EAST));
/*     */     } 
/* 230 */     return super.mirror(state, mirror);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 236 */     builder.add(new Property[] { (Property)POWERED, (Property)ATTACHED, (Property)DISARMED, (Property)NORTH, (Property)EAST, (Property)WEST, (Property)SOUTH });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\TripwireBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */