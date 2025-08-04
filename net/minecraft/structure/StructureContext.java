/*    */ package net.minecraft.structure;
/*    */ 
/*    */ import net.minecraft.registry.DynamicRegistryManager;
/*    */ import net.minecraft.resource.ResourceManager;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public final class StructureContext extends Record {
/*    */   public static StructureContext from(ServerWorld world) {
/* 10 */     MinecraftServer minecraftServer = world.getServer();
/* 11 */     return new StructureContext(minecraftServer.getResourceManager(), (DynamicRegistryManager)minecraftServer.getRegistryManager(), minecraftServer.getStructureTemplateManager());
/*    */   }
/*    */   
/*    */   private final ResourceManager resourceManager;
/*    */   private final DynamicRegistryManager registryManager;
/*    */   private final StructureTemplateManager structureTemplateManager;
/*    */   
/*    */   public StructureContext(ResourceManager resourceManager, DynamicRegistryManager dynamicRegistryManager, StructureTemplateManager structureTemplateManager) {
/*    */     this.resourceManager = resourceManager;
/*    */     this.registryManager = dynamicRegistryManager;
/*    */     this.structureTemplateManager = structureTemplateManager;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/structure/StructureContext;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/structure/StructureContext;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/structure/StructureContext;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/structure/StructureContext;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/structure/StructureContext;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/structure/StructureContext;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public ResourceManager resourceManager() {
/*    */     return this.resourceManager;
/*    */   }
/*    */   
/*    */   public DynamicRegistryManager registryManager() {
/*    */     return this.registryManager;
/*    */   }
/*    */   
/*    */   public StructureTemplateManager structureTemplateManager() {
/*    */     return this.structureTemplateManager;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StructureContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */