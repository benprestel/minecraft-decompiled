/*    */ package net.minecraft.registry;
/*    */ 
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum ServerDynamicRegistryType
/*    */ {
/*    */   STATIC, WORLDGEN, DIMENSIONS, RELOADABLE;
/*    */   private static final List<ServerDynamicRegistryType> VALUES;
/*    */   private static final DynamicRegistryManager.Immutable STATIC_REGISTRY_MANAGER;
/*    */   
/*    */   public static CombinedDynamicRegistries<ServerDynamicRegistryType> createCombinedDynamicRegistries() {
/* 15 */     return (new CombinedDynamicRegistries<>(VALUES)).with(STATIC, new DynamicRegistryManager.Immutable[] { STATIC_REGISTRY_MANAGER });
/*    */   }
/*    */   
/*    */   static {
/*    */     VALUES = List.of(values());
/*    */     STATIC_REGISTRY_MANAGER = DynamicRegistryManager.of(Registries.REGISTRIES);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\ServerDynamicRegistryType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */