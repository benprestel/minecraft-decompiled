/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ 
/*    */ public class TintedGlassBlock extends TransparentBlock {
/*    */   public static final MapCodec<TintedGlassBlock> CODEC = createCodec(TintedGlassBlock::new);
/*    */   
/*    */   public MapCodec<TintedGlassBlock> getCodec() {
/* 10 */     return CODEC;
/*    */   }
/*    */   
/*    */   public TintedGlassBlock(AbstractBlock.Settings settings) {
/* 14 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isTransparent(BlockState state) {
/* 19 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getOpacity(BlockState state) {
/* 24 */     return 15;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\TintedGlassBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */