/*     */ package net.minecraft.world.biome;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.world.gen.GenerationStep;
/*     */ import net.minecraft.world.gen.carver.ConfiguredCarver;
/*     */ import net.minecraft.world.gen.feature.PlacedFeature;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */   private final List<RegistryEntry<ConfiguredCarver<?>>> carverStepsToCarvers = new ArrayList<>();
/*     */   private final List<List<RegistryEntry<PlacedFeature>>> indexedFeaturesList = new ArrayList<>();
/*     */   
/*     */   public Builder feature(GenerationStep.Feature featureStep, RegistryEntry<PlacedFeature> featureEntry) {
/*  88 */     return addFeature(featureStep.ordinal(), featureEntry);
/*     */   }
/*     */   
/*     */   public Builder addFeature(int ordinal, RegistryEntry<PlacedFeature> featureEntry) {
/*  92 */     fillFeaturesList(ordinal);
/*  93 */     ((List<RegistryEntry<PlacedFeature>>)this.indexedFeaturesList.get(ordinal)).add(featureEntry);
/*  94 */     return this;
/*     */   }
/*     */   
/*     */   public Builder carver(RegistryEntry<ConfiguredCarver<?>> carverEntry) {
/*  98 */     this.carverStepsToCarvers.add(carverEntry);
/*  99 */     return this;
/*     */   }
/*     */   
/*     */   private void fillFeaturesList(int size) {
/* 103 */     while (this.indexedFeaturesList.size() <= size) {
/* 104 */       this.indexedFeaturesList.add(Lists.newArrayList());
/*     */     }
/*     */   }
/*     */   
/*     */   public GenerationSettings build() {
/* 109 */     return new GenerationSettings(
/* 110 */         (RegistryEntryList<ConfiguredCarver<?>>)RegistryEntryList.of(this.carverStepsToCarvers), (List<RegistryEntryList<PlacedFeature>>)this.indexedFeaturesList
/* 111 */         .stream().map(RegistryEntryList::of).collect(ImmutableList.toImmutableList()));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\GenerationSettings$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */