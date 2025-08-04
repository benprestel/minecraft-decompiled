/*    */ package net.minecraft.entity.ai.control;
/*    */ 
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ 
/*    */ public class JumpControl implements Control {
/*    */   private final MobEntity entity;
/*    */   protected boolean active;
/*    */   
/*    */   public JumpControl(MobEntity entity) {
/* 10 */     this.entity = entity;
/*    */   }
/*    */   
/*    */   public void setActive() {
/* 14 */     this.active = true;
/*    */   }
/*    */   
/*    */   public void tick() {
/* 18 */     this.entity.setJumping(this.active);
/* 19 */     this.active = false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\control\JumpControl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */