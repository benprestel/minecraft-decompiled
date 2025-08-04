/*    */ package net.minecraft.world.event.listener;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collections;
/*    */ import java.util.List;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.network.DebugInfoSender;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkSectionPos;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.chunk.WorldChunk;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ 
/*    */ public class GameEventDispatchManager
/*    */ {
/*    */   private final ServerWorld world;
/*    */   
/*    */   public GameEventDispatchManager(ServerWorld world) {
/* 23 */     this.world = world;
/*    */   }
/*    */   
/*    */   public void dispatch(RegistryEntry<GameEvent> event, Vec3d emitterPos, GameEvent.Emitter emitter) {
/* 27 */     int i = ((GameEvent)event.value()).notificationRadius();
/* 28 */     BlockPos blockPos = BlockPos.ofFloored((Position)emitterPos);
/* 29 */     int j = ChunkSectionPos.getSectionCoord(blockPos.getX() - i);
/* 30 */     int k = ChunkSectionPos.getSectionCoord(blockPos.getY() - i);
/* 31 */     int l = ChunkSectionPos.getSectionCoord(blockPos.getZ() - i);
/* 32 */     int m = ChunkSectionPos.getSectionCoord(blockPos.getX() + i);
/* 33 */     int n = ChunkSectionPos.getSectionCoord(blockPos.getY() + i);
/* 34 */     int o = ChunkSectionPos.getSectionCoord(blockPos.getZ() + i);
/* 35 */     List<GameEvent.Message> list = new ArrayList<>();
/* 36 */     GameEventDispatcher.DispatchCallback dispatchCallback = (listener, listenerPos) -> {
/*    */         if (listener.getTriggerOrder() == GameEventListener.TriggerOrder.BY_DISTANCE) {
/*    */           list.add(new GameEvent.Message(registryEntry, vec3d, emitter, listener, listenerPos));
/*    */         } else {
/*    */           listener.listen(this.world, registryEntry, emitter, vec3d);
/*    */         } 
/*    */       };
/* 43 */     boolean bl = false;
/*    */     
/* 45 */     for (int p = j; p <= m; p++) {
/* 46 */       for (int q = l; q <= o; q++) {
/* 47 */         WorldChunk worldChunk = this.world.getChunkManager().getWorldChunk(p, q);
/* 48 */         if (worldChunk != null) {
/* 49 */           for (int r = k; r <= n; r++) {
/* 50 */             bl |= worldChunk.getGameEventDispatcher(r).dispatch(event, emitterPos, emitter, dispatchCallback);
/*    */           }
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 56 */     if (!list.isEmpty()) {
/* 57 */       dispatchListenersByDistance(list);
/*    */     }
/*    */     
/* 60 */     if (bl) {
/* 61 */       DebugInfoSender.sendGameEvent((World)this.world, event, emitterPos);
/*    */     }
/*    */   }
/*    */   
/*    */   private void dispatchListenersByDistance(List<GameEvent.Message> messages) {
/* 66 */     Collections.sort(messages);
/*    */     
/* 68 */     for (GameEvent.Message message : messages) {
/* 69 */       GameEventListener gameEventListener = message.getListener();
/* 70 */       gameEventListener.listen(this.world, message.getEvent(), message.getEmitter(), message.getEmitterPos());
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\event\listener\GameEventDispatchManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */