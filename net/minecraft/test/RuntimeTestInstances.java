/*    */ package net.minecraft.test;
/*    */ 
/*    */ import com.google.common.collect.Sets;
/*    */ import java.util.Set;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public class RuntimeTestInstances {
/*    */   private static final Set<RegistryEntry.Reference<TestInstance>> INSTANCES = Sets.newHashSet();
/*    */   
/*    */   public static Stream<RegistryEntry.Reference<TestInstance>> stream() {
/* 12 */     return INSTANCES.stream();
/*    */   }
/*    */   
/*    */   public static void add(RegistryEntry.Reference<TestInstance> instance) {
/* 16 */     INSTANCES.add(instance);
/*    */   }
/*    */   
/*    */   public static void clear() {
/* 20 */     INSTANCES.clear();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\RuntimeTestInstances.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */