/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class DropperBlockEntity extends DispenserBlockEntity {
/*    */   public DropperBlockEntity(BlockPos blockPos, BlockState blockState) {
/*  9 */     super(BlockEntityType.DROPPER, blockPos, blockState);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Text getContainerName() {
/* 14 */     return (Text)Text.translatable("container.dropper");
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\DropperBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */