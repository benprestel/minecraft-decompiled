/*    */ package net.minecraft.world.storage;
/*    */ 
/*    */ import com.mojang.datafixers.DataFixer;
/*    */ import java.io.IOException;
/*    */ import java.nio.file.Path;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.datafixer.DataFixTypes;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import org.apache.commons.io.FileUtils;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class RecreationStorage
/*    */   extends ChunkPosKeyedStorage
/*    */ {
/*    */   private final StorageIoWorker recreationWorker;
/*    */   private final Path outputDirectory;
/*    */   
/*    */   public RecreationStorage(StorageKey storageKey, Path directory, StorageKey outputStorageKey, Path outputDirectory, DataFixer dataFixer, boolean dsync, DataFixTypes dataFixTypes) {
/* 20 */     super(storageKey, directory, dataFixer, dsync, dataFixTypes);
/* 21 */     this.outputDirectory = outputDirectory;
/* 22 */     this.recreationWorker = new StorageIoWorker(outputStorageKey, outputDirectory, dsync);
/*    */   }
/*    */ 
/*    */   
/*    */   public CompletableFuture<Void> set(ChunkPos pos, @Nullable NbtCompound nbt) {
/* 27 */     return this.recreationWorker.setResult(pos, nbt);
/*    */   }
/*    */ 
/*    */   
/*    */   public void close() throws IOException {
/* 32 */     super.close();
/* 33 */     this.recreationWorker.close();
/* 34 */     if (this.outputDirectory.toFile().exists())
/* 35 */       FileUtils.deleteDirectory(this.outputDirectory.toFile()); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\storage\RecreationStorage.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */