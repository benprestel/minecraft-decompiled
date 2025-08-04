/*     */ package net.minecraft.resource.fs;
/*     */ 
/*     */ import com.google.common.base.Joiner;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.net.URI;
/*     */ import java.net.URISyntaxException;
/*     */ import java.nio.file.FileSystem;
/*     */ import java.nio.file.LinkOption;
/*     */ import java.nio.file.NoSuchFileException;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.ProviderMismatchException;
/*     */ import java.nio.file.ReadOnlyFileSystemException;
/*     */ import java.nio.file.WatchEvent;
/*     */ import java.nio.file.WatchKey;
/*     */ import java.nio.file.WatchService;
/*     */ import java.nio.file.attribute.BasicFileAttributeView;
/*     */ import java.nio.file.attribute.BasicFileAttributes;
/*     */ import java.nio.file.attribute.FileTime;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ class ResourcePath
/*     */   implements Path {
/*     */   private static final BasicFileAttributes DIRECTORY_ATTRIBUTES = new ResourceFileAttributes() {
/*     */       public boolean isRegularFile() {
/*  30 */         return false;
/*     */       }
/*     */       
/*     */       public boolean isDirectory() {
/*  34 */         return true;
/*     */       }
/*     */     };
/*     */   
/*     */   private static final BasicFileAttributes FILE_ATTRIBUTES = new ResourceFileAttributes() { public boolean isRegularFile() {
/*  39 */         return true;
/*     */       }
/*     */       
/*     */       public boolean isDirectory() {
/*  43 */         return false;
/*     */       } }
/*     */   ;
/*     */   private static final Comparator<ResourcePath> COMPARATOR = Comparator.comparing(ResourcePath::getPathString);
/*     */   private final String name;
/*     */   private final ResourceFileSystem fileSystem;
/*     */   @Nullable
/*     */   private final ResourcePath parent;
/*     */   @Nullable
/*     */   private List<String> names;
/*     */   @Nullable
/*     */   private String pathString;
/*     */   private final ResourceFile file;
/*     */   
/*     */   public ResourcePath(ResourceFileSystem fileSystem, String name, @Nullable ResourcePath parent, ResourceFile file) {
/*  58 */     this.fileSystem = fileSystem;
/*  59 */     this.name = name;
/*  60 */     this.parent = parent;
/*  61 */     this.file = file;
/*     */   }
/*     */   
/*     */   private ResourcePath relativize(@Nullable ResourcePath path, String name) {
/*  65 */     return new ResourcePath(this.fileSystem, name, path, ResourceFile.RELATIVE);
/*     */   }
/*     */   
/*     */   public ResourceFileSystem getFileSystem() {
/*  69 */     return this.fileSystem;
/*     */   }
/*     */   
/*     */   public boolean isAbsolute() {
/*  73 */     return (this.file != ResourceFile.RELATIVE);
/*     */   }
/*     */   
/*     */   public File toFile() {
/*  77 */     ResourceFile resourceFile = this.file; if (resourceFile instanceof ResourceFile.File) { ResourceFile.File file = (ResourceFile.File)resourceFile;
/*  78 */       return file.contents().toFile(); }
/*     */     
/*  80 */     throw new UnsupportedOperationException("Path " + getPathString() + " does not represent file");
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public ResourcePath getRoot() {
/*  86 */     return isAbsolute() ? this.fileSystem.getRoot() : null;
/*     */   }
/*     */   
/*     */   public ResourcePath getFileName() {
/*  90 */     return relativize(null, this.name);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ResourcePath getParent() {
/*  95 */     return this.parent;
/*     */   }
/*     */   
/*     */   public int getNameCount() {
/*  99 */     return getNames().size();
/*     */   }
/*     */   
/*     */   private List<String> getNames() {
/* 103 */     if (this.name.isEmpty()) {
/* 104 */       return List.of();
/*     */     }
/* 106 */     if (this.names == null) {
/* 107 */       ImmutableList.Builder<String> builder = ImmutableList.builder();
/* 108 */       if (this.parent != null) {
/* 109 */         builder.addAll(this.parent.getNames());
/*     */       }
/*     */       
/* 112 */       builder.add(this.name);
/* 113 */       this.names = (List<String>)builder.build();
/*     */     } 
/*     */     
/* 116 */     return this.names;
/*     */   }
/*     */ 
/*     */   
/*     */   public ResourcePath getName(int i) {
/* 121 */     List<String> list = getNames();
/* 122 */     if (i < 0 || i >= list.size())
/*     */     {
/*     */       
/* 125 */       throw new IllegalArgumentException("Invalid index: " + i); } 
/*     */     return relativize(null, list.get(i));
/*     */   }
/*     */   
/*     */   public ResourcePath subpath(int i, int j) {
/* 130 */     List<String> list = getNames();
/* 131 */     if (i < 0 || j > list.size() || i >= j)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 140 */       throw new IllegalArgumentException(); } 
/*     */     ResourcePath resourcePath = null;
/*     */     for (int k = i; k < j; k++)
/*     */       resourcePath = relativize(resourcePath, list.get(k)); 
/*     */     return resourcePath; } public boolean startsWith(Path other) {
/* 145 */     if (other.isAbsolute() != isAbsolute())
/* 146 */       return false; 
/* 147 */     if (other instanceof ResourcePath) { ResourcePath resourcePath = (ResourcePath)other;
/* 148 */       if (resourcePath.fileSystem != this.fileSystem) {
/* 149 */         return false;
/*     */       }
/* 151 */       List<String> list = getNames();
/* 152 */       List<String> list2 = resourcePath.getNames();
/* 153 */       int i = list2.size();
/* 154 */       if (i > list.size()) {
/* 155 */         return false;
/*     */       }
/* 157 */       for (int j = 0; j < i; j++) {
/* 158 */         if (!((String)list2.get(j)).equals(list.get(j))) {
/* 159 */           return false;
/*     */         }
/*     */       } 
/*     */       
/* 163 */       return true; }
/*     */ 
/*     */ 
/*     */     
/* 167 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean endsWith(Path other) {
/* 172 */     if (other.isAbsolute() && !isAbsolute())
/* 173 */       return false; 
/* 174 */     if (other instanceof ResourcePath) { ResourcePath resourcePath = (ResourcePath)other;
/* 175 */       if (resourcePath.fileSystem != this.fileSystem) {
/* 176 */         return false;
/*     */       }
/* 178 */       List<String> list = getNames();
/* 179 */       List<String> list2 = resourcePath.getNames();
/* 180 */       int i = list2.size();
/* 181 */       int j = list.size() - i;
/* 182 */       if (j < 0) {
/* 183 */         return false;
/*     */       }
/* 185 */       for (int k = i - 1; k >= 0; k--) {
/* 186 */         if (!((String)list2.get(k)).equals(list.get(j + k))) {
/* 187 */           return false;
/*     */         }
/*     */       } 
/*     */       
/* 191 */       return true; }
/*     */ 
/*     */ 
/*     */     
/* 195 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public ResourcePath normalize() {
/* 200 */     return this;
/*     */   }
/*     */   
/*     */   public ResourcePath resolve(Path path) {
/* 204 */     ResourcePath resourcePath = toResourcePath(path);
/* 205 */     return path.isAbsolute() ? resourcePath : get(resourcePath.getNames());
/*     */   }
/*     */   
/*     */   private ResourcePath get(List<String> paths) {
/* 209 */     ResourcePath resourcePath = this;
/*     */     
/* 211 */     for (String string : paths) {
/* 212 */       resourcePath = resourcePath.get(string);
/*     */     }
/*     */     
/* 215 */     return resourcePath;
/*     */   }
/*     */   
/*     */   ResourcePath get(String name) {
/* 219 */     if (isSpecial(this.file))
/* 220 */       return new ResourcePath(this.fileSystem, name, this, this.file); 
/* 221 */     ResourceFile resourceFile = this.file; if (resourceFile instanceof ResourceFile.Directory) { ResourceFile.Directory directory = (ResourceFile.Directory)resourceFile;
/* 222 */       ResourcePath resourcePath = directory.children().get(name);
/* 223 */       return (resourcePath != null) ? resourcePath : new ResourcePath(this.fileSystem, name, this, ResourceFile.EMPTY); }
/* 224 */      if (this.file instanceof ResourceFile.File) {
/* 225 */       return new ResourcePath(this.fileSystem, name, this, ResourceFile.EMPTY);
/*     */     }
/* 227 */     throw new AssertionError("All content types should be already handled");
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isSpecial(ResourceFile file) {
/* 232 */     return (file == ResourceFile.EMPTY || file == ResourceFile.RELATIVE);
/*     */   }
/*     */   
/*     */   public ResourcePath relativize(Path path) {
/* 236 */     ResourcePath resourcePath = toResourcePath(path);
/* 237 */     if (isAbsolute() != resourcePath.isAbsolute()) {
/* 238 */       throw new IllegalArgumentException("absolute mismatch");
/*     */     }
/* 240 */     List<String> list = getNames();
/* 241 */     List<String> list2 = resourcePath.getNames();
/* 242 */     if (list.size() >= list2.size()) {
/* 243 */       throw new IllegalArgumentException();
/*     */     }
/* 245 */     for (int i = 0; i < list.size(); i++) {
/* 246 */       if (!((String)list.get(i)).equals(list2.get(i))) {
/* 247 */         throw new IllegalArgumentException();
/*     */       }
/*     */     } 
/*     */     
/* 251 */     return resourcePath.subpath(list.size(), list2.size());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public URI toUri() {
/*     */     try {
/* 258 */       return new URI("x-mc-link", this.fileSystem.getStore().name(), getPathString(), null);
/* 259 */     } catch (URISyntaxException uRISyntaxException) {
/* 260 */       throw new AssertionError("Failed to create URI", uRISyntaxException);
/*     */     } 
/*     */   }
/*     */   
/*     */   public ResourcePath toAbsolutePath() {
/* 265 */     return isAbsolute() ? this : this.fileSystem.getRoot().resolve(this);
/*     */   }
/*     */   
/*     */   public ResourcePath toRealPath(LinkOption... linkOptions) {
/* 269 */     return toAbsolutePath();
/*     */   }
/*     */   
/*     */   public WatchKey register(WatchService watcher, WatchEvent.Kind<?>[] events, WatchEvent.Modifier... modifiers) {
/* 273 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   public int compareTo(Path path) {
/* 277 */     ResourcePath resourcePath = toResourcePath(path);
/* 278 */     return COMPARATOR.compare(this, resourcePath);
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 282 */     if (o == this)
/* 283 */       return true; 
/* 284 */     if (o instanceof ResourcePath) { ResourcePath resourcePath = (ResourcePath)o;
/* 285 */       if (this.fileSystem != resourcePath.fileSystem) {
/* 286 */         return false;
/*     */       }
/* 288 */       boolean bl = isNormal();
/* 289 */       if (bl != resourcePath.isNormal()) {
/* 290 */         return false;
/*     */       }
/* 292 */       return bl ? ((this.file == resourcePath.file)) : ((Objects.equals(this.parent, resourcePath.parent) && Objects.equals(this.name, resourcePath.name))); }
/*     */ 
/*     */ 
/*     */     
/* 296 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean isNormal() {
/* 301 */     return !isSpecial(this.file);
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 305 */     return isNormal() ? this.file.hashCode() : this.name.hashCode();
/*     */   }
/*     */   
/*     */   public String toString() {
/* 309 */     return getPathString();
/*     */   }
/*     */   
/*     */   private String getPathString() {
/* 313 */     if (this.pathString == null) {
/* 314 */       StringBuilder stringBuilder = new StringBuilder();
/* 315 */       if (isAbsolute()) {
/* 316 */         stringBuilder.append("/");
/*     */       }
/*     */       
/* 319 */       Joiner.on("/").appendTo(stringBuilder, getNames());
/* 320 */       this.pathString = stringBuilder.toString();
/*     */     } 
/*     */     
/* 323 */     return this.pathString;
/*     */   }
/*     */   
/*     */   private ResourcePath toResourcePath(@Nullable Path path) {
/* 327 */     if (path == null)
/* 328 */       throw new NullPointerException(); 
/* 329 */     if (path instanceof ResourcePath) { ResourcePath resourcePath = (ResourcePath)path; if (resourcePath.fileSystem == this.fileSystem)
/* 330 */         return resourcePath;  }
/*     */     
/* 332 */     throw new ProviderMismatchException();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isReadable() {
/* 337 */     return isNormal();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Path toPath() {
/* 342 */     ResourceFile resourceFile = this.file; ResourceFile.File file = (ResourceFile.File)resourceFile; return (resourceFile instanceof ResourceFile.File) ? file.contents() : null;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ResourceFile.Directory toDirectory() {
/* 347 */     ResourceFile resourceFile = this.file; ResourceFile.Directory directory = (ResourceFile.Directory)resourceFile; return (resourceFile instanceof ResourceFile.Directory) ? directory : null;
/*     */   }
/*     */   
/*     */   public BasicFileAttributeView getAttributeView() {
/* 351 */     return new BasicFileAttributeView(this) {
/*     */         public String name() {
/* 353 */           return "basic";
/*     */         }
/*     */         
/*     */         public BasicFileAttributes readAttributes() throws IOException {
/* 357 */           return this.field_40022.getAttributes();
/*     */         }
/*     */         
/*     */         public void setTimes(FileTime lastModifiedTime, FileTime lastAccessFile, FileTime createTime) {
/* 361 */           throw new ReadOnlyFileSystemException();
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public BasicFileAttributes getAttributes() throws IOException {
/* 367 */     if (this.file instanceof ResourceFile.Directory)
/* 368 */       return DIRECTORY_ATTRIBUTES; 
/* 369 */     if (this.file instanceof ResourceFile.File) {
/* 370 */       return FILE_ATTRIBUTES;
/*     */     }
/* 372 */     throw new NoSuchFileException(getPathString());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\fs\ResourcePath.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */