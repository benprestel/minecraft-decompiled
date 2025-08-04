/*    */ package net.minecraft.registry;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.Arrays;
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public class CombinedDynamicRegistries<T> {
/*    */   private final List<T> types;
/*    */   private final List<DynamicRegistryManager.Immutable> registryManagers;
/*    */   private final DynamicRegistryManager.Immutable combinedRegistryManager;
/*    */   
/*    */   public CombinedDynamicRegistries(List<T> types) {
/* 17 */     this(types, (List<DynamicRegistryManager.Immutable>)Util.make(() -> {
/*    */             DynamicRegistryManager.Immutable[] immutables = new DynamicRegistryManager.Immutable[list.size()];
/*    */             Arrays.fill((Object[])immutables, DynamicRegistryManager.EMPTY);
/*    */             return Arrays.asList(immutables);
/*    */           }));
/*    */   }
/*    */   
/*    */   private CombinedDynamicRegistries(List<T> types, List<DynamicRegistryManager.Immutable> registryManagers) {
/* 25 */     this.types = List.copyOf(types);
/* 26 */     this.registryManagers = List.copyOf(registryManagers);
/* 27 */     this.combinedRegistryManager = (new DynamicRegistryManager.ImmutableImpl(toRegistryMap(registryManagers.stream()))).toImmutable();
/*    */   }
/*    */   
/*    */   private int getIndex(T type) {
/* 31 */     int i = this.types.indexOf(type);
/* 32 */     if (i == -1) {
/* 33 */       throw new IllegalStateException("Can't find " + String.valueOf(type) + " inside " + String.valueOf(this.types));
/*    */     }
/* 35 */     return i;
/*    */   }
/*    */ 
/*    */   
/*    */   public DynamicRegistryManager.Immutable get(T index) {
/* 40 */     int i = getIndex(index);
/* 41 */     return this.registryManagers.get(i);
/*    */   }
/*    */   
/*    */   public DynamicRegistryManager.Immutable getPrecedingRegistryManagers(T type) {
/* 45 */     int i = getIndex(type);
/* 46 */     return subset(0, i);
/*    */   }
/*    */   
/*    */   public DynamicRegistryManager.Immutable getSucceedingRegistryManagers(T type) {
/* 50 */     int i = getIndex(type);
/* 51 */     return subset(i, this.registryManagers.size());
/*    */   }
/*    */   
/*    */   private DynamicRegistryManager.Immutable subset(int startIndex, int endIndex) {
/* 55 */     return (new DynamicRegistryManager.ImmutableImpl(toRegistryMap(this.registryManagers.subList(startIndex, endIndex).stream()))).toImmutable();
/*    */   }
/*    */   
/*    */   public CombinedDynamicRegistries<T> with(T type, DynamicRegistryManager.Immutable... registryManagers) {
/* 59 */     return with(type, Arrays.asList(registryManagers));
/*    */   }
/*    */   
/*    */   public CombinedDynamicRegistries<T> with(T type, List<DynamicRegistryManager.Immutable> registryManagers) {
/* 63 */     int i = getIndex(type);
/* 64 */     if (registryManagers.size() > this.registryManagers.size() - i) {
/* 65 */       throw new IllegalStateException("Too many values to replace");
/*    */     }
/* 67 */     List<DynamicRegistryManager.Immutable> list = new ArrayList<>();
/*    */     
/* 69 */     for (int j = 0; j < i; j++) {
/* 70 */       list.add(this.registryManagers.get(j));
/*    */     }
/*    */     
/* 73 */     list.addAll(registryManagers);
/*    */     
/* 75 */     while (list.size() < this.registryManagers.size()) {
/* 76 */       list.add(DynamicRegistryManager.EMPTY);
/*    */     }
/*    */     
/* 79 */     return new CombinedDynamicRegistries(this.types, list);
/*    */   }
/*    */ 
/*    */   
/*    */   public DynamicRegistryManager.Immutable getCombinedRegistryManager() {
/* 84 */     return this.combinedRegistryManager;
/*    */   }
/*    */   
/*    */   private static Map<RegistryKey<? extends Registry<?>>, Registry<?>> toRegistryMap(Stream<? extends DynamicRegistryManager> registryManagers) {
/* 88 */     Map<RegistryKey<? extends Registry<?>>, Registry<?>> map = new HashMap<>();
/* 89 */     registryManagers.forEach(registryManager -> registryManager.streamAllRegistries().forEach(()));
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 94 */     return map;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\CombinedDynamicRegistries.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */