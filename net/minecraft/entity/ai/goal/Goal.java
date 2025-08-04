/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public abstract class Goal {
/*    */   private final EnumSet<Control> controls = EnumSet.noneOf(Control.class);
/*    */   
/*    */   public abstract boolean canStart();
/*    */   
/*    */   public boolean shouldContinue() {
/* 15 */     return canStart();
/*    */   }
/*    */   
/*    */   public boolean canStop() {
/* 19 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void start() {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void stop() {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean shouldRunEveryTick() {
/* 38 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {}
/*    */   
/*    */   public void setControls(EnumSet<Control> controls) {
/* 45 */     this.controls.clear();
/* 46 */     this.controls.addAll(controls);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 50 */     return getClass().getSimpleName();
/*    */   }
/*    */   
/*    */   public EnumSet<Control> getControls() {
/* 54 */     return this.controls;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected int getTickCount(int ticks) {
/* 61 */     return shouldRunEveryTick() ? ticks : toGoalTicks(ticks);
/*    */   }
/*    */   
/*    */   protected static int toGoalTicks(int serverTicks) {
/* 65 */     return MathHelper.ceilDiv(serverTicks, 2);
/*    */   }
/*    */   
/*    */   protected static ServerWorld getServerWorld(Entity entity) {
/* 69 */     return (ServerWorld)entity.getWorld();
/*    */   }
/*    */   
/*    */   protected static ServerWorld castToServerWorld(World world) {
/* 73 */     return (ServerWorld)world;
/*    */   }
/*    */   
/*    */   public enum Control {
/*    */     MOVE, LOOK, JUMP, TARGET;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\Goal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */