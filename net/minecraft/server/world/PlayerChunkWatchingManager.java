/*    */ package net.minecraft.server.world;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
/*    */ import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
/*    */ import java.util.Set;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ 
/*    */ public final class PlayerChunkWatchingManager {
/*    */   private final Object2BooleanMap<ServerPlayerEntity> watchingPlayers = (Object2BooleanMap<ServerPlayerEntity>)new Object2BooleanOpenHashMap();
/*    */   
/*    */   public Set<ServerPlayerEntity> getPlayersWatchingChunk() {
/* 12 */     return (Set<ServerPlayerEntity>)this.watchingPlayers.keySet();
/*    */   }
/*    */   
/*    */   public void add(ServerPlayerEntity player, boolean inactive) {
/* 16 */     this.watchingPlayers.put(player, inactive);
/*    */   }
/*    */   
/*    */   public void remove(ServerPlayerEntity player) {
/* 20 */     this.watchingPlayers.removeBoolean(player);
/*    */   }
/*    */   
/*    */   public void disableWatch(ServerPlayerEntity player) {
/* 24 */     this.watchingPlayers.replace(player, true);
/*    */   }
/*    */   
/*    */   public void enableWatch(ServerPlayerEntity player) {
/* 28 */     this.watchingPlayers.replace(player, false);
/*    */   }
/*    */   
/*    */   public boolean isWatchInactive(ServerPlayerEntity player) {
/* 32 */     return this.watchingPlayers.getOrDefault(player, true);
/*    */   }
/*    */   
/*    */   public boolean isWatchDisabled(ServerPlayerEntity player) {
/* 36 */     return this.watchingPlayers.getBoolean(player);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\PlayerChunkWatchingManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */