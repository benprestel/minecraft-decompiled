/*     */ package net.minecraft.entity.ai.goal;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.DoorBlock;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ai.NavigationConditions;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.ai.pathing.PathNode;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ 
/*     */ public abstract class DoorInteractGoal extends Goal {
/*     */   protected MobEntity mob;
/*     */   protected BlockPos doorPos;
/*     */   protected boolean doorValid;
/*     */   private boolean shouldStop;
/*     */   private float offsetX;
/*     */   private float offsetZ;
/*     */   
/*     */   public DoorInteractGoal(MobEntity mob) {
/*  20 */     this.doorPos = BlockPos.ORIGIN; this.mob = mob;
/*  21 */     if (!NavigationConditions.hasMobNavigation(mob)) {
/*  22 */       throw new IllegalArgumentException("Unsupported mob type for DoorInteractGoal");
/*     */     }
/*     */   }
/*     */   
/*     */   protected boolean isDoorOpen() {
/*  27 */     if (!this.doorValid) {
/*  28 */       return false;
/*     */     }
/*  30 */     BlockState blockState = this.mob.getWorld().getBlockState(this.doorPos);
/*  31 */     if (!(blockState.getBlock() instanceof DoorBlock)) {
/*  32 */       this.doorValid = false;
/*  33 */       return false;
/*     */     } 
/*  35 */     return ((Boolean)blockState.get((Property)DoorBlock.OPEN)).booleanValue();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void setDoorOpen(boolean open) {
/*  41 */     if (this.doorValid) {
/*  42 */       BlockState blockState = this.mob.getWorld().getBlockState(this.doorPos);
/*  43 */       if (blockState.getBlock() instanceof DoorBlock) {
/*  44 */         ((DoorBlock)blockState.getBlock()).setOpen((Entity)this.mob, this.mob.getWorld(), blockState, this.doorPos, open);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/*  51 */     if (!NavigationConditions.hasMobNavigation(this.mob))
/*  52 */       return false; 
/*  53 */     if (!this.mob.horizontalCollision) {
/*  54 */       return false;
/*     */     }
/*  56 */     Path path = this.mob.getNavigation().getCurrentPath();
/*  57 */     if (path == null || path.isFinished())
/*     */     {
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
/*  73 */       return false; }  for (int i = 0; i < Math.min(path.getCurrentNodeIndex() + 2, path.getLength()); i++) {
/*     */       PathNode pathNode = path.getNode(i); this.doorPos = new BlockPos(pathNode.x, pathNode.y + 1, pathNode.z); if (this.mob.squaredDistanceTo(this.doorPos.getX(), this.mob.getY(), this.doorPos.getZ()) <= 2.25D) {
/*     */         this.doorValid = DoorBlock.canOpenByHand(this.mob.getWorld(), this.doorPos); if (this.doorValid)
/*     */           return true; 
/*     */       } 
/*     */     }  this.doorPos = this.mob.getBlockPos().up();
/*     */     this.doorValid = DoorBlock.canOpenByHand(this.mob.getWorld(), this.doorPos);
/*  80 */     return this.doorValid; } public boolean shouldContinue() { return !this.shouldStop; }
/*     */ 
/*     */ 
/*     */   
/*     */   public void start() {
/*  85 */     this.shouldStop = false;
/*  86 */     this.offsetX = (float)(this.doorPos.getX() + 0.5D - this.mob.getX());
/*  87 */     this.offsetZ = (float)(this.doorPos.getZ() + 0.5D - this.mob.getZ());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRunEveryTick() {
/*  92 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  97 */     float f = (float)(this.doorPos.getX() + 0.5D - this.mob.getX());
/*  98 */     float g = (float)(this.doorPos.getZ() + 0.5D - this.mob.getZ());
/*  99 */     float h = this.offsetX * f + this.offsetZ * g;
/* 100 */     if (h < 0.0F)
/* 101 */       this.shouldStop = true; 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\DoorInteractGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */