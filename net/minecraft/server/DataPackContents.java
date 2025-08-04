/*     */ package net.minecraft.server;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.CompletionStage;
/*     */ import java.util.concurrent.Executor;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.recipe.ServerRecipeManager;
/*     */ import net.minecraft.registry.CombinedDynamicRegistries;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.ReloadableRegistries;
/*     */ import net.minecraft.registry.ServerDynamicRegistryType;
/*     */ import net.minecraft.resource.ResourceManager;
/*     */ import net.minecraft.resource.ResourceReloader;
/*     */ import net.minecraft.resource.SimpleResourceReload;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.server.command.CommandManager;
/*     */ import net.minecraft.server.function.FunctionLoader;
/*     */ import net.minecraft.util.Unit;
/*     */ import org.slf4j.Logger;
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
/*     */ public class DataPackContents
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final CompletableFuture<Unit> COMPLETED_UNIT = CompletableFuture.completedFuture(Unit.INSTANCE);
/*     */   private final ReloadableRegistries.Lookup reloadableRegistries;
/*     */   private final CommandManager commandManager;
/*     */   private final ServerRecipeManager recipeManager;
/*     */   private final ServerAdvancementLoader serverAdvancementLoader;
/*     */   private final FunctionLoader functionLoader;
/*     */   private final List<Registry.PendingTagLoad<?>> pendingTagLoads;
/*     */   
/*     */   private DataPackContents(CombinedDynamicRegistries<ServerDynamicRegistryType> dynamicRegistries, RegistryWrapper.WrapperLookup registries, FeatureSet enabledFeatures, CommandManager.RegistrationEnvironment environment, List<Registry.PendingTagLoad<?>> pendingTagLoads, int functionPermissionLevel) {
/*  48 */     this.reloadableRegistries = new ReloadableRegistries.Lookup((RegistryWrapper.WrapperLookup)dynamicRegistries.getCombinedRegistryManager());
/*  49 */     this.pendingTagLoads = pendingTagLoads;
/*  50 */     this.recipeManager = new ServerRecipeManager(registries);
/*  51 */     this.commandManager = new CommandManager(environment, CommandRegistryAccess.of(registries, enabledFeatures));
/*  52 */     this.serverAdvancementLoader = new ServerAdvancementLoader(registries);
/*  53 */     this.functionLoader = new FunctionLoader(functionPermissionLevel, this.commandManager.getDispatcher());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FunctionLoader getFunctionLoader() {
/*  63 */     return this.functionLoader;
/*     */   }
/*     */   
/*     */   public ReloadableRegistries.Lookup getReloadableRegistries() {
/*  67 */     return this.reloadableRegistries;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ServerRecipeManager getRecipeManager() {
/*  74 */     return this.recipeManager;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CommandManager getCommandManager() {
/*  81 */     return this.commandManager;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ServerAdvancementLoader getServerAdvancementLoader() {
/*  88 */     return this.serverAdvancementLoader;
/*     */   }
/*     */   
/*     */   public List<ResourceReloader> getContents() {
/*  92 */     return (List)List.of(this.recipeManager, this.functionLoader, this.serverAdvancementLoader);
/*     */   }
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
/*     */   public static CompletableFuture<DataPackContents> reload(ResourceManager resourceManager, CombinedDynamicRegistries<ServerDynamicRegistryType> dynamicRegistries, List<Registry.PendingTagLoad<?>> pendingTagLoads, FeatureSet enabledFeatures, CommandManager.RegistrationEnvironment environment, int functionPermissionLevel, Executor prepareExecutor, Executor applyExecutor) {
/* 110 */     return ReloadableRegistries.reload(dynamicRegistries, pendingTagLoads, resourceManager, prepareExecutor).thenCompose(reloadResult -> {
/*     */           DataPackContents dataPackContents = new DataPackContents(reloadResult.layers(), reloadResult.lookupWithUpdatedTags(), featureSet, registrationEnvironment, list, i);
/*     */           return SimpleResourceReload.start(resourceManager, dataPackContents.getContents(), executor, executor2, COMPLETED_UNIT, LOGGER.isDebugEnabled()).whenComplete().thenApply(());
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void applyPendingTagLoads() {
/* 124 */     this.pendingTagLoads.forEach(Registry.PendingTagLoad::apply);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\DataPackContents.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */