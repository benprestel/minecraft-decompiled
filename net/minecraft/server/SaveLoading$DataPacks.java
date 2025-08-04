/*    */ package net.minecraft.server;
/*    */ 
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import java.util.List;
/*    */ import net.minecraft.resource.DataConfiguration;
/*    */ import net.minecraft.resource.LifecycledResourceManager;
/*    */ import net.minecraft.resource.LifecycledResourceManagerImpl;
/*    */ import net.minecraft.resource.ResourcePack;
/*    */ import net.minecraft.resource.ResourcePackManager;
/*    */ import net.minecraft.resource.ResourceType;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class DataPacks
/*    */   extends Record
/*    */ {
/*    */   private final ResourcePackManager manager;
/*    */   private final DataConfiguration initialDataConfig;
/*    */   private final boolean safeMode;
/*    */   private final boolean initMode;
/*    */   
/*    */   public DataPacks(ResourcePackManager resourcePackManager, DataConfiguration dataConfiguration, boolean bl, boolean bl2) {
/*    */     this.manager = resourcePackManager;
/*    */     this.initialDataConfig = dataConfiguration;
/*    */     this.safeMode = bl;
/*    */     this.initMode = bl2;
/*    */   }
/*    */   
/*    */   public Pair<DataConfiguration, LifecycledResourceManager> load() {
/* 82 */     DataConfiguration dataConfiguration = MinecraftServer.loadDataPacks(this.manager, this.initialDataConfig, this.initMode, this.safeMode);
/* 83 */     List<ResourcePack> list = this.manager.createResourcePacks();
/* 84 */     LifecycledResourceManagerImpl lifecycledResourceManagerImpl = new LifecycledResourceManagerImpl(ResourceType.SERVER_DATA, list);
/* 85 */     return Pair.of(dataConfiguration, lifecycledResourceManagerImpl);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/server/SaveLoading$DataPacks;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/server/SaveLoading$DataPacks;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/SaveLoading$DataPacks;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/server/SaveLoading$DataPacks;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/server/SaveLoading$DataPacks;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/server/SaveLoading$DataPacks;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public ResourcePackManager manager() {
/*    */     return this.manager;
/*    */   }
/*    */   
/*    */   public DataConfiguration initialDataConfig() {
/*    */     return this.initialDataConfig;
/*    */   }
/*    */   
/*    */   public boolean safeMode() {
/*    */     return this.safeMode;
/*    */   }
/*    */   
/*    */   public boolean initMode() {
/*    */     return this.initMode;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\SaveLoading$DataPacks.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */