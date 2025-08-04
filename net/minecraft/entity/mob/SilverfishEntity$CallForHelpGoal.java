/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.InfestedBlock;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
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
/*     */ class CallForHelpGoal
/*     */   extends Goal
/*     */ {
/*     */   private final SilverfishEntity silverfish;
/*     */   private int delay;
/*     */   
/*     */   public CallForHelpGoal(SilverfishEntity silverfish) {
/* 132 */     this.silverfish = silverfish;
/*     */   }
/*     */   
/*     */   public void onHurt() {
/* 136 */     if (this.delay == 0) {
/* 137 */       this.delay = getTickCount(20);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/* 143 */     return (this.delay > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 148 */     this.delay--;
/* 149 */     if (this.delay <= 0) {
/* 150 */       World world = this.silverfish.getWorld();
/* 151 */       Random random = this.silverfish.getRandom();
/* 152 */       BlockPos blockPos = this.silverfish.getBlockPos();
/*     */       int i;
/* 154 */       for (i = 0; i <= 5 && i >= -5; i = ((i <= 0) ? 1 : 0) - i) {
/* 155 */         int j; for (j = 0; j <= 10 && j >= -10; j = ((j <= 0) ? 1 : 0) - j) {
/* 156 */           int k; for (k = 0; k <= 10 && k >= -10; k = ((k <= 0) ? 1 : 0) - k) {
/* 157 */             BlockPos blockPos2 = blockPos.add(j, i, k);
/* 158 */             BlockState blockState = world.getBlockState(blockPos2);
/* 159 */             Block block = blockState.getBlock();
/* 160 */             if (block instanceof InfestedBlock) {
/* 161 */               if (castToServerWorld(world).getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) {
/* 162 */                 world.breakBlock(blockPos2, true, (Entity)this.silverfish);
/*     */               } else {
/* 164 */                 world.setBlockState(blockPos2, ((InfestedBlock)block).toRegularState(world.getBlockState(blockPos2)), 3);
/*     */               } 
/*     */               
/* 167 */               if (random.nextBoolean())
/*     */                 // Byte code: goto -> 245 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\SilverfishEntity$CallForHelpGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */