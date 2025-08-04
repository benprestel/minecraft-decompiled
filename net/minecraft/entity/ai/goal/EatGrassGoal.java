/*    */ package net.minecraft.entity.ai.goal;
/*    */ import java.util.EnumSet;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.GameRules;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class EatGrassGoal extends Goal {
/*    */   private static final int MAX_TIMER = 40;
/*    */   
/*    */   static {
/* 18 */     EDIBLE_PREDICATE = (state -> state.isIn(BlockTags.EDIBLE_FOR_SHEEP));
/*    */   }
/*    */   private static final Predicate<BlockState> EDIBLE_PREDICATE; private final MobEntity mob; private final World world;
/*    */   private int timer;
/*    */   
/*    */   public EatGrassGoal(MobEntity mob) {
/* 24 */     this.mob = mob;
/* 25 */     this.world = mob.getWorld();
/* 26 */     setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK, Goal.Control.JUMP));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 31 */     if (this.mob.getRandom().nextInt(this.mob.isBaby() ? 50 : 1000) != 0) {
/* 32 */       return false;
/*    */     }
/* 34 */     BlockPos blockPos = this.mob.getBlockPos();
/* 35 */     return EDIBLE_PREDICATE.test(this.world.getBlockState(blockPos)) ? true : (this.world.getBlockState(blockPos.down()).isOf(Blocks.GRASS_BLOCK));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void start() {
/* 41 */     this.timer = getTickCount(40);
/* 42 */     this.world.sendEntityStatus((Entity)this.mob, (byte)10);
/* 43 */     this.mob.getNavigation().stop();
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 48 */     this.timer = 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 53 */     return (this.timer > 0);
/*    */   }
/*    */   
/*    */   public int getTimer() {
/* 57 */     return this.timer;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 62 */     this.timer = Math.max(0, this.timer - 1);
/* 63 */     if (this.timer != getTickCount(4))
/* 64 */       return;  BlockPos blockPos = this.mob.getBlockPos();
/* 65 */     if (EDIBLE_PREDICATE.test(this.world.getBlockState(blockPos))) {
/* 66 */       if (castToServerWorld(this.world).getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) {
/* 67 */         this.world.breakBlock(blockPos, false);
/*    */       }
/*    */       
/* 70 */       this.mob.onEatingGrass();
/*    */     } else {
/* 72 */       BlockPos blockPos2 = blockPos.down();
/* 73 */       if (this.world.getBlockState(blockPos2).isOf(Blocks.GRASS_BLOCK)) {
/* 74 */         if (castToServerWorld(this.world).getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) {
/* 75 */           this.world.syncWorldEvent(2001, blockPos2, Block.getRawIdFromState(Blocks.GRASS_BLOCK.getDefaultState()));
/* 76 */           this.world.setBlockState(blockPos2, Blocks.DIRT.getDefaultState(), 2);
/*    */         } 
/*    */         
/* 79 */         this.mob.onEatingGrass();
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\EatGrassGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */