/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.ChestBlock;
/*     */ import net.minecraft.block.enums.ChestType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.DoubleInventory;
/*     */ import net.minecraft.inventory.Inventories;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.screen.GenericContainerScreenHandler;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ChestBlockEntity
/*     */   extends LootableContainerBlockEntity
/*     */   implements LidOpenable
/*     */ {
/*     */   private static final int VIEWER_COUNT_UPDATE_EVENT_TYPE = 1;
/*     */   private DefaultedList<ItemStack> inventory;
/*     */   private final ViewerCountManager stateManager;
/*     */   private final ChestLidAnimator lidAnimator;
/*     */   
/*     */   protected ChestBlockEntity(BlockEntityType<?> blockEntityType, BlockPos blockPos, BlockState blockState) {
/*  59 */     super(blockEntityType, blockPos, blockState); this.inventory = DefaultedList.ofSize(27, ItemStack.EMPTY); this.stateManager = new ViewerCountManager(this) { protected void onContainerOpen(World world, BlockPos pos, BlockState state) { ChestBlockEntity.playSound(world, pos, state, SoundEvents.BLOCK_CHEST_OPEN); } protected void onContainerClose(World world, BlockPos pos, BlockState state) { ChestBlockEntity.playSound(world, pos, state, SoundEvents.BLOCK_CHEST_CLOSE); } protected void onViewerCountUpdate(World world, BlockPos pos, BlockState state, int oldViewerCount, int newViewerCount) { this.field_27211.onViewerCountUpdate(world, pos, state, oldViewerCount, newViewerCount); } protected boolean isPlayerViewing(PlayerEntity player) { if (player.currentScreenHandler instanceof GenericContainerScreenHandler) { Inventory inventory = ((GenericContainerScreenHandler)player.currentScreenHandler).getInventory(); return (inventory == this.field_27211 || (inventory instanceof DoubleInventory && ((DoubleInventory)inventory).isPart(this.field_27211))); }  return false; } }; this.lidAnimator = new ChestLidAnimator();
/*     */   }
/*     */   
/*     */   public ChestBlockEntity(BlockPos pos, BlockState state) {
/*  63 */     this(BlockEntityType.CHEST, pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/*  68 */     return 27;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Text getContainerName() {
/*  73 */     return (Text)Text.translatable("container.chest");
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/*  78 */     super.readData(view);
/*  79 */     this.inventory = DefaultedList.ofSize(size(), ItemStack.EMPTY);
/*  80 */     if (!readLootTable(view)) {
/*  81 */       Inventories.readData(view, this.inventory);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/*  87 */     super.writeData(view);
/*  88 */     if (!writeLootTable(view)) {
/*  89 */       Inventories.writeData(view, this.inventory);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void clientTick(World world, BlockPos pos, BlockState state, ChestBlockEntity blockEntity) {
/*  94 */     blockEntity.lidAnimator.step();
/*     */   }
/*     */   
/*     */   static void playSound(World world, BlockPos pos, BlockState state, SoundEvent soundEvent) {
/*  98 */     ChestType chestType = (ChestType)state.get((Property)ChestBlock.CHEST_TYPE);
/*  99 */     if (chestType == ChestType.LEFT)
/* 100 */       return;  double d = pos.getX() + 0.5D;
/* 101 */     double e = pos.getY() + 0.5D;
/* 102 */     double f = pos.getZ() + 0.5D;
/* 103 */     if (chestType == ChestType.RIGHT) {
/* 104 */       Direction direction = ChestBlock.getFacing(state);
/* 105 */       d += direction.getOffsetX() * 0.5D;
/* 106 */       f += direction.getOffsetZ() * 0.5D;
/*     */     } 
/*     */     
/* 109 */     world.playSound(null, d, e, f, soundEvent, SoundCategory.BLOCKS, 0.5F, world.random.nextFloat() * 0.1F + 0.9F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean onSyncedBlockEvent(int type, int data) {
/* 115 */     if (type == 1) {
/* 116 */       this.lidAnimator.setOpen((data > 0));
/* 117 */       return true;
/*     */     } 
/* 119 */     return super.onSyncedBlockEvent(type, data);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onOpen(PlayerEntity player) {
/* 125 */     if (!this.removed && !player.isSpectator()) {
/* 126 */       this.stateManager.openContainer(player, getWorld(), getPos(), getCachedState());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onClose(PlayerEntity player) {
/* 132 */     if (!this.removed && !player.isSpectator()) {
/* 133 */       this.stateManager.closeContainer(player, getWorld(), getPos(), getCachedState());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected DefaultedList<ItemStack> getHeldStacks() {
/* 139 */     return this.inventory;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setHeldStacks(DefaultedList<ItemStack> inventory) {
/* 144 */     this.inventory = inventory;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getAnimationProgress(float tickProgress) {
/* 149 */     return this.lidAnimator.getProgress(tickProgress);
/*     */   }
/*     */   
/*     */   public static int getPlayersLookingInChestCount(BlockView world, BlockPos pos) {
/* 153 */     BlockState blockState = world.getBlockState(pos);
/* 154 */     if (blockState.hasBlockEntity()) {
/* 155 */       BlockEntity blockEntity = world.getBlockEntity(pos);
/* 156 */       if (blockEntity instanceof ChestBlockEntity) {
/* 157 */         return ((ChestBlockEntity)blockEntity).stateManager.getViewerCount();
/*     */       }
/*     */     } 
/*     */     
/* 161 */     return 0;
/*     */   }
/*     */   
/*     */   public static void copyInventory(ChestBlockEntity from, ChestBlockEntity to) {
/* 165 */     DefaultedList<ItemStack> defaultedList = from.getHeldStacks();
/* 166 */     from.setHeldStacks(to.getHeldStacks());
/* 167 */     to.setHeldStacks(defaultedList);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) {
/* 172 */     return (ScreenHandler)GenericContainerScreenHandler.createGeneric9x3(syncId, playerInventory, this);
/*     */   }
/*     */   
/*     */   public void onScheduledTick() {
/* 176 */     if (!this.removed) {
/* 177 */       this.stateManager.updateViewerCount(getWorld(), getPos(), getCachedState());
/*     */     }
/*     */   }
/*     */   
/*     */   protected void onViewerCountUpdate(World world, BlockPos pos, BlockState state, int oldViewerCount, int newViewerCount) {
/* 182 */     Block block = state.getBlock();
/* 183 */     world.addSyncedBlockEvent(pos, block, 1, newViewerCount);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\ChestBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */