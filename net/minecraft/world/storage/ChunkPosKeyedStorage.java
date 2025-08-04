/*    */ package net.minecraft.world.storage;
/*    */ 
/*    */ import com.mojang.datafixers.DataFixer;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.io.IOException;
/*    */ import java.nio.file.Path;
/*    */ import java.util.Optional;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.datafixer.DataFixTypes;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ import net.minecraft.nbt.NbtHelper;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ChunkPosKeyedStorage implements AutoCloseable {
/*    */   private final StorageIoWorker worker;
/*    */   private final DataFixer dataFixer;
/*    */   private final DataFixTypes dataFixTypes;
/*    */   
/*    */   public ChunkPosKeyedStorage(StorageKey storageKey, Path directory, DataFixer dataFixer, boolean dsync, DataFixTypes dataFixTypes) {
/* 22 */     this.dataFixer = dataFixer;
/* 23 */     this.dataFixTypes = dataFixTypes;
/* 24 */     this.worker = new StorageIoWorker(storageKey, directory, dsync);
/*    */   }
/*    */   
/*    */   public CompletableFuture<Optional<NbtCompound>> read(ChunkPos pos) {
/* 28 */     return this.worker.readChunkData(pos);
/*    */   }
/*    */   
/*    */   public CompletableFuture<Void> set(ChunkPos pos, @Nullable NbtCompound nbt) {
/* 32 */     return this.worker.setResult(pos, nbt);
/*    */   }
/*    */   
/*    */   public NbtCompound update(NbtCompound nbt, int oldVersion) {
/* 36 */     int i = NbtHelper.getDataVersion(nbt, oldVersion);
/* 37 */     NbtCompound nbtCompound = this.dataFixTypes.update(this.dataFixer, nbt, i);
/* 38 */     return NbtHelper.putDataVersion(nbtCompound);
/*    */   }
/*    */   
/*    */   public Dynamic<NbtElement> update(Dynamic<NbtElement> nbt, int oldVersion) {
/* 42 */     return this.dataFixTypes.update(this.dataFixer, nbt, oldVersion);
/*    */   }
/*    */   
/*    */   public CompletableFuture<Void> completeAll(boolean sync) {
/* 46 */     return this.worker.completeAll(sync);
/*    */   }
/*    */   
/*    */   public void close() throws IOException {
/* 50 */     this.worker.close();
/*    */   }
/*    */   
/*    */   public StorageKey getStorageKey() {
/* 54 */     return this.worker.getStorageKey();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\storage\ChunkPosKeyedStorage.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */