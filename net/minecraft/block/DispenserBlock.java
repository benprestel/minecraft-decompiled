/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.IdentityHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.dispenser.DispenserBehavior;
/*     */ import net.minecraft.block.dispenser.EquippableDispenserBehavior;
/*     */ import net.minecraft.block.dispenser.ItemDispenserBehavior;
/*     */ import net.minecraft.block.dispenser.ProjectileDispenserBehavior;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.DispenserBlockEntity;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.ItemScatterer;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPointer;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ public class DispenserBlock
/*     */   extends BlockWithEntity
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final MapCodec<DispenserBlock> CODEC = createCodec(DispenserBlock::new);
/*     */   public static final EnumProperty<Direction> FACING = FacingBlock.FACING;
/*     */   
/*     */   public MapCodec<? extends DispenserBlock> getCodec() {
/*  57 */     return CODEC;
/*     */   }
/*     */   public static final BooleanProperty TRIGGERED = Properties.TRIGGERED; private static final ItemDispenserBehavior DEFAULT_BEHAVIOR = new ItemDispenserBehavior(); public static final Map<Item, DispenserBehavior> BEHAVIORS = new IdentityHashMap<>(); private static final int SCHEDULED_TICK_DELAY = 4;
/*     */   public static void registerBehavior(ItemConvertible provider, DispenserBehavior behavior) {
/*  61 */     BEHAVIORS.put(provider.asItem(), behavior);
/*     */   }
/*     */   
/*     */   public static void registerProjectileBehavior(ItemConvertible projectile) {
/*  65 */     BEHAVIORS.put(projectile.asItem(), new ProjectileDispenserBehavior(projectile.asItem()));
/*     */   }
/*     */   
/*     */   public DispenserBlock(AbstractBlock.Settings settings) {
/*  69 */     super(settings);
/*  70 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)TRIGGERED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  75 */     if (!world.isClient) { BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof DispenserBlockEntity) { DispenserBlockEntity dispenserBlockEntity = (DispenserBlockEntity)blockEntity;
/*  76 */         player.openHandledScreen((NamedScreenHandlerFactory)dispenserBlockEntity);
/*  77 */         player.incrementStat((dispenserBlockEntity instanceof net.minecraft.block.entity.DropperBlockEntity) ? Stats.INSPECT_DROPPER : Stats.INSPECT_DISPENSER); }
/*     */        }
/*     */     
/*  80 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */   
/*     */   protected void dispense(ServerWorld world, BlockState state, BlockPos pos) {
/*  84 */     DispenserBlockEntity dispenserBlockEntity = world.getBlockEntity(pos, BlockEntityType.DISPENSER).orElse(null);
/*  85 */     if (dispenserBlockEntity == null) {
/*  86 */       LOGGER.warn("Ignoring dispensing attempt for Dispenser without matching block entity at {}", pos); return;
/*     */     } 
/*  88 */     BlockPointer blockPointer = new BlockPointer(world, pos, state, dispenserBlockEntity);
/*  89 */     int i = dispenserBlockEntity.chooseNonEmptySlot(world.random);
/*  90 */     if (i < 0) {
/*  91 */       world.syncWorldEvent(1001, pos, 0);
/*  92 */       world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_ACTIVATE, pos, GameEvent.Emitter.of(dispenserBlockEntity.getCachedState())); return;
/*     */     } 
/*  94 */     ItemStack itemStack = dispenserBlockEntity.getStack(i);
/*  95 */     DispenserBehavior dispenserBehavior = getBehaviorForItem((World)world, itemStack);
/*  96 */     if (dispenserBehavior != DispenserBehavior.NOOP) {
/*  97 */       dispenserBlockEntity.setStack(i, dispenserBehavior.dispense(blockPointer, itemStack));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected DispenserBehavior getBehaviorForItem(World world, ItemStack stack) {
/* 104 */     if (!stack.isItemEnabled(world.getEnabledFeatures())) {
/* 105 */       return (DispenserBehavior)DEFAULT_BEHAVIOR;
/*     */     }
/* 107 */     DispenserBehavior dispenserBehavior = BEHAVIORS.get(stack.getItem());
/* 108 */     return (dispenserBehavior != null) ? dispenserBehavior : getBehaviorForItem(stack);
/*     */   }
/*     */ 
/*     */   
/*     */   private static DispenserBehavior getBehaviorForItem(ItemStack stack) {
/* 113 */     return (DispenserBehavior)(stack.contains(DataComponentTypes.EQUIPPABLE) ? EquippableDispenserBehavior.INSTANCE : DEFAULT_BEHAVIOR);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/* 118 */     boolean bl = (world.isReceivingRedstonePower(pos) || world.isReceivingRedstonePower(pos.up()));
/* 119 */     boolean bl2 = ((Boolean)state.get((Property)TRIGGERED)).booleanValue();
/* 120 */     if (bl && !bl2) {
/* 121 */       world.scheduleBlockTick(pos, this, 4);
/* 122 */       world.setBlockState(pos, (BlockState)state.with((Property)TRIGGERED, Boolean.valueOf(true)), 2);
/* 123 */     } else if (!bl && bl2) {
/* 124 */       world.setBlockState(pos, (BlockState)state.with((Property)TRIGGERED, Boolean.valueOf(false)), 2);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 130 */     dispense(world, state, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 135 */     return (BlockEntity)new DispenserBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 140 */     return (BlockState)getDefaultState().with((Property)FACING, (Comparable)ctx.getPlayerLookDirection().getOpposite());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 145 */     ItemScatterer.onStateReplaced(state, (World)world, pos);
/*     */   }
/*     */   
/*     */   public static Position getOutputLocation(BlockPointer pointer) {
/* 149 */     return getOutputLocation(pointer, 0.7D, Vec3d.ZERO);
/*     */   }
/*     */   
/*     */   public static Position getOutputLocation(BlockPointer pointer, double facingOffset, Vec3d constantOffset) {
/* 153 */     Direction direction = (Direction)pointer.state().get((Property)FACING);
/*     */     
/* 155 */     return (Position)pointer.centerPos().add(facingOffset * direction
/* 156 */         .getOffsetX() + constantOffset.getX(), facingOffset * direction
/* 157 */         .getOffsetY() + constantOffset.getY(), facingOffset * direction
/* 158 */         .getOffsetZ() + constantOffset.getZ());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/* 164 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/* 169 */     return ScreenHandler.calculateComparatorOutput(world.getBlockEntity(pos));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 174 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 179 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 184 */     builder.add(new Property[] { (Property)FACING, (Property)TRIGGERED });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\DispenserBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */