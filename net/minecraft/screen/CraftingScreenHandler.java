/*     */ package net.minecraft.screen;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.CraftingResultInventory;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.RecipeInputInventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
/*     */ import net.minecraft.recipe.CraftingRecipe;
/*     */ import net.minecraft.recipe.RecipeEntry;
/*     */ import net.minecraft.recipe.RecipeType;
/*     */ import net.minecraft.recipe.book.RecipeBookType;
/*     */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*     */ import net.minecraft.recipe.input.RecipeInput;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class CraftingScreenHandler
/*     */   extends AbstractCraftingScreenHandler
/*     */ {
/*     */   private static final int field_52567 = 3;
/*     */   private static final int field_52568 = 3;
/*     */   public static final int RESULT_ID = 0;
/*     */   private static final int INPUT_START = 1;
/*     */   private static final int field_52569 = 9;
/*     */   private static final int INPUT_END = 10;
/*     */   
/*     */   public CraftingScreenHandler(int syncId, PlayerInventory playerInventory) {
/*  39 */     this(syncId, playerInventory, ScreenHandlerContext.EMPTY);
/*     */   }
/*     */   private static final int INVENTORY_START = 10; private static final int INVENTORY_END = 37; private static final int HOTBAR_START = 37; private static final int HOTBAR_END = 46; private final ScreenHandlerContext context; private final PlayerEntity player; private boolean filling;
/*     */   public CraftingScreenHandler(int syncId, PlayerInventory playerInventory, ScreenHandlerContext context) {
/*  43 */     super(ScreenHandlerType.CRAFTING, syncId, 3, 3);
/*  44 */     this.context = context;
/*  45 */     this.player = playerInventory.player;
/*  46 */     addResultSlot(this.player, 124, 35);
/*  47 */     addInputSlots(30, 17);
/*  48 */     addPlayerSlots((Inventory)playerInventory, 8, 84);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static void updateResult(ScreenHandler handler, ServerWorld world, PlayerEntity player, RecipeInputInventory craftingInventory, CraftingResultInventory resultInventory, @Nullable RecipeEntry<CraftingRecipe> recipe) {
/*  59 */     CraftingRecipeInput craftingRecipeInput = craftingInventory.createRecipeInput();
/*  60 */     ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)player;
/*  61 */     ItemStack itemStack = ItemStack.EMPTY;
/*  62 */     Optional<RecipeEntry<CraftingRecipe>> optional = world.getServer().getRecipeManager().getFirstMatch(RecipeType.CRAFTING, (RecipeInput)craftingRecipeInput, (World)world, recipe);
/*  63 */     if (optional.isPresent()) {
/*  64 */       RecipeEntry<CraftingRecipe> recipeEntry = optional.get();
/*  65 */       CraftingRecipe craftingRecipe = (CraftingRecipe)recipeEntry.value();
/*  66 */       if (resultInventory.shouldCraftRecipe(serverPlayerEntity, recipeEntry)) {
/*  67 */         ItemStack itemStack2 = craftingRecipe.craft((RecipeInput)craftingRecipeInput, (RegistryWrapper.WrapperLookup)world.getRegistryManager());
/*  68 */         if (itemStack2.isItemEnabled(world.getEnabledFeatures())) {
/*  69 */           itemStack = itemStack2;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  74 */     resultInventory.setStack(0, itemStack);
/*  75 */     handler.setReceivedStack(0, itemStack);
/*  76 */     serverPlayerEntity.networkHandler.sendPacket((Packet)new ScreenHandlerSlotUpdateS2CPacket(handler.syncId, handler.nextRevision(), 0, itemStack));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onContentChanged(Inventory inventory) {
/*  81 */     if (!this.filling) {
/*  82 */       this.context.run((world, pos) -> {
/*     */             if (world instanceof ServerWorld) {
/*     */               ServerWorld serverWorld = (ServerWorld)world;
/*     */               updateResult(this, serverWorld, this.player, this.craftingInventory, this.craftingResultInventory, (RecipeEntry<CraftingRecipe>)null);
/*     */             } 
/*     */           });
/*     */     }
/*     */   }
/*     */   
/*     */   public void onInputSlotFillStart() {
/*  92 */     this.filling = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onInputSlotFillFinish(ServerWorld world, RecipeEntry<CraftingRecipe> recipe) {
/*  97 */     this.filling = false;
/*  98 */     updateResult(this, world, this.player, this.craftingInventory, this.craftingResultInventory, recipe);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onClosed(PlayerEntity player) {
/* 103 */     super.onClosed(player);
/* 104 */     this.context.run((world, pos) -> dropInventory(playerEntity, (Inventory)this.craftingInventory));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUse(PlayerEntity player) {
/* 109 */     return canUse(this.context, player, Blocks.CRAFTING_TABLE);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack quickMove(PlayerEntity player, int slot) {
/* 114 */     ItemStack itemStack = ItemStack.EMPTY;
/* 115 */     Slot slot2 = (Slot)this.slots.get(slot);
/* 116 */     if (slot2 != null && slot2.hasStack()) {
/* 117 */       ItemStack itemStack2 = slot2.getStack();
/* 118 */       itemStack = itemStack2.copy();
/* 119 */       if (slot == 0) {
/* 120 */         itemStack2.getItem().onCraftByPlayer(itemStack2, player);
/* 121 */         if (!insertItem(itemStack2, 10, 46, true)) {
/* 122 */           return ItemStack.EMPTY;
/*     */         }
/*     */         
/* 125 */         slot2.onQuickTransfer(itemStack2, itemStack);
/* 126 */       } else if (slot >= 10 && slot < 46) {
/* 127 */         if (!insertItem(itemStack2, 1, 10, false)) {
/* 128 */           if (slot < 37) {
/* 129 */             if (!insertItem(itemStack2, 37, 46, false)) {
/* 130 */               return ItemStack.EMPTY;
/*     */             }
/* 132 */           } else if (!insertItem(itemStack2, 10, 37, false)) {
/* 133 */             return ItemStack.EMPTY;
/*     */           } 
/*     */         }
/* 136 */       } else if (!insertItem(itemStack2, 10, 46, false)) {
/* 137 */         return ItemStack.EMPTY;
/*     */       } 
/*     */       
/* 140 */       if (itemStack2.isEmpty()) {
/* 141 */         slot2.setStack(ItemStack.EMPTY);
/*     */       } else {
/* 143 */         slot2.markDirty();
/*     */       } 
/*     */       
/* 146 */       if (itemStack2.getCount() == itemStack.getCount()) {
/* 147 */         return ItemStack.EMPTY;
/*     */       }
/*     */       
/* 150 */       slot2.onTakeItem(player, itemStack2);
/* 151 */       if (slot == 0) {
/* 152 */         player.dropItem(itemStack2, false);
/*     */       }
/*     */     } 
/*     */     
/* 156 */     return itemStack;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canInsertIntoSlot(ItemStack stack, Slot slot) {
/* 161 */     return (slot.inventory != this.craftingResultInventory && super.canInsertIntoSlot(stack, slot));
/*     */   }
/*     */ 
/*     */   
/*     */   public Slot getOutputSlot() {
/* 166 */     return (Slot)this.slots.get(0);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Slot> getInputSlots() {
/* 171 */     return this.slots.subList(1, 10);
/*     */   }
/*     */ 
/*     */   
/*     */   public RecipeBookType getCategory() {
/* 176 */     return RecipeBookType.CRAFTING;
/*     */   }
/*     */ 
/*     */   
/*     */   protected PlayerEntity getPlayer() {
/* 181 */     return this.player;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\CraftingScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */