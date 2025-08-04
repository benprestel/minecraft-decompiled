/*    */ package net.minecraft.server;
/*    */ import java.util.List;
/*    */ import net.minecraft.registry.CombinedDynamicRegistries;
/*    */ import net.minecraft.registry.DynamicRegistryManager;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.ServerDynamicRegistryType;
/*    */ import net.minecraft.resource.DataConfiguration;
/*    */ import net.minecraft.resource.LifecycledResourceManager;
/*    */ import net.minecraft.resource.ResourceManager;
/*    */ public class SaveLoading { private static final Logger LOGGER = LogUtils.getLogger(); @FunctionalInterface
/*    */   public static interface SaveApplierFactory<D, R> { R create(LifecycledResourceManager param1LifecycledResourceManager, DataPackContents param1DataPackContents, CombinedDynamicRegistries<ServerDynamicRegistryType> param1CombinedDynamicRegistries, D param1D); } public static final class LoadContext<D> extends Record { final D extraData; final DynamicRegistryManager.Immutable dimensionsRegistryManager; public LoadContext(D object, DynamicRegistryManager.Immutable immutable) { this.extraData = object;
/*    */       this.dimensionsRegistryManager = immutable; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/SaveLoading$LoadContext;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/SaveLoading$LoadContext;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/server/SaveLoading$LoadContext<TD;>; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/SaveLoading$LoadContext;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/SaveLoading$LoadContext;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/server/SaveLoading$LoadContext<TD;>; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/SaveLoading$LoadContext;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/server/SaveLoading$LoadContext;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	8	0	this	Lnet/minecraft/server/SaveLoading$LoadContext<TD;>; } public D extraData() {
/*    */       return this.extraData;
/*    */     } public DynamicRegistryManager.Immutable dimensionsRegistryManager() {
/*    */       return this.dimensionsRegistryManager;
/*    */     } } @FunctionalInterface
/*    */   public static interface LoadContextSupplier<D> { SaveLoading.LoadContext<D> get(SaveLoading.LoadContextSupplierContext param1LoadContextSupplierContext); } public static final class LoadContextSupplierContext extends Record { private final ResourceManager resourceManager; private final DataConfiguration dataConfiguration; private final RegistryWrapper.WrapperLookup worldGenRegistryManager; private final DynamicRegistryManager.Immutable dimensionsRegistryManager; public LoadContextSupplierContext(ResourceManager resourceManager, DataConfiguration dataConfiguration, RegistryWrapper.WrapperLookup wrapperLookup, DynamicRegistryManager.Immutable immutable) {
/*    */       this.resourceManager = resourceManager;
/*    */       this.dataConfiguration = dataConfiguration;
/*    */       this.worldGenRegistryManager = wrapperLookup;
/*    */       this.dimensionsRegistryManager = immutable;
/*    */     } public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/SaveLoading$LoadContextSupplierContext;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/SaveLoading$LoadContextSupplierContext;
/*    */     } public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/SaveLoading$LoadContextSupplierContext;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/SaveLoading$LoadContextSupplierContext;
/*    */     } public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/SaveLoading$LoadContextSupplierContext;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/server/SaveLoading$LoadContextSupplierContext;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     } public ResourceManager resourceManager() {
/*    */       return this.resourceManager;
/*    */     } public DataConfiguration dataConfiguration() {
/*    */       return this.dataConfiguration;
/*    */     } public RegistryWrapper.WrapperLookup worldGenRegistryManager() {
/*    */       return this.worldGenRegistryManager;
/*    */     } public DynamicRegistryManager.Immutable dimensionsRegistryManager() {
/*    */       return this.dimensionsRegistryManager;
/*    */     } } public static <D, R> CompletableFuture<R> load(ServerConfig serverConfig, LoadContextSupplier<D> loadContextSupplier, SaveApplierFactory<D, R> saveApplierFactory, Executor prepareExecutor, Executor applyExecutor) { try {
/* 37 */       Pair<DataConfiguration, LifecycledResourceManager> pair = serverConfig.dataPacks.load();
/* 38 */       LifecycledResourceManager lifecycledResourceManager = (LifecycledResourceManager)pair.getSecond();
/* 39 */       CombinedDynamicRegistries<ServerDynamicRegistryType> combinedDynamicRegistries = ServerDynamicRegistryType.createCombinedDynamicRegistries();
/*    */       
/* 41 */       List<Registry.PendingTagLoad<?>> list = TagGroupLoader.startReload((ResourceManager)lifecycledResourceManager, (DynamicRegistryManager)combinedDynamicRegistries.get(ServerDynamicRegistryType.STATIC));
/*    */       
/* 43 */       DynamicRegistryManager.Immutable immutable = combinedDynamicRegistries.getPrecedingRegistryManagers(ServerDynamicRegistryType.WORLDGEN);
/* 44 */       List<RegistryWrapper.Impl<?>> list2 = TagGroupLoader.collectRegistries(immutable, list);
/* 45 */       DynamicRegistryManager.Immutable immutable2 = RegistryLoader.loadFromResource((ResourceManager)lifecycledResourceManager, list2, RegistryLoader.DYNAMIC_REGISTRIES);
/* 46 */       List<RegistryWrapper.Impl<?>> list3 = Stream.<RegistryWrapper.Impl<?>>concat(list2.stream(), immutable2.stream()).toList();
/* 47 */       DynamicRegistryManager.Immutable immutable3 = RegistryLoader.loadFromResource((ResourceManager)lifecycledResourceManager, list3, RegistryLoader.DIMENSION_REGISTRIES);
/* 48 */       DataConfiguration dataConfiguration = (DataConfiguration)pair.getFirst();
/* 49 */       RegistryWrapper.WrapperLookup wrapperLookup = RegistryWrapper.WrapperLookup.of(list3.stream());
/* 50 */       LoadContext<D> loadContext = loadContextSupplier.get(new LoadContextSupplierContext((ResourceManager)lifecycledResourceManager, dataConfiguration, wrapperLookup, immutable3));
/*    */ 
/*    */       
/* 53 */       CombinedDynamicRegistries<ServerDynamicRegistryType> combinedDynamicRegistries2 = combinedDynamicRegistries.with(ServerDynamicRegistryType.WORLDGEN, new DynamicRegistryManager.Immutable[] { immutable2, loadContext.dimensionsRegistryManager });
/*    */ 
/*    */       
/* 56 */       return DataPackContents.reload((ResourceManager)lifecycledResourceManager, combinedDynamicRegistries2, list, dataConfiguration.enabledFeatures(), serverConfig.commandEnvironment(), serverConfig.functionPermissionLevel(), prepareExecutor, applyExecutor)
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 66 */         .whenComplete((dataPackContents, throwable) -> {
/*    */             
/*    */             if (throwable != null) {
/*    */               lifecycledResourceManager.close();
/*    */             }
/* 71 */           }).thenApplyAsync(dataPackContents -> {
/*    */             dataPackContents.applyPendingTagLoads();
/*    */             return saveApplierFactory.create(lifecycledResourceManager, dataPackContents, combinedDynamicRegistries, loadContext.extraData);
/*    */           }applyExecutor);
/* 75 */     } catch (Exception exception) {
/* 76 */       return CompletableFuture.failedFuture(exception);
/*    */     }  } public static final class DataPacks extends Record {
/*    */     private final ResourcePackManager manager; private final DataConfiguration initialDataConfig; private final boolean safeMode; private final boolean initMode; public DataPacks(ResourcePackManager resourcePackManager, DataConfiguration dataConfiguration, boolean bl, boolean bl2) { this.manager = resourcePackManager;
/*    */       this.initialDataConfig = dataConfiguration;
/*    */       this.safeMode = bl;
/*    */       this.initMode = bl2; } public Pair<DataConfiguration, LifecycledResourceManager> load() {
/* 82 */       DataConfiguration dataConfiguration = MinecraftServer.loadDataPacks(this.manager, this.initialDataConfig, this.initMode, this.safeMode);
/* 83 */       List<ResourcePack> list = this.manager.createResourcePacks();
/* 84 */       LifecycledResourceManagerImpl lifecycledResourceManagerImpl = new LifecycledResourceManagerImpl(ResourceType.SERVER_DATA, list);
/* 85 */       return Pair.of(dataConfiguration, lifecycledResourceManagerImpl); } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/SaveLoading$DataPacks;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/SaveLoading$DataPacks; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/SaveLoading$DataPacks;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/SaveLoading$DataPacks; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/SaveLoading$DataPacks;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/server/SaveLoading$DataPacks;
/* 85 */       //   0	8	1	object	Ljava/lang/Object; } public ResourcePackManager manager() { return this.manager; } public DataConfiguration initialDataConfig() { return this.initialDataConfig; } public boolean safeMode() { return this.safeMode; } public boolean initMode() { return this.initMode; } } public static final class ServerConfig extends Record { final SaveLoading.DataPacks dataPacks; private final CommandManager.RegistrationEnvironment commandEnvironment; private final int functionPermissionLevel; public ServerConfig(SaveLoading.DataPacks dataPacks, CommandManager.RegistrationEnvironment registrationEnvironment, int i) { this.dataPacks = dataPacks; this.commandEnvironment = registrationEnvironment; this.functionPermissionLevel = i; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/SaveLoading$ServerConfig;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #85	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/SaveLoading$ServerConfig; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/SaveLoading$ServerConfig;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #85	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/SaveLoading$ServerConfig; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/SaveLoading$ServerConfig;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #85	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/server/SaveLoading$ServerConfig;
/* 85 */       //   0	8	1	object	Ljava/lang/Object; } public SaveLoading.DataPacks dataPacks() { return this.dataPacks; } public CommandManager.RegistrationEnvironment commandEnvironment() { return this.commandEnvironment; } public int functionPermissionLevel() { return this.functionPermissionLevel; }
/*    */      }
/*    */    }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\SaveLoading.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */