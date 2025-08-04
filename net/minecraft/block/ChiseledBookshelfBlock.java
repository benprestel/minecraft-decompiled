/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.OptionalInt;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.ChiseledBookshelfBlockEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.ItemScatterer;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec2f;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ public class ChiseledBookshelfBlock
/*     */   extends BlockWithEntity
/*     */ {
/*     */   public static final MapCodec<ChiseledBookshelfBlock> CODEC = createCodec(ChiseledBookshelfBlock::new);
/*     */   private static final int MAX_BOOK_COUNT = 6;
/*     */   public static final int BOOK_HEIGHT = 3;
/*     */   public static final List<BooleanProperty> SLOT_OCCUPIED_PROPERTIES = List.of(Properties.SLOT_0_OCCUPIED, Properties.SLOT_1_OCCUPIED, Properties.SLOT_2_OCCUPIED, Properties.SLOT_3_OCCUPIED, Properties.SLOT_4_OCCUPIED, Properties.SLOT_5_OCCUPIED);
/*     */   
/*     */   public MapCodec<ChiseledBookshelfBlock> getCodec() {
/*  52 */     return CODEC;
/*     */   }
/*     */   
/*     */   public ChiseledBookshelfBlock(AbstractBlock.Settings settings) {
/*  56 */     super(settings);
/*  57 */     BlockState blockState = (BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)HorizontalFacingBlock.FACING, (Comparable)Direction.NORTH);
/*     */     
/*  59 */     for (BooleanProperty booleanProperty : SLOT_OCCUPIED_PROPERTIES) {
/*  60 */       blockState = (BlockState)blockState.with((Property)booleanProperty, Boolean.valueOf(false));
/*     */     }
/*     */     
/*  63 */     setDefaultState(blockState);
/*     */   }
/*     */   
/*     */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/*     */     ChiseledBookshelfBlockEntity chiseledBookshelfBlockEntity;
/*  68 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof ChiseledBookshelfBlockEntity) { chiseledBookshelfBlockEntity = (ChiseledBookshelfBlockEntity)blockEntity;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */        }
/*     */     
/*     */     else
/*     */     
/*     */     { 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  83 */       return (ActionResult)ActionResult.PASS; }
/*     */      if (!stack.isIn(ItemTags.BOOKSHELF_BOOKS))
/*     */       return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;  OptionalInt optionalInt = getSlotForHitPos(hit, state); if (optionalInt.isEmpty())
/*     */       return (ActionResult)ActionResult.PASS;  if (((Boolean)state.get((Property)SLOT_OCCUPIED_PROPERTIES.get(optionalInt.getAsInt()))).booleanValue())
/*     */       return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;  tryAddBook(world, pos, player, chiseledBookshelfBlockEntity, stack, optionalInt.getAsInt());
/*     */     return (ActionResult)ActionResult.SUCCESS; } protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) { ChiseledBookshelfBlockEntity chiseledBookshelfBlockEntity;
/*  89 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof ChiseledBookshelfBlockEntity) { chiseledBookshelfBlockEntity = (ChiseledBookshelfBlockEntity)blockEntity;
/*     */ 
/*     */ 
/*     */       
/*     */        }
/*     */     
/*     */     else
/*     */     
/*     */     { 
/*     */ 
/*     */       
/* 100 */       return (ActionResult)ActionResult.PASS; }
/*     */      OptionalInt optionalInt = getSlotForHitPos(hit, state); if (optionalInt.isEmpty())
/*     */       return (ActionResult)ActionResult.PASS;  if (!((Boolean)state.get((Property)SLOT_OCCUPIED_PROPERTIES.get(optionalInt.getAsInt()))).booleanValue())
/*     */       return (ActionResult)ActionResult.CONSUME; 
/*     */     tryRemoveBook(world, pos, player, chiseledBookshelfBlockEntity, optionalInt.getAsInt());
/* 105 */     return (ActionResult)ActionResult.SUCCESS; } private OptionalInt getSlotForHitPos(BlockHitResult hit, BlockState state) { return getHitPos(hit, (Direction)state.get((Property)HorizontalFacingBlock.FACING)).<OptionalInt>map(hitPos -> {
/*     */           int i = (hitPos.y >= 0.5F) ? 0 : 1;
/*     */           int j = getColumn(hitPos.x);
/*     */           return OptionalInt.of(j + i * 3);
/* 109 */         }).orElseGet(OptionalInt::empty); }
/*     */ 
/*     */   
/*     */   private static Optional<Vec2f> getHitPos(BlockHitResult hit, Direction facing) {
/* 113 */     Direction direction = hit.getSide();
/* 114 */     if (facing != direction) {
/* 115 */       return Optional.empty();
/*     */     }
/* 117 */     BlockPos blockPos = hit.getBlockPos().offset(direction);
/* 118 */     Vec3d vec3d = hit.getPos().subtract(blockPos.getX(), blockPos.getY(), blockPos.getZ());
/* 119 */     double d = vec3d.getX();
/* 120 */     double e = vec3d.getY();
/* 121 */     double f = vec3d.getZ();
/*     */     
/* 123 */     switch (null.field_41310[direction.ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: case 4: case 5: case 6: break; }  return 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 128 */       Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int getColumn(float x) {
/* 134 */     float f = 0.0625F;
/* 135 */     float g = 0.375F;
/* 136 */     if (x < 0.375F) {
/* 137 */       return 0;
/*     */     }
/* 139 */     float h = 0.6875F;
/* 140 */     return (x < 0.6875F) ? 1 : 2;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void tryAddBook(World world, BlockPos pos, PlayerEntity player, ChiseledBookshelfBlockEntity blockEntity, ItemStack stack, int slot) {
/* 145 */     if (world.isClient)
/* 146 */       return;  player.incrementStat(Stats.USED.getOrCreateStat(stack.getItem()));
/*     */ 
/*     */     
/* 149 */     SoundEvent soundEvent = stack.isOf(Items.ENCHANTED_BOOK) ? SoundEvents.BLOCK_CHISELED_BOOKSHELF_INSERT_ENCHANTED : SoundEvents.BLOCK_CHISELED_BOOKSHELF_INSERT;
/* 150 */     blockEntity.setStack(slot, stack.splitUnlessCreative(1, (LivingEntity)player));
/* 151 */     world.playSound(null, pos, soundEvent, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void tryRemoveBook(World world, BlockPos pos, PlayerEntity player, ChiseledBookshelfBlockEntity blockEntity, int slot) {
/* 156 */     if (world.isClient)
/* 157 */       return;  ItemStack itemStack = blockEntity.removeStack(slot, 1);
/*     */ 
/*     */     
/* 160 */     SoundEvent soundEvent = itemStack.isOf(Items.ENCHANTED_BOOK) ? SoundEvents.BLOCK_CHISELED_BOOKSHELF_PICKUP_ENCHANTED : SoundEvents.BLOCK_CHISELED_BOOKSHELF_PICKUP;
/* 161 */     world.playSound(null, pos, soundEvent, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 162 */     if (!player.getInventory().insertStack(itemStack)) {
/* 163 */       player.dropItem(itemStack, false);
/*     */     }
/*     */     
/* 166 */     world.emitGameEvent((Entity)player, (RegistryEntry)GameEvent.BLOCK_CHANGE, pos);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 173 */     return (BlockEntity)new ChiseledBookshelfBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 178 */     builder.add(new Property[] { (Property)HorizontalFacingBlock.FACING });
/* 179 */     Objects.requireNonNull(builder); SLOT_OCCUPIED_PROPERTIES.forEach(property -> builder.add(new Property[] { property }));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 184 */     ItemScatterer.onStateReplaced(state, (World)world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 189 */     return (BlockState)getDefaultState().with((Property)HorizontalFacingBlock.FACING, (Comparable)ctx.getHorizontalPlayerFacing().getOpposite());
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState rotate(BlockState state, BlockRotation rotation) {
/* 194 */     return (BlockState)state.with((Property)HorizontalFacingBlock.FACING, (Comparable)rotation.rotate((Direction)state.get((Property)HorizontalFacingBlock.FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState mirror(BlockState state, BlockMirror mirror) {
/* 199 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)HorizontalFacingBlock.FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/* 204 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/* 209 */     if (world.isClient()) {
/* 210 */       return 0;
/*     */     }
/* 212 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof ChiseledBookshelfBlockEntity) { ChiseledBookshelfBlockEntity chiseledBookshelfBlockEntity = (ChiseledBookshelfBlockEntity)blockEntity;
/* 213 */       return chiseledBookshelfBlockEntity.getLastInteractedSlot() + 1; }
/* 214 */      return 0;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\ChiseledBookshelfBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */