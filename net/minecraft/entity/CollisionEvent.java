/*    */ package net.minecraft.entity;
/*    */ 
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.block.AbstractFireBlock;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum CollisionEvent
/*    */ {
/*    */   FREEZE,
/*    */   FIRE_IGNITE(AbstractFireBlock::igniteEntity),
/*    */   LAVA_IGNITE(Entity::igniteByLava),
/*    */   EXTINGUISH(Entity::extinguish);
/*    */   private final Consumer<Entity> action;
/*    */   
/*    */   CollisionEvent(Consumer<Entity> action) {
/* 20 */     this.action = action;
/*    */   }
/*    */   
/*    */   public Consumer<Entity> getAction() {
/* 24 */     return this.action;
/*    */   }
/*    */   
/*    */   static {
/*    */     FREEZE = new CollisionEvent("FREEZE", 0, entity -> {
/*    */           entity.setInPowderSnow(true);
/*    */           if (entity.canFreeze())
/*    */             entity.setFrozenTicks(Math.min(entity.getMinFreezeDamageTicks(), entity.getFrozenTicks() + 1)); 
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\CollisionEvent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */