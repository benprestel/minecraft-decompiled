/*    */ package net.minecraft.resource;
/*    */ 
/*    */ import com.google.common.collect.HashMultimap;
/*    */ import com.google.common.collect.Multimap;
/*    */ import java.util.Collection;
/*    */ import java.util.HashMap;
/*    */ import java.util.HashSet;
/*    */ import java.util.Map;
/*    */ import java.util.Set;
/*    */ import java.util.function.BiConsumer;
/*    */ import java.util.function.Consumer;
/*    */ 
/*    */ public class DependencyTracker<K, V extends DependencyTracker.Dependencies<K>> {
/*    */   private final Map<K, V> underlying = new HashMap<>();
/*    */   
/*    */   public DependencyTracker<K, V> add(K key, V value) {
/* 17 */     this.underlying.put(key, value);
/* 18 */     return this;
/*    */   }
/*    */   
/*    */   private void traverse(Multimap<K, K> parentChild, Set<K> visited, K rootKey, BiConsumer<K, V> callback) {
/* 22 */     if (!visited.add(rootKey))
/* 23 */       return;  parentChild.get(rootKey).forEach(child -> traverse(multimap, set, (K)child, biConsumer));
/* 24 */     Dependencies dependencies = (Dependencies)this.underlying.get(rootKey);
/* 25 */     if (dependencies != null) {
/* 26 */       callback.accept(rootKey, (V)dependencies);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   private static <K> boolean containsReverseDependency(Multimap<K, K> dependencies, K key, K dependency) {
/* 32 */     Collection<K> collection = dependencies.get(dependency);
/* 33 */     return collection.contains(key) ? true : collection.stream().anyMatch(subdependency -> containsReverseDependency(multimap, object, subdependency));
/*    */   }
/*    */   
/*    */   private static <K> void addDependency(Multimap<K, K> dependencies, K key, K dependency) {
/* 37 */     if (!containsReverseDependency(dependencies, key, dependency)) {
/* 38 */       dependencies.put(key, dependency);
/*    */     }
/*    */   }
/*    */   
/*    */   public void traverse(BiConsumer<K, V> callback) {
/* 43 */     HashMultimap hashMultimap = HashMultimap.create();
/* 44 */     this.underlying.forEach((key, value) -> value.forDependencies(()));
/* 45 */     this.underlying.forEach((key, value) -> value.forOptionalDependencies(()));
/* 46 */     Set<K> set = new HashSet<>();
/* 47 */     this.underlying.keySet().forEach(key -> traverse(multimap, set, (K)key, biConsumer));
/*    */   }
/*    */   
/*    */   public static interface Dependencies<K> {
/*    */     void forDependencies(Consumer<K> param1Consumer);
/*    */     
/*    */     void forOptionalDependencies(Consumer<K> param1Consumer);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\DependencyTracker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */