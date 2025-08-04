/*    */ package net.minecraft.entity;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.EnumSet;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Set;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public interface EntityCollisionHandler {
/*    */   public static final EntityCollisionHandler DUMMY = new EntityCollisionHandler() {
/*    */       public void addEvent(CollisionEvent event) {}
/*    */       
/*    */       public void addPreCallback(CollisionEvent event, Consumer<Entity> callback) {}
/*    */       
/*    */       public void addPostCallback(CollisionEvent event, Consumer<Entity> callback) {}
/*    */     };
/*    */   
/*    */   void addEvent(CollisionEvent paramCollisionEvent);
/*    */   
/*    */   void addPreCallback(CollisionEvent paramCollisionEvent, Consumer<Entity> paramConsumer);
/*    */   
/*    */   void addPostCallback(CollisionEvent paramCollisionEvent, Consumer<Entity> paramConsumer);
/*    */   
/*    */   public static class Impl implements EntityCollisionHandler {
/*    */     private static final CollisionEvent[] ALL_EVENTS = CollisionEvent.values();
/*    */     private static final int INVALID_VERSION = -1;
/*    */     private final Set<CollisionEvent> activeEvents;
/*    */     private final Map<CollisionEvent, List<Consumer<Entity>>> preCallbacks;
/*    */     private final Map<CollisionEvent, List<Consumer<Entity>>> postCallbacks;
/*    */     private final List<Consumer<Entity>> callbacks;
/*    */     private int version;
/*    */     
/*    */     public Impl() {
/* 36 */       this.activeEvents = EnumSet.noneOf(CollisionEvent.class); this.preCallbacks = Util.mapEnum(CollisionEvent.class, value -> new ArrayList());
/* 37 */       this.postCallbacks = Util.mapEnum(CollisionEvent.class, value -> new ArrayList()); this.callbacks = new ArrayList<>(); this.version = -1;
/*    */     }
/*    */ 
/*    */     
/*    */     public void updateIfNecessary(int version) {
/* 42 */       if (this.version != version) {
/* 43 */         this.version = version;
/* 44 */         update();
/*    */       } 
/*    */     }
/*    */     
/*    */     public void runCallbacks(Entity entity) {
/* 49 */       update();
/*    */       
/* 51 */       for (Consumer<Entity> consumer : this.callbacks) {
/* 52 */         if (!entity.isAlive()) {
/*    */           break;
/*    */         }
/*    */         
/* 56 */         consumer.accept(entity);
/*    */       } 
/*    */       
/* 59 */       this.callbacks.clear();
/* 60 */       this.version = -1;
/*    */     }
/*    */     
/*    */     private void update() {
/* 64 */       for (CollisionEvent collisionEvent : ALL_EVENTS) {
/* 65 */         List<Consumer<Entity>> list = this.preCallbacks.get(collisionEvent);
/* 66 */         this.callbacks.addAll(list);
/* 67 */         list.clear();
/* 68 */         if (this.activeEvents.remove(collisionEvent)) {
/* 69 */           this.callbacks.add(collisionEvent.getAction());
/*    */         }
/*    */         
/* 72 */         List<Consumer<Entity>> list2 = this.postCallbacks.get(collisionEvent);
/* 73 */         this.callbacks.addAll(list2);
/* 74 */         list2.clear();
/*    */       } 
/*    */     }
/*    */ 
/*    */     
/*    */     public void addEvent(CollisionEvent event) {
/* 80 */       this.activeEvents.add(event);
/*    */     }
/*    */ 
/*    */     
/*    */     public void addPreCallback(CollisionEvent event, Consumer<Entity> callback) {
/* 85 */       ((List<Consumer<Entity>>)this.preCallbacks.get(event)).add(callback);
/*    */     }
/*    */ 
/*    */     
/*    */     public void addPostCallback(CollisionEvent event, Consumer<Entity> callback) {
/* 90 */       ((List<Consumer<Entity>>)this.postCallbacks.get(event)).add(callback);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\EntityCollisionHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */