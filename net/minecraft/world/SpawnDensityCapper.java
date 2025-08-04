/*    */ package net.minecraft.world;
/*    */ 
/*    */ import com.google.common.collect.Maps;
/*    */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*    */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import net.minecraft.entity.SpawnGroup;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.server.world.ServerChunkLoadingManager;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ 
/*    */ public class SpawnDensityCapper
/*    */ {
/*    */   private final Long2ObjectMap<List<ServerPlayerEntity>> chunkPosToMobSpawnablePlayers;
/*    */   private final Map<ServerPlayerEntity, DensityCap> playersToDensityCap;
/*    */   private final ServerChunkLoadingManager chunkLoadingManager;
/*    */   
/*    */   public SpawnDensityCapper(ServerChunkLoadingManager chunkLoadingManager) {
/* 22 */     this.chunkPosToMobSpawnablePlayers = (Long2ObjectMap<List<ServerPlayerEntity>>)new Long2ObjectOpenHashMap(); this.playersToDensityCap = Maps.newHashMap(); this.chunkLoadingManager = chunkLoadingManager;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private List<ServerPlayerEntity> getMobSpawnablePlayers(ChunkPos chunkPos) {
/* 28 */     return (List<ServerPlayerEntity>)this.chunkPosToMobSpawnablePlayers.computeIfAbsent(chunkPos.toLong(), pos -> this.chunkLoadingManager.getPlayersWatchingChunk(chunkPos));
/*    */   }
/*    */ 
/*    */   
/*    */   public void increaseDensity(ChunkPos chunkPos, SpawnGroup spawnGroup) {
/* 33 */     for (ServerPlayerEntity serverPlayerEntity : getMobSpawnablePlayers(chunkPos)) {
/* 34 */       ((DensityCap)this.playersToDensityCap.computeIfAbsent(serverPlayerEntity, player -> new DensityCap())).increaseDensity(spawnGroup);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canSpawn(SpawnGroup spawnGroup, ChunkPos chunkPos) {
/* 40 */     for (ServerPlayerEntity serverPlayerEntity : getMobSpawnablePlayers(chunkPos)) {
/* 41 */       DensityCap densityCap = this.playersToDensityCap.get(serverPlayerEntity);
/* 42 */       if (densityCap == null || densityCap.canSpawn(spawnGroup)) {
/* 43 */         return true;
/*    */       }
/*    */     } 
/*    */     
/* 47 */     return false;
/*    */   }
/*    */   
/*    */   private static class DensityCap {
/*    */     private final Object2IntMap<SpawnGroup> spawnGroupsToDensity = (Object2IntMap<SpawnGroup>)new Object2IntOpenHashMap((SpawnGroup.values()).length);
/*    */     
/*    */     public void increaseDensity(SpawnGroup spawnGroup) {
/* 54 */       this.spawnGroupsToDensity.computeInt(spawnGroup, (group, density) -> Integer.valueOf((density == null) ? 1 : (density.intValue() + 1)));
/*    */     }
/*    */     
/*    */     public boolean canSpawn(SpawnGroup spawnGroup) {
/* 58 */       return (this.spawnGroupsToDensity.getOrDefault(spawnGroup, 0) < spawnGroup.getCapacity());
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\SpawnDensityCapper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */