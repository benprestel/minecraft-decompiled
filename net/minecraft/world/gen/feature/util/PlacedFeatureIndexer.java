/*     */ package net.minecraft.world.gen.feature.util;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Lists;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.ListIterator;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.TreeMap;
/*     */ import java.util.TreeSet;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.ToIntFunction;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.util.TopologicalSorts;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.world.gen.feature.PlacedFeature;
/*     */ import org.apache.commons.lang3.mutable.MutableInt;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PlacedFeatureIndexer
/*     */ {
/*     */   public static <T> List<IndexedFeatures> collectIndexedFeatures(List<T> biomes, Function<T, List<RegistryEntryList<PlacedFeature>>> biomesToPlacedFeaturesList, boolean listInvolvedBiomesOnFailure) {
/*  63 */     Object2IntOpenHashMap object2IntOpenHashMap = new Object2IntOpenHashMap();
/*  64 */     MutableInt mutableInt = new MutableInt(0);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  69 */     Comparator<IndexedFeature> comparator = Comparator.<IndexedFeature>comparingInt(IndexedFeature::step).thenComparingInt(IndexedFeature::featureIndex);
/*  70 */     Map<IndexedFeature, Set<IndexedFeature>> map = new TreeMap<>(comparator);
/*  71 */     int i = 0;
/*     */     
/*  73 */     for (T object : biomes) {
/*  74 */       List<IndexedFeature> list1 = Lists.newArrayList();
/*  75 */       List<RegistryEntryList<PlacedFeature>> list2 = biomesToPlacedFeaturesList.apply(object);
/*  76 */       i = Math.max(i, list2.size());
/*     */       int k;
/*  78 */       for (k = 0; k < list2.size(); k++) {
/*  79 */         for (RegistryEntry<PlacedFeature> registryEntry : list2.get(k)) {
/*  80 */           PlacedFeature placedFeature = (PlacedFeature)registryEntry.value();
/*     */ 
/*     */           
/*  83 */           list1.add(new IndexedFeature(object2IntOpenHashMap.computeIfAbsent(placedFeature, feature -> mutableInt.getAndIncrement()), k, placedFeature));
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/*  89 */       for (k = 0; k < list1.size(); k++) {
/*  90 */         Set<IndexedFeature> set = map.computeIfAbsent(list1.get(k), feature -> new TreeSet(comparator));
/*  91 */         if (k < list1.size() - 1) {
/*  92 */           set.add(list1.get(k + 1));
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  97 */     Set<IndexedFeature> set2 = new TreeSet<>(comparator);
/*  98 */     Set<IndexedFeature> set3 = new TreeSet<>(comparator);
/*  99 */     List<IndexedFeature> list = Lists.newArrayList();
/*     */     
/* 101 */     for (IndexedFeature indexedFeature : map.keySet()) {
/* 102 */       if (!set3.isEmpty()) {
/* 103 */         throw new IllegalStateException("You somehow broke the universe; DFS bork (iteration finished with non-empty in-progress vertex set");
/*     */       }
/*     */       
/* 106 */       Objects.requireNonNull(list); if (!set2.contains(indexedFeature) && TopologicalSorts.sort(map, set2, set3, list::add, indexedFeature)) {
/* 107 */         if (listInvolvedBiomesOnFailure) {
/*     */           int k;
/*     */ 
/*     */           
/* 111 */           List<T> list3 = new ArrayList<>(biomes);
/*     */ 
/*     */           
/*     */           do {
/* 115 */             k = list3.size();
/* 116 */             ListIterator<T> listIterator = list3.listIterator();
/*     */             
/* 118 */             while (listIterator.hasNext()) {
/* 119 */               T object2 = listIterator.next();
/* 120 */               listIterator.remove();
/*     */               
/*     */               try {
/* 123 */                 collectIndexedFeatures(list3, biomesToPlacedFeaturesList, false);
/* 124 */               } catch (IllegalStateException illegalStateException) {
/*     */                 continue;
/*     */               } 
/*     */               
/* 128 */               listIterator.add(object2);
/*     */             } 
/* 130 */           } while (k != list3.size());
/*     */           
/* 132 */           throw new IllegalStateException("Feature order cycle found, involved sources: " + String.valueOf(list3));
/*     */         }  throw new IllegalStateException("Feature order cycle found");
/*     */       } 
/*     */     } 
/* 136 */     Collections.reverse(list);
/* 137 */     ImmutableList.Builder<IndexedFeatures> builder = ImmutableList.builder();
/*     */     
/* 139 */     for (int j = 0; j < i; j++) {
/* 140 */       int l = j;
/*     */       
/* 142 */       List<PlacedFeature> list4 = (List<PlacedFeature>)list.stream().filter(feature -> (feature.step() == i)).map(IndexedFeature::feature).collect(Collectors.toList());
/*     */ 
/*     */       
/* 145 */       builder.add(new IndexedFeatures(list4));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 154 */     return (List<IndexedFeatures>)builder.build();
/*     */   }
/*     */   
/*     */   static final class IndexedFeature extends Record {
/*     */     private final int featureIndex;
/*     */     private final int step;
/*     */     private final PlacedFeature feature;
/*     */     
/*     */     IndexedFeature(int i, int j, PlacedFeature placedFeature) {
/*     */       this.featureIndex = i;
/*     */       this.step = j;
/*     */       this.feature = placedFeature;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/feature/util/PlacedFeatureIndexer$IndexedFeature;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/feature/util/PlacedFeatureIndexer$IndexedFeature;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/feature/util/PlacedFeatureIndexer$IndexedFeature;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/feature/util/PlacedFeatureIndexer$IndexedFeature;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/feature/util/PlacedFeatureIndexer$IndexedFeature;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/feature/util/PlacedFeatureIndexer$IndexedFeature;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public int featureIndex() {
/*     */       return this.featureIndex;
/*     */     }
/*     */     
/*     */     public int step() {
/*     */       return this.step;
/*     */     }
/*     */     
/*     */     public PlacedFeature feature() {
/*     */       return this.feature;
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class IndexedFeatures extends Record {
/*     */     private final List<PlacedFeature> features;
/*     */     private final ToIntFunction<PlacedFeature> indexMapping;
/*     */     
/*     */     IndexedFeatures(List<PlacedFeature> features) {
/*     */       this(features, Util.lastIdentityIndexGetter(features));
/*     */     }
/*     */     
/*     */     public IndexedFeatures(List<PlacedFeature> list, ToIntFunction<PlacedFeature> toIntFunction) {
/*     */       this.features = list;
/*     */       this.indexMapping = toIntFunction;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/feature/util/PlacedFeatureIndexer$IndexedFeatures;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/feature/util/PlacedFeatureIndexer$IndexedFeatures;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/feature/util/PlacedFeatureIndexer$IndexedFeatures;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/feature/util/PlacedFeatureIndexer$IndexedFeatures;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/feature/util/PlacedFeatureIndexer$IndexedFeatures;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/feature/util/PlacedFeatureIndexer$IndexedFeatures;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public List<PlacedFeature> features() {
/*     */       return this.features;
/*     */     }
/*     */     
/*     */     public ToIntFunction<PlacedFeature> indexMapping() {
/*     */       return this.indexMapping;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\featur\\util\PlacedFeatureIndexer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */