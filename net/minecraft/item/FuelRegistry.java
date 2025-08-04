/*     */ package net.minecraft.item;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntLinkedOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntSortedMap;
/*     */ import java.util.Collections;
/*     */ import java.util.SequencedSet;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ 
/*     */ public class FuelRegistry
/*     */ {
/*     */   FuelRegistry(Object2IntSortedMap<Item> fuelValues) {
/*  19 */     this.fuelValues = fuelValues;
/*     */   }
/*     */   private final Object2IntSortedMap<Item> fuelValues;
/*     */   public boolean isFuel(ItemStack item) {
/*  23 */     return this.fuelValues.containsKey(item.getItem());
/*     */   }
/*     */   
/*     */   public SequencedSet<Item> getFuelItems() {
/*  27 */     return Collections.unmodifiableSequencedSet((SequencedSet)this.fuelValues.keySet());
/*     */   }
/*     */   
/*     */   public int getFuelTicks(ItemStack item) {
/*  31 */     return item.isEmpty() ? 0 : this.fuelValues.getInt(item.getItem());
/*     */   }
/*     */   
/*     */   public static FuelRegistry createDefault(RegistryWrapper.WrapperLookup registries, FeatureSet enabledFeatures) {
/*  35 */     return createDefault(registries, enabledFeatures, 200);
/*     */   }
/*     */   
/*     */   public static FuelRegistry createDefault(RegistryWrapper.WrapperLookup registries, FeatureSet enabledFeatures, int itemSmeltTime) {
/*  39 */     return (new Builder(registries, enabledFeatures))
/*  40 */       .add(Items.LAVA_BUCKET, itemSmeltTime * 100)
/*  41 */       .add((ItemConvertible)Blocks.COAL_BLOCK, itemSmeltTime * 8 * 10)
/*  42 */       .add(Items.BLAZE_ROD, itemSmeltTime * 12)
/*  43 */       .add(Items.COAL, itemSmeltTime * 8)
/*  44 */       .add(Items.CHARCOAL, itemSmeltTime * 8)
/*  45 */       .add(ItemTags.LOGS, itemSmeltTime * 3 / 2)
/*  46 */       .add(ItemTags.BAMBOO_BLOCKS, itemSmeltTime * 3 / 2)
/*  47 */       .add(ItemTags.PLANKS, itemSmeltTime * 3 / 2)
/*  48 */       .add((ItemConvertible)Blocks.BAMBOO_MOSAIC, itemSmeltTime * 3 / 2)
/*  49 */       .add(ItemTags.WOODEN_STAIRS, itemSmeltTime * 3 / 2)
/*  50 */       .add((ItemConvertible)Blocks.BAMBOO_MOSAIC_STAIRS, itemSmeltTime * 3 / 2)
/*  51 */       .add(ItemTags.WOODEN_SLABS, itemSmeltTime * 3 / 4)
/*  52 */       .add((ItemConvertible)Blocks.BAMBOO_MOSAIC_SLAB, itemSmeltTime * 3 / 4)
/*  53 */       .add(ItemTags.WOODEN_TRAPDOORS, itemSmeltTime * 3 / 2)
/*  54 */       .add(ItemTags.WOODEN_PRESSURE_PLATES, itemSmeltTime * 3 / 2)
/*  55 */       .add(ItemTags.WOODEN_FENCES, itemSmeltTime * 3 / 2)
/*  56 */       .add(ItemTags.FENCE_GATES, itemSmeltTime * 3 / 2)
/*  57 */       .add((ItemConvertible)Blocks.NOTE_BLOCK, itemSmeltTime * 3 / 2)
/*  58 */       .add((ItemConvertible)Blocks.BOOKSHELF, itemSmeltTime * 3 / 2)
/*  59 */       .add((ItemConvertible)Blocks.CHISELED_BOOKSHELF, itemSmeltTime * 3 / 2)
/*  60 */       .add((ItemConvertible)Blocks.LECTERN, itemSmeltTime * 3 / 2)
/*  61 */       .add((ItemConvertible)Blocks.JUKEBOX, itemSmeltTime * 3 / 2)
/*  62 */       .add((ItemConvertible)Blocks.CHEST, itemSmeltTime * 3 / 2)
/*  63 */       .add((ItemConvertible)Blocks.TRAPPED_CHEST, itemSmeltTime * 3 / 2)
/*  64 */       .add((ItemConvertible)Blocks.CRAFTING_TABLE, itemSmeltTime * 3 / 2)
/*  65 */       .add((ItemConvertible)Blocks.DAYLIGHT_DETECTOR, itemSmeltTime * 3 / 2)
/*  66 */       .add(ItemTags.BANNERS, itemSmeltTime * 3 / 2)
/*  67 */       .add(Items.BOW, itemSmeltTime * 3 / 2)
/*  68 */       .add(Items.FISHING_ROD, itemSmeltTime * 3 / 2)
/*  69 */       .add((ItemConvertible)Blocks.LADDER, itemSmeltTime * 3 / 2)
/*  70 */       .add(ItemTags.SIGNS, itemSmeltTime)
/*  71 */       .add(ItemTags.HANGING_SIGNS, itemSmeltTime * 4)
/*  72 */       .add(Items.WOODEN_SHOVEL, itemSmeltTime)
/*  73 */       .add(Items.WOODEN_SWORD, itemSmeltTime)
/*  74 */       .add(Items.WOODEN_HOE, itemSmeltTime)
/*  75 */       .add(Items.WOODEN_AXE, itemSmeltTime)
/*  76 */       .add(Items.WOODEN_PICKAXE, itemSmeltTime)
/*  77 */       .add(ItemTags.WOODEN_DOORS, itemSmeltTime)
/*  78 */       .add(ItemTags.BOATS, itemSmeltTime * 6)
/*  79 */       .add(ItemTags.WOOL, itemSmeltTime / 2)
/*  80 */       .add(ItemTags.WOODEN_BUTTONS, itemSmeltTime / 2)
/*  81 */       .add(Items.STICK, itemSmeltTime / 2)
/*  82 */       .add(ItemTags.SAPLINGS, itemSmeltTime / 2)
/*  83 */       .add(Items.BOWL, itemSmeltTime / 2)
/*  84 */       .add(ItemTags.WOOL_CARPETS, 1 + itemSmeltTime / 3)
/*  85 */       .add((ItemConvertible)Blocks.DRIED_KELP_BLOCK, 1 + itemSmeltTime * 20)
/*  86 */       .add(Items.CROSSBOW, itemSmeltTime * 3 / 2)
/*  87 */       .add((ItemConvertible)Blocks.BAMBOO, itemSmeltTime / 4)
/*  88 */       .add((ItemConvertible)Blocks.DEAD_BUSH, itemSmeltTime / 2)
/*  89 */       .add((ItemConvertible)Blocks.SHORT_DRY_GRASS, itemSmeltTime / 2)
/*  90 */       .add((ItemConvertible)Blocks.TALL_DRY_GRASS, itemSmeltTime / 2)
/*  91 */       .add((ItemConvertible)Blocks.SCAFFOLDING, itemSmeltTime / 4)
/*  92 */       .add((ItemConvertible)Blocks.LOOM, itemSmeltTime * 3 / 2)
/*  93 */       .add((ItemConvertible)Blocks.BARREL, itemSmeltTime * 3 / 2)
/*  94 */       .add((ItemConvertible)Blocks.CARTOGRAPHY_TABLE, itemSmeltTime * 3 / 2)
/*  95 */       .add((ItemConvertible)Blocks.FLETCHING_TABLE, itemSmeltTime * 3 / 2)
/*  96 */       .add((ItemConvertible)Blocks.SMITHING_TABLE, itemSmeltTime * 3 / 2)
/*  97 */       .add((ItemConvertible)Blocks.COMPOSTER, itemSmeltTime * 3 / 2)
/*  98 */       .add((ItemConvertible)Blocks.AZALEA, itemSmeltTime / 2)
/*  99 */       .add((ItemConvertible)Blocks.FLOWERING_AZALEA, itemSmeltTime / 2)
/* 100 */       .add((ItemConvertible)Blocks.MANGROVE_ROOTS, itemSmeltTime * 3 / 2)
/* 101 */       .add((ItemConvertible)Blocks.LEAF_LITTER, itemSmeltTime / 2)
/* 102 */       .remove(ItemTags.NON_FLAMMABLE_WOOD)
/* 103 */       .build();
/*     */   }
/*     */   
/*     */   public static class Builder {
/*     */     private final RegistryWrapper<Item> itemLookup;
/*     */     private final FeatureSet enabledFeatures;
/*     */     private final Object2IntSortedMap<Item> fuelValues;
/*     */     
/*     */     public Builder(RegistryWrapper.WrapperLookup registries, FeatureSet enabledFeatures) {
/* 112 */       this.fuelValues = (Object2IntSortedMap<Item>)new Object2IntLinkedOpenHashMap(); this.itemLookup = (RegistryWrapper<Item>)registries.getOrThrow(RegistryKeys.ITEM);
/* 113 */       this.enabledFeatures = enabledFeatures;
/*     */     }
/*     */     
/*     */     public FuelRegistry build() {
/* 117 */       return new FuelRegistry(this.fuelValues);
/*     */     }
/*     */     
/*     */     public Builder remove(TagKey<Item> tag) {
/* 121 */       this.fuelValues.keySet().removeIf(item -> item.getRegistryEntry().isIn(tagKey));
/* 122 */       return this;
/*     */     }
/*     */     
/*     */     public Builder add(TagKey<Item> tag, int value) {
/* 126 */       this.itemLookup.getOptional(tag).ifPresent(tag -> {
/*     */             for (RegistryEntry<Item> registryEntry : (Iterable<RegistryEntry<Item>>)tag) {
/*     */               add(i, (Item)registryEntry.value());
/*     */             }
/*     */           });
/* 131 */       return this;
/*     */     }
/*     */     
/*     */     public Builder add(ItemConvertible item, int value) {
/* 135 */       Item item2 = item.asItem();
/* 136 */       add(value, item2);
/* 137 */       return this;
/*     */     }
/*     */     
/*     */     private void add(int value, Item item) {
/* 141 */       if (item.isEnabled(this.enabledFeatures))
/* 142 */         this.fuelValues.put(item, value); 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\FuelRegistry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */