/*    */ package net.minecraft.item;
/*    */ 
/*    */ import java.util.Map;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.ShapeContext;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class VerticallyAttachableBlockItem
/*    */   extends BlockItem
/*    */ {
/*    */   protected final Block wallBlock;
/*    */   private final Direction verticalAttachmentDirection;
/*    */   
/*    */   public VerticallyAttachableBlockItem(Block standingBlock, Block wallBlock, Direction verticalAttachmentDirection, Item.Settings settings) {
/* 26 */     super(standingBlock, settings);
/* 27 */     this.wallBlock = wallBlock;
/* 28 */     this.verticalAttachmentDirection = verticalAttachmentDirection;
/*    */   }
/*    */   
/*    */   protected boolean canPlaceAt(WorldView world, BlockState state, BlockPos pos) {
/* 32 */     return state.canPlaceAt(world, pos);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected BlockState getPlacementState(ItemPlacementContext context) {
/* 38 */     BlockState blockState = this.wallBlock.getPlacementState(context);
/* 39 */     BlockState blockState2 = null;
/* 40 */     World world = context.getWorld();
/* 41 */     BlockPos blockPos = context.getBlockPos();
/*    */     
/* 43 */     for (Direction direction : context.getPlacementDirections()) {
/* 44 */       if (direction != this.verticalAttachmentDirection.getOpposite()) {
/* 45 */         BlockState blockState3 = (direction == this.verticalAttachmentDirection) ? getBlock().getPlacementState(context) : blockState;
/* 46 */         if (blockState3 != null && canPlaceAt((WorldView)world, blockState3, blockPos)) {
/* 47 */           blockState2 = blockState3;
/*    */           
/*    */           break;
/*    */         } 
/*    */       } 
/*    */     } 
/* 53 */     return (blockState2 != null && world.canPlace(blockState2, blockPos, ShapeContext.absent())) ? blockState2 : null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void appendBlocks(Map<Block, Item> map, Item item) {
/* 58 */     super.appendBlocks(map, item);
/* 59 */     map.put(this.wallBlock, item);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\VerticallyAttachableBlockItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */