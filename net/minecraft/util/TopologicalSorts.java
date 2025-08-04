/*    */ package net.minecraft.util;
/*    */ 
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import java.util.Map;
/*    */ import java.util.Set;
/*    */ import java.util.function.Consumer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class TopologicalSorts
/*    */ {
/*    */   public static <T> boolean sort(Map<T, Set<T>> successors, Set<T> visited, Set<T> visiting, Consumer<T> reversedOrderConsumer, T now) {
/* 34 */     if (visited.contains(now))
/* 35 */       return false; 
/* 36 */     if (visiting.contains(now)) {
/* 37 */       return true;
/*    */     }
/* 39 */     visiting.add(now);
/*    */     
/* 41 */     for (T object : successors.getOrDefault(now, ImmutableSet.of())) {
/* 42 */       if (sort(successors, visited, visiting, reversedOrderConsumer, object)) {
/* 43 */         return true;
/*    */       }
/*    */     } 
/*    */     
/* 47 */     visiting.remove(now);
/* 48 */     visited.add(now);
/* 49 */     reversedOrderConsumer.accept(now);
/* 50 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\TopologicalSorts.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */