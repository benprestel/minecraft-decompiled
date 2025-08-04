/*     */ package net.minecraft.screen;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.EnchantingTableBlock;
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.enchantment.EnchantmentLevelEntry;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.SimpleInventory;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.EnchantmentTags;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.collection.IndexedIterable;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ 
/*     */ public class EnchantmentScreenHandler
/*     */   extends ScreenHandler
/*     */ {
/*     */   static final Identifier EMPTY_LAPIS_LAZULI_SLOT_TEXTURE = Identifier.ofVanilla("container/slot/lapis_lazuli");
/*     */   private final Inventory inventory;
/*     */   private final ScreenHandlerContext context;
/*     */   private final Random random;
/*     */   private final Property seed;
/*     */   public final int[] enchantmentPower;
/*     */   public final int[] enchantmentId;
/*     */   public final int[] enchantmentLevel;
/*     */   
/*     */   public EnchantmentScreenHandler(int syncId, PlayerInventory playerInventory) {
/*  50 */     this(syncId, playerInventory, ScreenHandlerContext.EMPTY);
/*     */   }
/*     */   
/*     */   public EnchantmentScreenHandler(int syncId, PlayerInventory playerInventory, ScreenHandlerContext context) {
/*  54 */     super(ScreenHandlerType.ENCHANTMENT, syncId); this.inventory = (Inventory)new SimpleInventory(this, 2) { public void markDirty() { super.markDirty(); this.field_7815.onContentChanged((Inventory)this); } }; this.random = Random.create(); this.seed = Property.create(); this.enchantmentPower = new int[3]; this.enchantmentId = new int[] { -1, -1, -1 }; this.enchantmentLevel = new int[] { -1, -1, -1 };
/*  55 */     this.context = context;
/*  56 */     addSlot(new Slot(this, this.inventory, 0, 15, 47)
/*     */         {
/*     */           public int getMaxItemCount() {
/*  59 */             return 1;
/*     */           }
/*     */         });
/*  62 */     addSlot(new Slot(this, this.inventory, 1, 35, 47)
/*     */         {
/*     */           public boolean canInsert(ItemStack stack) {
/*  65 */             return stack.isOf(Items.LAPIS_LAZULI);
/*     */           }
/*     */ 
/*     */           
/*     */           public Identifier getBackgroundSprite() {
/*  70 */             return EnchantmentScreenHandler.EMPTY_LAPIS_LAZULI_SLOT_TEXTURE;
/*     */           }
/*     */         });
/*  73 */     addPlayerSlots((Inventory)playerInventory, 8, 84);
/*  74 */     addProperty(Property.create(this.enchantmentPower, 0));
/*  75 */     addProperty(Property.create(this.enchantmentPower, 1));
/*  76 */     addProperty(Property.create(this.enchantmentPower, 2));
/*  77 */     addProperty(this.seed).set(playerInventory.player.getEnchantingTableSeed());
/*  78 */     addProperty(Property.create(this.enchantmentId, 0));
/*  79 */     addProperty(Property.create(this.enchantmentId, 1));
/*  80 */     addProperty(Property.create(this.enchantmentId, 2));
/*  81 */     addProperty(Property.create(this.enchantmentLevel, 0));
/*  82 */     addProperty(Property.create(this.enchantmentLevel, 1));
/*  83 */     addProperty(Property.create(this.enchantmentLevel, 2));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onContentChanged(Inventory inventory) {
/*  88 */     if (inventory == this.inventory) {
/*  89 */       ItemStack itemStack = inventory.getStack(0);
/*  90 */       if (itemStack.isEmpty() || !itemStack.isEnchantable())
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
/* 126 */         for (int i = 0; i < 3; i++)
/* 127 */         { this.enchantmentPower[i] = 0;
/* 128 */           this.enchantmentId[i] = -1;
/* 129 */           this.enchantmentLevel[i] = -1; }  } else { this.context.run((world, pos) -> { IndexedIterable<RegistryEntry<Enchantment>> indexedIterable = world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT).getIndexedEntries(); int i = 0; for (BlockPos blockPos : EnchantingTableBlock.POWER_PROVIDER_OFFSETS) { if (EnchantingTableBlock.canAccessPowerProvider(world, pos, blockPos))
/*     */                   i++;  }  this.random.setSeed(this.seed.get()); int j; for (j = 0; j < 3; j++) { this.enchantmentPower[j] = EnchantmentHelper.calculateRequiredExperienceLevel(this.random, j, i, itemStack); this.enchantmentId[j] = -1; this.enchantmentLevel[j] = -1; if (this.enchantmentPower[j] < j + 1)
/*     */                   this.enchantmentPower[j] = 0;  }  for (j = 0; j < 3; j++) { if (this.enchantmentPower[j] > 0) { List<EnchantmentLevelEntry> list = generateEnchantments(world.getRegistryManager(), itemStack, j, this.enchantmentPower[j]); if (list != null && !list.isEmpty()) { EnchantmentLevelEntry enchantmentLevelEntry = list.get(this.random.nextInt(list.size())); this.enchantmentId[j] = indexedIterable.getRawId(enchantmentLevelEntry.enchantment()); this.enchantmentLevel[j] = enchantmentLevelEntry.level(); }
/*     */                    }
/*     */                  }
/*     */                sendContentUpdates();
/*     */             }); }
/*     */     
/* 137 */     }  } public boolean onButtonClick(PlayerEntity player, int id) { if (id < 0 || id >= this.enchantmentPower.length)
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
/* 181 */       Util.logErrorOrPause(String.valueOf(player.getName()) + " pressed invalid button id: " + String.valueOf(player.getName()));
/* 182 */       return false; }  ItemStack itemStack = this.inventory.getStack(0); ItemStack itemStack2 = this.inventory.getStack(1); int i = id + 1; if ((itemStack2.isEmpty() || itemStack2.getCount() < i) && !player.isInCreativeMode())
/*     */       return false;  if (this.enchantmentPower[id] > 0 && !itemStack.isEmpty() && ((player.experienceLevel >= i && player.experienceLevel >= this.enchantmentPower[id]) || player.isInCreativeMode())) { this.context.run((world, pos) -> { ItemStack itemStack3 = itemStack; List<EnchantmentLevelEntry> list = generateEnchantments(world.getRegistryManager(), itemStack3, i, this.enchantmentPower[i]); if (!list.isEmpty()) { playerEntity.applyEnchantmentCosts(itemStack3, j); if (itemStack3.isOf(Items.BOOK)) { itemStack3 = itemStack.withItem((ItemConvertible)Items.ENCHANTED_BOOK); this.inventory.setStack(0, itemStack3); }  for (EnchantmentLevelEntry enchantmentLevelEntry : list)
/*     */                 itemStack3.addEnchantment(enchantmentLevelEntry.enchantment(), enchantmentLevelEntry.level());  itemStack2.decrementUnlessCreative(j, (LivingEntity)playerEntity); if (itemStack2.isEmpty())
/*     */                 this.inventory.setStack(1, ItemStack.EMPTY);  playerEntity.incrementStat(Stats.ENCHANT_ITEM); if (playerEntity instanceof ServerPlayerEntity)
/*     */                 Criteria.ENCHANTED_ITEM.trigger((ServerPlayerEntity)playerEntity, itemStack3, j);  this.inventory.markDirty(); this.seed.set(playerEntity.getEnchantingTableSeed()); onContentChanged(this.inventory); world.playSound(null, pos, SoundEvents.BLOCK_ENCHANTMENT_TABLE_USE, SoundCategory.BLOCKS, 1.0F, world.random.nextFloat() * 0.1F + 0.9F); }  }); return true; }
/* 187 */      return false; } private List<EnchantmentLevelEntry> generateEnchantments(DynamicRegistryManager registryManager, ItemStack stack, int slot, int level) { this.random.setSeed((this.seed.get() + slot));
/* 188 */     Optional<RegistryEntryList.Named<Enchantment>> optional = registryManager.getOrThrow(RegistryKeys.ENCHANTMENT).getOptional(EnchantmentTags.IN_ENCHANTING_TABLE);
/*     */     
/* 190 */     if (optional.isEmpty()) {
/* 191 */       return List.of();
/*     */     }
/* 193 */     List<EnchantmentLevelEntry> list = EnchantmentHelper.generateEnchantments(this.random, stack, level, ((RegistryEntryList.Named)optional.get()).stream());
/* 194 */     if (stack.isOf(Items.BOOK) && list.size() > 1) {
/* 195 */       list.remove(this.random.nextInt(list.size()));
/*     */     }
/*     */     
/* 198 */     return list; }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLapisCount() {
/* 203 */     ItemStack itemStack = this.inventory.getStack(1);
/* 204 */     return itemStack.isEmpty() ? 0 : itemStack.getCount();
/*     */   }
/*     */   
/*     */   public int getSeed() {
/* 208 */     return this.seed.get();
/*     */   }
/*     */ 
/*     */   
/*     */   public void onClosed(PlayerEntity player) {
/* 213 */     super.onClosed(player);
/* 214 */     this.context.run((world, pos) -> dropInventory(playerEntity, this.inventory));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUse(PlayerEntity player) {
/* 219 */     return canUse(this.context, player, Blocks.ENCHANTING_TABLE);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack quickMove(PlayerEntity player, int slot) {
/* 224 */     ItemStack itemStack = ItemStack.EMPTY;
/* 225 */     Slot slot2 = (Slot)this.slots.get(slot);
/* 226 */     if (slot2 != null && slot2.hasStack()) {
/* 227 */       ItemStack itemStack2 = slot2.getStack();
/* 228 */       itemStack = itemStack2.copy();
/* 229 */       if (slot == 0) {
/* 230 */         if (!insertItem(itemStack2, 2, 38, true)) {
/* 231 */           return ItemStack.EMPTY;
/*     */         }
/* 233 */       } else if (slot == 1) {
/* 234 */         if (!insertItem(itemStack2, 2, 38, true)) {
/* 235 */           return ItemStack.EMPTY;
/*     */         }
/* 237 */       } else if (itemStack2.isOf(Items.LAPIS_LAZULI)) {
/* 238 */         if (!insertItem(itemStack2, 1, 2, true)) {
/* 239 */           return ItemStack.EMPTY;
/*     */         }
/*     */       }
/* 242 */       else if (!((Slot)this.slots.get(0)).hasStack() && ((Slot)this.slots.get(0)).canInsert(itemStack2)) {
/*     */ 
/*     */ 
/*     */         
/* 246 */         ItemStack itemStack3 = itemStack2.copyWithCount(1);
/* 247 */         itemStack2.decrement(1);
/* 248 */         ((Slot)this.slots.get(0)).setStack(itemStack3);
/*     */       } else {
/*     */         return ItemStack.EMPTY;
/* 251 */       }  if (itemStack2.isEmpty()) {
/* 252 */         slot2.setStack(ItemStack.EMPTY);
/*     */       } else {
/* 254 */         slot2.markDirty();
/*     */       } 
/*     */       
/* 257 */       if (itemStack2.getCount() == itemStack.getCount()) {
/* 258 */         return ItemStack.EMPTY;
/*     */       }
/*     */       
/* 261 */       slot2.onTakeItem(player, itemStack2);
/*     */     } 
/*     */     
/* 264 */     return itemStack;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\EnchantmentScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */