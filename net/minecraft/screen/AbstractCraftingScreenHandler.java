/*     */ package net.minecraft.screen;
/*     */ import java.util.List;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.CraftingResultInventory;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.RecipeInputInventory;
/*     */ import net.minecraft.recipe.CraftingRecipe;
/*     */ import net.minecraft.recipe.InputSlotFiller;
/*     */ import net.minecraft.recipe.RecipeEntry;
/*     */ import net.minecraft.recipe.RecipeFinder;
/*     */ import net.minecraft.recipe.input.RecipeInput;
/*     */ import net.minecraft.screen.slot.CraftingResultSlot;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ 
/*     */ public abstract class AbstractCraftingScreenHandler extends AbstractRecipeScreenHandler {
/*     */   private final int width;
/*     */   private final int height;
/*     */   protected final RecipeInputInventory craftingInventory;
/*     */   protected final CraftingResultInventory craftingResultInventory;
/*     */   
/*     */   public AbstractCraftingScreenHandler(ScreenHandlerType<?> type, int syncId, int width, int height) {
/*  24 */     super(type, syncId); this.craftingResultInventory = new CraftingResultInventory();
/*  25 */     this.width = width;
/*  26 */     this.height = height;
/*  27 */     this.craftingInventory = (RecipeInputInventory)new CraftingInventory(this, width, height);
/*     */   }
/*     */   
/*     */   protected Slot addResultSlot(PlayerEntity player, int x, int y) {
/*  31 */     return addSlot((Slot)new CraftingResultSlot(player, this.craftingInventory, (Inventory)this.craftingResultInventory, 0, x, y));
/*     */   }
/*     */   
/*     */   protected void addInputSlots(int x, int y) {
/*  35 */     for (int i = 0; i < this.width; i++) {
/*  36 */       for (int j = 0; j < this.height; j++) {
/*  37 */         addSlot(new Slot((Inventory)this.craftingInventory, j + i * this.width, x + j * 18, y + i * 18));
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AbstractRecipeScreenHandler.PostFillAction fillInputSlots(boolean craftAll, boolean creative, RecipeEntry<?> recipe, ServerWorld world, PlayerInventory inventory) {
/*  46 */     RecipeEntry<CraftingRecipe> recipeEntry = (RecipeEntry)recipe;
/*  47 */     onInputSlotFillStart();
/*     */ 
/*     */     
/*     */     try {
/*  51 */       List<Slot> list = getInputSlots();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  84 */       return InputSlotFiller.fill(new InputSlotFiller.Handler<CraftingRecipe>(this) { public void populateRecipeFinder(RecipeFinder finder) { this.field_52563.populateRecipeFinder(finder); } public void clear() { this.field_52563.craftingResultInventory.clear(); this.field_52563.craftingInventory.clear(); } public boolean matches(RecipeEntry<CraftingRecipe> entry) { return ((CraftingRecipe)entry.value()).matches((RecipeInput)this.field_52563.craftingInventory.createRecipeInput(), this.field_52563.getPlayer().getWorld()); } }this.width, this.height, list, list, inventory, recipeEntry, craftAll, creative);
/*     */     } finally {
/*     */       onInputSlotFillFinish(world, recipeEntry);
/*     */     } 
/*     */   }
/*     */   protected void onInputSlotFillStart() {}
/*     */   
/*     */   protected void onInputSlotFillFinish(ServerWorld world, RecipeEntry<CraftingRecipe> recipe) {}
/*     */   
/*     */   public abstract Slot getOutputSlot();
/*     */   
/*     */   public abstract List<Slot> getInputSlots();
/*     */   
/*     */   public int getWidth() {
/*  98 */     return this.width;
/*     */   }
/*     */   
/*     */   public int getHeight() {
/* 102 */     return this.height;
/*     */   }
/*     */ 
/*     */   
/*     */   protected abstract PlayerEntity getPlayer();
/*     */   
/*     */   public void populateRecipeFinder(RecipeFinder finder) {
/* 109 */     this.craftingInventory.provideRecipeInputs(finder);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\AbstractCraftingScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */