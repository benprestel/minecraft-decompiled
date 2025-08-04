/*    */ package net.minecraft.item;
/*    */ import net.minecraft.block.AbstractSignBlock;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.block.entity.SignBlockEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class SignItem extends VerticallyAttachableBlockItem {
/*    */   public SignItem(Block standingBlock, Block wallBlock, Item.Settings settings) {
/* 15 */     super(standingBlock, wallBlock, Direction.DOWN, settings);
/*    */   }
/*    */   
/*    */   public SignItem(Item.Settings settings, Block standingBlock, Block wallBlock, Direction verticalAttachmentDirection) {
/* 19 */     super(standingBlock, wallBlock, verticalAttachmentDirection, settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean postPlacement(BlockPos pos, World world, @Nullable PlayerEntity player, ItemStack stack, BlockState state) {
/* 24 */     boolean bl = super.postPlacement(pos, world, player, stack, state);
/* 25 */     if (!world.isClient && !bl && player != null) { BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof SignBlockEntity) { SignBlockEntity signBlockEntity = (SignBlockEntity)blockEntity;
/*    */ 
/*    */ 
/*    */         
/* 29 */         Block block = world.getBlockState(pos).getBlock(); if (block instanceof AbstractSignBlock) { AbstractSignBlock abstractSignBlock = (AbstractSignBlock)block;
/* 30 */           abstractSignBlock.openEditScreen(player, signBlockEntity, true); }
/*    */          }
/*    */        }
/* 33 */      return bl;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\SignItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */