/*    */ package net.minecraft.resource;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.concurrent.Executor;
/*    */ import java.util.function.Predicate;
/*    */ import java.util.stream.Collectors;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.Unit;
/*    */ import org.slf4j.Logger;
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
/*    */ public class ReloadableResourceManagerImpl
/*    */   implements ResourceManager, AutoCloseable
/*    */ {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private LifecycledResourceManager activeManager;
/*    */   private final List<ResourceReloader> reloaders;
/*    */   private final ResourceType type;
/*    */   
/*    */   public ReloadableResourceManagerImpl(ResourceType type) {
/* 36 */     this.reloaders = Lists.newArrayList(); this.type = type;
/* 37 */     this.activeManager = new LifecycledResourceManagerImpl(type, List.of());
/*    */   }
/*    */   
/*    */   public void close() {
/* 41 */     this.activeManager.close();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void registerReloader(ResourceReloader reloader) {
/* 49 */     this.reloaders.add(reloader);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ResourceReload reload(Executor prepareExecutor, Executor applyExecutor, CompletableFuture<Unit> initialStage, List<ResourcePack> packs) {
/* 57 */     LOGGER.info("Reloading ResourceManager: {}", LogUtils.defer(() -> list.stream().map(ResourcePack::getId).collect(Collectors.joining(", "))));
/* 58 */     this.activeManager.close();
/* 59 */     this.activeManager = new LifecycledResourceManagerImpl(this.type, packs);
/* 60 */     return SimpleResourceReload.start(this.activeManager, this.reloaders, prepareExecutor, applyExecutor, initialStage, LOGGER.isDebugEnabled());
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<Resource> getResource(Identifier identifier) {
/* 65 */     return this.activeManager.getResource(identifier);
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<String> getAllNamespaces() {
/* 70 */     return this.activeManager.getAllNamespaces();
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Resource> getAllResources(Identifier id) {
/* 75 */     return this.activeManager.getAllResources(id);
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<Identifier, Resource> findResources(String startingPath, Predicate<Identifier> allowedPathPredicate) {
/* 80 */     return this.activeManager.findResources(startingPath, allowedPathPredicate);
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<Identifier, List<Resource>> findAllResources(String startingPath, Predicate<Identifier> allowedPathPredicate) {
/* 85 */     return this.activeManager.findAllResources(startingPath, allowedPathPredicate);
/*    */   }
/*    */ 
/*    */   
/*    */   public Stream<ResourcePack> streamResourcePacks() {
/* 90 */     return this.activeManager.streamResourcePacks();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ReloadableResourceManagerImpl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */