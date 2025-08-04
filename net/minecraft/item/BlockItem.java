/*     */ package net.minecraft.item;
/*     */ 
/*     */ import java.util.Map;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.ShapeContext;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.BlockStateComponent;
/*     */ import net.minecraft.component.type.ContainerComponent;
/*     */ import net.minecraft.component.type.NbtComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.sound.BlockSoundGroup;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.storage.NbtWriteView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BlockItem
/*     */   extends Item
/*     */ {
/*     */   public BlockItem(Block block, Item.Settings settings) {
/*  39 */     super(settings);
/*  40 */     this.block = block;
/*     */   }
/*     */   @Deprecated
/*     */   private final Block block;
/*     */   public ActionResult useOnBlock(ItemUsageContext context) {
/*  45 */     ActionResult actionResult = place(new ItemPlacementContext(context));
/*  46 */     if (!actionResult.isAccepted() && context.getStack().contains(DataComponentTypes.CONSUMABLE))
/*  47 */       return use(context.getWorld(), context.getPlayer(), context.getHand()); 
/*  48 */     return actionResult;
/*     */   }
/*     */   
/*     */   public ActionResult place(ItemPlacementContext context) {
/*  52 */     if (!getBlock().isEnabled(context.getWorld().getEnabledFeatures()))
/*  53 */       return (ActionResult)ActionResult.FAIL; 
/*  54 */     if (!context.canPlace()) {
/*  55 */       return (ActionResult)ActionResult.FAIL;
/*     */     }
/*  57 */     ItemPlacementContext itemPlacementContext = getPlacementContext(context);
/*  58 */     if (itemPlacementContext == null) {
/*  59 */       return (ActionResult)ActionResult.FAIL;
/*     */     }
/*  61 */     BlockState blockState = getPlacementState(itemPlacementContext);
/*  62 */     if (blockState == null)
/*  63 */       return (ActionResult)ActionResult.FAIL; 
/*  64 */     if (!place(itemPlacementContext, blockState)) {
/*  65 */       return (ActionResult)ActionResult.FAIL;
/*     */     }
/*  67 */     BlockPos blockPos = itemPlacementContext.getBlockPos();
/*  68 */     World world = itemPlacementContext.getWorld();
/*  69 */     PlayerEntity playerEntity = itemPlacementContext.getPlayer();
/*  70 */     ItemStack itemStack = itemPlacementContext.getStack();
/*  71 */     BlockState blockState2 = world.getBlockState(blockPos);
/*  72 */     if (blockState2.isOf(blockState.getBlock())) {
/*  73 */       blockState2 = placeFromNbt(blockPos, world, itemStack, blockState2);
/*  74 */       postPlacement(blockPos, world, playerEntity, itemStack, blockState2);
/*  75 */       copyComponentsToBlockEntity(world, blockPos, itemStack);
/*  76 */       blockState2.getBlock().onPlaced(world, blockPos, blockState2, (LivingEntity)playerEntity, itemStack);
/*  77 */       if (playerEntity instanceof ServerPlayerEntity) {
/*  78 */         Criteria.PLACED_BLOCK.trigger((ServerPlayerEntity)playerEntity, blockPos, itemStack);
/*     */       }
/*     */     } 
/*     */     
/*  82 */     BlockSoundGroup blockSoundGroup = blockState2.getSoundGroup();
/*  83 */     world.playSound((Entity)playerEntity, blockPos, getPlaceSound(blockState2), SoundCategory.BLOCKS, (blockSoundGroup.getVolume() + 1.0F) / 2.0F, blockSoundGroup.getPitch() * 0.8F);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  91 */     world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_PLACE, blockPos, GameEvent.Emitter.of((Entity)playerEntity, blockState2));
/*  92 */     itemStack.decrementUnlessCreative(1, (LivingEntity)playerEntity);
/*  93 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected SoundEvent getPlaceSound(BlockState state) {
/* 100 */     return state.getSoundGroup().getPlaceSound();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ItemPlacementContext getPlacementContext(ItemPlacementContext context) {
/* 105 */     return context;
/*     */   }
/*     */   
/*     */   private static void copyComponentsToBlockEntity(World world, BlockPos pos, ItemStack stack) {
/* 109 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 110 */     if (blockEntity != null) {
/* 111 */       blockEntity.readComponents(stack);
/* 112 */       blockEntity.markDirty();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected boolean postPlacement(BlockPos pos, World world, @Nullable PlayerEntity player, ItemStack stack, BlockState state) {
/* 117 */     return writeNbtToBlockEntity(world, player, pos, stack);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected BlockState getPlacementState(ItemPlacementContext context) {
/* 122 */     BlockState blockState = getBlock().getPlacementState(context);
/* 123 */     return (blockState != null && canPlace(context, blockState)) ? blockState : null;
/*     */   }
/*     */   
/*     */   private BlockState placeFromNbt(BlockPos pos, World world, ItemStack stack, BlockState state) {
/* 127 */     BlockStateComponent blockStateComponent = (BlockStateComponent)stack.getOrDefault(DataComponentTypes.BLOCK_STATE, BlockStateComponent.DEFAULT);
/* 128 */     if (blockStateComponent.isEmpty()) {
/* 129 */       return state;
/*     */     }
/* 131 */     BlockState blockState = blockStateComponent.applyToState(state);
/* 132 */     if (blockState != state) {
/* 133 */       world.setBlockState(pos, blockState, 2);
/*     */     }
/*     */     
/* 136 */     return blockState;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlace(ItemPlacementContext context, BlockState state) {
/* 141 */     PlayerEntity playerEntity = context.getPlayer();
/* 142 */     return ((!checkStatePlacement() || state.canPlaceAt((WorldView)context.getWorld(), context.getBlockPos())) && context
/* 143 */       .getWorld().canPlace(state, context.getBlockPos(), ShapeContext.ofPlacement(playerEntity)));
/*     */   }
/*     */   
/*     */   protected boolean checkStatePlacement() {
/* 147 */     return true;
/*     */   }
/*     */   
/*     */   protected boolean place(ItemPlacementContext context, BlockState state) {
/* 151 */     return context.getWorld().setBlockState(context.getBlockPos(), state, 11);
/*     */   }
/*     */   
/*     */   public static boolean writeNbtToBlockEntity(World world, @Nullable PlayerEntity player, BlockPos pos, ItemStack stack) {
/* 155 */     if (world.isClient) {
/* 156 */       return false;
/*     */     }
/* 158 */     NbtComponent nbtComponent = (NbtComponent)stack.getOrDefault(DataComponentTypes.BLOCK_ENTITY_DATA, NbtComponent.DEFAULT);
/* 159 */     if (!nbtComponent.isEmpty()) {
/* 160 */       BlockEntityType<?> blockEntityType = (BlockEntityType)nbtComponent.getRegistryValueOfId((RegistryWrapper.WrapperLookup)world.getRegistryManager(), RegistryKeys.BLOCK_ENTITY_TYPE);
/* 161 */       if (blockEntityType == null) {
/* 162 */         return false;
/*     */       }
/*     */       
/* 165 */       BlockEntity blockEntity = world.getBlockEntity(pos);
/* 166 */       if (blockEntity != null) {
/* 167 */         BlockEntityType<?> blockEntityType2 = blockEntity.getType();
/* 168 */         if (blockEntityType2 != blockEntityType) {
/* 169 */           return false;
/*     */         }
/*     */         
/* 172 */         if (blockEntityType2.canPotentiallyExecuteCommands() && (player == null || !player.isCreativeLevelTwoOp()))
/*     */         {
/*     */ 
/*     */           
/* 176 */           return false; } 
/*     */         return nbtComponent.applyToBlockEntity(blockEntity, (RegistryWrapper.WrapperLookup)world.getRegistryManager());
/*     */       } 
/*     */     } 
/* 180 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean shouldShowOperatorBlockWarnings(ItemStack stack, @Nullable PlayerEntity player) {
/* 186 */     if (player != null && player.getPermissionLevel() >= 2) {
/* 187 */       NbtComponent nbtComponent = (NbtComponent)stack.get(DataComponentTypes.BLOCK_ENTITY_DATA);
/* 188 */       if (nbtComponent != null) {
/* 189 */         BlockEntityType<?> blockEntityType = (BlockEntityType)nbtComponent.getRegistryValueOfId((RegistryWrapper.WrapperLookup)player.getWorld().getRegistryManager(), RegistryKeys.BLOCK_ENTITY_TYPE);
/* 190 */         return (blockEntityType != null && blockEntityType.canPotentiallyExecuteCommands());
/*     */       } 
/*     */     } 
/*     */     
/* 194 */     return false;
/*     */   }
/*     */   
/*     */   public Block getBlock() {
/* 198 */     return this.block;
/*     */   }
/*     */   
/*     */   public void appendBlocks(Map<Block, Item> map, Item item) {
/* 202 */     map.put(getBlock(), item);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBeNested() {
/* 207 */     return !(getBlock() instanceof net.minecraft.block.ShulkerBoxBlock);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onItemEntityDestroyed(ItemEntity entity) {
/* 212 */     ContainerComponent containerComponent = entity.getStack().<ContainerComponent>set(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT);
/* 213 */     if (containerComponent != null) {
/* 214 */       ItemUsage.spawnItemContents(entity, containerComponent.iterateNonEmptyCopy());
/*     */     }
/*     */   }
/*     */   
/*     */   public static void setBlockEntityData(ItemStack stack, BlockEntityType<?> type, NbtWriteView view) {
/* 219 */     view.remove("id");
/* 220 */     if (view.isEmpty()) {
/* 221 */       stack.remove(DataComponentTypes.BLOCK_ENTITY_DATA);
/*     */     } else {
/* 223 */       BlockEntity.writeId((WriteView)view, type);
/* 224 */       stack.set(DataComponentTypes.BLOCK_ENTITY_DATA, NbtComponent.of(view.getNbt()));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public FeatureSet getRequiredFeatures() {
/* 230 */     return getBlock().getRequiredFeatures();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\BlockItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */