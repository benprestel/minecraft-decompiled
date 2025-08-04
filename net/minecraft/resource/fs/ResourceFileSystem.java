/*     */ package net.minecraft.resource.fs;
/*     */ 
/*     */ import com.google.common.base.Splitter;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
/*     */ import java.nio.file.FileStore;
/*     */ import java.nio.file.FileSystem;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.PathMatcher;
/*     */ import java.nio.file.WatchService;
/*     */ import java.nio.file.attribute.UserPrincipalLookupService;
/*     */ import java.nio.file.spi.FileSystemProvider;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ResourceFileSystem extends FileSystem {
/*     */   private static final Set<String> SUPPORTED_FILE_ATTRIBUTE_VIEWS = Set.of("basic");
/*     */   public static final String SEPARATOR = "/";
/*     */   private static final Splitter SEPARATOR_SPLITTER = Splitter.on('/');
/*     */   private final FileStore store;
/*     */   private final FileSystemProvider fileSystemProvider;
/*     */   private final ResourcePath root;
/*     */   
/*     */   ResourceFileSystem(String name, Directory root) {
/*  29 */     this.fileSystemProvider = new ResourceFileSystemProvider(); this.store = new ResourceFileStore(name);
/*  30 */     this.root = toResourcePath(root, this, "", null);
/*     */   }
/*     */   
/*     */   private static ResourcePath toResourcePath(Directory root, ResourceFileSystem fileSystem, String name, @Nullable ResourcePath parent) {
/*  34 */     Object2ObjectOpenHashMap<String, ResourcePath> object2ObjectOpenHashMap = new Object2ObjectOpenHashMap();
/*  35 */     ResourcePath resourcePath = new ResourcePath(fileSystem, name, parent, new ResourceFile.Directory((Map<String, ResourcePath>)object2ObjectOpenHashMap));
/*  36 */     root.files.forEach((fileName, path) -> object2ObjectOpenHashMap.put(fileName, new ResourcePath(resourceFileSystem, fileName, resourcePath, new ResourceFile.File(path))));
/*     */     
/*  38 */     root.children.forEach((directoryName, directory) -> object2ObjectOpenHashMap.put(directoryName, toResourcePath(directory, resourceFileSystem, directoryName, resourcePath)));
/*     */     
/*  40 */     object2ObjectOpenHashMap.trim();
/*  41 */     return resourcePath;
/*     */   }
/*     */   
/*     */   public FileSystemProvider provider() {
/*  45 */     return this.fileSystemProvider;
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() {}
/*     */   
/*     */   public boolean isOpen() {
/*  52 */     return true;
/*     */   }
/*     */   
/*     */   public boolean isReadOnly() {
/*  56 */     return true;
/*     */   }
/*     */   
/*     */   public String getSeparator() {
/*  60 */     return "/";
/*     */   }
/*     */   
/*     */   public Iterable<Path> getRootDirectories() {
/*  64 */     return List.of(this.root);
/*     */   }
/*     */   
/*     */   public Iterable<FileStore> getFileStores() {
/*  68 */     return List.of(this.store);
/*     */   }
/*     */   
/*     */   public Set<String> supportedFileAttributeViews() {
/*  72 */     return SUPPORTED_FILE_ATTRIBUTE_VIEWS;
/*     */   }
/*     */   
/*     */   public Path getPath(String first, String... more) {
/*  76 */     Stream<String> stream = Stream.of(first);
/*  77 */     if (more.length > 0) {
/*  78 */       stream = Stream.concat(stream, Stream.of(more));
/*     */     }
/*     */     
/*  81 */     String string = stream.collect(Collectors.joining("/"));
/*  82 */     if (string.equals("/"))
/*  83 */       return this.root; 
/*  84 */     if (string.startsWith("/")) {
/*  85 */       ResourcePath resourcePath1 = this.root;
/*     */       
/*  87 */       for (String string2 : SEPARATOR_SPLITTER.split(string.substring(1))) {
/*  88 */         if (string2.isEmpty()) {
/*  89 */           throw new IllegalArgumentException("Empty paths not allowed");
/*     */         }
/*     */         
/*  92 */         resourcePath1 = resourcePath1.get(string2);
/*     */       } 
/*     */       
/*  95 */       return resourcePath1;
/*     */     } 
/*  97 */     ResourcePath resourcePath = null;
/*     */     
/*  99 */     for (String string2 : SEPARATOR_SPLITTER.split(string)) {
/* 100 */       if (string2.isEmpty()) {
/* 101 */         throw new IllegalArgumentException("Empty paths not allowed");
/*     */       }
/*     */       
/* 104 */       resourcePath = new ResourcePath(this, string2, resourcePath, ResourceFile.RELATIVE);
/*     */     } 
/*     */     
/* 107 */     if (resourcePath == null) {
/* 108 */       throw new IllegalArgumentException("Empty paths not allowed");
/*     */     }
/* 110 */     return resourcePath;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public PathMatcher getPathMatcher(String syntaxAndPattern) {
/* 116 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   public UserPrincipalLookupService getUserPrincipalLookupService() {
/* 120 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   public WatchService newWatchService() {
/* 124 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   public FileStore getStore() {
/* 128 */     return this.store;
/*     */   }
/*     */   
/*     */   public ResourcePath getRoot() {
/* 132 */     return this.root;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Builder
/*     */   {
/*     */     private final ResourceFileSystem.Directory root = new ResourceFileSystem.Directory();
/*     */ 
/*     */     
/*     */     public Builder withFile(List<String> directories, String name, Path path) {
/* 143 */       ResourceFileSystem.Directory directory = this.root;
/*     */       
/* 145 */       for (String string : directories) {
/* 146 */         directory = directory.children.computeIfAbsent(string, directory -> new ResourceFileSystem.Directory());
/*     */       }
/*     */       
/* 149 */       directory.files.put(name, path);
/* 150 */       return this;
/*     */     }
/*     */     
/*     */     public Builder withFile(List<String> directories, Path path) {
/* 154 */       if (directories.isEmpty()) {
/* 155 */         throw new IllegalArgumentException("Path can't be empty");
/*     */       }
/* 157 */       int i = directories.size() - 1;
/* 158 */       return withFile(directories.subList(0, i), directories.get(i), path);
/*     */     }
/*     */ 
/*     */     
/*     */     public FileSystem build(String name) {
/* 163 */       return new ResourceFileSystem(name, this.root); }
/*     */   } private static final class Directory extends Record {
/*     */     final Map<String, Directory> children; final Map<String, Path> files; private Directory(Map<String, Directory> map, Map<String, Path> map2) { this.children = map;
/*     */       this.files = map2; } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/resource/fs/ResourceFileSystem$Directory;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/resource/fs/ResourceFileSystem$Directory;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/resource/fs/ResourceFileSystem$Directory;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/resource/fs/ResourceFileSystem$Directory;
/* 170 */     } public Directory() { this(new HashMap<>(), new HashMap<>()); } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/resource/fs/ResourceFileSystem$Directory;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/resource/fs/ResourceFileSystem$Directory;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public Map<String, Directory> children() { return this.children; } public Map<String, Path> files() { return this.files; }
/* 171 */   } public static Builder builder() { return new Builder(); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\fs\ResourceFileSystem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */