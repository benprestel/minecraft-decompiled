/*    */ package net.minecraft.world.gen.treedecorator;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.block.AbstractBlock;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.BlockBox;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*    */ 
/*    */ public class PlaceOnGroundTreeDecorator extends TreeDecorator {
/*    */   static {
/* 18 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codecs.POSITIVE_INT.fieldOf("tries").orElse(Integer.valueOf(128)).forGetter(()), (App)Codecs.NON_NEGATIVE_INT.fieldOf("radius").orElse(Integer.valueOf(2)).forGetter(()), (App)Codecs.NON_NEGATIVE_INT.fieldOf("height").orElse(Integer.valueOf(1)).forGetter(()), (App)BlockStateProvider.TYPE_CODEC.fieldOf("block_state_provider").forGetter(())).apply((Applicative)instance, PlaceOnGroundTreeDecorator::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<PlaceOnGroundTreeDecorator> CODEC;
/*    */   
/*    */   private final int tries;
/*    */   
/*    */   private final int radius;
/*    */   
/*    */   private final int height;
/*    */   private final BlockStateProvider blockStateProvider;
/*    */   
/*    */   public PlaceOnGroundTreeDecorator(int tries, int radius, int height, BlockStateProvider blockStateProvider) {
/* 32 */     this.tries = tries;
/* 33 */     this.radius = radius;
/* 34 */     this.height = height;
/* 35 */     this.blockStateProvider = blockStateProvider;
/*    */   }
/*    */ 
/*    */   
/*    */   protected TreeDecoratorType<?> getType() {
/* 40 */     return TreeDecoratorType.PLACE_ON_GROUND;
/*    */   }
/*    */ 
/*    */   
/*    */   public void generate(TreeDecorator.Generator generator) {
/* 45 */     List<BlockPos> list = TreeFeature.getLeafLitterPositions(generator);
/* 46 */     if (list.isEmpty())
/* 47 */       return;  BlockPos blockPos = (BlockPos)list.getFirst();
/* 48 */     int i = blockPos.getY();
/* 49 */     int j = blockPos.getX();
/* 50 */     int k = blockPos.getX();
/* 51 */     int l = blockPos.getZ();
/* 52 */     int m = blockPos.getZ();
/*    */     
/* 54 */     for (BlockPos blockPos2 : list) {
/* 55 */       if (blockPos2.getY() == i) {
/* 56 */         j = Math.min(j, blockPos2.getX());
/* 57 */         k = Math.max(k, blockPos2.getX());
/* 58 */         l = Math.min(l, blockPos2.getZ());
/* 59 */         m = Math.max(m, blockPos2.getZ());
/*    */       } 
/*    */     } 
/*    */     
/* 63 */     Random random = generator.getRandom();
/* 64 */     BlockBox blockBox = (new BlockBox(j, i, l, k, i, m)).expand(this.radius, this.height, this.radius);
/* 65 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*    */     
/* 67 */     for (int n = 0; n < this.tries; n++) {
/* 68 */       mutable.set(random.nextBetween(blockBox.getMinX(), blockBox.getMaxX()), random.nextBetween(blockBox.getMinY(), blockBox.getMaxY()), random.nextBetween(blockBox.getMinZ(), blockBox.getMaxZ()));
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 73 */       generate(generator, (BlockPos)mutable);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   private void generate(TreeDecorator.Generator generator, BlockPos pos) {
/* 79 */     BlockPos blockPos = pos.up();
/* 80 */     if (generator.getWorld().testBlockState(blockPos, state -> (state.isAir() || state.isOf(Blocks.VINE))) && generator
/* 81 */       .matches(pos, AbstractBlock.AbstractBlockState::isOpaqueFullCube) && generator
/* 82 */       .getWorld().getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, pos).getY() <= blockPos.getY())
/* 83 */       generator.replace(blockPos, this.blockStateProvider.get(generator.getRandom(), blockPos)); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\treedecorator\PlaceOnGroundTreeDecorator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */