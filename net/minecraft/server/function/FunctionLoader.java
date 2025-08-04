/*     */ package net.minecraft.server.function;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.IOException;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.CompletionException;
/*     */ import java.util.concurrent.CompletionStage;
/*     */ import java.util.concurrent.Executor;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.tag.TagGroupLoader;
/*     */ import net.minecraft.resource.Resource;
/*     */ import net.minecraft.resource.ResourceFinder;
/*     */ import net.minecraft.resource.ResourceManager;
/*     */ import net.minecraft.resource.ResourceReloader;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.server.command.CommandOutput;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.Vec2f;
/*     */ import net.minecraft.util.math.Vec3d;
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
/*     */ public class FunctionLoader
/*     */   implements ResourceReloader
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final RegistryKey<Registry<CommandFunction<ServerCommandSource>>> FUNCTION_REGISTRY_KEY = RegistryKey.ofRegistry(Identifier.ofVanilla("function"));
/*     */   private static final ResourceFinder FINDER = new ResourceFinder(RegistryKeys.getPath(FUNCTION_REGISTRY_KEY), ".mcfunction");
/*     */   private volatile Map<Identifier, CommandFunction<ServerCommandSource>> functions;
/*     */   private final TagGroupLoader<CommandFunction<ServerCommandSource>> tagLoader;
/*     */   private volatile Map<Identifier, List<CommandFunction<ServerCommandSource>>> tags;
/*     */   private final int level;
/*     */   private final CommandDispatcher<ServerCommandSource> commandDispatcher;
/*     */   
/*     */   public FunctionLoader(int level, CommandDispatcher<ServerCommandSource> commandDispatcher) {
/*  58 */     this.functions = (Map<Identifier, CommandFunction<ServerCommandSource>>)ImmutableMap.of(); this.tagLoader = new TagGroupLoader((id, required) -> get(id), RegistryKeys.getTagPath(FUNCTION_REGISTRY_KEY)); this.tags = Map.of();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  81 */     this.level = level;
/*  82 */     this.commandDispatcher = commandDispatcher;
/*     */   } public Optional<CommandFunction<ServerCommandSource>> get(Identifier id) {
/*     */     return Optional.ofNullable(this.functions.get(id));
/*     */   } public Map<Identifier, CommandFunction<ServerCommandSource>> getFunctions() {
/*     */     return this.functions;
/*     */   } public CompletableFuture<Void> reload(ResourceReloader.Synchronizer synchronizer, ResourceManager resourceManager, Executor executor, Executor executor2) {
/*  88 */     CompletableFuture<Map<Identifier, List<TagGroupLoader.TrackedEntry>>> completableFuture = CompletableFuture.supplyAsync(() -> this.tagLoader.loadTags(resourceManager), executor);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  93 */     CompletableFuture<Map<Identifier, CompletableFuture<CommandFunction<ServerCommandSource>>>> completableFuture2 = CompletableFuture.supplyAsync(() -> FINDER.findResources(resourceManager), executor).thenCompose(functions -> {
/*     */           Map<Identifier, CompletableFuture<CommandFunction<ServerCommandSource>>> map = Maps.newHashMap();
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           ServerCommandSource serverCommandSource = new ServerCommandSource(CommandOutput.DUMMY, Vec3d.ZERO, Vec2f.ZERO, null, this.level, "", ScreenTexts.EMPTY, null, null);
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           for (Map.Entry<Identifier, Resource> entry : (Iterable<Map.Entry<Identifier, Resource>>)functions.entrySet()) {
/*     */             Identifier identifier = entry.getKey();
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             Identifier identifier2 = FINDER.toResourceId(identifier);
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             map.put(identifier2, CompletableFuture.supplyAsync((), executor));
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           CompletableFuture[] arrayOfCompletableFuture = (CompletableFuture[])map.values().toArray((Object[])new CompletableFuture[0]);
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           return CompletableFuture.allOf((CompletableFuture<?>[])arrayOfCompletableFuture).handle(());
/*     */         });
/*     */ 
/*     */ 
/*     */     
/* 131 */     Objects.requireNonNull(synchronizer); return completableFuture.thenCombine(completableFuture2, Pair::of).thenCompose(synchronizer::whenPrepared).thenAcceptAsync(intermediate -> { Map<Identifier, CompletableFuture<CommandFunction<ServerCommandSource>>> map = (Map<Identifier, CompletableFuture<CommandFunction<ServerCommandSource>>>)intermediate.getSecond(); ImmutableMap.Builder<Identifier, CommandFunction<ServerCommandSource>> builder = ImmutableMap.builder(); map.forEach(()); this.functions = (Map<Identifier, CommandFunction<ServerCommandSource>>)builder.build(); this.tags = this.tagLoader.buildGroup((Map)intermediate.getFirst()); }executor2);
/*     */   }
/*     */   public List<CommandFunction<ServerCommandSource>> getTagOrEmpty(Identifier id) {
/*     */     return this.tags.getOrDefault(id, List.of());
/*     */   }
/*     */   public Iterable<Identifier> getTags() {
/*     */     return this.tags.keySet();
/*     */   }
/*     */   
/*     */   private static List<String> readLines(Resource resource) {
/*     */     
/* 142 */     try { BufferedReader bufferedReader = resource.getReader();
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
/* 158 */       try { List<String> list = bufferedReader.lines().toList();
/* 159 */         if (bufferedReader != null) bufferedReader.close();  return list; } catch (Throwable throwable) { if (bufferedReader != null) try { bufferedReader.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException iOException)
/* 160 */     { throw new CompletionException(iOException); }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\function\FunctionLoader.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */