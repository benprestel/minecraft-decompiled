/*     */ package net.minecraft.world.updater;
/*     */ 
/*     */ import java.nio.file.Path;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.datafixer.DataFixTypes;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.world.PersistentStateManager;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.dimension.DimensionOptions;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.storage.RecreatedChunkStorage;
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
/*     */ class RegionUpdate
/*     */   extends WorldUpdater.Update<VersionedChunkStorage>
/*     */ {
/*     */   RegionUpdate(WorldUpdater worldUpdater) {
/* 241 */     super(worldUpdater, DataFixTypes.CHUNK, "chunk", "region", WorldUpdater.UPGRADING_CHUNKS_TEXT, WorldUpdater.FINISHED_CHUNKS_TEXT);
/*     */   }
/*     */   
/*     */   protected boolean update(VersionedChunkStorage versionedChunkStorage, ChunkPos chunkPos, RegistryKey<World> registryKey) {
/* 245 */     NbtCompound nbtCompound = ((Optional<NbtCompound>)versionedChunkStorage.getNbt(chunkPos).join()).orElse(null);
/* 246 */     if (nbtCompound != null) {
/* 247 */       int i = VersionedChunkStorage.getDataVersion(nbtCompound);
/* 248 */       ChunkGenerator chunkGenerator = ((DimensionOptions)this.field_48738.dimensionOptionsRegistry.getValueOrThrow(RegistryKeys.toDimensionKey(registryKey))).chunkGenerator();
/*     */       
/* 250 */       NbtCompound nbtCompound2 = versionedChunkStorage.updateChunkNbt(registryKey, () -> this.field_48738.persistentStateManager, nbtCompound, chunkGenerator.getCodecKey());
/*     */       
/* 252 */       ChunkPos chunkPos2 = new ChunkPos(nbtCompound2.getInt("xPos", 0), nbtCompound2.getInt("zPos", 0));
/* 253 */       if (!chunkPos2.equals(chunkPos)) {
/* 254 */         WorldUpdater.LOGGER.warn("Chunk {} has invalid position {}", chunkPos, chunkPos2);
/*     */       }
/*     */       
/* 257 */       boolean bl = (i < SharedConstants.getGameVersion().dataVersion().id());
/* 258 */       if (this.field_48738.eraseCache) {
/* 259 */         bl = (bl || nbtCompound2.contains("Heightmaps"));
/* 260 */         nbtCompound2.remove("Heightmaps");
/* 261 */         bl = (bl || nbtCompound2.contains("isLightOn"));
/* 262 */         nbtCompound2.remove("isLightOn");
/* 263 */         NbtList nbtList = nbtCompound2.getListOrEmpty("sections");
/*     */         
/* 265 */         for (int j = 0; j < nbtList.size(); j++) {
/* 266 */           Optional<NbtCompound> optional = nbtList.getCompound(j);
/* 267 */           if (!optional.isEmpty()) {
/* 268 */             NbtCompound nbtCompound3 = optional.get();
/* 269 */             bl = (bl || nbtCompound3.contains("BlockLight"));
/* 270 */             nbtCompound3.remove("BlockLight");
/* 271 */             bl = (bl || nbtCompound3.contains("SkyLight"));
/* 272 */             nbtCompound3.remove("SkyLight");
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 277 */       if (bl || this.field_48738.recreateRegionFiles) {
/* 278 */         if (this.pendingUpdateFuture != null) {
/* 279 */           this.pendingUpdateFuture.join();
/*     */         }
/*     */         
/* 282 */         this.pendingUpdateFuture = versionedChunkStorage.setNbt(chunkPos, () -> nbtCompound);
/* 283 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 287 */     return false;
/*     */   }
/*     */   
/*     */   protected VersionedChunkStorage openStorage(StorageKey storageKey, Path path) {
/* 291 */     return this.field_48738.recreateRegionFiles ? 
/*     */       
/* 293 */       (VersionedChunkStorage)new RecreatedChunkStorage(storageKey.withSuffix("source"), path, storageKey.withSuffix("target"), WorldUpdater.getNewDirectoryPath(path), this.field_48738.dataFixer, true) : 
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
/* 481 */       new VersionedChunkStorage(storageKey, path, this.field_48738.dataFixer, true);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\worl\\updater\WorldUpdater$RegionUpdate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */