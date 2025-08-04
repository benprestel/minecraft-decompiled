/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.Inventories;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.screen.Generic3x3ContainerScreenHandler;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ 
/*     */ public class DispenserBlockEntity extends LootableContainerBlockEntity {
/*     */   public static final int INVENTORY_SIZE = 9;
/*     */   private DefaultedList<ItemStack> inventory;
/*     */   
/*     */   protected DispenserBlockEntity(BlockEntityType<?> blockEntityType, BlockPos blockPos, BlockState blockState) {
/*  21 */     super(blockEntityType, blockPos, blockState); this.inventory = DefaultedList.ofSize(9, ItemStack.EMPTY);
/*     */   }
/*     */   
/*     */   public DispenserBlockEntity(BlockPos pos, BlockState state) {
/*  25 */     this(BlockEntityType.DISPENSER, pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/*  30 */     return 9;
/*     */   }
/*     */   
/*     */   public int chooseNonEmptySlot(Random random) {
/*  34 */     generateLoot(null);
/*  35 */     int i = -1;
/*  36 */     int j = 1;
/*     */     
/*  38 */     for (int k = 0; k < this.inventory.size(); k++) {
/*  39 */       if (!((ItemStack)this.inventory.get(k)).isEmpty() && random.nextInt(j++) == 0) {
/*  40 */         i = k;
/*     */       }
/*     */     } 
/*     */     
/*  44 */     return i;
/*     */   }
/*     */   
/*     */   public ItemStack addToFirstFreeSlot(ItemStack stack) {
/*  48 */     int i = getMaxCount(stack);
/*     */     
/*  50 */     for (int j = 0; j < this.inventory.size(); j++) {
/*  51 */       ItemStack itemStack = (ItemStack)this.inventory.get(j);
/*  52 */       if (itemStack.isEmpty() || ItemStack.areItemsAndComponentsEqual(stack, itemStack)) {
/*  53 */         int k = Math.min(stack.getCount(), i - itemStack.getCount());
/*  54 */         if (k > 0) {
/*  55 */           if (itemStack.isEmpty()) {
/*  56 */             setStack(j, stack.split(k));
/*     */           } else {
/*  58 */             stack.decrement(k);
/*  59 */             itemStack.increment(k);
/*     */           } 
/*     */         }
/*     */         
/*  63 */         if (stack.isEmpty()) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  69 */     return stack;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Text getContainerName() {
/*  74 */     return (Text)Text.translatable("container.dispenser");
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/*  79 */     super.readData(view);
/*  80 */     this.inventory = DefaultedList.ofSize(size(), ItemStack.EMPTY);
/*  81 */     if (!readLootTable(view)) {
/*  82 */       Inventories.readData(view, this.inventory);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/*  88 */     super.writeData(view);
/*  89 */     if (!writeLootTable(view)) {
/*  90 */       Inventories.writeData(view, this.inventory);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected DefaultedList<ItemStack> getHeldStacks() {
/*  96 */     return this.inventory;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setHeldStacks(DefaultedList<ItemStack> inventory) {
/* 101 */     this.inventory = inventory;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) {
/* 106 */     return (ScreenHandler)new Generic3x3ContainerScreenHandler(syncId, playerInventory, this);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\DispenserBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */