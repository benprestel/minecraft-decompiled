/*     */ package net.minecraft.data.loottable;
/*     */ 
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
/*     */ import java.nio.file.Path;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.CompletionStage;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.data.DataOutput;
/*     */ import net.minecraft.data.DataProvider;
/*     */ import net.minecraft.data.DataWriter;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.LootTableReporter;
/*     */ import net.minecraft.loot.context.LootContextTypes;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.MutableRegistry;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.SimpleRegistry;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryInfo;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.context.ContextType;
/*     */ import net.minecraft.util.math.random.RandomSeed;
/*     */ import net.minecraft.util.math.random.RandomSequence;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ public class LootTableProvider
/*     */   implements DataProvider
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final DataOutput.PathResolver pathResolver;
/*     */   private final Set<RegistryKey<LootTable>> lootTableIds;
/*     */   private final List<LootTypeGenerator> lootTypeGenerators;
/*     */   private final CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture;
/*     */   
/*     */   public LootTableProvider(DataOutput output, Set<RegistryKey<LootTable>> lootTableIds, List<LootTypeGenerator> lootTypeGenerators, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/*  48 */     this.pathResolver = output.getResolver(RegistryKeys.LOOT_TABLE);
/*  49 */     this.lootTypeGenerators = lootTypeGenerators;
/*  50 */     this.lootTableIds = lootTableIds;
/*  51 */     this.registriesFuture = registriesFuture;
/*     */   }
/*     */ 
/*     */   
/*     */   public CompletableFuture<?> run(DataWriter writer) {
/*  56 */     return this.registriesFuture.thenCompose(registries -> run(dataWriter, registries));
/*     */   }
/*     */   
/*     */   private CompletableFuture<?> run(DataWriter writer, RegistryWrapper.WrapperLookup registries) {
/*  60 */     SimpleRegistry simpleRegistry = new SimpleRegistry(RegistryKeys.LOOT_TABLE, Lifecycle.experimental());
/*  61 */     Object2ObjectOpenHashMap object2ObjectOpenHashMap = new Object2ObjectOpenHashMap();
/*  62 */     this.lootTypeGenerators.forEach(lootTypeGenerator -> ((LootTableGenerator)lootTypeGenerator.provider().apply(wrapperLookup)).accept(()));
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
/*  73 */     simpleRegistry.freeze();
/*  74 */     ErrorReporter.Impl impl = new ErrorReporter.Impl();
/*  75 */     DynamicRegistryManager.Immutable immutable = (new DynamicRegistryManager.ImmutableImpl(List.of(simpleRegistry))).toImmutable();
/*  76 */     LootTableReporter lootTableReporter = new LootTableReporter((ErrorReporter)impl, LootContextTypes.GENERIC, (RegistryEntryLookup.RegistryLookup)immutable);
/*     */     
/*  78 */     Sets.SetView setView = Sets.difference(this.lootTableIds, simpleRegistry.getKeys()); for (RegistryKey<LootTable> registryKey : (Iterable<RegistryKey<LootTable>>)setView) {
/*  79 */       impl.report(new MissingTableError(registryKey));
/*     */     }
/*     */     
/*  82 */     simpleRegistry.streamEntries().forEach(entry -> ((LootTable)entry.value()).validate(lootTableReporter.withContextType(((LootTable)entry.value()).getType()).makeChild((ErrorReporter.Context)new ErrorReporter.LootTableContext(entry.registryKey()), entry.registryKey())));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  90 */     if (!impl.isEmpty()) {
/*  91 */       impl.apply((name, error) -> LOGGER.warn("Found validation problem in {}: {}", name, error.getMessage()));
/*  92 */       throw new IllegalStateException("Failed to validate loot tables, see logs");
/*     */     } 
/*  94 */     return CompletableFuture.allOf((CompletableFuture<?>[])simpleRegistry.getEntrySet().stream().map(entry -> {
/*     */             RegistryKey<LootTable> registryKey = (RegistryKey<LootTable>)entry.getKey();
/*     */             LootTable lootTable = (LootTable)entry.getValue();
/*     */             Path path = this.pathResolver.resolveJson(registryKey.getValue());
/*     */             return DataProvider.writeCodecToPath(dataWriter, wrapperLookup, LootTable.CODEC, lootTable, path);
/*  99 */           }).toArray(i -> new CompletableFuture[i]));
/*     */   }
/*     */ 
/*     */   
/*     */   private static Identifier getId(RegistryKey<LootTable> lootTableKey) {
/* 104 */     return lootTableKey.getValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 109 */     return "Loot Tables";
/*     */   }
/*     */   
/*     */   public static final class MissingTableError
/*     */     extends Record
/*     */     implements ErrorReporter.Error {
/*     */     private final RegistryKey<LootTable> id;
/*     */     
/*     */     public String getMessage() {
/* 118 */       return "Missing built-in table: " + String.valueOf(this.id.getValue());
/*     */     }
/*     */     
/*     */     public MissingTableError(RegistryKey<LootTable> registryKey) {
/*     */       this.id = registryKey;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/data/loottable/LootTableProvider$MissingTableError;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/data/loottable/LootTableProvider$MissingTableError;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/loottable/LootTableProvider$MissingTableError;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/data/loottable/LootTableProvider$MissingTableError;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/data/loottable/LootTableProvider$MissingTableError;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/data/loottable/LootTableProvider$MissingTableError;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public RegistryKey<LootTable> id() {
/*     */       return this.id;
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class LootTypeGenerator extends Record {
/*     */     private final Function<RegistryWrapper.WrapperLookup, LootTableGenerator> provider;
/*     */     final ContextType paramSet;
/*     */     
/*     */     public LootTypeGenerator(Function<RegistryWrapper.WrapperLookup, LootTableGenerator> function, ContextType contextType) {
/*     */       this.provider = function;
/*     */       this.paramSet = contextType;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/data/loottable/LootTableProvider$LootTypeGenerator;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/data/loottable/LootTableProvider$LootTypeGenerator;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/loottable/LootTableProvider$LootTypeGenerator;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/data/loottable/LootTableProvider$LootTypeGenerator;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/data/loottable/LootTableProvider$LootTypeGenerator;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/data/loottable/LootTableProvider$LootTypeGenerator;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Function<RegistryWrapper.WrapperLookup, LootTableGenerator> provider() {
/*     */       return this.provider;
/*     */     }
/*     */     
/*     */     public ContextType paramSet() {
/*     */       return this.paramSet;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\loottable\LootTableProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */