/*    */ package net.minecraft.entity.ai.goal;
/*    */ import net.minecraft.block.AbstractBlock;
/*    */ import net.minecraft.block.BedBlock;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.FurnaceBlock;
/*    */ import net.minecraft.block.entity.ChestBlockEntity;
/*    */ import net.minecraft.block.enums.BedPart;
/*    */ import net.minecraft.entity.passive.CatEntity;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class CatSitOnBlockGoal extends MoveToTargetPosGoal {
/*    */   public CatSitOnBlockGoal(CatEntity cat, double speed) {
/* 18 */     super((PathAwareEntity)cat, speed, 8);
/* 19 */     this.cat = cat;
/*    */   }
/*    */   private final CatEntity cat;
/*    */   
/*    */   public boolean canStart() {
/* 24 */     return (this.cat.isTamed() && !this.cat.isSitting() && super.canStart());
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 29 */     super.start();
/* 30 */     this.cat.setInSittingPose(false);
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 35 */     super.stop();
/* 36 */     this.cat.setInSittingPose(false);
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 41 */     super.tick();
/* 42 */     this.cat.setInSittingPose(hasReached());
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isTargetPos(WorldView world, BlockPos pos) {
/* 47 */     if (!world.isAir(pos.up())) {
/* 48 */       return false;
/*    */     }
/* 50 */     BlockState blockState = world.getBlockState(pos);
/* 51 */     if (blockState.isOf(Blocks.CHEST)) {
/* 52 */       return (ChestBlockEntity.getPlayersLookingInChestCount((BlockView)world, pos) < 1);
/*    */     }
/* 54 */     if (blockState.isOf(Blocks.FURNACE) && ((Boolean)blockState.get((Property)FurnaceBlock.LIT)).booleanValue())
/* 55 */       return true; 
/* 56 */     return blockState.isIn(BlockTags.BEDS, state -> ((Boolean)state.getOrEmpty((Property)BedBlock.PART).map(()).orElse(Boolean.valueOf(true))).booleanValue());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\CatSitOnBlockGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */