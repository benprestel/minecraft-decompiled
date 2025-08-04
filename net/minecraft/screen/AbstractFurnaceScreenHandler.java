/*     */ package net.minecraft.screen;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.SimpleInventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.recipe.AbstractCookingRecipe;
/*     */ import net.minecraft.recipe.InputSlotFiller;
/*     */ import net.minecraft.recipe.RecipeEntry;
/*     */ import net.minecraft.recipe.RecipeFinder;
/*     */ import net.minecraft.recipe.RecipeInputProvider;
/*     */ import net.minecraft.recipe.RecipePropertySet;
/*     */ import net.minecraft.recipe.RecipeType;
/*     */ import net.minecraft.recipe.book.RecipeBookType;
/*     */ import net.minecraft.recipe.input.SingleStackRecipeInput;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.screen.slot.FurnaceFuelSlot;
/*     */ import net.minecraft.screen.slot.FurnaceOutputSlot;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class AbstractFurnaceScreenHandler
/*     */   extends AbstractRecipeScreenHandler
/*     */ {
/*     */   public static final int field_30738 = 0;
/*     */   public static final int field_30739 = 1;
/*     */   public static final int field_30740 = 2;
/*     */   public static final int field_30741 = 3;
/*     */   public static final int field_30742 = 4;
/*     */   private static final int field_30743 = 3;
/*     */   private static final int field_30744 = 30;
/*     */   private static final int field_30745 = 30;
/*     */   private static final int field_30746 = 39;
/*     */   final Inventory inventory;
/*     */   private final PropertyDelegate propertyDelegate;
/*     */   protected final World world;
/*     */   private final RecipeType<? extends AbstractCookingRecipe> recipeType;
/*     */   private final RecipePropertySet recipePropertySet;
/*     */   private final RecipeBookType category;
/*     */   
/*     */   protected AbstractFurnaceScreenHandler(ScreenHandlerType<?> type, RecipeType<? extends AbstractCookingRecipe> recipeType, RegistryKey<RecipePropertySet> recipePropertySetKey, RecipeBookType category, int syncId, PlayerInventory playerInventory) {
/*  51 */     this(type, recipeType, recipePropertySetKey, category, syncId, playerInventory, (Inventory)new SimpleInventory(3), new ArrayPropertyDelegate(4));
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
/*     */   protected AbstractFurnaceScreenHandler(ScreenHandlerType<?> type, RecipeType<? extends AbstractCookingRecipe> recipeType, RegistryKey<RecipePropertySet> recipePropertySetKey, RecipeBookType category, int syncId, PlayerInventory playerInventory, Inventory inventory, PropertyDelegate propertyDelegate) {
/*  64 */     super(type, syncId);
/*  65 */     this.recipeType = recipeType;
/*  66 */     this.category = category;
/*  67 */     checkSize(inventory, 3);
/*  68 */     checkDataCount(propertyDelegate, 4);
/*  69 */     this.inventory = inventory;
/*  70 */     this.propertyDelegate = propertyDelegate;
/*  71 */     this.world = playerInventory.player.getWorld();
/*  72 */     this.recipePropertySet = this.world.getRecipeManager().getPropertySet(recipePropertySetKey);
/*  73 */     addSlot(new Slot(inventory, 0, 56, 17));
/*  74 */     addSlot((Slot)new FurnaceFuelSlot(this, inventory, 1, 56, 53));
/*  75 */     addSlot((Slot)new FurnaceOutputSlot(playerInventory.player, inventory, 2, 116, 35));
/*  76 */     addPlayerSlots((Inventory)playerInventory, 8, 84);
/*  77 */     addProperties(propertyDelegate);
/*     */   }
/*     */ 
/*     */   
/*     */   public void populateRecipeFinder(RecipeFinder finder) {
/*  82 */     if (this.inventory instanceof RecipeInputProvider) {
/*  83 */       ((RecipeInputProvider)this.inventory).provideRecipeInputs(finder);
/*     */     }
/*     */   }
/*     */   
/*     */   public Slot getOutputSlot() {
/*  88 */     return (Slot)this.slots.get(2);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUse(PlayerEntity player) {
/*  93 */     return this.inventory.canPlayerUse(player);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack quickMove(PlayerEntity player, int slot) {
/*  98 */     ItemStack itemStack = ItemStack.EMPTY;
/*  99 */     Slot slot2 = (Slot)this.slots.get(slot);
/* 100 */     if (slot2 != null && slot2.hasStack()) {
/* 101 */       ItemStack itemStack2 = slot2.getStack();
/* 102 */       itemStack = itemStack2.copy();
/* 103 */       if (slot == 2)
/* 104 */       { if (!insertItem(itemStack2, 3, 39, true)) {
/* 105 */           return ItemStack.EMPTY;
/*     */         }
/*     */         
/* 108 */         slot2.onQuickTransfer(itemStack2, itemStack); }
/* 109 */       else if (slot == 1 || slot == 0)
/*     */       
/*     */       { 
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
/* 125 */         if (!insertItem(itemStack2, 3, 39, false))
/* 126 */           return ItemStack.EMPTY;  } else if (isSmeltable(itemStack2)) { if (!insertItem(itemStack2, 0, 1, false))
/*     */           return ItemStack.EMPTY;  } else if (isFuel(itemStack2)) { if (!insertItem(itemStack2, 1, 2, false))
/*     */           return ItemStack.EMPTY;  } else if (slot >= 3 && slot < 30) { if (!insertItem(itemStack2, 30, 39, false))
/* 129 */           return ItemStack.EMPTY;  } else if (slot >= 30 && slot < 39 && !insertItem(itemStack2, 3, 30, false)) { return ItemStack.EMPTY; }  if (itemStack2.isEmpty()) {
/* 130 */         slot2.setStack(ItemStack.EMPTY);
/*     */       } else {
/* 132 */         slot2.markDirty();
/*     */       } 
/*     */       
/* 135 */       if (itemStack2.getCount() == itemStack.getCount()) {
/* 136 */         return ItemStack.EMPTY;
/*     */       }
/*     */       
/* 139 */       slot2.onTakeItem(player, itemStack2);
/*     */     } 
/*     */     
/* 142 */     return itemStack;
/*     */   }
/*     */   
/*     */   protected boolean isSmeltable(ItemStack itemStack) {
/* 146 */     return this.recipePropertySet.canUse(itemStack);
/*     */   }
/*     */   
/*     */   protected boolean isFuel(ItemStack item) {
/* 150 */     return this.world.getFuelRegistry().isFuel(item);
/*     */   }
/*     */   
/*     */   public float getCookProgress() {
/* 154 */     int i = this.propertyDelegate.get(2);
/* 155 */     int j = this.propertyDelegate.get(3);
/* 156 */     return (j == 0 || i == 0) ? 0.0F : MathHelper.clamp(i / j, 0.0F, 1.0F);
/*     */   }
/*     */   
/*     */   public float getFuelProgress() {
/* 160 */     int i = this.propertyDelegate.get(1);
/* 161 */     if (i == 0) {
/* 162 */       i = 200;
/*     */     }
/*     */     
/* 165 */     return MathHelper.clamp(this.propertyDelegate.get(0) / i, 0.0F, 1.0F);
/*     */   }
/*     */   
/*     */   public boolean isBurning() {
/* 169 */     return (this.propertyDelegate.get(0) > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public RecipeBookType getCategory() {
/* 174 */     return this.category;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AbstractRecipeScreenHandler.PostFillAction fillInputSlots(boolean craftAll, boolean creative, RecipeEntry<?> recipe, ServerWorld world, PlayerInventory inventory) {
/* 181 */     List<Slot> list = List.of(getSlot(0), getSlot(2));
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
/* 197 */     RecipeEntry<AbstractCookingRecipe> recipeEntry = (RecipeEntry)recipe; return InputSlotFiller.fill(new InputSlotFiller.Handler<AbstractCookingRecipe>(this, list, world) { public void populateRecipeFinder(RecipeFinder finder) { this.field_52565.populateRecipeFinder(finder); } public void clear() { this.field_52564.forEach(slot -> slot.setStackNoCallbacks(ItemStack.EMPTY)); } public boolean matches(RecipeEntry<AbstractCookingRecipe> entry) { return ((AbstractCookingRecipe)entry.value()).matches(new SingleStackRecipeInput(this.field_52565.inventory.getStack(0)), (World)this.field_54594); } }1, 1, List.of(getSlot(0)), list, inventory, recipeEntry, craftAll, creative);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\AbstractFurnaceScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */