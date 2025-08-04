/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import java.util.Arrays;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.BrewingStandBlock;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.Inventories;
/*     */ import net.minecraft.inventory.SidedInventory;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.recipe.BrewingRecipeRegistry;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.screen.BrewingStandScreenHandler;
/*     */ import net.minecraft.screen.PropertyDelegate;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ItemScatterer;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public class BrewingStandBlockEntity
/*     */   extends LockableContainerBlockEntity
/*     */   implements SidedInventory
/*     */ {
/*     */   private static final int INPUT_SLOT_INDEX = 3;
/*     */   private static final int FUEL_SLOT_INDEX = 4;
/*     */   private static final int[] TOP_SLOTS = new int[] { 3 };
/*     */   private static final int[] BOTTOM_SLOTS = new int[] { 0, 1, 2, 3 };
/*     */   private static final int[] SIDE_SLOTS = new int[] { 0, 1, 2, 4 };
/*     */   public static final int MAX_FUEL_USES = 20;
/*     */   public static final int BREW_TIME_PROPERTY_INDEX = 0;
/*     */   public static final int FUEL_PROPERTY_INDEX = 1;
/*     */   public static final int PROPERTY_COUNT = 2;
/*     */   private static final short DEFAULT_BREW_TIME = 0;
/*     */   private static final byte DEFAULT_FUEL = 0;
/*     */   private DefaultedList<ItemStack> inventory;
/*     */   int brewTime;
/*     */   private boolean[] slotsEmptyLastTick;
/*     */   private Item itemBrewing;
/*     */   int fuel;
/*     */   protected final PropertyDelegate propertyDelegate;
/*     */   
/*     */   public BrewingStandBlockEntity(BlockPos pos, BlockState state) {
/*  74 */     super(BlockEntityType.BREWING_STAND, pos, state); this.inventory = DefaultedList.ofSize(5, ItemStack.EMPTY); this.propertyDelegate = new PropertyDelegate(this) {
/*     */         public int get(int index) { switch (index) { case 0: 
/*     */             case 1:  }  return 0; } public void set(int index, int value) { switch (index) { case 0: this.field_17382.brewTime = value; break;
/*     */             case 1: this.field_17382.fuel = value; break; }  } public int size() { return 2; }
/*     */       };
/*  79 */   } protected Text getContainerName() { return (Text)Text.translatable("container.brewing"); }
/*     */ 
/*     */ 
/*     */   
/*     */   public int size() {
/*  84 */     return this.inventory.size();
/*     */   }
/*     */ 
/*     */   
/*     */   protected DefaultedList<ItemStack> getHeldStacks() {
/*  89 */     return this.inventory;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setHeldStacks(DefaultedList<ItemStack> inventory) {
/*  94 */     this.inventory = inventory;
/*     */   }
/*     */   
/*     */   public static void tick(World world, BlockPos pos, BlockState state, BrewingStandBlockEntity blockEntity) {
/*  98 */     ItemStack itemStack = (ItemStack)blockEntity.inventory.get(4);
/*  99 */     if (blockEntity.fuel <= 0 && itemStack.isIn(ItemTags.BREWING_FUEL)) {
/* 100 */       blockEntity.fuel = 20;
/* 101 */       itemStack.decrement(1);
/* 102 */       markDirty(world, pos, state);
/*     */     } 
/*     */     
/* 105 */     boolean bl = canCraft(world.getBrewingRecipeRegistry(), blockEntity.inventory);
/* 106 */     boolean bl2 = (blockEntity.brewTime > 0);
/* 107 */     ItemStack itemStack2 = (ItemStack)blockEntity.inventory.get(3);
/* 108 */     if (bl2) {
/* 109 */       blockEntity.brewTime--;
/* 110 */       boolean bl3 = (blockEntity.brewTime == 0);
/* 111 */       if (bl3 && bl) {
/* 112 */         craft(world, pos, blockEntity.inventory);
/* 113 */       } else if (!bl || !itemStack2.isOf(blockEntity.itemBrewing)) {
/* 114 */         blockEntity.brewTime = 0;
/*     */       } 
/*     */       
/* 117 */       markDirty(world, pos, state);
/* 118 */     } else if (bl && blockEntity.fuel > 0) {
/* 119 */       blockEntity.fuel--;
/* 120 */       blockEntity.brewTime = 400;
/* 121 */       blockEntity.itemBrewing = itemStack2.getItem();
/* 122 */       markDirty(world, pos, state);
/*     */     } 
/*     */     
/* 125 */     boolean[] bls = blockEntity.getSlotsEmpty();
/* 126 */     if (!Arrays.equals(bls, blockEntity.slotsEmptyLastTick)) {
/* 127 */       blockEntity.slotsEmptyLastTick = bls;
/* 128 */       BlockState blockState = state;
/* 129 */       if (!(blockState.getBlock() instanceof BrewingStandBlock)) {
/*     */         return;
/*     */       }
/*     */       
/* 133 */       for (int i = 0; i < BrewingStandBlock.BOTTLE_PROPERTIES.length; i++) {
/* 134 */         blockState = (BlockState)blockState.with((Property)BrewingStandBlock.BOTTLE_PROPERTIES[i], Boolean.valueOf(bls[i]));
/*     */       }
/*     */       
/* 137 */       world.setBlockState(pos, blockState, 2);
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean[] getSlotsEmpty() {
/* 142 */     boolean[] bls = new boolean[3];
/*     */     
/* 144 */     for (int i = 0; i < 3; i++) {
/* 145 */       if (!((ItemStack)this.inventory.get(i)).isEmpty()) {
/* 146 */         bls[i] = true;
/*     */       }
/*     */     } 
/*     */     
/* 150 */     return bls;
/*     */   }
/*     */   
/*     */   private static boolean canCraft(BrewingRecipeRegistry brewingRecipeRegistry, DefaultedList<ItemStack> slots) {
/* 154 */     ItemStack itemStack = (ItemStack)slots.get(3);
/* 155 */     if (itemStack.isEmpty())
/* 156 */       return false; 
/* 157 */     if (!brewingRecipeRegistry.isValidIngredient(itemStack)) {
/* 158 */       return false;
/*     */     }
/* 160 */     for (int i = 0; i < 3; i++) {
/* 161 */       ItemStack itemStack2 = (ItemStack)slots.get(i);
/* 162 */       if (!itemStack2.isEmpty() && brewingRecipeRegistry.hasRecipe(itemStack2, itemStack)) {
/* 163 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 167 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void craft(World world, BlockPos pos, DefaultedList<ItemStack> slots) {
/* 172 */     ItemStack itemStack = (ItemStack)slots.get(3);
/* 173 */     BrewingRecipeRegistry brewingRecipeRegistry = world.getBrewingRecipeRegistry();
/*     */     
/* 175 */     for (int i = 0; i < 3; i++) {
/* 176 */       slots.set(i, brewingRecipeRegistry.craft(itemStack, (ItemStack)slots.get(i)));
/*     */     }
/*     */     
/* 179 */     itemStack.decrement(1);
/* 180 */     ItemStack itemStack2 = itemStack.getItem().getRecipeRemainder();
/* 181 */     if (!itemStack2.isEmpty()) {
/* 182 */       if (itemStack.isEmpty()) {
/* 183 */         itemStack = itemStack2;
/*     */       } else {
/* 185 */         ItemScatterer.spawn(world, pos.getX(), pos.getY(), pos.getZ(), itemStack2);
/*     */       } 
/*     */     }
/*     */     
/* 189 */     slots.set(3, itemStack);
/* 190 */     world.syncWorldEvent(1035, pos, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/* 195 */     super.readData(view);
/* 196 */     this.inventory = DefaultedList.ofSize(size(), ItemStack.EMPTY);
/* 197 */     Inventories.readData(view, this.inventory);
/* 198 */     this.brewTime = view.getShort("BrewTime", (short)0);
/* 199 */     if (this.brewTime > 0) {
/* 200 */       this.itemBrewing = ((ItemStack)this.inventory.get(3)).getItem();
/*     */     }
/*     */     
/* 203 */     this.fuel = view.getByte("Fuel", (byte)0);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/* 208 */     super.writeData(view);
/* 209 */     view.putShort("BrewTime", (short)this.brewTime);
/* 210 */     Inventories.writeData(view, this.inventory);
/* 211 */     view.putByte("Fuel", (byte)this.fuel);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isValid(int slot, ItemStack stack) {
/* 216 */     if (slot == 3) {
/* 217 */       BrewingRecipeRegistry brewingRecipeRegistry = (this.world != null) ? this.world.getBrewingRecipeRegistry() : BrewingRecipeRegistry.EMPTY;
/* 218 */       return brewingRecipeRegistry.isValidIngredient(stack);
/*     */     } 
/* 220 */     if (slot == 4)
/* 221 */       return stack.isIn(ItemTags.BREWING_FUEL); 
/* 222 */     return ((stack.isOf(Items.POTION) || stack.isOf(Items.SPLASH_POTION) || stack.isOf(Items.LINGERING_POTION) || stack.isOf(Items.GLASS_BOTTLE)) && getStack(slot).isEmpty());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int[] getAvailableSlots(Direction side) {
/* 229 */     if (side == Direction.UP) {
/* 230 */       return TOP_SLOTS;
/*     */     }
/* 232 */     return (side == Direction.DOWN) ? BOTTOM_SLOTS : SIDE_SLOTS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canInsert(int slot, ItemStack stack, @Nullable Direction dir) {
/* 238 */     return isValid(slot, stack);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canExtract(int slot, ItemStack stack, Direction dir) {
/* 243 */     return (slot == 3) ? stack.isOf(Items.GLASS_BOTTLE) : true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) {
/* 248 */     return (ScreenHandler)new BrewingStandScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\BrewingStandBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */