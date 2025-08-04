/*    */ package net.minecraft.server;
/*    */ 
/*    */ import net.minecraft.registry.CombinedDynamicRegistries;
/*    */ import net.minecraft.registry.ServerDynamicRegistryType;
/*    */ import net.minecraft.resource.LifecycledResourceManager;
/*    */ import net.minecraft.world.SaveProperties;
/*    */ 
/*    */ public final class SaveLoader
/*    */   extends Record
/*    */   implements AutoCloseable {
/*    */   private final LifecycledResourceManager resourceManager;
/*    */   private final DataPackContents dataPackContents;
/*    */   
/*    */   public void close() {
/* 15 */     this.resourceManager.close();
/*    */   }
/*    */   
/*    */   private final CombinedDynamicRegistries<ServerDynamicRegistryType> combinedDynamicRegistries;
/*    */   private final SaveProperties saveProperties;
/*    */   
/*    */   public SaveLoader(LifecycledResourceManager lifecycledResourceManager, DataPackContents dataPackContents, CombinedDynamicRegistries<ServerDynamicRegistryType> combinedDynamicRegistries, SaveProperties saveProperties) {
/*    */     this.resourceManager = lifecycledResourceManager;
/*    */     this.dataPackContents = dataPackContents;
/*    */     this.combinedDynamicRegistries = combinedDynamicRegistries;
/*    */     this.saveProperties = saveProperties;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/server/SaveLoader;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/server/SaveLoader;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/SaveLoader;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/server/SaveLoader;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/server/SaveLoader;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/server/SaveLoader;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public LifecycledResourceManager resourceManager() {
/*    */     return this.resourceManager;
/*    */   }
/*    */   
/*    */   public DataPackContents dataPackContents() {
/*    */     return this.dataPackContents;
/*    */   }
/*    */   
/*    */   public CombinedDynamicRegistries<ServerDynamicRegistryType> combinedDynamicRegistries() {
/*    */     return this.combinedDynamicRegistries;
/*    */   }
/*    */   
/*    */   public SaveProperties saveProperties() {
/*    */     return this.saveProperties;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\SaveLoader.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */