/*    */ package net.minecraft.world.event.listener;
/*    */ 
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface GameEventDispatcher
/*    */ {
/*    */   public static final GameEventDispatcher EMPTY = new GameEventDispatcher()
/*    */     {
/*    */       public boolean isEmpty() {
/* 17 */         return true;
/*    */       }
/*    */ 
/*    */ 
/*    */       
/*    */       public void addListener(GameEventListener listener) {}
/*    */ 
/*    */ 
/*    */       
/*    */       public void removeListener(GameEventListener listener) {}
/*    */ 
/*    */       
/*    */       public boolean dispatch(RegistryEntry<GameEvent> event, Vec3d pos, GameEvent.Emitter emitter, GameEventDispatcher.DispatchCallback callback) {
/* 30 */         return false;
/*    */       }
/*    */     };
/*    */   
/*    */   boolean isEmpty();
/*    */   
/*    */   void addListener(GameEventListener paramGameEventListener);
/*    */   
/*    */   void removeListener(GameEventListener paramGameEventListener);
/*    */   
/*    */   boolean dispatch(RegistryEntry<GameEvent> paramRegistryEntry, Vec3d paramVec3d, GameEvent.Emitter paramEmitter, DispatchCallback paramDispatchCallback);
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface DispatchCallback {
/*    */     void visit(GameEventListener param1GameEventListener, Vec3d param1Vec3d);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\event\listener\GameEventDispatcher.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */