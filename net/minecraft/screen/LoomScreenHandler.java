/*     */ package net.minecraft.screen;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.entity.BannerPattern;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.BannerPatternsComponent;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.SimpleInventory;
/*     */ import net.minecraft.item.DyeItem;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BannerPatternTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.DyeColor;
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
/*     */ public class LoomScreenHandler
/*     */   extends ScreenHandler
/*     */ {
/*     */   private static final int NO_PATTERN = -1;
/*     */   private static final int INVENTORY_START = 4;
/*     */   private static final int INVENTORY_END = 31;
/*     */   private static final int HOTBAR_START = 31;
/*     */   private static final int HOTBAR_END = 40;
/*     */   private final ScreenHandlerContext context;
/*     */   final Property selectedPattern;
/*     */   private List<RegistryEntry<BannerPattern>> bannerPatterns;
/*     */   Runnable inventoryChangeListener;
/*     */   private final RegistryEntryLookup<BannerPattern> bannerPatternLookup;
/*     */   final Slot bannerSlot;
/*     */   final Slot dyeSlot;
/*     */   private final Slot patternSlot;
/*     */   private final Slot outputSlot;
/*     */   long lastTakeResultTime;
/*     */   private final Inventory input;
/*     */   private final Inventory output;
/*     */   
/*     */   public LoomScreenHandler(int syncId, PlayerInventory playerInventory) {
/*  59 */     this(syncId, playerInventory, ScreenHandlerContext.EMPTY);
/*     */   }
/*     */   
/*     */   public LoomScreenHandler(int syncId, PlayerInventory playerInventory, ScreenHandlerContext context) {
/*  63 */     super(ScreenHandlerType.LOOM, syncId); this.selectedPattern = Property.create(); this.bannerPatterns = List.of(); this.inventoryChangeListener = (() -> {  }); this.input = (Inventory)new SimpleInventory(this, 3) { public void markDirty() { super.markDirty(); this.field_7851.onContentChanged((Inventory)this); this.field_7851.inventoryChangeListener.run(); } }; this.output = (Inventory)new SimpleInventory(this, 1) { public void markDirty() { super.markDirty(); this.field_17324.inventoryChangeListener.run(); } }
/*  64 */       ; this.context = context;
/*  65 */     this.bannerSlot = addSlot(new Slot(this, this.input, 0, 13, 26)
/*     */         {
/*     */           public boolean canInsert(ItemStack stack) {
/*  68 */             return stack.getItem() instanceof net.minecraft.item.BannerItem;
/*     */           }
/*     */         });
/*  71 */     this.dyeSlot = addSlot(new Slot(this, this.input, 1, 33, 26)
/*     */         {
/*     */           public boolean canInsert(ItemStack stack) {
/*  74 */             return stack.getItem() instanceof DyeItem;
/*     */           }
/*     */         });
/*  77 */     this.patternSlot = addSlot(new Slot(this, this.input, 2, 23, 45)
/*     */         {
/*     */           public boolean canInsert(ItemStack stack) {
/*  80 */             return stack.contains(DataComponentTypes.PROVIDES_BANNER_PATTERNS);
/*     */           }
/*     */         });
/*  83 */     this.outputSlot = addSlot(new Slot(this, this.output, 0, 143, 57, context)
/*     */         {
/*     */           public boolean canInsert(ItemStack stack) {
/*  86 */             return false;
/*     */           }
/*     */ 
/*     */           
/*     */           public void onTakeItem(PlayerEntity player, ItemStack stack) {
/*  91 */             this.field_7855.bannerSlot.takeStack(1);
/*  92 */             this.field_7855.dyeSlot.takeStack(1);
/*  93 */             if (!this.field_7855.bannerSlot.hasStack() || !this.field_7855.dyeSlot.hasStack()) {
/*  94 */               this.field_7855.selectedPattern.set(-1);
/*     */             }
/*     */             
/*  97 */             this.field_17325.run((world, pos) -> {
/*     */                   long l = world.getTime();
/*     */                   if (this.field_7855.lastTakeResultTime != l) {
/*     */                     world.playSound(null, pos, SoundEvents.UI_LOOM_TAKE_RESULT, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */                     this.field_7855.lastTakeResultTime = l;
/*     */                   } 
/*     */                 });
/* 104 */             super.onTakeItem(player, stack);
/*     */           }
/*     */         });
/* 107 */     addPlayerSlots((Inventory)playerInventory, 8, 84);
/* 108 */     addProperty(this.selectedPattern);
/* 109 */     this.bannerPatternLookup = (RegistryEntryLookup<BannerPattern>)playerInventory.player.getRegistryManager().getOrThrow(RegistryKeys.BANNER_PATTERN);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUse(PlayerEntity player) {
/* 114 */     return canUse(this.context, player, Blocks.LOOM);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean onButtonClick(PlayerEntity player, int id) {
/* 119 */     if (id >= 0 && id < this.bannerPatterns.size()) {
/* 120 */       this.selectedPattern.set(id);
/* 121 */       updateOutputSlot(this.bannerPatterns.get(id));
/* 122 */       return true;
/*     */     } 
/* 124 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private List<RegistryEntry<BannerPattern>> getPatternsFor(ItemStack stack) {
/* 129 */     if (stack.isEmpty()) {
/* 130 */       return (List<RegistryEntry<BannerPattern>>)this.bannerPatternLookup.getOptional(BannerPatternTags.NO_ITEM_REQUIRED).map(ImmutableList::copyOf).orElse(ImmutableList.of());
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 135 */     TagKey<BannerPattern> tagKey = (TagKey<BannerPattern>)stack.get(DataComponentTypes.PROVIDES_BANNER_PATTERNS);
/* 136 */     return (tagKey != null) ? (List<RegistryEntry<BannerPattern>>)this.bannerPatternLookup.getOptional(tagKey).map(ImmutableList::copyOf).orElse(ImmutableList.of()) : List.of();
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean isPatternIndexValid(int index) {
/* 141 */     return (index >= 0 && index < this.bannerPatterns.size());
/*     */   }
/*     */   
/*     */   public void onContentChanged(Inventory inventory) {
/*     */     RegistryEntry<BannerPattern> registryEntry;
/* 146 */     ItemStack itemStack = this.bannerSlot.getStack();
/* 147 */     ItemStack itemStack2 = this.dyeSlot.getStack();
/* 148 */     ItemStack itemStack3 = this.patternSlot.getStack();
/* 149 */     if (itemStack.isEmpty() || itemStack2.isEmpty())
/*     */     
/*     */     { 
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
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 188 */       this.outputSlot.setStackNoCallbacks(ItemStack.EMPTY);
/* 189 */       this.bannerPatterns = List.of();
/* 190 */       this.selectedPattern.set(-1); return; }  int i = this.selectedPattern.get(); boolean bl = isPatternIndexValid(i); List<RegistryEntry<BannerPattern>> list = this.bannerPatterns; this.bannerPatterns = getPatternsFor(itemStack3); if (this.bannerPatterns.size() == 1) { this.selectedPattern.set(0); registryEntry = this.bannerPatterns.get(0); } else if (!bl) { this.selectedPattern.set(-1); registryEntry = null; } else { RegistryEntry<BannerPattern> registryEntry2 = list.get(i); int j = this.bannerPatterns.indexOf(registryEntry2); if (j != -1) { registryEntry = registryEntry2; this.selectedPattern.set(j); } else { registryEntry = null; this.selectedPattern.set(-1); }  }
/*     */      if (registryEntry != null) { BannerPatternsComponent bannerPatternsComponent = (BannerPatternsComponent)itemStack.getOrDefault(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT); boolean bl2 = (bannerPatternsComponent.layers().size() >= 6); if (bl2) { this.selectedPattern.set(-1); this.outputSlot.setStackNoCallbacks(ItemStack.EMPTY); }
/*     */       else { updateOutputSlot(registryEntry); }
/*     */        }
/*     */     else { this.outputSlot.setStackNoCallbacks(ItemStack.EMPTY); }
/* 195 */      sendContentUpdates(); } public List<RegistryEntry<BannerPattern>> getBannerPatterns() { return this.bannerPatterns; }
/*     */ 
/*     */   
/*     */   public int getSelectedPattern() {
/* 199 */     return this.selectedPattern.get();
/*     */   }
/*     */   
/*     */   public void setInventoryChangeListener(Runnable inventoryChangeListener) {
/* 203 */     this.inventoryChangeListener = inventoryChangeListener;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack quickMove(PlayerEntity player, int slot) {
/* 208 */     ItemStack itemStack = ItemStack.EMPTY;
/* 209 */     Slot slot2 = (Slot)this.slots.get(slot);
/* 210 */     if (slot2 != null && slot2.hasStack()) {
/* 211 */       ItemStack itemStack2 = slot2.getStack();
/* 212 */       itemStack = itemStack2.copy();
/* 213 */       if (slot == this.outputSlot.id)
/* 214 */       { if (!insertItem(itemStack2, 4, 40, true)) {
/* 215 */           return ItemStack.EMPTY;
/*     */         }
/*     */         
/* 218 */         slot2.onQuickTransfer(itemStack2, itemStack); }
/* 219 */       else if (slot == this.dyeSlot.id || slot == this.bannerSlot.id || slot == this.patternSlot.id)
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
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 239 */         if (!insertItem(itemStack2, 4, 40, false))
/* 240 */           return ItemStack.EMPTY;  } else if (itemStack2.getItem() instanceof net.minecraft.item.BannerItem) { if (!insertItem(itemStack2, this.bannerSlot.id, this.bannerSlot.id + 1, false)) return ItemStack.EMPTY;  } else if (itemStack2.getItem() instanceof DyeItem) { if (!insertItem(itemStack2, this.dyeSlot.id, this.dyeSlot.id + 1, false))
/*     */           return ItemStack.EMPTY;  } else if (itemStack2.contains(DataComponentTypes.PROVIDES_BANNER_PATTERNS)) { if (!insertItem(itemStack2, this.patternSlot.id, this.patternSlot.id + 1, false))
/*     */           return ItemStack.EMPTY;  } else if (slot >= 4 && slot < 31) { if (!insertItem(itemStack2, 31, 40, false))
/* 243 */           return ItemStack.EMPTY;  } else if (slot >= 31 && slot < 40 && !insertItem(itemStack2, 4, 31, false)) { return ItemStack.EMPTY; }  if (itemStack2.isEmpty()) {
/* 244 */         slot2.setStack(ItemStack.EMPTY);
/*     */       } else {
/* 246 */         slot2.markDirty();
/*     */       } 
/*     */       
/* 249 */       if (itemStack2.getCount() == itemStack.getCount()) {
/* 250 */         return ItemStack.EMPTY;
/*     */       }
/*     */       
/* 253 */       slot2.onTakeItem(player, itemStack2);
/*     */     } 
/*     */     
/* 256 */     return itemStack;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onClosed(PlayerEntity player) {
/* 261 */     super.onClosed(player);
/* 262 */     this.context.run((world, pos) -> dropInventory(playerEntity, this.input));
/*     */   }
/*     */   
/*     */   private void updateOutputSlot(RegistryEntry<BannerPattern> pattern) {
/* 266 */     ItemStack itemStack = this.bannerSlot.getStack();
/* 267 */     ItemStack itemStack2 = this.dyeSlot.getStack();
/* 268 */     ItemStack itemStack3 = ItemStack.EMPTY;
/* 269 */     if (!itemStack.isEmpty() && !itemStack2.isEmpty()) {
/* 270 */       itemStack3 = itemStack.copyWithCount(1);
/* 271 */       DyeColor dyeColor = ((DyeItem)itemStack2.getItem()).getColor();
/* 272 */       itemStack3.apply(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT, component -> (new BannerPatternsComponent.Builder()).addAll(component).add(registryEntry, dyeColor).build());
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 279 */     if (!ItemStack.areEqual(itemStack3, this.outputSlot.getStack())) {
/* 280 */       this.outputSlot.setStackNoCallbacks(itemStack3);
/*     */     }
/*     */   }
/*     */   
/*     */   public Slot getBannerSlot() {
/* 285 */     return this.bannerSlot;
/*     */   }
/*     */   
/*     */   public Slot getDyeSlot() {
/* 289 */     return this.dyeSlot;
/*     */   }
/*     */   
/*     */   public Slot getPatternSlot() {
/* 293 */     return this.patternSlot;
/*     */   }
/*     */   
/*     */   public Slot getOutputSlot() {
/* 297 */     return this.outputSlot;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\LoomScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */