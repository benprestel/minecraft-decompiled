/*     */ package net.minecraft.screen;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.recipe.RecipeEntry;
/*     */ import net.minecraft.recipe.RecipeManager;
/*     */ import net.minecraft.recipe.RecipePropertySet;
/*     */ import net.minecraft.recipe.RecipeType;
/*     */ import net.minecraft.recipe.SmithingRecipe;
/*     */ import net.minecraft.recipe.input.RecipeInput;
/*     */ import net.minecraft.recipe.input.SmithingRecipeInput;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.screen.slot.ForgingSlotsManager;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SmithingScreenHandler
/*     */   extends ForgingScreenHandler
/*     */ {
/*     */   public static final int TEMPLATE_ID = 0;
/*     */   public static final int EQUIPMENT_ID = 1;
/*     */   public static final int MATERIAL_ID = 2;
/*     */   public static final int OUTPUT_ID = 3;
/*     */   public static final int TEMPLATE_X = 8;
/*     */   public static final int EQUIPMENT_X = 26;
/*     */   public static final int MATERIAL_X = 44;
/*     */   
/*     */   public SmithingScreenHandler(int syncId, PlayerInventory playerInventory) {
/*  40 */     this(syncId, playerInventory, ScreenHandlerContext.EMPTY);
/*     */   }
/*     */   private static final int OUTPUT_X = 98; public static final int SLOT_Y = 48; private final World world; private final RecipePropertySet basePropertySet; private final RecipePropertySet templatePropertySet; private final RecipePropertySet additionPropertySet; private final Property invalidRecipe;
/*     */   public SmithingScreenHandler(int syncId, PlayerInventory playerInventory, ScreenHandlerContext context) {
/*  44 */     this(syncId, playerInventory, context, playerInventory.player.getWorld());
/*     */   }
/*     */   
/*     */   private SmithingScreenHandler(int syncId, PlayerInventory playerInventory, ScreenHandlerContext context, World world) {
/*  48 */     super(ScreenHandlerType.SMITHING, syncId, playerInventory, context, createForgingSlotsManager(world.getRecipeManager())); this.invalidRecipe = Property.create();
/*  49 */     this.world = world;
/*  50 */     this.basePropertySet = world.getRecipeManager().getPropertySet(RecipePropertySet.SMITHING_BASE);
/*  51 */     this.templatePropertySet = world.getRecipeManager().getPropertySet(RecipePropertySet.SMITHING_TEMPLATE);
/*  52 */     this.additionPropertySet = world.getRecipeManager().getPropertySet(RecipePropertySet.SMITHING_ADDITION);
/*  53 */     addProperty(this.invalidRecipe).set(0);
/*     */   }
/*     */   
/*     */   private static ForgingSlotsManager createForgingSlotsManager(RecipeManager recipeManager) {
/*  57 */     RecipePropertySet recipePropertySet = recipeManager.getPropertySet(RecipePropertySet.SMITHING_BASE);
/*  58 */     RecipePropertySet recipePropertySet2 = recipeManager.getPropertySet(RecipePropertySet.SMITHING_TEMPLATE);
/*  59 */     RecipePropertySet recipePropertySet3 = recipeManager.getPropertySet(RecipePropertySet.SMITHING_ADDITION);
/*     */     
/*  61 */     Objects.requireNonNull(recipePropertySet2);
/*  62 */     Objects.requireNonNull(recipePropertySet);
/*  63 */     Objects.requireNonNull(recipePropertySet3); return ForgingSlotsManager.builder().input(0, 8, 48, recipePropertySet2::canUse).input(1, 26, 48, recipePropertySet::canUse).input(2, 44, 48, recipePropertySet3::canUse)
/*  64 */       .output(3, 98, 48)
/*  65 */       .build();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canUse(BlockState state) {
/*  70 */     return state.isOf(Blocks.SMITHING_TABLE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onTakeOutput(PlayerEntity player, ItemStack stack) {
/*  75 */     stack.onCraftByPlayer(player, stack.getCount());
/*  76 */     this.output.unlockLastRecipe(player, getInputStacks());
/*  77 */     decrementStack(0);
/*  78 */     decrementStack(1);
/*  79 */     decrementStack(2);
/*  80 */     this.context.run((world, pos) -> world.syncWorldEvent(1044, pos, 0));
/*     */   }
/*     */   
/*     */   private List<ItemStack> getInputStacks() {
/*  84 */     return List.of(this.input.getStack(0), this.input.getStack(1), this.input.getStack(2));
/*     */   }
/*     */   
/*     */   private SmithingRecipeInput createRecipeInput() {
/*  88 */     return new SmithingRecipeInput(this.input.getStack(0), this.input.getStack(1), this.input.getStack(2));
/*     */   }
/*     */   
/*     */   private void decrementStack(int slot) {
/*  92 */     ItemStack itemStack = this.input.getStack(slot);
/*  93 */     if (!itemStack.isEmpty()) {
/*  94 */       itemStack.decrement(1);
/*  95 */       this.input.setStack(slot, itemStack);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onContentChanged(Inventory inventory) {
/* 101 */     super.onContentChanged(inventory);
/* 102 */     if (this.world instanceof ServerWorld) {
/* 103 */       boolean bl = (getSlot(0).hasStack() && getSlot(1).hasStack() && getSlot(2).hasStack() && !getSlot(getResultSlotIndex()).hasStack());
/* 104 */       this.invalidRecipe.set(bl ? 1 : 0);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void updateResult() {
/*     */     Optional<RecipeEntry<SmithingRecipe>> optional;
/* 110 */     SmithingRecipeInput smithingRecipeInput = createRecipeInput();
/*     */     
/* 112 */     World world = this.world; if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 113 */       optional = serverWorld.getRecipeManager().getFirstMatch(RecipeType.SMITHING, (RecipeInput)smithingRecipeInput, (World)serverWorld); }
/*     */     else
/* 115 */     { optional = Optional.empty(); }
/*     */ 
/*     */     
/* 118 */     optional.ifPresentOrElse(recipe -> {
/*     */           ItemStack itemStack = ((SmithingRecipe)recipe.value()).craft((RecipeInput)smithingRecipeInput, (RegistryWrapper.WrapperLookup)this.world.getRegistryManager());
/*     */           this.output.setLastRecipe(recipe);
/*     */           this.output.setStack(0, itemStack);
/*     */         }() -> {
/*     */           this.output.setLastRecipe(null);
/*     */           this.output.setStack(0, ItemStack.EMPTY);
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canInsertIntoSlot(ItemStack stack, Slot slot) {
/* 130 */     return (slot.inventory != this.output && super.canInsertIntoSlot(stack, slot));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isValidIngredient(ItemStack stack) {
/* 135 */     if (this.templatePropertySet.canUse(stack) && !getSlot(0).hasStack()) {
/* 136 */       return true;
/*     */     }
/* 138 */     return (this.basePropertySet.canUse(stack) && !getSlot(1).hasStack()) ? true : ((this.additionPropertySet.canUse(stack) && !getSlot(2).hasStack()));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasInvalidRecipe() {
/* 143 */     return (this.invalidRecipe.get() > 0);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\SmithingScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */