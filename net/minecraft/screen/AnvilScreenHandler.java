/*     */ package net.minecraft.screen;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import net.minecraft.block.AnvilBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.ItemEnchantmentsComponent;
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.screen.slot.ForgingSlotsManager;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.StringHelper;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class AnvilScreenHandler extends ForgingScreenHandler {
/*     */   public static final int INPUT_1_ID = 0;
/*     */   public static final int INPUT_2_ID = 1;
/*     */   public static final int OUTPUT_ID = 2;
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final boolean field_30752 = false;
/*     */   public static final int MAX_NAME_LENGTH = 50;
/*     */   private int repairItemUsage;
/*     */   @Nullable
/*     */   private String newItemName;
/*     */   private final Property levelCost;
/*     */   private boolean keepSecondSlot;
/*     */   private static final int field_30753 = 0;
/*     */   private static final int field_30754 = 1;
/*     */   private static final int field_30755 = 1;
/*     */   private static final int field_30747 = 1;
/*     */   private static final int field_30748 = 2;
/*     */   private static final int field_30749 = 1;
/*     */   private static final int field_30750 = 1;
/*     */   private static final int INPUT_1_X = 27;
/*     */   private static final int INPUT_2_X = 76;
/*     */   private static final int OUTPUT_X = 134;
/*     */   private static final int SLOT_Y = 47;
/*     */   
/*     */   public AnvilScreenHandler(int syncId, PlayerInventory inventory) {
/*  52 */     this(syncId, inventory, ScreenHandlerContext.EMPTY);
/*     */   }
/*     */   
/*     */   public AnvilScreenHandler(int syncId, PlayerInventory inventory, ScreenHandlerContext context) {
/*  56 */     super(ScreenHandlerType.ANVIL, syncId, inventory, context, getForgingSlotsManager()); this.levelCost = Property.create(); this.keepSecondSlot = false;
/*  57 */     addProperty(this.levelCost);
/*     */   }
/*     */   
/*     */   private static ForgingSlotsManager getForgingSlotsManager() {
/*  61 */     return ForgingSlotsManager.builder().input(0, 27, 47, stack -> true).input(1, 76, 47, stack -> true).output(2, 134, 47).build();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canUse(BlockState state) {
/*  66 */     return state.isIn(BlockTags.ANVIL);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canTakeOutput(PlayerEntity player, boolean present) {
/*  71 */     return ((player.isInCreativeMode() || player.experienceLevel >= this.levelCost.get()) && this.levelCost.get() > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onTakeOutput(PlayerEntity player, ItemStack stack) {
/*  76 */     if (!player.isInCreativeMode()) {
/*  77 */       player.addExperienceLevels(-this.levelCost.get());
/*     */     }
/*     */     
/*  80 */     if (this.repairItemUsage > 0) {
/*  81 */       ItemStack itemStack = this.input.getStack(1);
/*  82 */       if (!itemStack.isEmpty() && itemStack.getCount() > this.repairItemUsage) {
/*  83 */         itemStack.decrement(this.repairItemUsage);
/*  84 */         this.input.setStack(1, itemStack);
/*     */       } else {
/*  86 */         this.input.setStack(1, ItemStack.EMPTY);
/*     */       } 
/*  88 */     } else if (!this.keepSecondSlot) {
/*  89 */       this.input.setStack(1, ItemStack.EMPTY);
/*     */     } 
/*     */     
/*  92 */     this.levelCost.set(0);
/*  93 */     if (player instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)player;
/*  94 */       if (!StringHelper.isBlank(this.newItemName) && 
/*  95 */         !this.input.getStack(0).getName().getString().equals(this.newItemName)) {
/*  96 */         serverPlayerEntity.getTextStream().filterText(this.newItemName);
/*     */       } }
/*     */     
/*  99 */     this.input.setStack(0, ItemStack.EMPTY);
/* 100 */     this.context.run((world, pos) -> {
/*     */           BlockState blockState = world.getBlockState(pos);
/*     */           if (!playerEntity.isInCreativeMode() && blockState.isIn(BlockTags.ANVIL) && playerEntity.getRandom().nextFloat() < 0.12F) {
/*     */             BlockState blockState2 = AnvilBlock.getLandingState(blockState);
/*     */             if (blockState2 == null) {
/*     */               world.removeBlock(pos, false);
/*     */               world.syncWorldEvent(1029, pos, 0);
/*     */             } else {
/*     */               world.setBlockState(pos, blockState2, 2);
/*     */               world.syncWorldEvent(1030, pos, 0);
/*     */             } 
/*     */           } else {
/*     */             world.syncWorldEvent(1030, pos, 0);
/*     */           } 
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateResult() {
/* 119 */     ItemStack itemStack = this.input.getStack(0);
/* 120 */     this.keepSecondSlot = false;
/* 121 */     this.levelCost.set(1);
/* 122 */     int i = 0;
/* 123 */     long l = 0L;
/* 124 */     int j = 0;
/* 125 */     if (itemStack.isEmpty() || !EnchantmentHelper.canHaveEnchantments(itemStack))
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
/* 271 */       this.output.setStack(0, ItemStack.EMPTY);
/* 272 */       this.levelCost.set(0); return; }  ItemStack itemStack2 = itemStack.copy(); ItemStack itemStack3 = this.input.getStack(1); ItemEnchantmentsComponent.Builder builder = new ItemEnchantmentsComponent.Builder(EnchantmentHelper.getEnchantments(itemStack2)); l += ((Integer)itemStack.getOrDefault(DataComponentTypes.REPAIR_COST, Integer.valueOf(0))).intValue() + ((Integer)itemStack3.getOrDefault(DataComponentTypes.REPAIR_COST, Integer.valueOf(0))).intValue(); this.repairItemUsage = 0; if (!itemStack3.isEmpty()) { boolean bl = itemStack3.contains(DataComponentTypes.STORED_ENCHANTMENTS); if (itemStack2.isDamageable() && itemStack.canRepairWith(itemStack3)) { int k = Math.min(itemStack2.getDamage(), itemStack2.getMaxDamage() / 4); if (k <= 0) { this.output.setStack(0, ItemStack.EMPTY); this.levelCost.set(0); return; }  int m; for (m = 0; k > 0 && m < itemStack3.getCount(); m++) { int n = itemStack2.getDamage() - k; itemStack2.setDamage(n); i++; k = Math.min(itemStack2.getDamage(), itemStack2.getMaxDamage() / 4); }  this.repairItemUsage = m; } else { if (!bl && (!itemStack2.isOf(itemStack3.getItem()) || !itemStack2.isDamageable())) { this.output.setStack(0, ItemStack.EMPTY); this.levelCost.set(0); return; }  if (itemStack2.isDamageable() && !bl) { int k = itemStack.getMaxDamage() - itemStack.getDamage(); int m = itemStack3.getMaxDamage() - itemStack3.getDamage(); int n = m + itemStack2.getMaxDamage() * 12 / 100; int o = k + n; int p = itemStack2.getMaxDamage() - o; if (p < 0) p = 0;  if (p < itemStack2.getDamage()) { itemStack2.setDamage(p); i += 2; }  }  ItemEnchantmentsComponent itemEnchantmentsComponent = EnchantmentHelper.getEnchantments(itemStack3); boolean bl2 = false; boolean bl3 = false; for (Object2IntMap.Entry<RegistryEntry<Enchantment>> entry : (Iterable<Object2IntMap.Entry<RegistryEntry<Enchantment>>>)itemEnchantmentsComponent.getEnchantmentEntries()) { RegistryEntry<Enchantment> registryEntry = (RegistryEntry<Enchantment>)entry.getKey(); int q = builder.getLevel(registryEntry); int r = entry.getIntValue(); r = (q == r) ? (r + 1) : Math.max(r, q); Enchantment enchantment = (Enchantment)registryEntry.value(); boolean bl4 = enchantment.isAcceptableItem(itemStack); if (this.player.isInCreativeMode() || itemStack.isOf(Items.ENCHANTED_BOOK)) bl4 = true;  for (RegistryEntry<Enchantment> registryEntry2 : (Iterable<RegistryEntry<Enchantment>>)builder.getEnchantments()) { if (!registryEntry2.equals(registryEntry) && !Enchantment.canBeCombined(registryEntry, registryEntry2)) { bl4 = false; i++; }  }  if (!bl4) { bl3 = true; continue; }  bl2 = true; if (r > enchantment.getMaxLevel()) r = enchantment.getMaxLevel();  builder.set(registryEntry, r); int s = enchantment.getAnvilCost(); if (bl) s = Math.max(1, s / 2);  i += s * r; if (itemStack.getCount() > 1) i = 40;  }  if (bl3 && !bl2) { this.output.setStack(0, ItemStack.EMPTY); this.levelCost.set(0); return; }  }  }  if (this.newItemName == null || StringHelper.isBlank(this.newItemName)) { if (itemStack.contains(DataComponentTypes.CUSTOM_NAME)) { j = 1; i += j; itemStack2.remove(DataComponentTypes.CUSTOM_NAME); }  } else if (!this.newItemName.equals(itemStack.getName().getString())) { j = 1; i += j; itemStack2.set(DataComponentTypes.CUSTOM_NAME, Text.literal(this.newItemName)); }  int t = (i <= 0) ? 0 : (int)MathHelper.clamp(l + i, 0L, 2147483647L); this.levelCost.set(t); if (i <= 0)
/*     */       itemStack2 = ItemStack.EMPTY;  if (j == i && j > 0) { if (this.levelCost.get() >= 40)
/*     */         this.levelCost.set(39);  this.keepSecondSlot = true; }  if (this.levelCost.get() >= 40 && !this.player.isInCreativeMode())
/*     */       itemStack2 = ItemStack.EMPTY;  if (!itemStack2.isEmpty()) { int k = ((Integer)itemStack2.getOrDefault(DataComponentTypes.REPAIR_COST, Integer.valueOf(0))).intValue(); if (k < ((Integer)itemStack3.getOrDefault(DataComponentTypes.REPAIR_COST, Integer.valueOf(0))).intValue())
/*     */         k = ((Integer)itemStack3.getOrDefault(DataComponentTypes.REPAIR_COST, Integer.valueOf(0))).intValue();  if (j != i || j == 0)
/* 277 */         k = getNextCost(k);  itemStack2.set(DataComponentTypes.REPAIR_COST, Integer.valueOf(k)); EnchantmentHelper.set(itemStack2, builder.build()); }  this.output.setStack(0, itemStack2); sendContentUpdates(); } public static int getNextCost(int cost) { return (int)Math.min(cost * 2L + 1L, 2147483647L); }
/*     */ 
/*     */   
/*     */   public boolean setNewItemName(String newItemName) {
/* 281 */     String string = sanitize(newItemName);
/* 282 */     if (string == null || string.equals(this.newItemName))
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
/* 296 */       return false; }  this.newItemName = string; if (getSlot(2).hasStack()) {
/*     */       ItemStack itemStack = getSlot(2).getStack(); if (StringHelper.isBlank(string)) {
/*     */         itemStack.remove(DataComponentTypes.CUSTOM_NAME);
/*     */       } else {
/*     */         itemStack.set(DataComponentTypes.CUSTOM_NAME, Text.literal(string));
/*     */       } 
/* 302 */     }  updateResult(); return true; } @Nullable private static String sanitize(String name) { String string = StringHelper.stripInvalidChars(name);
/* 303 */     return (string.length() <= 50) ? string : null; }
/*     */ 
/*     */   
/*     */   public int getLevelCost() {
/* 307 */     return this.levelCost.get();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\AnvilScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */