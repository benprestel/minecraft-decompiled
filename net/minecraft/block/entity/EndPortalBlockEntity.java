/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ 
/*    */ public class EndPortalBlockEntity extends BlockEntity {
/*    */   protected EndPortalBlockEntity(BlockEntityType<?> blockEntityType, BlockPos blockPos, BlockState blockState) {
/*  9 */     super(blockEntityType, blockPos, blockState);
/*    */   }
/*    */   
/*    */   public EndPortalBlockEntity(BlockPos pos, BlockState state) {
/* 13 */     this(BlockEntityType.END_PORTAL, pos, state);
/*    */   }
/*    */   
/*    */   public boolean shouldDrawSide(Direction direction) {
/* 17 */     return (direction.getAxis() == Direction.Axis.Y);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\EndPortalBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */