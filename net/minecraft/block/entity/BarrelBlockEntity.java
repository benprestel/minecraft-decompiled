/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import net.minecraft.block.BarrelBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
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
/*     */ import net.minecraft.util.math.Vec3i;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BarrelBlockEntity
/*     */   extends LootableContainerBlockEntity
/*     */ {
/*     */   private DefaultedList<ItemStack> inventory;
/*     */   private final ViewerCountManager stateManager;
/*     */   
/*     */   public BarrelBlockEntity(BlockPos pos, BlockState state) {
/*  56 */     super(BlockEntityType.BARREL, pos, state); this.inventory = DefaultedList.ofSize(27, ItemStack.EMPTY); this.stateManager = new ViewerCountManager(this) {
/*     */         protected void onContainerOpen(World world, BlockPos pos, BlockState state) { this.field_27208.playSound(state, SoundEvents.BLOCK_BARREL_OPEN); this.field_27208.setOpen(state, true); } protected void onContainerClose(World world, BlockPos pos, BlockState state) { this.field_27208.playSound(state, SoundEvents.BLOCK_BARREL_CLOSE); this.field_27208.setOpen(state, false); } protected void onViewerCountUpdate(World world, BlockPos pos, BlockState state, int oldViewerCount, int newViewerCount) {} protected boolean isPlayerViewing(PlayerEntity player) { if (player.currentScreenHandler instanceof GenericContainerScreenHandler) {
/*     */             Inventory inventory = ((GenericContainerScreenHandler)player.currentScreenHandler).getInventory(); return (inventory == this.field_27208);
/*     */           }  return false; }
/*     */       };
/*  61 */   } protected void writeData(WriteView view) { super.writeData(view);
/*  62 */     if (!writeLootTable(view)) {
/*  63 */       Inventories.writeData(view, this.inventory);
/*     */     } }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/*  69 */     super.readData(view);
/*  70 */     this.inventory = DefaultedList.ofSize(size(), ItemStack.EMPTY);
/*  71 */     if (!readLootTable(view)) {
/*  72 */       Inventories.readData(view, this.inventory);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/*  78 */     return 27;
/*     */   }
/*     */ 
/*     */   
/*     */   protected DefaultedList<ItemStack> getHeldStacks() {
/*  83 */     return this.inventory;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setHeldStacks(DefaultedList<ItemStack> inventory) {
/*  88 */     this.inventory = inventory;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Text getContainerName() {
/*  93 */     return (Text)Text.translatable("container.barrel");
/*     */   }
/*     */ 
/*     */   
/*     */   protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) {
/*  98 */     return (ScreenHandler)GenericContainerScreenHandler.createGeneric9x3(syncId, playerInventory, this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onOpen(PlayerEntity player) {
/* 103 */     if (!this.removed && !player.isSpectator()) {
/* 104 */       this.stateManager.openContainer(player, getWorld(), getPos(), getCachedState());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onClose(PlayerEntity player) {
/* 110 */     if (!this.removed && !player.isSpectator()) {
/* 111 */       this.stateManager.closeContainer(player, getWorld(), getPos(), getCachedState());
/*     */     }
/*     */   }
/*     */   
/*     */   public void tick() {
/* 116 */     if (!this.removed) {
/* 117 */       this.stateManager.updateViewerCount(getWorld(), getPos(), getCachedState());
/*     */     }
/*     */   }
/*     */   
/*     */   void setOpen(BlockState state, boolean open) {
/* 122 */     this.world.setBlockState(getPos(), (BlockState)state.with((Property)BarrelBlock.OPEN, Boolean.valueOf(open)), 3);
/*     */   }
/*     */   
/*     */   void playSound(BlockState state, SoundEvent soundEvent) {
/* 126 */     Vec3i vec3i = ((Direction)state.get((Property)BarrelBlock.FACING)).getVector();
/* 127 */     double d = this.pos.getX() + 0.5D + vec3i.getX() / 2.0D;
/* 128 */     double e = this.pos.getY() + 0.5D + vec3i.getY() / 2.0D;
/* 129 */     double f = this.pos.getZ() + 0.5D + vec3i.getZ() / 2.0D;
/* 130 */     this.world.playSound(null, d, e, f, soundEvent, SoundCategory.BLOCKS, 0.5F, this.world.random.nextFloat() * 0.1F + 0.9F);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\BarrelBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */