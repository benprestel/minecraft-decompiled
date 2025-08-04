/*    */ package net.minecraft.item;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.ScaffoldingBlock;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Formatting;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ScaffoldingItem extends BlockItem {
/*    */   public ScaffoldingItem(Block block, Item.Settings settings) {
/* 17 */     super(block, settings);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public ItemPlacementContext getPlacementContext(ItemPlacementContext context) {
/* 23 */     BlockPos blockPos = context.getBlockPos();
/* 24 */     World world = context.getWorld();
/* 25 */     BlockState blockState = world.getBlockState(blockPos);
/* 26 */     Block block = getBlock();
/* 27 */     if (blockState.isOf(block)) {
/*    */       Direction direction;
/*    */ 
/*    */       
/* 31 */       if (context.shouldCancelInteraction()) {
/* 32 */         direction = context.hitsInsideBlock() ? context.getSide().getOpposite() : context.getSide();
/*    */       } else {
/* 34 */         direction = (context.getSide() == Direction.UP) ? context.getHorizontalPlayerFacing() : Direction.UP;
/*    */       } 
/*    */       
/* 37 */       int i = 0;
/* 38 */       BlockPos.Mutable mutable = blockPos.mutableCopy().move(direction);
/*    */       
/* 40 */       while (i < 7) {
/* 41 */         if (!world.isClient && !world.isInBuildLimit((BlockPos)mutable)) {
/* 42 */           PlayerEntity playerEntity = context.getPlayer();
/* 43 */           int j = world.getTopYInclusive();
/* 44 */           if (playerEntity instanceof ServerPlayerEntity && mutable.getY() > j) {
/* 45 */             ((ServerPlayerEntity)playerEntity).sendMessageToClient((Text)Text.translatable("build.tooHigh", new Object[] { Integer.valueOf(j) }).formatted(Formatting.RED), true);
/*    */           }
/*    */           
/*    */           break;
/*    */         } 
/* 50 */         blockState = world.getBlockState((BlockPos)mutable);
/* 51 */         if (!blockState.isOf(getBlock())) {
/* 52 */           if (blockState.canReplace(context)) {
/* 53 */             return ItemPlacementContext.offset(context, (BlockPos)mutable, direction);
/*    */           }
/*    */           
/*    */           break;
/*    */         } 
/* 58 */         mutable.move(direction);
/* 59 */         if (direction.getAxis().isHorizontal()) {
/* 60 */           i++;
/*    */         }
/*    */       } 
/*    */       
/* 64 */       return null;
/*    */     } 
/*    */     return (ScaffoldingBlock.calculateDistance((BlockView)world, blockPos) == 7) ? null : context;
/*    */   }
/*    */   
/*    */   protected boolean checkStatePlacement() {
/* 70 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ScaffoldingItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */