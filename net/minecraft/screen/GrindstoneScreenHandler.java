/*     */ package net.minecraft.screen;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.ItemEnchantmentsComponent;
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.ExperienceOrbEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.CraftingResultInventory;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.SimpleInventory;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.EnchantmentTags;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GrindstoneScreenHandler
/*     */   extends ScreenHandler
/*     */ {
/*     */   public static final int field_30793 = 35;
/*     */   public static final int INPUT_1_ID = 0;
/*     */   public static final int INPUT_2_ID = 1;
/*     */   public static final int OUTPUT_ID = 2;
/*     */   private static final int INVENTORY_START = 3;
/*     */   private static final int INVENTORY_END = 30;
/*     */   private static final int HOTBAR_START = 30;
/*     */   private static final int HOTBAR_END = 39;
/*     */   private final Inventory result;
/*     */   final Inventory input;
/*     */   private final ScreenHandlerContext context;
/*     */   
/*     */   public GrindstoneScreenHandler(int syncId, PlayerInventory playerInventory) {
/*  45 */     this(syncId, playerInventory, ScreenHandlerContext.EMPTY);
/*     */   }
/*     */   
/*     */   public GrindstoneScreenHandler(int syncId, PlayerInventory playerInventory, ScreenHandlerContext context) {
/*  49 */     super(ScreenHandlerType.GRINDSTONE, syncId); this.result = (Inventory)new CraftingResultInventory(); this.input = (Inventory)new SimpleInventory(this, 2) { public void markDirty() { super.markDirty(); this.field_16776.onContentChanged((Inventory)this); } }
/*  50 */       ; this.context = context;
/*  51 */     addSlot(new Slot(this, this.input, 0, 49, 19)
/*     */         {
/*     */           public boolean canInsert(ItemStack stack) {
/*  54 */             return (stack.isDamageable() || EnchantmentHelper.hasEnchantments(stack));
/*     */           }
/*     */         });
/*  57 */     addSlot(new Slot(this, this.input, 1, 49, 40)
/*     */         {
/*     */           public boolean canInsert(ItemStack stack) {
/*  60 */             return (stack.isDamageable() || EnchantmentHelper.hasEnchantments(stack));
/*     */           }
/*     */         });
/*  63 */     addSlot(new Slot(this, this.result, 2, 129, 34, context)
/*     */         {
/*     */           public boolean canInsert(ItemStack stack) {
/*  66 */             return false;
/*     */           }
/*     */ 
/*     */           
/*     */           public void onTakeItem(PlayerEntity player, ItemStack stack) {
/*  71 */             this.field_16779.run((world, pos) -> {
/*     */                   if (world instanceof ServerWorld) {
/*     */                     ExperienceOrbEntity.spawn((ServerWorld)world, Vec3d.ofCenter((Vec3i)pos), getExperience(world));
/*     */                   }
/*     */                   
/*     */                   world.syncWorldEvent(1042, pos, 0);
/*     */                 });
/*  78 */             this.field_16780.input.setStack(0, ItemStack.EMPTY);
/*  79 */             this.field_16780.input.setStack(1, ItemStack.EMPTY);
/*     */           }
/*     */           
/*     */           private int getExperience(World world) {
/*  83 */             int i = 0;
/*  84 */             i += getExperience(this.field_16780.input.getStack(0));
/*  85 */             i += getExperience(this.field_16780.input.getStack(1));
/*  86 */             if (i > 0) {
/*  87 */               int j = (int)Math.ceil(i / 2.0D);
/*  88 */               return j + world.random.nextInt(j);
/*     */             } 
/*  90 */             return 0;
/*     */           }
/*     */ 
/*     */           
/*     */           private int getExperience(ItemStack stack) {
/*  95 */             int i = 0;
/*  96 */             ItemEnchantmentsComponent itemEnchantmentsComponent = EnchantmentHelper.getEnchantments(stack);
/*     */             
/*  98 */             for (Object2IntMap.Entry<RegistryEntry<Enchantment>> entry : (Iterable<Object2IntMap.Entry<RegistryEntry<Enchantment>>>)itemEnchantmentsComponent.getEnchantmentEntries()) {
/*  99 */               RegistryEntry<Enchantment> registryEntry = (RegistryEntry<Enchantment>)entry.getKey();
/* 100 */               int j = entry.getIntValue();
/* 101 */               if (!registryEntry.isIn(EnchantmentTags.CURSE)) {
/* 102 */                 i += ((Enchantment)registryEntry.value()).getMinPower(j);
/*     */               }
/*     */             } 
/*     */             
/* 106 */             return i;
/*     */           }
/*     */         });
/* 109 */     addPlayerSlots((Inventory)playerInventory, 8, 84);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onContentChanged(Inventory inventory) {
/* 114 */     super.onContentChanged(inventory);
/* 115 */     if (inventory == this.input) {
/* 116 */       updateResult();
/*     */     }
/*     */   }
/*     */   
/*     */   private void updateResult() {
/* 121 */     this.result.setStack(0, getOutputStack(this.input.getStack(0), this.input.getStack(1)));
/* 122 */     sendContentUpdates();
/*     */   }
/*     */   
/*     */   private ItemStack getOutputStack(ItemStack firstInput, ItemStack secondInput) {
/* 126 */     boolean bl = (!firstInput.isEmpty() || !secondInput.isEmpty());
/* 127 */     if (!bl)
/* 128 */       return ItemStack.EMPTY; 
/* 129 */     if (firstInput.getCount() > 1 || secondInput.getCount() > 1)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 138 */       return ItemStack.EMPTY; }  boolean bl2 = (!firstInput.isEmpty() && !secondInput.isEmpty());
/*     */     if (!bl2) {
/*     */       ItemStack itemStack = !firstInput.isEmpty() ? firstInput : secondInput;
/*     */       return !EnchantmentHelper.hasEnchantments(itemStack) ? ItemStack.EMPTY : grind(itemStack.copy());
/*     */     } 
/* 143 */     return combineItems(firstInput, secondInput); } private ItemStack combineItems(ItemStack firstInput, ItemStack secondInput) { if (!firstInput.isOf(secondInput.getItem())) {
/* 144 */       return ItemStack.EMPTY;
/*     */     }
/* 146 */     int i = Math.max(firstInput.getMaxDamage(), secondInput.getMaxDamage());
/* 147 */     int j = firstInput.getMaxDamage() - firstInput.getDamage();
/* 148 */     int k = secondInput.getMaxDamage() - secondInput.getDamage();
/* 149 */     int l = j + k + i * 5 / 100;
/* 150 */     int m = 1;
/* 151 */     if (!firstInput.isDamageable()) {
/* 152 */       if (firstInput.getMaxCount() < 2 || !ItemStack.areEqual(firstInput, secondInput)) {
/* 153 */         return ItemStack.EMPTY;
/*     */       }
/*     */       
/* 156 */       m = 2;
/*     */     } 
/*     */     
/* 159 */     ItemStack itemStack = firstInput.copyWithCount(m);
/* 160 */     if (itemStack.isDamageable()) {
/* 161 */       itemStack.set(DataComponentTypes.MAX_DAMAGE, Integer.valueOf(i));
/* 162 */       itemStack.setDamage(Math.max(i - l, 0));
/*     */     } 
/*     */     
/* 165 */     transferEnchantments(itemStack, secondInput);
/* 166 */     return grind(itemStack); }
/*     */ 
/*     */ 
/*     */   
/*     */   private void transferEnchantments(ItemStack target, ItemStack source) {
/* 171 */     EnchantmentHelper.apply(target, components -> {
/*     */           ItemEnchantmentsComponent itemEnchantmentsComponent = EnchantmentHelper.getEnchantments(itemStack);
/*     */           for (Object2IntMap.Entry<RegistryEntry<Enchantment>> entry : (Iterable<Object2IntMap.Entry<RegistryEntry<Enchantment>>>)itemEnchantmentsComponent.getEnchantmentEntries()) {
/*     */             RegistryEntry<Enchantment> registryEntry = (RegistryEntry<Enchantment>)entry.getKey();
/*     */             if (!registryEntry.isIn(EnchantmentTags.CURSE) || components.getLevel(registryEntry) == 0) {
/*     */               components.add(registryEntry, entry.getIntValue());
/*     */             }
/*     */           } 
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private ItemStack grind(ItemStack item) {
/* 185 */     ItemEnchantmentsComponent itemEnchantmentsComponent = EnchantmentHelper.apply(item, components -> components.remove(()));
/*     */     
/* 187 */     if (item.isOf(Items.ENCHANTED_BOOK) && itemEnchantmentsComponent.isEmpty()) {
/* 188 */       item = item.withItem((ItemConvertible)Items.BOOK);
/*     */     }
/*     */     
/* 191 */     int i = 0;
/*     */     
/* 193 */     for (int j = 0; j < itemEnchantmentsComponent.getSize(); j++) {
/* 194 */       i = AnvilScreenHandler.getNextCost(i);
/*     */     }
/*     */     
/* 197 */     item.set(DataComponentTypes.REPAIR_COST, Integer.valueOf(i));
/* 198 */     return item;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onClosed(PlayerEntity player) {
/* 203 */     super.onClosed(player);
/* 204 */     this.context.run((world, pos) -> dropInventory(playerEntity, this.input));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUse(PlayerEntity player) {
/* 209 */     return canUse(this.context, player, Blocks.GRINDSTONE);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack quickMove(PlayerEntity player, int slot) {
/* 214 */     ItemStack itemStack = ItemStack.EMPTY;
/* 215 */     Slot slot2 = (Slot)this.slots.get(slot);
/* 216 */     if (slot2 != null && slot2.hasStack()) {
/* 217 */       ItemStack itemStack2 = slot2.getStack();
/* 218 */       itemStack = itemStack2.copy();
/* 219 */       ItemStack itemStack3 = this.input.getStack(0);
/* 220 */       ItemStack itemStack4 = this.input.getStack(1);
/* 221 */       if (slot == 2)
/* 222 */       { if (!insertItem(itemStack2, 3, 39, true)) {
/* 223 */           return ItemStack.EMPTY;
/*     */         }
/*     */         
/* 226 */         slot2.onQuickTransfer(itemStack2, itemStack); }
/* 227 */       else if (slot == 0 || slot == 1)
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
/* 239 */         if (!insertItem(itemStack2, 3, 39, false))
/* 240 */           return ItemStack.EMPTY;  } else if (itemStack3.isEmpty() || itemStack4.isEmpty()) { if (!insertItem(itemStack2, 0, 2, false))
/*     */           return ItemStack.EMPTY;  } else if (slot >= 3 && slot < 30) { if (!insertItem(itemStack2, 30, 39, false))
/*     */           return ItemStack.EMPTY;  } else if (slot >= 30 && slot < 39 && !insertItem(itemStack2, 3, 30, false)) { return ItemStack.EMPTY; }
/* 243 */        if (itemStack2.isEmpty()) {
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
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\GrindstoneScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */