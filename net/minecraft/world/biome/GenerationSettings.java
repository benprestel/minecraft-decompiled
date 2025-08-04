/*     */ package net.minecraft.world.biome;
/*     */ import com.google.common.base.Suppliers;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.world.gen.GenerationStep;
/*     */ import net.minecraft.world.gen.carver.ConfiguredCarver;
/*     */ import net.minecraft.world.gen.feature.ConfiguredFeature;
/*     */ import net.minecraft.world.gen.feature.Feature;
/*     */ import net.minecraft.world.gen.feature.PlacedFeature;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class GenerationSettings {
/*  30 */   private static final Logger LOGGER = LogUtils.getLogger(); public static final GenerationSettings INSTANCE = new GenerationSettings((RegistryEntryList<ConfiguredCarver<?>>)RegistryEntryList.of(new RegistryEntry[0]), List.of()); static { CODEC = RecordCodecBuilder.mapCodec(instance -> {
/*     */           Objects.requireNonNull(LOGGER);
/*     */           Objects.requireNonNull(LOGGER);
/*     */           return (Function)instance.group((App)ConfiguredCarver.LIST_CODEC.promotePartial(Util.addPrefix("Carver: ", LOGGER::error)).fieldOf("carvers").forGetter(()), (App)PlacedFeature.LISTS_CODEC.promotePartial(Util.addPrefix("Features: ", LOGGER::error)).fieldOf("features").forGetter(())).apply((Applicative)instance, GenerationSettings::new);
/*     */         }); }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final MapCodec<GenerationSettings> CODEC;
/*     */   
/*     */   private final RegistryEntryList<ConfiguredCarver<?>> carvers;
/*     */   
/*     */   private final List<RegistryEntryList<PlacedFeature>> features;
/*     */   
/*     */   private final Supplier<List<ConfiguredFeature<?, ?>>> flowerFeatures;
/*     */   private final Supplier<Set<PlacedFeature>> allowedFeatures;
/*     */   
/*     */   GenerationSettings(RegistryEntryList<ConfiguredCarver<?>> carvers, List<RegistryEntryList<PlacedFeature>> features) {
/*  48 */     this.carvers = carvers;
/*  49 */     this.features = features;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  55 */     this.flowerFeatures = (Supplier<List<ConfiguredFeature<?, ?>>>)Suppliers.memoize(() -> (List)list.stream().flatMap(RegistryEntryList::stream).map(RegistryEntry::value).flatMap(PlacedFeature::getDecoratedFeatures).filter(()).collect(ImmutableList.toImmutableList()));
/*     */ 
/*     */ 
/*     */     
/*  59 */     this.allowedFeatures = (Supplier<Set<PlacedFeature>>)Suppliers.memoize(() -> (Set)list.stream().flatMap(RegistryEntryList::stream).map(RegistryEntry::value).collect(Collectors.toSet()));
/*     */   }
/*     */ 
/*     */   
/*     */   public Iterable<RegistryEntry<ConfiguredCarver<?>>> getCarversForStep() {
/*  64 */     return (Iterable)this.carvers;
/*     */   }
/*     */   
/*     */   public List<ConfiguredFeature<?, ?>> getFlowerFeatures() {
/*  68 */     return this.flowerFeatures.get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<RegistryEntryList<PlacedFeature>> getFeatures() {
/*  76 */     return this.features;
/*     */   }
/*     */   
/*     */   public boolean isFeatureAllowed(PlacedFeature feature) {
/*  80 */     return ((Set)this.allowedFeatures.get()).contains(feature);
/*     */   }
/*     */   
/*     */   public static class Builder {
/*     */     private final List<RegistryEntry<ConfiguredCarver<?>>> carverStepsToCarvers = new ArrayList<>();
/*     */     private final List<List<RegistryEntry<PlacedFeature>>> indexedFeaturesList = new ArrayList<>();
/*     */     
/*     */     public Builder feature(GenerationStep.Feature featureStep, RegistryEntry<PlacedFeature> featureEntry) {
/*  88 */       return addFeature(featureStep.ordinal(), featureEntry);
/*     */     }
/*     */     
/*     */     public Builder addFeature(int ordinal, RegistryEntry<PlacedFeature> featureEntry) {
/*  92 */       fillFeaturesList(ordinal);
/*  93 */       ((List<RegistryEntry<PlacedFeature>>)this.indexedFeaturesList.get(ordinal)).add(featureEntry);
/*  94 */       return this;
/*     */     }
/*     */     
/*     */     public Builder carver(RegistryEntry<ConfiguredCarver<?>> carverEntry) {
/*  98 */       this.carverStepsToCarvers.add(carverEntry);
/*  99 */       return this;
/*     */     }
/*     */     
/*     */     private void fillFeaturesList(int size) {
/* 103 */       while (this.indexedFeaturesList.size() <= size) {
/* 104 */         this.indexedFeaturesList.add(Lists.newArrayList());
/*     */       }
/*     */     }
/*     */     
/*     */     public GenerationSettings build() {
/* 109 */       return new GenerationSettings(
/* 110 */           (RegistryEntryList<ConfiguredCarver<?>>)RegistryEntryList.of(this.carverStepsToCarvers), (List<RegistryEntryList<PlacedFeature>>)this.indexedFeaturesList
/* 111 */           .stream().map(RegistryEntryList::of).collect(ImmutableList.toImmutableList()));
/*     */     }
/*     */   }
/*     */   
/*     */   public static class LookupBackedBuilder
/*     */     extends Builder {
/*     */     private final RegistryEntryLookup<PlacedFeature> placedFeatureLookup;
/*     */     private final RegistryEntryLookup<ConfiguredCarver<?>> configuredCarverLookup;
/*     */     
/*     */     public LookupBackedBuilder(RegistryEntryLookup<PlacedFeature> placedFeatureLookup, RegistryEntryLookup<ConfiguredCarver<?>> configuredCarverLookup) {
/* 121 */       this.placedFeatureLookup = placedFeatureLookup;
/* 122 */       this.configuredCarverLookup = configuredCarverLookup;
/*     */     }
/*     */     
/*     */     public LookupBackedBuilder feature(GenerationStep.Feature featureStep, RegistryKey<PlacedFeature> featureKey) {
/* 126 */       addFeature(featureStep.ordinal(), (RegistryEntry<PlacedFeature>)this.placedFeatureLookup.getOrThrow(featureKey));
/* 127 */       return this;
/*     */     }
/*     */     
/*     */     public LookupBackedBuilder carver(RegistryKey<ConfiguredCarver<?>> carverKey) {
/* 131 */       carver((RegistryEntry<ConfiguredCarver<?>>)this.configuredCarverLookup.getOrThrow(carverKey));
/* 132 */       return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\GenerationSettings.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */