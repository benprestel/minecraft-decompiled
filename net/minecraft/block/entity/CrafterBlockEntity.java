/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.CrafterBlock;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.Inventories;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.RecipeInputInventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.recipe.RecipeFinder;
/*     */ import net.minecraft.screen.CrafterScreenHandler;
/*     */ import net.minecraft.screen.PropertyDelegate;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ import net.minecraft.util.math.BlockPos;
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
/*     */ public class CrafterBlockEntity
/*     */   extends LootableContainerBlockEntity
/*     */   implements RecipeInputInventory
/*     */ {
/*     */   public static final int GRID_WIDTH = 3;
/*     */   public static final int GRID_HEIGHT = 3;
/*     */   public static final int GRID_SIZE = 9;
/*     */   public static final int SLOT_DISABLED = 1;
/*     */   public static final int SLOT_ENABLED = 0;
/*     */   public static final int TRIGGERED_PROPERTY = 9;
/*     */   public static final int PROPERTIES_COUNT = 10;
/*     */   private static final int DEFAULT_CRAFTING_TICKS_REMAINING = 0;
/*     */   private static final int DEFAULT_TRIGGERED = 0;
/*     */   private DefaultedList<ItemStack> inputStacks;
/*     */   private int craftingTicksRemaining;
/*     */   protected final PropertyDelegate propertyDelegate;
/*     */   
/*     */   public CrafterBlockEntity(BlockPos pos, BlockState state) {
/*  63 */     super(BlockEntityType.CRAFTER, pos, state); this.inputStacks = DefaultedList.ofSize(9, ItemStack.EMPTY); this.craftingTicksRemaining = 0; this.propertyDelegate = new PropertyDelegate(this) {
/*     */         private final int[] disabledSlots = new int[9]; private int triggered = 0; public int get(int index) { return (index == 9) ? this.triggered : this.disabledSlots[index]; } public void set(int index, int value) { if (index == 9) { this.triggered = value; }
/*     */           else { this.disabledSlots[index] = value; }
/*     */            } public int size() { return 10; }
/*     */       };
/*  68 */   } protected Text getContainerName() { return (Text)Text.translatable("container.crafter"); }
/*     */ 
/*     */ 
/*     */   
/*     */   protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) {
/*  73 */     return (ScreenHandler)new CrafterScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
/*     */   }
/*     */   
/*     */   public void setSlotEnabled(int slot, boolean enabled) {
/*  77 */     if (!canToggleSlot(slot))
/*  78 */       return;  this.propertyDelegate.set(slot, enabled ? 0 : 1);
/*  79 */     markDirty();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isSlotDisabled(int slot) {
/*  84 */     return (slot >= 0 && slot < 9) ? ((this.propertyDelegate.get(slot) == 1)) : false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isValid(int slot, ItemStack stack) {
/*  89 */     if (this.propertyDelegate.get(slot) == 1) {
/*  90 */       return false;
/*     */     }
/*  92 */     ItemStack itemStack = (ItemStack)this.inputStacks.get(slot);
/*  93 */     int i = itemStack.getCount();
/*  94 */     if (i >= itemStack.getMaxCount()) {
/*  95 */       return false;
/*     */     }
/*  97 */     return itemStack.isEmpty() ? true : (!betterSlotExists(i, itemStack, slot));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean betterSlotExists(int count, ItemStack stack, int slot) {
/* 103 */     for (int i = slot + 1; i < 9; i++) {
/* 104 */       if (!isSlotDisabled(i)) {
/* 105 */         ItemStack itemStack = getStack(i);
/* 106 */         if (itemStack.isEmpty() || (itemStack.getCount() < count && ItemStack.areItemsAndComponentsEqual(itemStack, stack))) {
/* 107 */           return true;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 112 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/* 117 */     super.readData(view);
/* 118 */     this.craftingTicksRemaining = view.getInt("crafting_ticks_remaining", 0);
/* 119 */     this.inputStacks = DefaultedList.ofSize(size(), ItemStack.EMPTY);
/* 120 */     if (!readLootTable(view)) {
/* 121 */       Inventories.readData(view, this.inputStacks);
/*     */     }
/*     */     
/* 124 */     for (int i = 0; i < 9; i++) {
/* 125 */       this.propertyDelegate.set(i, 0);
/*     */     }
/*     */     
/* 128 */     view.getOptionalIntArray("disabled_slots").ifPresent(slots -> {
/*     */           for (int i : slots) {
/*     */             if (canToggleSlot(i)) {
/*     */               this.propertyDelegate.set(i, 1);
/*     */             }
/*     */           } 
/*     */         });
/* 135 */     this.propertyDelegate.set(9, view.getInt("triggered", 0));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/* 140 */     super.writeData(view);
/* 141 */     view.putInt("crafting_ticks_remaining", this.craftingTicksRemaining);
/* 142 */     if (!writeLootTable(view)) {
/* 143 */       Inventories.writeData(view, this.inputStacks);
/*     */     }
/*     */     
/* 146 */     putDisabledSlots(view);
/* 147 */     putTriggered(view);
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/* 152 */     return 9;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 157 */     for (ItemStack itemStack : this.inputStacks) {
/* 158 */       if (!itemStack.isEmpty()) {
/* 159 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 163 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getStack(int slot) {
/* 168 */     return (ItemStack)this.inputStacks.get(slot);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStack(int slot, ItemStack stack) {
/* 173 */     if (isSlotDisabled(slot)) {
/* 174 */       setSlotEnabled(slot, true);
/*     */     }
/*     */     
/* 177 */     super.setStack(slot, stack);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canPlayerUse(PlayerEntity player) {
/* 182 */     return Inventory.canPlayerUse(this, player);
/*     */   }
/*     */ 
/*     */   
/*     */   public DefaultedList<ItemStack> getHeldStacks() {
/* 187 */     return this.inputStacks;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setHeldStacks(DefaultedList<ItemStack> inventory) {
/* 192 */     this.inputStacks = inventory;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 197 */     return 3;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 202 */     return 3;
/*     */   }
/*     */ 
/*     */   
/*     */   public void provideRecipeInputs(RecipeFinder finder) {
/* 207 */     for (ItemStack itemStack : this.inputStacks) {
/* 208 */       finder.addInputIfUsable(itemStack);
/*     */     }
/*     */   }
/*     */   
/*     */   private void putDisabledSlots(WriteView view) {
/* 213 */     IntArrayList intArrayList = new IntArrayList();
/*     */     
/* 215 */     for (int i = 0; i < 9; i++) {
/* 216 */       if (isSlotDisabled(i)) {
/* 217 */         intArrayList.add(i);
/*     */       }
/*     */     } 
/*     */     
/* 221 */     view.putIntArray("disabled_slots", intArrayList.toIntArray());
/*     */   }
/*     */   
/*     */   private void putTriggered(WriteView view) {
/* 225 */     view.putInt("triggered", this.propertyDelegate.get(9));
/*     */   }
/*     */   
/*     */   public void setTriggered(boolean triggered) {
/* 229 */     this.propertyDelegate.set(9, triggered ? 1 : 0);
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public boolean isTriggered() {
/* 234 */     return (this.propertyDelegate.get(9) == 1);
/*     */   }
/*     */   
/*     */   public static void tickCrafting(World world, BlockPos pos, BlockState state, CrafterBlockEntity blockEntity) {
/* 238 */     int i = blockEntity.craftingTicksRemaining - 1;
/* 239 */     if (i < 0)
/* 240 */       return;  blockEntity.craftingTicksRemaining = i;
/* 241 */     if (i == 0) {
/* 242 */       world.setBlockState(pos, (BlockState)state.with((Property)CrafterBlock.CRAFTING, Boolean.valueOf(false)), 3);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCraftingTicksRemaining(int craftingTicksRemaining) {
/* 248 */     this.craftingTicksRemaining = craftingTicksRemaining;
/*     */   }
/*     */   
/*     */   public int getComparatorOutput() {
/* 252 */     int i = 0;
/*     */     
/* 254 */     for (int j = 0; j < size(); j++) {
/* 255 */       ItemStack itemStack = getStack(j);
/* 256 */       if (!itemStack.isEmpty() || isSlotDisabled(j)) {
/* 257 */         i++;
/*     */       }
/*     */     } 
/*     */     
/* 261 */     return i;
/*     */   }
/*     */   
/*     */   private boolean canToggleSlot(int slot) {
/* 265 */     return (slot > -1 && slot < 9 && ((ItemStack)this.inputStacks.get(slot)).isEmpty());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\CrafterBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */