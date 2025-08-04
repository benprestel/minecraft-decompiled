/*    */ package net.minecraft.predicate.block;
/*    */ 
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class BlockPredicate implements Predicate<BlockState> {
/*    */   private final Block block;
/*    */   
/*    */   public BlockPredicate(Block block) {
/* 12 */     this.block = block;
/*    */   }
/*    */   
/*    */   public static BlockPredicate make(Block block) {
/* 16 */     return new BlockPredicate(block);
/*    */   }
/*    */   
/*    */   public boolean test(@Nullable BlockState blockState) {
/* 20 */     return (blockState != null && blockState.isOf(this.block));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\block\BlockPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */