/*    */ package net.minecraft.entity.ai.pathing;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class SpiderNavigation
/*    */   extends MobNavigation
/*    */ {
/*    */   public SpiderNavigation(MobEntity mobEntity, World world) {
/* 14 */     super(mobEntity, world);
/*    */   }
/*    */   @Nullable
/*    */   private BlockPos targetPos;
/*    */   public Path findPathTo(BlockPos target, int distance) {
/* 19 */     this.targetPos = target;
/* 20 */     return super.findPathTo(target, distance);
/*    */   }
/*    */ 
/*    */   
/*    */   public Path findPathTo(Entity entity, int distance) {
/* 25 */     this.targetPos = entity.getBlockPos();
/* 26 */     return super.findPathTo(entity, distance);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean startMovingTo(Entity entity, double speed) {
/* 31 */     Path path = findPathTo(entity, 0);
/* 32 */     if (path != null) {
/* 33 */       return startMovingAlong(path, speed);
/*    */     }
/* 35 */     this.targetPos = entity.getBlockPos();
/* 36 */     this.speed = speed;
/* 37 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void tick() {
/* 43 */     if (isIdle()) {
/*    */ 
/*    */       
/* 46 */       if (this.targetPos != null)
/* 47 */         if (this.targetPos.isWithinDistance((Position)this.entity.getPos(), this.entity.getWidth()) || (this.entity.getY() > this.targetPos.getY() && BlockPos.ofFloored(this.targetPos.getX(), this.entity.getY(), this.targetPos.getZ()).isWithinDistance((Position)this.entity.getPos(), this.entity.getWidth()))) {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 54 */           this.targetPos = null;
/*    */         } else {
/*    */           this.entity.getMoveControl().moveTo(this.targetPos.getX(), this.targetPos.getY(), this.targetPos.getZ(), this.speed);
/*    */         }  
/*    */       return;
/*    */     } 
/*    */     super.tick();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\pathing\SpiderNavigation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */