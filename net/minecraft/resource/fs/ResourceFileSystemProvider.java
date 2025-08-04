/*     */ package net.minecraft.resource.fs;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.net.URI;
/*     */ import java.nio.channels.SeekableByteChannel;
/*     */ import java.nio.file.AccessDeniedException;
/*     */ import java.nio.file.AccessMode;
/*     */ import java.nio.file.CopyOption;
/*     */ import java.nio.file.DirectoryIteratorException;
/*     */ import java.nio.file.DirectoryStream;
/*     */ import java.nio.file.FileStore;
/*     */ import java.nio.file.FileSystem;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.LinkOption;
/*     */ import java.nio.file.NoSuchFileException;
/*     */ import java.nio.file.NotDirectoryException;
/*     */ import java.nio.file.OpenOption;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.ProviderMismatchException;
/*     */ import java.nio.file.ReadOnlyFileSystemException;
/*     */ import java.nio.file.StandardOpenOption;
/*     */ import java.nio.file.attribute.BasicFileAttributeView;
/*     */ import java.nio.file.attribute.BasicFileAttributes;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.nio.file.spi.FileSystemProvider;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ class ResourceFileSystemProvider
/*     */   extends FileSystemProvider
/*     */ {
/*     */   public static final String SCHEME = "x-mc-link";
/*     */   
/*     */   public String getScheme() {
/*  37 */     return "x-mc-link";
/*     */   }
/*     */   
/*     */   public FileSystem newFileSystem(URI uri, Map<String, ?> env) {
/*  41 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   public FileSystem getFileSystem(URI uri) {
/*  45 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   public Path getPath(URI uri) {
/*  49 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   public SeekableByteChannel newByteChannel(Path path, Set<? extends OpenOption> options, FileAttribute<?>... attrs) throws IOException {
/*  53 */     if (options.contains(StandardOpenOption.CREATE_NEW) || options
/*  54 */       .contains(StandardOpenOption.CREATE) || options
/*  55 */       .contains(StandardOpenOption.APPEND) || options
/*  56 */       .contains(StandardOpenOption.WRITE))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  64 */       throw new UnsupportedOperationException(); } 
/*     */     Path path2 = toResourcePath(path).toAbsolutePath().toPath();
/*     */     if (path2 == null)
/*     */       throw new NoSuchFileException(path.toString()); 
/*     */     return Files.newByteChannel(path2, options, attrs); } public DirectoryStream<Path> newDirectoryStream(Path dir, DirectoryStream.Filter<? super Path> filter) throws IOException {
/*  69 */     ResourceFile.Directory directory = toResourcePath(dir).toAbsolutePath().toDirectory();
/*  70 */     if (directory == null) {
/*  71 */       throw new NotDirectoryException(dir.toString());
/*     */     }
/*  73 */     return new DirectoryStream<Path>(this, directory, filter) {
/*     */         public Iterator<Path> iterator() {
/*  75 */           return this.field_40024.children().values().stream().filter(child -> {
/*     */                 try {
/*     */                   return filter.accept(child);
/*  78 */                 } catch (IOException iOException) {
/*     */                   throw new DirectoryIteratorException(iOException);
/*     */                 } 
/*  81 */               }).map(child -> child).iterator();
/*     */         }
/*     */ 
/*     */         
/*     */         public void close() {}
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public void createDirectory(Path dir, FileAttribute<?>... attrs) {
/*  91 */     throw new ReadOnlyFileSystemException();
/*     */   }
/*     */   
/*     */   public void delete(Path path) {
/*  95 */     throw new ReadOnlyFileSystemException();
/*     */   }
/*     */   
/*     */   public void copy(Path source, Path target, CopyOption... options) {
/*  99 */     throw new ReadOnlyFileSystemException();
/*     */   }
/*     */   
/*     */   public void move(Path source, Path target, CopyOption... options) {
/* 103 */     throw new ReadOnlyFileSystemException();
/*     */   }
/*     */   
/*     */   public boolean isSameFile(Path path, Path path2) {
/* 107 */     return (path instanceof ResourcePath && path2 instanceof ResourcePath && path.equals(path2));
/*     */   }
/*     */   
/*     */   public boolean isHidden(Path path) {
/* 111 */     return false;
/*     */   }
/*     */   
/*     */   public FileStore getFileStore(Path path) {
/* 115 */     return toResourcePath(path).getFileSystem().getStore();
/*     */   }
/*     */   
/*     */   public void checkAccess(Path path, AccessMode... modes) throws IOException {
/* 119 */     if (modes.length == 0 && !toResourcePath(path).isReadable()) {
/* 120 */       throw new NoSuchFileException(path.toString());
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     AccessMode[] arrayOfAccessMode;
/*     */ 
/*     */     
/*     */     int i;
/*     */ 
/*     */     
/*     */     byte b;
/*     */ 
/*     */     
/* 134 */     for (arrayOfAccessMode = modes, i = arrayOfAccessMode.length, b = 0; b < i; ) { AccessMode accessMode = arrayOfAccessMode[b]; switch (null.field_40027[accessMode.ordinal()]) { case 1: if (!toResourcePath(path).isReadable())
/*     */             throw new NoSuchFileException(path.toString());  break;
/*     */         case 2:
/*     */         case 3:
/* 138 */           throw new AccessDeniedException(accessMode.toString()); }
/*     */        }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <V extends java.nio.file.attribute.FileAttributeView> V getFileAttributeView(Path path, Class<V> type, LinkOption... options) {
/* 146 */     ResourcePath resourcePath = toResourcePath(path);
/* 147 */     return (V)((type == BasicFileAttributeView.class) ? resourcePath.getAttributeView() : null);
/*     */   }
/*     */   
/*     */   public <A extends BasicFileAttributes> A readAttributes(Path path, Class<A> type, LinkOption... options) throws IOException {
/* 151 */     ResourcePath resourcePath = toResourcePath(path).toAbsolutePath();
/* 152 */     if (type == BasicFileAttributes.class) {
/* 153 */       return (A)resourcePath.getAttributes();
/*     */     }
/* 155 */     throw new UnsupportedOperationException("Attributes of type " + type.getName() + " not supported");
/*     */   }
/*     */ 
/*     */   
/*     */   public Map<String, Object> readAttributes(Path path, String attributes, LinkOption... options) {
/* 160 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   public void setAttribute(Path path, String attribute, Object value, LinkOption... options) {
/* 164 */     throw new ReadOnlyFileSystemException();
/*     */   }
/*     */   
/*     */   private static ResourcePath toResourcePath(@Nullable Path path) {
/* 168 */     if (path == null)
/* 169 */       throw new NullPointerException(); 
/* 170 */     if (path instanceof ResourcePath) { ResourcePath resourcePath = (ResourcePath)path;
/* 171 */       return resourcePath; }
/*     */     
/* 173 */     throw new ProviderMismatchException();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\fs\ResourceFileSystemProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */