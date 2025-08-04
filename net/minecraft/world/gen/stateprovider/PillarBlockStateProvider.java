/*    */ package net.minecraft.world.gen.stateprovider;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.AbstractBlock;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class PillarBlockStateProvider extends BlockStateProvider {
/*    */   public static final MapCodec<PillarBlockStateProvider> CODEC;
/*    */   
/*    */   static {
/* 16 */     CODEC = BlockState.CODEC.fieldOf("state").xmap(AbstractBlock.AbstractBlockState::getBlock, Block::getDefaultState).xmap(PillarBlockStateProvider::new, provider -> provider.block);
/*    */   }
/*    */   private final Block block;
/*    */   public PillarBlockStateProvider(Block block) {
/* 20 */     this.block = block;
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockStateProviderType<?> getType() {
/* 25 */     return BlockStateProviderType.ROTATED_BLOCK_PROVIDER;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState get(Random random, BlockPos pos) {
/* 30 */     Direction.Axis axis = Direction.Axis.pickRandomAxis(random);
/* 31 */     return (BlockState)this.block.getDefaultState().withIfExists((Property)PillarBlock.AXIS, (Comparable)axis);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\stateprovider\PillarBlockStateProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */