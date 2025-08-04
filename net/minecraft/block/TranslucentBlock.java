/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.math.Direction;
/*    */ 
/*    */ public class TranslucentBlock extends Block {
/*    */   public static final MapCodec<TranslucentBlock> CODEC = createCodec(TranslucentBlock::new);
/*    */   
/*    */   protected MapCodec<? extends TranslucentBlock> getCodec() {
/* 11 */     return CODEC;
/*    */   }
/*    */   
/*    */   public TranslucentBlock(AbstractBlock.Settings settings) {
/* 15 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isSideInvisible(BlockState state, BlockState stateFrom, Direction direction) {
/* 20 */     return stateFrom.isOf(this) ? true : super.isSideInvisible(state, stateFrom, direction);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\TranslucentBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */