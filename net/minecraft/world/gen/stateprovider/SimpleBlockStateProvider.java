/*    */ package net.minecraft.world.gen.stateprovider;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class SimpleBlockStateProvider extends BlockStateProvider {
/*    */   public static final MapCodec<SimpleBlockStateProvider> CODEC;
/*    */   
/*    */   static {
/* 11 */     CODEC = BlockState.CODEC.fieldOf("state").xmap(SimpleBlockStateProvider::new, simpleBlockStateProvider -> simpleBlockStateProvider.state);
/*    */   }
/*    */   private final BlockState state;
/*    */   protected SimpleBlockStateProvider(BlockState state) {
/* 15 */     this.state = state;
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockStateProviderType<?> getType() {
/* 20 */     return BlockStateProviderType.SIMPLE_STATE_PROVIDER;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState get(Random random, BlockPos pos) {
/* 25 */     return this.state;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\stateprovider\SimpleBlockStateProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */