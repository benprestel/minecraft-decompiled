/*     */ package net.minecraft.resource;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.nio.file.Path;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Enumeration;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Set;
/*     */ import java.util.zip.ZipEntry;
/*     */ import java.util.zip.ZipFile;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.apache.commons.io.IOUtils;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class ZipResourcePack extends AbstractFileResourcePack {
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final ZipFileWrapper zipFile;
/*     */   private final String overlay;
/*     */   
/*     */   ZipResourcePack(ResourcePackInfo info, ZipFileWrapper zipFile, String overlay) {
/*  28 */     super(info);
/*  29 */     this.zipFile = zipFile;
/*  30 */     this.overlay = overlay;
/*     */   }
/*     */   
/*     */   private static String toPath(ResourceType type, Identifier id) {
/*  34 */     return String.format(Locale.ROOT, "%s/%s/%s", new Object[] { type.getDirectory(), id.getNamespace(), id.getPath() });
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public InputSupplier<InputStream> openRoot(String... segments) {
/*  40 */     return openFile(String.join("/", (CharSequence[])segments));
/*     */   }
/*     */ 
/*     */   
/*     */   public InputSupplier<InputStream> open(ResourceType type, Identifier id) {
/*  45 */     return openFile(toPath(type, id));
/*     */   }
/*     */   
/*     */   private String appendOverlayPrefix(String path) {
/*  49 */     return this.overlay.isEmpty() ? path : (this.overlay + "/" + this.overlay);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private InputSupplier<InputStream> openFile(String path) {
/*  54 */     ZipFile zipFile = this.zipFile.open();
/*  55 */     if (zipFile == null) {
/*  56 */       return null;
/*     */     }
/*  58 */     ZipEntry zipEntry = zipFile.getEntry(appendOverlayPrefix(path));
/*  59 */     return (zipEntry == null) ? null : InputSupplier.create(zipFile, zipEntry);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Set<String> getNamespaces(ResourceType type) {
/*  65 */     ZipFile zipFile = this.zipFile.open();
/*  66 */     if (zipFile == null) {
/*  67 */       return Set.of();
/*     */     }
/*  69 */     Enumeration<? extends ZipEntry> enumeration = zipFile.entries();
/*  70 */     Set<String> set = Sets.newHashSet();
/*  71 */     String string = appendOverlayPrefix(type.getDirectory() + "/");
/*     */     
/*  73 */     while (enumeration.hasMoreElements()) {
/*  74 */       ZipEntry zipEntry = enumeration.nextElement();
/*  75 */       String string2 = zipEntry.getName();
/*  76 */       String string3 = getNamespace(string, string2);
/*  77 */       if (!string3.isEmpty()) {
/*  78 */         if (Identifier.isNamespaceValid(string3)) {
/*  79 */           set.add(string3); continue;
/*     */         } 
/*  81 */         LOGGER.warn("Non [a-z0-9_.-] character in namespace {} in pack {}, ignoring", string3, this.zipFile.file);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  86 */     return set;
/*     */   }
/*     */ 
/*     */   
/*     */   @VisibleForTesting
/*     */   public static String getNamespace(String prefix, String entryName) {
/*  92 */     if (!entryName.startsWith(prefix)) {
/*  93 */       return "";
/*     */     }
/*  95 */     int i = prefix.length();
/*  96 */     int j = entryName.indexOf('/', i);
/*  97 */     return (j == -1) ? entryName.substring(i) : entryName.substring(i, j);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void close() {
/* 103 */     this.zipFile.close();
/*     */   }
/*     */ 
/*     */   
/*     */   public void findResources(ResourceType type, String namespace, String prefix, ResourcePack.ResultConsumer consumer) {
/* 108 */     ZipFile zipFile = this.zipFile.open();
/* 109 */     if (zipFile == null)
/* 110 */       return;  Enumeration<? extends ZipEntry> enumeration = zipFile.entries();
/* 111 */     String string = appendOverlayPrefix(type.getDirectory() + "/" + type.getDirectory() + "/");
/* 112 */     String string2 = string + string + "/";
/*     */     
/* 114 */     while (enumeration.hasMoreElements()) {
/* 115 */       ZipEntry zipEntry = enumeration.nextElement();
/* 116 */       if (zipEntry.isDirectory())
/* 117 */         continue;  String string3 = zipEntry.getName();
/* 118 */       if (!string3.startsWith(string2))
/* 119 */         continue;  String string4 = string3.substring(string.length());
/* 120 */       Identifier identifier = Identifier.tryParse(namespace, string4);
/* 121 */       if (identifier != null) {
/* 122 */         consumer.accept(identifier, InputSupplier.create(zipFile, zipEntry)); continue;
/*     */       } 
/* 124 */       LOGGER.warn("Invalid path in datapack: {}:{}, ignoring", namespace, string4);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static class ZipBackedFactory
/*     */     implements ResourcePackProfile.PackFactory
/*     */   {
/*     */     private final File file;
/*     */ 
/*     */     
/*     */     public ZipBackedFactory(Path path) {
/* 136 */       this(path.toFile());
/*     */     }
/*     */     
/*     */     public ZipBackedFactory(File file) {
/* 140 */       this.file = file;
/*     */     }
/*     */ 
/*     */     
/*     */     public ResourcePack open(ResourcePackInfo info) {
/* 145 */       ZipResourcePack.ZipFileWrapper zipFileWrapper = new ZipResourcePack.ZipFileWrapper(this.file);
/* 146 */       return new ZipResourcePack(info, zipFileWrapper, "");
/*     */     }
/*     */ 
/*     */     
/*     */     public ResourcePack openWithOverlays(ResourcePackInfo info, ResourcePackProfile.Metadata metadata) {
/* 151 */       ZipResourcePack.ZipFileWrapper zipFileWrapper = new ZipResourcePack.ZipFileWrapper(this.file);
/* 152 */       ResourcePack resourcePack = new ZipResourcePack(info, zipFileWrapper, "");
/* 153 */       List<String> list = metadata.overlays();
/* 154 */       if (list.isEmpty()) {
/* 155 */         return resourcePack;
/*     */       }
/* 157 */       List<ResourcePack> list2 = new ArrayList<>(list.size());
/*     */       
/* 159 */       for (String string : list) {
/* 160 */         list2.add(new ZipResourcePack(info, zipFileWrapper, string));
/*     */       }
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
/*     */       
/* 207 */       return new OverlayResourcePack(resourcePack, list2);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class ZipFileWrapper implements AutoCloseable {
/*     */     final File file;
/*     */     @Nullable
/*     */     private ZipFile zip;
/*     */     private boolean closed;
/*     */     
/*     */     ZipFileWrapper(File file) {
/*     */       this.file = file;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     ZipFile open() {
/*     */       if (this.closed)
/*     */         return null; 
/*     */       if (this.zip == null)
/*     */         try {
/*     */           this.zip = new ZipFile(this.file);
/*     */         } catch (IOException iOException) {
/*     */           ZipResourcePack.LOGGER.error("Failed to open pack {}", this.file, iOException);
/*     */           this.closed = true;
/*     */           return null;
/*     */         }  
/*     */       return this.zip;
/*     */     }
/*     */     
/*     */     public void close() {
/*     */       if (this.zip != null) {
/*     */         IOUtils.closeQuietly(this.zip);
/*     */         this.zip = null;
/*     */       } 
/*     */     }
/*     */     
/*     */     protected void finalize() throws Throwable {
/*     */       close();
/*     */       super.finalize();
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ZipResourcePack.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */