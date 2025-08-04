/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class HangingSignBlockEntity extends SignBlockEntity {
/*    */   private static final int MAX_TEXT_WIDTH = 60;
/*    */   private static final int TEXT_LINE_HEIGHT = 9;
/*    */   
/*    */   public HangingSignBlockEntity(BlockPos blockPos, BlockState blockState) {
/* 13 */     super(BlockEntityType.HANGING_SIGN, blockPos, blockState);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getTextLineHeight() {
/* 18 */     return 9;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMaxTextWidth() {
/* 23 */     return 60;
/*    */   }
/*    */ 
/*    */   
/*    */   public SoundEvent getInteractionFailSound() {
/* 28 */     return SoundEvents.BLOCK_HANGING_SIGN_WAXED_INTERACT_FAIL;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\HangingSignBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */