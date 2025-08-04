/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.BlockView;
/*    */ 
/*    */ public class RedstoneBlock extends Block {
/*    */   public static final MapCodec<RedstoneBlock> CODEC = createCodec(RedstoneBlock::new);
/*    */   
/*    */   public MapCodec<RedstoneBlock> getCodec() {
/* 13 */     return CODEC;
/*    */   }
/*    */   
/*    */   public RedstoneBlock(AbstractBlock.Settings settings) {
/* 17 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean emitsRedstonePower(BlockState state) {
/* 22 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 27 */     return 15;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\RedstoneBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */