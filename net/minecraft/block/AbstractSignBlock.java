/*     */ package net.minecraft.block;
/*     */ import java.util.Arrays;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityTicker;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.SignBlockEntity;
/*     */ import net.minecraft.block.entity.SignText;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.SignChangingItem;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class AbstractSignBlock extends BlockWithEntity implements Waterloggable {
/*     */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;
/*     */   private static final VoxelShape SHAPE = Block.createColumnShape(8.0D, 0.0D, 16.0D);
/*     */   private final WoodType type;
/*     */   
/*     */   protected AbstractSignBlock(WoodType type, AbstractBlock.Settings settings) {
/*  45 */     super(settings);
/*  46 */     this.type = type;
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
/*     */ 
/*     */ 
/*     */   
/*     */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/*  63 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/*  64 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/*  67 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  72 */     return SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canMobSpawnInside(BlockState state) {
/*  77 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/*  82 */     return (BlockEntity)new SignBlockEntity(pos, state);
/*     */   }
/*     */   
/*     */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) { SignBlockEntity signBlockEntity;
/*     */     ServerWorld serverWorld;
/*  87 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof SignBlockEntity) { signBlockEntity = (SignBlockEntity)blockEntity;
/*     */ 
/*     */ 
/*     */ 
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
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 109 */       return (ActionResult)ActionResult.PASS; }
/*     */      Item item = stack.getItem(); SignChangingItem signChangingItem = (SignChangingItem)item, signChangingItem2 = (item instanceof SignChangingItem) ? signChangingItem : null; boolean bl = (signChangingItem2 != null && player.canModifyBlocks()); if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; }
/*     */     else { return (bl || signBlockEntity.isWaxed()) ? (ActionResult)ActionResult.SUCCESS : (ActionResult)ActionResult.CONSUME; }
/*     */      if (!bl || signBlockEntity.isWaxed() || isOtherPlayerEditing(player, signBlockEntity))
/*     */       return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;  boolean bl2 = signBlockEntity.isPlayerFacingFront(player); if (signChangingItem2.canUseOnSignText(signBlockEntity.getText(bl2), player) && signChangingItem2.useOnSign((World)serverWorld, signBlockEntity, bl2, player)) {
/*     */       signBlockEntity.runCommandClickEvent(serverWorld, player, pos, bl2); player.incrementStat(Stats.USED.getOrCreateStat(stack.getItem())); serverWorld.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, signBlockEntity.getPos(), GameEvent.Emitter.of((Entity)player, signBlockEntity.getCachedState())); stack.decrementUnlessCreative(1, (LivingEntity)player); return (ActionResult)ActionResult.SUCCESS;
/* 115 */     }  return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION; } protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) { SignBlockEntity signBlockEntity; ServerWorld serverWorld; BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof SignBlockEntity) { signBlockEntity = (SignBlockEntity)blockEntity;
/*     */ 
/*     */ 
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
/*     */ 
/*     */ 
/*     */       
/* 135 */       return (ActionResult)ActionResult.PASS; }  if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; }
/*     */     else { Util.getFatalOrPause(new IllegalStateException("Expected to only call this on server")); return (ActionResult)ActionResult.CONSUME; }
/*     */      boolean bl = signBlockEntity.isPlayerFacingFront(player); boolean bl2 = signBlockEntity.runCommandClickEvent(serverWorld, player, pos, bl); if (signBlockEntity.isWaxed()) { serverWorld.playSound(null, signBlockEntity.getPos(), signBlockEntity.getInteractionFailSound(), SoundCategory.BLOCKS); return (ActionResult)ActionResult.SUCCESS_SERVER; }
/*     */      if (bl2)
/*     */       return (ActionResult)ActionResult.SUCCESS_SERVER;  if (!isOtherPlayerEditing(player, signBlockEntity) && player.canModifyBlocks() && isTextLiteralOrEmpty(player, signBlockEntity, bl)) { openEditScreen(player, signBlockEntity, bl); return (ActionResult)ActionResult.SUCCESS_SERVER; }
/* 140 */      return (ActionResult)ActionResult.PASS; } private boolean isTextLiteralOrEmpty(PlayerEntity player, SignBlockEntity blockEntity, boolean front) { SignText signText = blockEntity.getText(front);
/* 141 */     return Arrays.<Text>stream(signText.getMessages(player.shouldFilterText()))
/* 142 */       .allMatch(message -> (message.equals(ScreenTexts.EMPTY) || message.getContent() instanceof net.minecraft.text.PlainTextContent)); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d getCenter(BlockState state) {
/* 148 */     return new Vec3d(0.5D, 0.5D, 0.5D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 153 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */   
/*     */   public WoodType getWoodType() {
/* 157 */     return this.type;
/*     */   }
/*     */   
/*     */   public static WoodType getWoodType(Block block) {
/*     */     WoodType woodType;
/* 162 */     if (block instanceof AbstractSignBlock) {
/* 163 */       woodType = ((AbstractSignBlock)block).getWoodType();
/*     */     } else {
/* 165 */       woodType = WoodType.OAK;
/*     */     } 
/*     */     
/* 168 */     return woodType;
/*     */   }
/*     */   
/*     */   public void openEditScreen(PlayerEntity player, SignBlockEntity blockEntity, boolean front) {
/* 172 */     blockEntity.setEditor(player.getUuid());
/* 173 */     player.openEditSignScreen(blockEntity, front);
/*     */   }
/*     */   
/*     */   private boolean isOtherPlayerEditing(PlayerEntity player, SignBlockEntity blockEntity) {
/* 177 */     UUID uUID = blockEntity.getEditor();
/* 178 */     return (uUID != null && !uUID.equals(player.getUuid()));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 184 */     return validateTicker(type, BlockEntityType.SIGN, SignBlockEntity::tick);
/*     */   }
/*     */   
/*     */   protected abstract MapCodec<? extends AbstractSignBlock> getCodec();
/*     */   
/*     */   public abstract float getRotationDegrees(BlockState paramBlockState);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AbstractSignBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */