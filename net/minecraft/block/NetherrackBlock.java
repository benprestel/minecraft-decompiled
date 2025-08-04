/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class NetherrackBlock extends Block implements Fertilizable {
/*    */   public static final MapCodec<NetherrackBlock> CODEC = createCodec(NetherrackBlock::new);
/*    */   
/*    */   public MapCodec<NetherrackBlock> getCodec() {
/* 16 */     return CODEC;
/*    */   }
/*    */   
/*    */   public NetherrackBlock(AbstractBlock.Settings settings) {
/* 20 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 25 */     if (!world.getBlockState(pos.up()).isTransparent()) {
/* 26 */       return false;
/*    */     }
/* 28 */     for (BlockPos blockPos : BlockPos.iterate(pos.add(-1, -1, -1), pos.add(1, 1, 1))) {
/* 29 */       if (world.getBlockState(blockPos).isIn(BlockTags.NYLIUM)) {
/* 30 */         return true;
/*    */       }
/*    */     } 
/*    */     
/* 34 */     return false;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 40 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 45 */     boolean bl = false;
/* 46 */     boolean bl2 = false;
/*    */     
/* 48 */     for (BlockPos blockPos : BlockPos.iterate(pos.add(-1, -1, -1), pos.add(1, 1, 1))) {
/* 49 */       BlockState blockState = world.getBlockState(blockPos);
/* 50 */       if (blockState.isOf(Blocks.WARPED_NYLIUM)) {
/* 51 */         bl2 = true;
/*    */       }
/*    */       
/* 54 */       if (blockState.isOf(Blocks.CRIMSON_NYLIUM)) {
/* 55 */         bl = true;
/*    */       }
/*    */       
/* 58 */       if (bl2 && bl) {
/*    */         break;
/*    */       }
/*    */     } 
/*    */     
/* 63 */     if (bl2 && bl) {
/* 64 */       world.setBlockState(pos, random.nextBoolean() ? Blocks.WARPED_NYLIUM.getDefaultState() : Blocks.CRIMSON_NYLIUM.getDefaultState(), 3);
/* 65 */     } else if (bl2) {
/* 66 */       world.setBlockState(pos, Blocks.WARPED_NYLIUM.getDefaultState(), 3);
/* 67 */     } else if (bl) {
/* 68 */       world.setBlockState(pos, Blocks.CRIMSON_NYLIUM.getDefaultState(), 3);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Fertilizable.FertilizableType getFertilizableType() {
/* 74 */     return Fertilizable.FertilizableType.NEIGHBOR_SPREADER;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\NetherrackBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */