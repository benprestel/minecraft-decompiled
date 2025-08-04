/*     */ package net.minecraft.world.event;
/*     */ 
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.event.listener.GameEventListener;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Message
/*     */   implements Comparable<GameEvent.Message>
/*     */ {
/*     */   private final RegistryEntry<GameEvent> event;
/*     */   private final Vec3d emitterPos;
/*     */   private final GameEvent.Emitter emitter;
/*     */   private final GameEventListener listener;
/*     */   private final double distanceTraveled;
/*     */   
/*     */   public Message(RegistryEntry<GameEvent> event, Vec3d emitterPos, GameEvent.Emitter emitter, GameEventListener listener, Vec3d listenerPos) {
/* 114 */     this.event = event;
/* 115 */     this.emitterPos = emitterPos;
/* 116 */     this.emitter = emitter;
/* 117 */     this.listener = listener;
/* 118 */     this.distanceTraveled = emitterPos.squaredDistanceTo(listenerPos);
/*     */   }
/*     */   
/*     */   public int compareTo(Message message) {
/* 122 */     return Double.compare(this.distanceTraveled, message.distanceTraveled);
/*     */   }
/*     */   
/*     */   public RegistryEntry<GameEvent> getEvent() {
/* 126 */     return this.event;
/*     */   }
/*     */   
/*     */   public Vec3d getEmitterPos() {
/* 130 */     return this.emitterPos;
/*     */   }
/*     */   
/*     */   public GameEvent.Emitter getEmitter() {
/* 134 */     return this.emitter;
/*     */   }
/*     */   
/*     */   public GameEventListener getListener() {
/* 138 */     return this.listener;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\event\GameEvent$Message.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */