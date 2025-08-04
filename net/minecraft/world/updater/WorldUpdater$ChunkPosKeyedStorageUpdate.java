/*     */ package net.minecraft.world.updater;
/*     */ 
/*     */ import java.nio.file.Path;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.datafixer.DataFixTypes;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.storage.ChunkPosKeyedStorage;
/*     */ import net.minecraft.world.storage.RecreationStorage;
/*     */ import net.minecraft.world.storage.StorageKey;
/*     */ import net.minecraft.world.storage.VersionedChunkStorage;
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
/*     */ abstract class ChunkPosKeyedStorageUpdate
/*     */   extends WorldUpdater.Update<ChunkPosKeyedStorage>
/*     */ {
/*     */   ChunkPosKeyedStorageUpdate(WorldUpdater worldUpdater, DataFixTypes dataFixTypes, String targetName, Text upgradingText, Text finishedText) {
/* 175 */     super(worldUpdater, dataFixTypes, targetName, targetName, upgradingText, finishedText);
/*     */   }
/*     */   
/*     */   protected ChunkPosKeyedStorage openStorage(StorageKey storageKey, Path path) {
/* 179 */     return this.field_48741.recreateRegionFiles ? 
/*     */       
/* 181 */       (ChunkPosKeyedStorage)new RecreationStorage(storageKey.withSuffix("source"), path, storageKey
/*     */         
/* 183 */         .withSuffix("target"), WorldUpdater.getNewDirectoryPath(path), this.field_48741.dataFixer, true, this.dataFixTypes) : 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 189 */       new ChunkPosKeyedStorage(storageKey, path, this.field_48741.dataFixer, true, this.dataFixTypes);
/*     */   }
/*     */   
/*     */   protected boolean update(ChunkPosKeyedStorage chunkPosKeyedStorage, ChunkPos chunkPos, RegistryKey<World> registryKey) {
/* 193 */     NbtCompound nbtCompound = ((Optional<NbtCompound>)chunkPosKeyedStorage.read(chunkPos).join()).orElse(null);
/* 194 */     if (nbtCompound != null) {
/* 195 */       int i = VersionedChunkStorage.getDataVersion(nbtCompound);
/* 196 */       NbtCompound nbtCompound2 = updateNbt(chunkPosKeyedStorage, nbtCompound);
/* 197 */       boolean bl = (i < SharedConstants.getGameVersion().dataVersion().id());
/* 198 */       if (bl || this.field_48741.recreateRegionFiles) {
/* 199 */         if (this.pendingUpdateFuture != null) {
/* 200 */           this.pendingUpdateFuture.join();
/*     */         }
/*     */         
/* 203 */         this.pendingUpdateFuture = chunkPosKeyedStorage.set(chunkPos, nbtCompound2);
/* 204 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 208 */     return false;
/*     */   }
/*     */   
/*     */   protected abstract NbtCompound updateNbt(ChunkPosKeyedStorage paramChunkPosKeyedStorage, NbtCompound paramNbtCompound);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\worl\\updater\WorldUpdater$ChunkPosKeyedStorageUpdate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */