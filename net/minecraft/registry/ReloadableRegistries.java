/*     */ package net.minecraft.registry;
/*     */ 
/*     */ import com.google.gson.JsonElement;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.JsonOps;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.loot.LootDataType;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.LootTableReporter;
/*     */ import net.minecraft.loot.context.LootContextTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryInfo;
/*     */ import net.minecraft.registry.tag.TagGroupLoader;
/*     */ import net.minecraft.resource.JsonDataLoader;
/*     */ import net.minecraft.resource.ResourceManager;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ReloadableRegistries
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final RegistryEntryInfo DEFAULT_REGISTRY_ENTRY_INFO = new RegistryEntryInfo(Optional.empty(), Lifecycle.experimental());
/*     */   
/*     */   public static CompletableFuture<ReloadResult> reload(CombinedDynamicRegistries<ServerDynamicRegistryType> dynamicRegistries, List<Registry.PendingTagLoad<?>> pendingTagLoads, ResourceManager resourceManager, Executor prepareExecutor) {
/*  39 */     List<RegistryWrapper.Impl<?>> list = TagGroupLoader.collectRegistries(dynamicRegistries.getPrecedingRegistryManagers(ServerDynamicRegistryType.RELOADABLE), pendingTagLoads);
/*     */     
/*  41 */     RegistryWrapper.WrapperLookup wrapperLookup = RegistryWrapper.WrapperLookup.of(list.stream());
/*  42 */     RegistryOps<JsonElement> registryOps = wrapperLookup.getOps((DynamicOps<JsonElement>)JsonOps.INSTANCE);
/*  43 */     List<CompletableFuture<MutableRegistry<?>>> list2 = LootDataType.stream().map(type -> prepare(type, registryOps, resourceManager, executor)).toList();
/*  44 */     CompletableFuture<List<MutableRegistry<?>>> completableFuture = Util.combineSafe(list2);
/*  45 */     return completableFuture.thenApplyAsync(registries -> toResult(combinedDynamicRegistries, wrapperLookup, registries), prepareExecutor);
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
/*     */   private static <T> CompletableFuture<MutableRegistry<?>> prepare(LootDataType<T> type, RegistryOps<JsonElement> ops, ResourceManager resourceManager, Executor prepareExecutor) {
/*  58 */     return CompletableFuture.supplyAsync(() -> { MutableRegistry<T> mutableRegistry = new SimpleRegistry<>(lootDataType.registryKey(), Lifecycle.experimental()); Map<Identifier, T> map = new HashMap<>(); JsonDataLoader.load(resourceManager, lootDataType.registryKey(), (DynamicOps)registryOps, lootDataType.codec(), map); map.forEach(()); TagGroupLoader.loadInitial(resourceManager, mutableRegistry); return (Supplier)mutableRegistry; }prepareExecutor);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static ReloadResult toResult(CombinedDynamicRegistries<ServerDynamicRegistryType> dynamicRegistries, RegistryWrapper.WrapperLookup nonReloadables, List<MutableRegistry<?>> registries) {
/*  64 */     CombinedDynamicRegistries<ServerDynamicRegistryType> combinedDynamicRegistries = with(dynamicRegistries, registries);
/*  65 */     RegistryWrapper.WrapperLookup wrapperLookup = concat(nonReloadables, combinedDynamicRegistries.get(ServerDynamicRegistryType.RELOADABLE));
/*  66 */     validate(wrapperLookup);
/*  67 */     return new ReloadResult(combinedDynamicRegistries, wrapperLookup);
/*     */   }
/*     */   
/*     */   private static RegistryWrapper.WrapperLookup concat(RegistryWrapper.WrapperLookup first, RegistryWrapper.WrapperLookup second) {
/*  71 */     return RegistryWrapper.WrapperLookup.of(Stream.concat(first.stream(), second.stream()));
/*     */   }
/*     */   
/*     */   private static void validate(RegistryWrapper.WrapperLookup registries) {
/*  75 */     ErrorReporter.Impl impl = new ErrorReporter.Impl();
/*  76 */     LootTableReporter lootTableReporter = new LootTableReporter((ErrorReporter)impl, LootContextTypes.GENERIC, registries);
/*  77 */     LootDataType.stream().forEach(type -> validateLootData(lootTableReporter, type, wrapperLookup));
/*  78 */     impl.apply((id, error) -> LOGGER.warn("Found loot table element validation problem in {}: {}", id, error.getMessage()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static CombinedDynamicRegistries<ServerDynamicRegistryType> with(CombinedDynamicRegistries<ServerDynamicRegistryType> dynamicRegistries, List<MutableRegistry<?>> registries) {
/*  84 */     return dynamicRegistries.with(ServerDynamicRegistryType.RELOADABLE, new DynamicRegistryManager.Immutable[] { (new DynamicRegistryManager.ImmutableImpl((List)registries)).toImmutable() });
/*     */   }
/*     */   
/*     */   private static <T> void validateLootData(LootTableReporter reporter, LootDataType<T> lootDataType, RegistryWrapper.WrapperLookup registries) {
/*  88 */     RegistryWrapper<T> registryWrapper = registries.getOrThrow(lootDataType.registryKey());
/*  89 */     registryWrapper.streamEntries().forEach(entry -> lootDataType.validate(lootTableReporter, entry.registryKey(), entry.value()));
/*     */   }
/*     */   public static final class ReloadResult extends Record {
/*     */     private final CombinedDynamicRegistries<ServerDynamicRegistryType> layers;
/*     */     private final RegistryWrapper.WrapperLookup lookupWithUpdatedTags;
/*     */     public ReloadResult(CombinedDynamicRegistries<ServerDynamicRegistryType> combinedDynamicRegistries, RegistryWrapper.WrapperLookup wrapperLookup) { this.layers = combinedDynamicRegistries; this.lookupWithUpdatedTags = wrapperLookup; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/registry/ReloadableRegistries$ReloadResult;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/ReloadableRegistries$ReloadResult; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/ReloadableRegistries$ReloadResult;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/ReloadableRegistries$ReloadResult; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/registry/ReloadableRegistries$ReloadResult;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/registry/ReloadableRegistries$ReloadResult;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public CombinedDynamicRegistries<ServerDynamicRegistryType> layers() { return this.layers; } public RegistryWrapper.WrapperLookup lookupWithUpdatedTags() { return this.lookupWithUpdatedTags; }
/*     */   } public static class Lookup {
/*  96 */     public Lookup(RegistryWrapper.WrapperLookup registries) { this.registries = registries; }
/*     */     
/*     */     private final RegistryWrapper.WrapperLookup registries;
/*     */     public RegistryWrapper.WrapperLookup createRegistryLookup() {
/* 100 */       return this.registries;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public LootTable getLootTable(RegistryKey<LootTable> key) {
/* 106 */       return this.registries.<LootTable>getOptional(RegistryKeys.LOOT_TABLE).flatMap(registryEntryLookup -> registryEntryLookup.getOptional(registryKey)).map(RegistryEntry::value).orElse(LootTable.EMPTY);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\ReloadableRegistries.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */