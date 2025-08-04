/*     */ package net.minecraft.world.storage;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.io.DataInputStream;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.nio.file.Path;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtIo;
/*     */ import net.minecraft.nbt.NbtSizeTracker;
/*     */ import net.minecraft.nbt.scanner.NbtScanner;
/*     */ import net.minecraft.util.ThrowableDeliverer;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.path.PathUtil;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class RegionBasedStorage implements AutoCloseable {
/*     */   public static final String MCA_EXTENSION = ".mca";
/*     */   private static final int MAX_CACHE_SIZE = 256;
/*     */   private final Long2ObjectLinkedOpenHashMap<RegionFile> cachedRegionFiles;
/*     */   private final StorageKey storageKey;
/*     */   private final Path directory;
/*     */   private final boolean dsync;
/*     */   
/*     */   RegionBasedStorage(StorageKey storageKey, Path directory, boolean dsync) {
/*  26 */     this.cachedRegionFiles = new Long2ObjectLinkedOpenHashMap(); this.directory = directory;
/*  27 */     this.dsync = dsync;
/*  28 */     this.storageKey = storageKey;
/*     */   }
/*     */   
/*     */   private RegionFile getRegionFile(ChunkPos pos) throws IOException {
/*  32 */     long l = ChunkPos.toLong(pos.getRegionX(), pos.getRegionZ());
/*  33 */     RegionFile regionFile = (RegionFile)this.cachedRegionFiles.getAndMoveToFirst(l);
/*  34 */     if (regionFile != null) {
/*  35 */       return regionFile;
/*     */     }
/*  37 */     if (this.cachedRegionFiles.size() >= 256) {
/*  38 */       ((RegionFile)this.cachedRegionFiles.removeLast()).close();
/*     */     }
/*     */     
/*  41 */     PathUtil.createDirectories(this.directory);
/*  42 */     Path path = this.directory.resolve("r." + pos.getRegionX() + "." + pos.getRegionZ() + ".mca");
/*  43 */     RegionFile regionFile2 = new RegionFile(this.storageKey, path, this.directory, this.dsync);
/*  44 */     this.cachedRegionFiles.putAndMoveToFirst(l, regionFile2);
/*  45 */     return regionFile2;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public NbtCompound getTagAt(ChunkPos pos) throws IOException {
/*  51 */     RegionFile regionFile = getRegionFile(pos);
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
/*  63 */     DataInputStream dataInputStream = regionFile.getChunkInputStream(pos);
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
/*     */     try { if (dataInputStream == null)
/*  86 */       { NbtCompound nbtCompound1 = null; if (dataInputStream != null) dataInputStream.close();  return nbtCompound1; }  NbtCompound nbtCompound = NbtIo.readCompound(dataInputStream); if (dataInputStream != null)
/*     */         dataInputStream.close();  return nbtCompound; } catch (Throwable throwable) { if (dataInputStream != null)
/*     */         try { dataInputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */           throw throwable; }
/*  90 */      } public void scanChunk(ChunkPos chunkPos, NbtScanner scanner) throws IOException { RegionFile regionFile = getRegionFile(chunkPos);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  97 */     DataInputStream dataInputStream = regionFile.getChunkInputStream(chunkPos);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try { if (dataInputStream != null) {
/*     */         NbtIo.scan(dataInputStream, scanner, NbtSizeTracker.ofUnlimitedBytes());
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 109 */       if (dataInputStream != null) dataInputStream.close();  }
/*     */     catch (Throwable throwable) { if (dataInputStream != null)
/*     */         try { dataInputStream.close(); }
/*     */         catch (Throwable throwable1)
/*     */         { throwable.addSuppressed(throwable1); }
/*     */           throw throwable; }
/* 115 */      } protected void write(ChunkPos pos, @Nullable NbtCompound nbt) throws IOException { RegionFile regionFile = getRegionFile(pos);
/* 116 */     if (nbt == null) {
/* 117 */       regionFile.delete(pos);
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */       
/* 123 */       DataOutputStream dataOutputStream = regionFile.getChunkOutputStream(pos);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try { NbtIo.writeCompound(nbt, dataOutputStream);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 135 */         if (dataOutputStream != null) dataOutputStream.close();  }
/*     */       catch (Throwable throwable) { if (dataOutputStream != null)
/*     */           try { dataOutputStream.close(); }
/*     */           catch (Throwable throwable1)
/*     */           { throwable.addSuppressed(throwable1); }
/*     */             throw throwable; }
/*     */     
/* 142 */     }  } public void close() throws IOException { ThrowableDeliverer<IOException> throwableDeliverer = new ThrowableDeliverer();
/*     */     
/* 144 */     for (ObjectIterator<RegionFile> objectIterator = this.cachedRegionFiles.values().iterator(); objectIterator.hasNext(); ) { RegionFile regionFile = objectIterator.next();
/*     */       try {
/* 146 */         regionFile.close();
/* 147 */       } catch (IOException iOException) {
/* 148 */         throwableDeliverer.add(iOException);
/*     */       }  }
/*     */ 
/*     */     
/* 152 */     throwableDeliverer.deliver(); }
/*     */ 
/*     */   
/*     */   public void sync() throws IOException {
/* 156 */     for (ObjectIterator<RegionFile> objectIterator = this.cachedRegionFiles.values().iterator(); objectIterator.hasNext(); ) { RegionFile regionFile = objectIterator.next();
/* 157 */       regionFile.sync(); }
/*     */   
/*     */   }
/*     */   
/*     */   public StorageKey getStorageKey() {
/* 162 */     return this.storageKey;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\storage\RegionBasedStorage.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */