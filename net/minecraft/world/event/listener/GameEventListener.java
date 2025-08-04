/*    */ package net.minecraft.world.event.listener;
/*    */ 
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ import net.minecraft.world.event.PositionSource;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface GameEventListener
/*    */ {
/*    */   PositionSource getPositionSource();
/*    */   
/*    */   int getRange();
/*    */   
/*    */   boolean listen(ServerWorld paramServerWorld, RegistryEntry<GameEvent> paramRegistryEntry, GameEvent.Emitter paramEmitter, Vec3d paramVec3d);
/*    */   
/*    */   default TriggerOrder getTriggerOrder() {
/* 31 */     return TriggerOrder.UNSPECIFIED;
/*    */   }
/*    */   
/*    */   public enum TriggerOrder {
/*    */     UNSPECIFIED, BY_DISTANCE;
/*    */   }
/*    */   
/*    */   public static interface Holder<T extends GameEventListener> {
/*    */     T getEventListener();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\event\listener\GameEventListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */