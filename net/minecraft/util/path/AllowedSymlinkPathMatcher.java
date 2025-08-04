/*     */ package net.minecraft.util.path;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.BufferedReader;
/*     */ import java.nio.file.FileSystem;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.PathMatcher;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import java.util.stream.Stream;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class AllowedSymlinkPathMatcher implements PathMatcher {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final String COMMENT_LINE_PREFIX = "#";
/*     */   private final List<Entry> allowedEntries;
/*     */   private final Map<String, PathMatcher> matcherCache;
/*     */   
/*     */   public AllowedSymlinkPathMatcher(List<Entry> allowedEntries) {
/*  21 */     this.matcherCache = new ConcurrentHashMap<>(); this.allowedEntries = allowedEntries;
/*     */   }
/*     */   
/*     */   public PathMatcher get(FileSystem fileSystem) {
/*  25 */     return this.matcherCache.computeIfAbsent(fileSystem.provider().getScheme(), scheme -> {
/*     */           List<PathMatcher> list;
/*     */           try {
/*     */             list = this.allowedEntries.stream().map(()).toList();
/*  29 */           } catch (Exception exception) {
/*     */             LOGGER.error("Failed to compile file pattern list", exception);
/*     */             return ();
/*     */           } 
/*     */           switch (list.size()) {
/*     */             case 0:
/*     */             
/*     */             case 1:
/*     */             
/*     */           } 
/*     */           return ();
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean matches(Path path) {
/*  50 */     return get(path.getFileSystem()).matches(path);
/*     */   }
/*     */   public static final class Entry extends Record { private final AllowedSymlinkPathMatcher.EntryType type; private final String pattern;
/*     */     public Entry(AllowedSymlinkPathMatcher.EntryType entryType, String string) {
/*     */       this.type = entryType;
/*     */       this.pattern = string;
/*     */     }
/*     */     
/*     */     public PathMatcher compile(FileSystem fileSystem) {
/*  59 */       return type().compile(fileSystem, this.pattern);
/*     */     }
/*     */     
/*     */     static Optional<Entry> readLine(String line) {
/*  63 */       if (line.isBlank() || line.startsWith("#"))
/*  64 */         return Optional.empty(); 
/*  65 */       if (!line.startsWith("[")) {
/*  66 */         return Optional.of(new Entry(AllowedSymlinkPathMatcher.EntryType.PREFIX, line));
/*     */       }
/*  68 */       int i = line.indexOf(']', 1);
/*  69 */       if (i == -1) {
/*  70 */         throw new IllegalArgumentException("Unterminated type in line '" + line + "'");
/*     */       }
/*  72 */       String string = line.substring(1, i);
/*  73 */       String string2 = line.substring(i + 1);
/*     */       
/*  75 */       switch (string) { case "glob": case "regex":
/*     */         
/*     */         case "prefix":
/*  78 */          }  throw new IllegalArgumentException("Unsupported definition type in line '" + line + "'");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     static Entry glob(String pattern) {
/*  85 */       return new Entry(AllowedSymlinkPathMatcher.EntryType.DEFAULT, "glob:" + pattern);
/*     */     }
/*     */     
/*     */     static Entry regex(String pattern) {
/*  89 */       return new Entry(AllowedSymlinkPathMatcher.EntryType.DEFAULT, "regex:" + pattern);
/*     */     }
/*     */     public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/path/AllowedSymlinkPathMatcher$Entry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/path/AllowedSymlinkPathMatcher$Entry; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/path/AllowedSymlinkPathMatcher$Entry;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/path/AllowedSymlinkPathMatcher$Entry; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/path/AllowedSymlinkPathMatcher$Entry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/path/AllowedSymlinkPathMatcher$Entry;
/*     */       //   0	8	1	object	Ljava/lang/Object; } static Entry prefix(String prefix) {
/*  93 */       return new Entry(AllowedSymlinkPathMatcher.EntryType.PREFIX, prefix);
/*     */     } public AllowedSymlinkPathMatcher.EntryType type() {
/*     */       return this.type;
/*     */     } public String pattern() {
/*     */       return this.pattern;
/*     */     } }
/*     */   public static AllowedSymlinkPathMatcher fromReader(BufferedReader reader) {
/* 100 */     return new AllowedSymlinkPathMatcher(reader.lines().<Entry>flatMap(line -> Entry.readLine(line).stream()).toList()); } @FunctionalInterface public static interface EntryType { public static final EntryType DEFAULT = FileSystem::getPathMatcher, PREFIX = (fileSystem, prefix) -> ();
/*     */     
/*     */     PathMatcher compile(FileSystem param1FileSystem, String param1String); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\path\AllowedSymlinkPathMatcher.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */