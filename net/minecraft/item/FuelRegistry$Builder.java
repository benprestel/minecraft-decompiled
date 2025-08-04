/*     */ package net.minecraft.item;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntLinkedOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntSortedMap;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Builder
/*     */ {
/*     */   private final RegistryWrapper<Item> itemLookup;
/*     */   private final FeatureSet enabledFeatures;
/*     */   private final Object2IntSortedMap<Item> fuelValues;
/*     */   
/*     */   public Builder(RegistryWrapper.WrapperLookup registries, FeatureSet enabledFeatures) {
/* 112 */     this.fuelValues = (Object2IntSortedMap<Item>)new Object2IntLinkedOpenHashMap(); this.itemLookup = (RegistryWrapper<Item>)registries.getOrThrow(RegistryKeys.ITEM);
/* 113 */     this.enabledFeatures = enabledFeatures;
/*     */   }
/*     */   
/*     */   public FuelRegistry build() {
/* 117 */     return new FuelRegistry(this.fuelValues);
/*     */   }
/*     */   
/*     */   public Builder remove(TagKey<Item> tag) {
/* 121 */     this.fuelValues.keySet().removeIf(item -> item.getRegistryEntry().isIn(tagKey));
/* 122 */     return this;
/*     */   }
/*     */   
/*     */   public Builder add(TagKey<Item> tag, int value) {
/* 126 */     this.itemLookup.getOptional(tag).ifPresent(tag -> {
/*     */           for (RegistryEntry<Item> registryEntry : (Iterable<RegistryEntry<Item>>)tag) {
/*     */             add(i, (Item)registryEntry.value());
/*     */           }
/*     */         });
/* 131 */     return this;
/*     */   }
/*     */   
/*     */   public Builder add(ItemConvertible item, int value) {
/* 135 */     Item item2 = item.asItem();
/* 136 */     add(value, item2);
/* 137 */     return this;
/*     */   }
/*     */   
/*     */   private void add(int value, Item item) {
/* 141 */     if (item.isEnabled(this.enabledFeatures))
/* 142 */       this.fuelValues.put(item, value); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\FuelRegistry$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */