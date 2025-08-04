/*     */ package net.minecraft.data.report;
/*     */ 
/*     */ import com.google.gson.JsonElement;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.JsonOps;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.nio.file.Path;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.data.DataOutput;
/*     */ import net.minecraft.data.DataProvider;
/*     */ import net.minecraft.data.DataWriter;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryLoader;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DataPackStructureProvider
/*     */   implements DataProvider
/*     */ {
/*     */   private final DataOutput output;
/*     */   private static final Entry RELOADABLE_REGISTRY = new Entry(true, false, true);
/*     */   private static final Entry RELOADABLE_REGISTRY_WITH_TAGS = new Entry(true, true, true);
/*     */   private static final Entry DYNAMIC_REGISTRY = new Entry(true, true, false);
/*     */   private static final Entry STATIC_REGISTRY = new Entry(false, true, true);
/*     */   private static final Map<RegistryKey<? extends Registry<?>>, Entry> RELOADABLE_REGISTRIES = Map.of(RegistryKeys.RECIPE, RELOADABLE_REGISTRY, RegistryKeys.ADVANCEMENT, RELOADABLE_REGISTRY, RegistryKeys.LOOT_TABLE, RELOADABLE_REGISTRY_WITH_TAGS, RegistryKeys.ITEM_MODIFIER, RELOADABLE_REGISTRY_WITH_TAGS, RegistryKeys.PREDICATE, RELOADABLE_REGISTRY_WITH_TAGS);
/*     */   private static final Map<String, FakeRegistry> FAKE_REGISTRIES = Map.of("structure", new FakeRegistry(Format.STRUCTURE, new Entry(true, false, true)), "function", new FakeRegistry(Format.MCFUNCTION, new Entry(true, true, true)));
/*     */   static final Codec<RegistryKey<? extends Registry<?>>> REGISTRY_KEY_CODEC = Identifier.CODEC.xmap(RegistryKey::ofRegistry, RegistryKey::getValue);
/*     */   
/*     */   public DataPackStructureProvider(DataOutput output) {
/*  48 */     this.output = output;
/*     */   }
/*     */ 
/*     */   
/*     */   public CompletableFuture<?> run(DataWriter writer) {
/*  53 */     Registries registries = new Registries(buildEntries(), FAKE_REGISTRIES);
/*  54 */     Path path = this.output.resolvePath(DataOutput.OutputType.REPORTS).resolve("datapack.json");
/*  55 */     return DataProvider.writeToPath(writer, (JsonElement)Registries.CODEC.encodeStart((DynamicOps)JsonOps.INSTANCE, registries).getOrThrow(), path);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/*  60 */     return "Datapack Structure";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void addEntry(Map<RegistryKey<? extends Registry<?>>, Entry> map, RegistryKey<? extends Registry<?>> key, Entry entry) {
/*  66 */     Entry entry2 = map.putIfAbsent(key, entry);
/*  67 */     if (entry2 != null) {
/*  68 */       throw new IllegalStateException("Duplicate entry for key " + String.valueOf(key.getValue()));
/*     */     }
/*     */   }
/*     */   
/*     */   private Map<RegistryKey<? extends Registry<?>>, Entry> buildEntries() {
/*  73 */     Map<RegistryKey<? extends Registry<?>>, Entry> map = new HashMap<>();
/*  74 */     net.minecraft.registry.Registries.REGISTRIES.forEach(registry -> addEntry(map, registry.getKey(), STATIC_REGISTRY));
/*  75 */     RegistryLoader.DYNAMIC_REGISTRIES.forEach(registry -> addEntry(map, registry.key(), DYNAMIC_REGISTRY));
/*  76 */     RegistryLoader.DIMENSION_REGISTRIES.forEach(registry -> addEntry(map, registry.key(), DYNAMIC_REGISTRY));
/*  77 */     RELOADABLE_REGISTRIES.forEach((key, entry) -> addEntry(map, key, entry));
/*  78 */     return map;
/*     */   }
/*     */   private static final class Entry extends Record
/*     */   {
/*     */     private final boolean elements; private final boolean tags; private final boolean stable; public static final MapCodec<Entry> MAP_CODEC; Entry(boolean bl, boolean bl2, boolean bl3) { this.elements = bl; this.tags = bl2;
/*     */       this.stable = bl3; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/data/report/DataPackStructureProvider$Entry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/data/report/DataPackStructureProvider$Entry; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/report/DataPackStructureProvider$Entry;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/data/report/DataPackStructureProvider$Entry; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/data/report/DataPackStructureProvider$Entry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/data/report/DataPackStructureProvider$Entry;
/*  83 */       //   0	8	1	object	Ljava/lang/Object; } public static final Codec<Entry> CODEC = MAP_CODEC.codec(); public boolean elements() { return this.elements; } public boolean tags() { return this.tags; } public boolean stable() { return this.stable; } static { MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.BOOL.fieldOf("elements").forGetter(Entry::elements), (App)Codec.BOOL.fieldOf("tags").forGetter(Entry::tags), (App)Codec.BOOL.fieldOf("stable").forGetter(Entry::stable)).apply((Applicative)instance, Entry::new)); } } private static final class FakeRegistry extends Record { private final DataPackStructureProvider.Format format; private final DataPackStructureProvider.Entry entry; public static final Codec<FakeRegistry> CODEC; FakeRegistry(DataPackStructureProvider.Format format, DataPackStructureProvider.Entry entry) { this.format = format;
/*     */       this.entry = entry; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/data/report/DataPackStructureProvider$FakeRegistry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/data/report/DataPackStructureProvider$FakeRegistry; } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/report/DataPackStructureProvider$FakeRegistry;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/data/report/DataPackStructureProvider$FakeRegistry;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/data/report/DataPackStructureProvider$FakeRegistry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/data/report/DataPackStructureProvider$FakeRegistry;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public DataPackStructureProvider.Format format() {
/*     */       return this.format;
/*     */     }
/*     */     public DataPackStructureProvider.Entry entry() {
/*     */       return this.entry;
/*     */     }
/*     */     static {
/*  95 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)DataPackStructureProvider.Format.CODEC.fieldOf("format").forGetter(FakeRegistry::format), (App)DataPackStructureProvider.Entry.MAP_CODEC.forGetter(FakeRegistry::entry)).apply((Applicative)instance, FakeRegistry::new));
/*     */     } }
/*     */ 
/*     */ 
/*     */   
/*     */   private enum Format
/*     */     implements StringIdentifiable
/*     */   {
/*     */     STRUCTURE("structure"),
/*     */     MCFUNCTION("mcfunction");
/*     */     
/*     */     public static final Codec<Format> CODEC = (Codec<Format>)StringIdentifiable.createCodec(Format::values);
/*     */     
/*     */     private final String id;
/*     */     
/*     */     Format(String id) {
/* 111 */       this.id = id;
/*     */     }
/*     */     
/*     */     public String asString()
/*     */     {
/* 116 */       return this.id;
/*     */     } static {  } } private static final class Registries extends Record { private final Map<RegistryKey<? extends Registry<?>>, DataPackStructureProvider.Entry> registries; private final Map<String, DataPackStructureProvider.FakeRegistry> others; public static final Codec<Registries> CODEC; Registries(Map<RegistryKey<? extends Registry<?>>, DataPackStructureProvider.Entry> map, Map<String, DataPackStructureProvider.FakeRegistry> map2) { this.registries = map;
/*     */       this.others = map2; }
/*     */     public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/data/report/DataPackStructureProvider$Registries;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/data/report/DataPackStructureProvider$Registries; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/report/DataPackStructureProvider$Registries;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/data/report/DataPackStructureProvider$Registries; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/data/report/DataPackStructureProvider$Registries;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/data/report/DataPackStructureProvider$Registries;
/*     */       //   0	8	1	object	Ljava/lang/Object; }
/*     */     public Map<RegistryKey<? extends Registry<?>>, DataPackStructureProvider.Entry> registries() { return this.registries; }
/*     */     public Map<String, DataPackStructureProvider.FakeRegistry> others() { return this.others; }
/* 124 */     static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.unboundedMap(DataPackStructureProvider.REGISTRY_KEY_CODEC, DataPackStructureProvider.Entry.CODEC).fieldOf("registries").forGetter(Registries::registries), (App)Codec.unboundedMap((Codec)Codec.STRING, DataPackStructureProvider.FakeRegistry.CODEC).fieldOf("others").forGetter(Registries::others)).apply((Applicative)instance, Registries::new)); }
/*     */      }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\report\DataPackStructureProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */