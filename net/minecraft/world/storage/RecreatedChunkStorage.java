/*    */ package net.minecraft.world.storage;
/*    */ 
/*    */ import com.mojang.datafixers.DataFixer;
/*    */ import java.io.IOException;
/*    */ import java.nio.file.Path;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import org.apache.commons.io.FileUtils;
/*    */ 
/*    */ public class RecreatedChunkStorage extends VersionedChunkStorage {
/*    */   private final StorageIoWorker recreationWorker;
/*    */   private final Path outputDirectory;
/*    */   
/*    */   public RecreatedChunkStorage(StorageKey storageKey, Path directory, StorageKey outputStorageKey, Path outputDirectory, DataFixer dataFixer, boolean dsync) {
/* 17 */     super(storageKey, directory, dataFixer, dsync);
/* 18 */     this.outputDirectory = outputDirectory;
/* 19 */     this.recreationWorker = new StorageIoWorker(outputStorageKey, outputDirectory, dsync);
/*    */   }
/*    */ 
/*    */   
/*    */   public CompletableFuture<Void> setNbt(ChunkPos chunkPos, Supplier<NbtCompound> nbtSupplier) {
/* 24 */     markFeatureUpdateResolved(chunkPos);
/* 25 */     return this.recreationWorker.setResult(chunkPos, nbtSupplier);
/*    */   }
/*    */ 
/*    */   
/*    */   public void close() throws IOException {
/* 30 */     super.close();
/* 31 */     this.recreationWorker.close();
/* 32 */     if (this.outputDirectory.toFile().exists())
/* 33 */       FileUtils.deleteDirectory(this.outputDirectory.toFile()); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\storage\RecreatedChunkStorage.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */