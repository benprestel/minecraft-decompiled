/*    */ package net.minecraft.world.event.listener;
/*    */ 
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.ChunkSectionPos;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.chunk.Chunk;
/*    */ import net.minecraft.world.chunk.ChunkStatus;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EntityGameEventHandler<T extends GameEventListener>
/*    */ {
/*    */   private final T listener;
/*    */   @Nullable
/*    */   private ChunkSectionPos sectionPos;
/*    */   
/*    */   public EntityGameEventHandler(T listener) {
/* 22 */     this.listener = listener;
/*    */   }
/*    */   
/*    */   public void onEntitySetPosCallback(ServerWorld world) {
/* 26 */     onEntitySetPos(world);
/*    */   }
/*    */   
/*    */   public T getListener() {
/* 30 */     return this.listener;
/*    */   }
/*    */   
/*    */   public void onEntityRemoval(ServerWorld world) {
/* 34 */     updateDispatcher((WorldView)world, this.sectionPos, dispatcher -> dispatcher.removeListener((GameEventListener)this.listener));
/*    */   }
/*    */   
/*    */   public void onEntitySetPos(ServerWorld world) {
/* 38 */     this.listener.getPositionSource().getPos((World)world).map(ChunkSectionPos::from).ifPresent(sectionPos -> {
/*    */           if (this.sectionPos == null || !this.sectionPos.equals(sectionPos)) {
/*    */             updateDispatcher((WorldView)serverWorld, this.sectionPos, ());
/*    */             this.sectionPos = sectionPos;
/*    */             updateDispatcher((WorldView)serverWorld, this.sectionPos, ());
/*    */           } 
/*    */         });
/*    */   }
/*    */   
/*    */   private static void updateDispatcher(WorldView world, @Nullable ChunkSectionPos sectionPos, Consumer<GameEventDispatcher> dispatcherConsumer) {
/* 48 */     if (sectionPos == null)
/* 49 */       return;  Chunk chunk = world.getChunk(sectionPos.getSectionX(), sectionPos.getSectionZ(), ChunkStatus.FULL, false);
/* 50 */     if (chunk != null)
/* 51 */       dispatcherConsumer.accept(chunk.getGameEventDispatcher(sectionPos.getSectionY())); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\event\listener\EntityGameEventHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */