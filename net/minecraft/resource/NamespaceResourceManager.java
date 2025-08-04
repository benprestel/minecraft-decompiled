/*     */ package net.minecraft.resource;
/*     */ 
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
/*     */ import java.io.FilterInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.PrintWriter;
/*     */ import java.io.StringWriter;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.TreeMap;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.resource.metadata.ResourceMetadata;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NamespaceResourceManager
/*     */   implements ResourceManager
/*     */ {
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   protected final List<FilterablePack> packList;
/*     */   private final ResourceType type;
/*     */   private final String namespace;
/*     */   
/*     */   public NamespaceResourceManager(ResourceType type, String namespace) {
/*  45 */     this.packList = Lists.newArrayList(); this.type = type;
/*  46 */     this.namespace = namespace;
/*     */   }
/*     */   
/*     */   public void addPack(ResourcePack pack) {
/*  50 */     addPack(pack.getId(), pack, null);
/*     */   }
/*     */   
/*     */   public void addPack(ResourcePack pack, Predicate<Identifier> filter) {
/*  54 */     addPack(pack.getId(), pack, filter);
/*     */   }
/*     */   
/*     */   public void addPack(String id, Predicate<Identifier> filter) {
/*  58 */     addPack(id, null, filter);
/*     */   }
/*     */   
/*     */   private void addPack(String id, @Nullable ResourcePack underlyingPack, @Nullable Predicate<Identifier> filter) {
/*  62 */     this.packList.add(new FilterablePack(id, underlyingPack, filter));
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<String> getAllNamespaces() {
/*  67 */     return (Set<String>)ImmutableSet.of(this.namespace);
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<Resource> getResource(Identifier identifier) {
/*  72 */     for (int i = this.packList.size() - 1; i >= 0; i--) {
/*  73 */       FilterablePack filterablePack = this.packList.get(i);
/*  74 */       ResourcePack resourcePack = filterablePack.underlying;
/*  75 */       if (resourcePack != null) {
/*  76 */         InputSupplier<InputStream> inputSupplier = resourcePack.open(this.type, identifier);
/*  77 */         if (inputSupplier != null) {
/*  78 */           InputSupplier<ResourceMetadata> inputSupplier2 = createMetadataSupplier(identifier, i);
/*  79 */           return Optional.of(createResource(resourcePack, identifier, inputSupplier, inputSupplier2));
/*     */         } 
/*     */       } 
/*     */       
/*  83 */       if (filterablePack.isFiltered(identifier)) {
/*  84 */         LOGGER.warn("Resource {} not found, but was filtered by pack {}", identifier, filterablePack.name);
/*  85 */         return Optional.empty();
/*     */       } 
/*     */     } 
/*     */     
/*  89 */     return Optional.empty();
/*     */   }
/*     */   
/*     */   private static Resource createResource(ResourcePack pack, Identifier id, InputSupplier<InputStream> supplier, InputSupplier<ResourceMetadata> metadataSupplier) {
/*  93 */     return new Resource(pack, wrapForDebug(id, pack, supplier), metadataSupplier);
/*     */   }
/*     */   
/*     */   private static InputSupplier<InputStream> wrapForDebug(Identifier id, ResourcePack pack, InputSupplier<InputStream> supplier) {
/*  97 */     return LOGGER.isDebugEnabled() ? (() -> new DebugInputStream(inputSupplier.get(), identifier, resourcePack.getId())) : supplier;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Resource> getAllResources(Identifier id) {
/* 102 */     Identifier identifier = getMetadataPath(id);
/* 103 */     List<Resource> list = new ArrayList<>();
/* 104 */     boolean bl = false;
/* 105 */     String string = null;
/*     */     
/* 107 */     for (int i = this.packList.size() - 1; i >= 0; i--) {
/* 108 */       FilterablePack filterablePack = this.packList.get(i);
/* 109 */       ResourcePack resourcePack = filterablePack.underlying;
/* 110 */       if (resourcePack != null) {
/* 111 */         InputSupplier<InputStream> inputSupplier = resourcePack.open(this.type, id);
/* 112 */         if (inputSupplier != null) {
/*     */           InputSupplier<ResourceMetadata> inputSupplier2;
/* 114 */           if (bl) {
/* 115 */             inputSupplier2 = ResourceMetadata.NONE_SUPPLIER;
/*     */           } else {
/* 117 */             inputSupplier2 = (() -> {
/*     */                 InputSupplier<InputStream> inputSupplier = resourcePack.open(this.type, identifier);
/*     */                 
/*     */                 return (inputSupplier != null) ? loadMetadata(inputSupplier) : ResourceMetadata.NONE;
/*     */               });
/*     */           } 
/* 123 */           list.add(new Resource(resourcePack, inputSupplier, inputSupplier2));
/*     */         } 
/*     */       } 
/*     */       
/* 127 */       if (filterablePack.isFiltered(id)) {
/* 128 */         string = filterablePack.name;
/*     */         
/*     */         break;
/*     */       } 
/* 132 */       if (filterablePack.isFiltered(identifier)) {
/* 133 */         bl = true;
/*     */       }
/*     */     } 
/*     */     
/* 137 */     if (list.isEmpty() && string != null) {
/* 138 */       LOGGER.warn("Resource {} not found, but was filtered by pack {}", id, string);
/*     */     }
/*     */     
/* 141 */     return Lists.reverse(list);
/*     */   }
/*     */   
/*     */   private static boolean isMcmeta(Identifier id) {
/* 145 */     return id.getPath().endsWith(".mcmeta");
/*     */   }
/*     */   
/*     */   private static Identifier getMetadataFileName(Identifier id) {
/* 149 */     String string = id.getPath().substring(0, id.getPath().length() - ".mcmeta".length());
/* 150 */     return id.withPath(string);
/*     */   }
/*     */   
/*     */   static Identifier getMetadataPath(Identifier id) {
/* 154 */     return id.withPath(id.getPath() + ".mcmeta");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map<Identifier, Resource> findResources(String startingPath, Predicate<Identifier> allowedPathPredicate) {
/* 162 */     Map<Identifier, Result> map = new HashMap<>();
/* 163 */     Map<Identifier, Result> map2 = new HashMap<>();
/* 164 */     int i = this.packList.size();
/*     */     
/* 166 */     for (int j = 0; j < i; j++) {
/* 167 */       FilterablePack filterablePack = this.packList.get(j);
/* 168 */       filterablePack.removeFiltered(map.keySet());
/* 169 */       filterablePack.removeFiltered(map2.keySet());
/* 170 */       ResourcePack resourcePack = filterablePack.underlying;
/* 171 */       if (resourcePack != null) {
/* 172 */         int k = j;
/* 173 */         resourcePack.findResources(this.type, this.namespace, startingPath, (id, supplier) -> {
/*     */               if (isMcmeta(id)) {
/*     */                 if (predicate.test(getMetadataFileName(id))) {
/*     */                   map.put(id, new Result(resourcePack, supplier, i));
/*     */                 }
/*     */               } else if (predicate.test(id)) {
/*     */                 map2.put(id, new Result(resourcePack, supplier, i));
/*     */               } 
/*     */             });
/*     */       } 
/*     */     } 
/*     */     
/* 185 */     Map<Identifier, Resource> map3 = Maps.newTreeMap();
/* 186 */     map.forEach((id, result) -> {
/*     */           InputSupplier<ResourceMetadata> inputSupplier;
/*     */           
/*     */           Identifier identifier = getMetadataPath(id);
/*     */           Result result2 = (Result)map.get(identifier);
/*     */           if (result2 != null && result2.packIndex >= result.packIndex) {
/*     */             inputSupplier = getMetadataSupplier(result2.supplier);
/*     */           } else {
/*     */             inputSupplier = ResourceMetadata.NONE_SUPPLIER;
/*     */           } 
/*     */           map2.put(id, createResource(result.pack, id, result.supplier, inputSupplier));
/*     */         });
/* 198 */     return map3;
/*     */   }
/*     */   
/*     */   private InputSupplier<ResourceMetadata> createMetadataSupplier(Identifier id, int index) {
/* 202 */     return () -> {
/*     */         Identifier identifier2 = getMetadataPath(identifier);
/*     */         for (int j = this.packList.size() - 1; j >= i; j--) {
/*     */           FilterablePack filterablePack = this.packList.get(j);
/*     */           ResourcePack resourcePack = filterablePack.underlying;
/*     */           if (resourcePack != null) {
/*     */             InputSupplier<InputStream> inputSupplier = resourcePack.open(this.type, identifier2);
/*     */             if (inputSupplier != null) {
/*     */               return loadMetadata(inputSupplier);
/*     */             }
/*     */           } 
/*     */           if (filterablePack.isFiltered(identifier2)) {
/*     */             break;
/*     */           }
/*     */         } 
/*     */         return ResourceMetadata.NONE;
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static InputSupplier<ResourceMetadata> getMetadataSupplier(InputSupplier<InputStream> supplier) {
/* 225 */     return () -> loadMetadata(inputSupplier);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ResourceMetadata loadMetadata(InputSupplier<InputStream> supplier) throws IOException
/*     */   {
/* 234 */     InputStream inputStream = supplier.get();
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
/* 250 */     try { ResourceMetadata resourceMetadata = ResourceMetadata.create(inputStream); if (inputStream != null) inputStream.close();  return resourceMetadata; } catch (Throwable throwable) { if (inputStream != null)
/*     */         try { inputStream.close(); }
/*     */         catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */           throw throwable; }
/* 254 */      } private static void applyFilter(FilterablePack pack, Map<Identifier, EntryList> idToEntryList) { for (EntryList entryList : idToEntryList.values()) {
/* 255 */       if (pack.isFiltered(entryList.id)) {
/* 256 */         entryList.fileSources.clear(); continue;
/* 257 */       }  if (pack.isFiltered(entryList.metadataId())) {
/* 258 */         entryList.metaSources.clear();
/*     */       }
/*     */     }  }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void findAndAdd(FilterablePack pack, String startingPath, Predicate<Identifier> allowedPathPredicate, Map<Identifier, EntryList> idToEntryList) {
/* 269 */     ResourcePack resourcePack = pack.underlying;
/* 270 */     if (resourcePack == null)
/* 271 */       return;  resourcePack.findResources(this.type, this.namespace, startingPath, (id, supplier) -> {
/*     */           if (isMcmeta(id)) {
/*     */             Identifier identifier = getMetadataFileName(id);
/*     */             if (!predicate.test(identifier)) {
/*     */               return;
/*     */             }
/*     */             ((EntryList)map.computeIfAbsent((K)identifier, EntryList::new)).metaSources.put(resourcePack, supplier);
/*     */           } else {
/*     */             if (!predicate.test(id)) {
/*     */               return;
/*     */             }
/*     */             ((EntryList)map.computeIfAbsent((K)id, EntryList::new)).fileSources.add(new FileSource(resourcePack, supplier));
/*     */           } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map<Identifier, List<Resource>> findAllResources(String startingPath, Predicate<Identifier> allowedPathPredicate) {
/* 301 */     Map<Identifier, EntryList> map = Maps.newHashMap();
/*     */     
/* 303 */     for (FilterablePack filterablePack : this.packList) {
/* 304 */       applyFilter(filterablePack, map);
/* 305 */       findAndAdd(filterablePack, startingPath, allowedPathPredicate, map);
/*     */     } 
/*     */     
/* 308 */     TreeMap<Identifier, List<Resource>> treeMap = Maps.newTreeMap();
/*     */     
/* 310 */     for (EntryList entryList : map.values()) {
/* 311 */       if (entryList.fileSources.isEmpty())
/* 312 */         continue;  List<Resource> list = new ArrayList<>();
/*     */       
/* 314 */       for (FileSource fileSource : entryList.fileSources) {
/* 315 */         ResourcePack resourcePack = fileSource.sourcePack;
/* 316 */         InputSupplier<InputStream> inputSupplier = entryList.metaSources.get(resourcePack);
/* 317 */         InputSupplier<ResourceMetadata> inputSupplier2 = (inputSupplier != null) ? getMetadataSupplier(inputSupplier) : ResourceMetadata.NONE_SUPPLIER;
/* 318 */         list.add(createResource(resourcePack, entryList.id, fileSource.supplier, inputSupplier2));
/*     */       } 
/*     */       
/* 321 */       treeMap.put(entryList.id, list);
/*     */     } 
/*     */ 
/*     */     
/* 325 */     return treeMap;
/*     */   }
/*     */ 
/*     */   
/*     */   public Stream<ResourcePack> streamResourcePacks() {
/* 330 */     return this.packList.stream().map(pack -> pack.underlying).filter(Objects::nonNull);
/*     */   }
/*     */   
/*     */   private static class DebugInputStream extends FilterInputStream {
/*     */     private final Supplier<String> leakMessage;
/*     */     private boolean closed;
/*     */     
/*     */     public DebugInputStream(InputStream parent, Identifier id, String packId) {
/* 338 */       super(parent);
/* 339 */       Exception exception = new Exception("Stacktrace");
/* 340 */       this.leakMessage = (() -> {
/*     */           StringWriter stringWriter = new StringWriter();
/*     */           exception.printStackTrace(new PrintWriter(stringWriter));
/*     */           return "Leaked resource: '" + String.valueOf(identifier) + "' loaded from pack: '" + string + "'\n" + String.valueOf(stringWriter);
/*     */         });
/*     */     }
/*     */     
/*     */     public void close() throws IOException {
/* 348 */       super.close();
/* 349 */       this.closed = true;
/*     */     }
/*     */     
/*     */     protected void finalize() throws Throwable {
/* 353 */       if (!this.closed) {
/* 354 */         NamespaceResourceManager.LOGGER.warn("{}", this.leakMessage.get());
/*     */       }
/*     */       
/* 357 */       super.finalize();
/*     */     }
/*     */   } private static final class EntryList extends Record
/*     */   {
/*     */     final Identifier id; private final Identifier metadataId; final List<NamespaceResourceManager.FileSource> fileSources; final Map<ResourcePack, InputSupplier<InputStream>> metaSources; private EntryList(Identifier identifier, Identifier identifier2, List<NamespaceResourceManager.FileSource> list, Map<ResourcePack, InputSupplier<InputStream>> map) { this.id = identifier;
/*     */       this.metadataId = identifier2;
/*     */       this.fileSources = list;
/*     */       this.metaSources = map; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/resource/NamespaceResourceManager$EntryList;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/resource/NamespaceResourceManager$EntryList; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/resource/NamespaceResourceManager$EntryList;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/resource/NamespaceResourceManager$EntryList; } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/resource/NamespaceResourceManager$EntryList;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/resource/NamespaceResourceManager$EntryList;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/* 366 */     } EntryList(Identifier id) { this(id, NamespaceResourceManager.getMetadataPath(id), new ArrayList<>(), (Map<ResourcePack, InputSupplier<InputStream>>)new Object2ObjectArrayMap()); } public Identifier id() {
/*     */       return this.id;
/*     */     } public Identifier metadataId() {
/*     */       return this.metadataId;
/*     */     } public List<NamespaceResourceManager.FileSource> fileSources() {
/*     */       return this.fileSources;
/*     */     } public Map<ResourcePack, InputSupplier<InputStream>> metaSources() {
/*     */       return this.metaSources;
/*     */     } } private static final class FilterablePack extends Record { final String name; @Nullable
/*     */     final ResourcePack underlying; public void removeFiltered(Collection<Identifier> ids) {
/* 376 */       if (this.filter != null)
/* 377 */         ids.removeIf(this.filter);  } @Nullable
/*     */     private final Predicate<Identifier> filter; FilterablePack(String string, @Nullable ResourcePack resourcePack, @Nullable Predicate<Identifier> predicate) { this.name = string;
/*     */       this.underlying = resourcePack;
/*     */       this.filter = predicate; }
/*     */     public boolean isFiltered(Identifier id) {
/* 382 */       return (this.filter != null && this.filter.test(id)); } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/resource/NamespaceResourceManager$FilterablePack;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/resource/NamespaceResourceManager$FilterablePack; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/resource/NamespaceResourceManager$FilterablePack;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/resource/NamespaceResourceManager$FilterablePack; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/resource/NamespaceResourceManager$FilterablePack;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/resource/NamespaceResourceManager$FilterablePack;
/* 382 */       //   0	8	1	object	Ljava/lang/Object; } public String name() { return this.name; } @Nullable public ResourcePack underlying() { return this.underlying; } @Nullable public Predicate<Identifier> filter() { return this.filter; } } private static final class FileSource extends Record { final ResourcePack sourcePack; final InputSupplier<InputStream> supplier; FileSource(ResourcePack resourcePack, InputSupplier<InputStream> inputSupplier) { this.sourcePack = resourcePack; this.supplier = inputSupplier; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/resource/NamespaceResourceManager$FileSource;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #382	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/resource/NamespaceResourceManager$FileSource; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/resource/NamespaceResourceManager$FileSource;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #382	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/resource/NamespaceResourceManager$FileSource; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/resource/NamespaceResourceManager$FileSource;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #382	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/resource/NamespaceResourceManager$FileSource;
/* 382 */       //   0	8	1	object	Ljava/lang/Object; } public ResourcePack sourcePack() { return this.sourcePack; } public InputSupplier<InputStream> supplier() { return this.supplier; }
/*     */      }
/*     */ 
/*     */   
/*     */   static final class Result extends Record {
/*     */     final ResourcePack pack;
/*     */     final InputSupplier<InputStream> supplier;
/*     */     final int packIndex;
/*     */     
/*     */     Result(ResourcePack resourcePack, InputSupplier<InputStream> inputSupplier, int i) {
/*     */       this.pack = resourcePack;
/*     */       this.supplier = inputSupplier;
/*     */       this.packIndex = i;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/resource/NamespaceResourceManager$Result;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/resource/NamespaceResourceManager$Result;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/resource/NamespaceResourceManager$Result;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/resource/NamespaceResourceManager$Result;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/resource/NamespaceResourceManager$Result;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/resource/NamespaceResourceManager$Result;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public ResourcePack pack() {
/*     */       return this.pack;
/*     */     }
/*     */     
/*     */     public InputSupplier<InputStream> supplier() {
/*     */       return this.supplier;
/*     */     }
/*     */     
/*     */     public int packIndex() {
/*     */       return this.packIndex;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\NamespaceResourceManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */