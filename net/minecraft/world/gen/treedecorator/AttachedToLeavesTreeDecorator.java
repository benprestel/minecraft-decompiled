/*    */ package net.minecraft.world.gen.treedecorator;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function6;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*    */ 
/*    */ public class AttachedToLeavesTreeDecorator extends TreeDecorator {
/*    */   static {
/* 18 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.floatRange(0.0F, 1.0F).fieldOf("probability").forGetter(()), (App)Codec.intRange(0, 16).fieldOf("exclusion_radius_xz").forGetter(()), (App)Codec.intRange(0, 16).fieldOf("exclusion_radius_y").forGetter(()), (App)BlockStateProvider.TYPE_CODEC.fieldOf("block_provider").forGetter(()), (App)Codec.intRange(1, 16).fieldOf("required_empty_blocks").forGetter(()), (App)Codecs.nonEmptyList(Direction.CODEC.listOf()).fieldOf("directions").forGetter(())).apply((Applicative)instance, AttachedToLeavesTreeDecorator::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<AttachedToLeavesTreeDecorator> CODEC;
/*    */   
/*    */   protected final float probability;
/*    */   
/*    */   protected final int exclusionRadiusXZ;
/*    */   
/*    */   protected final int exclusionRadiusY;
/*    */   
/*    */   protected final BlockStateProvider blockProvider;
/*    */   
/*    */   protected final int requiredEmptyBlocks;
/*    */   
/*    */   protected final List<Direction> directions;
/*    */ 
/*    */   
/*    */   public AttachedToLeavesTreeDecorator(float probability, int exclusionRadiusXZ, int exclusionRadiusY, BlockStateProvider blockProvider, int requiredEmptyBlocks, List<Direction> directions) {
/* 38 */     this.probability = probability;
/* 39 */     this.exclusionRadiusXZ = exclusionRadiusXZ;
/* 40 */     this.exclusionRadiusY = exclusionRadiusY;
/* 41 */     this.blockProvider = blockProvider;
/* 42 */     this.requiredEmptyBlocks = requiredEmptyBlocks;
/* 43 */     this.directions = directions;
/*    */   }
/*    */ 
/*    */   
/*    */   public void generate(TreeDecorator.Generator generator) {
/* 48 */     Set<BlockPos> set = new HashSet<>();
/* 49 */     Random random = generator.getRandom();
/*    */     
/* 51 */     for (BlockPos blockPos : Util.copyShuffled(generator.getLeavesPositions(), random)) {
/* 52 */       Direction direction = (Direction)Util.getRandom(this.directions, random);
/* 53 */       BlockPos blockPos2 = blockPos.offset(direction);
/* 54 */       if (!set.contains(blockPos2) && random.nextFloat() < this.probability && meetsRequiredEmptyBlocks(generator, blockPos, direction)) {
/* 55 */         BlockPos blockPos3 = blockPos2.add(-this.exclusionRadiusXZ, -this.exclusionRadiusY, -this.exclusionRadiusXZ);
/* 56 */         BlockPos blockPos4 = blockPos2.add(this.exclusionRadiusXZ, this.exclusionRadiusY, this.exclusionRadiusXZ);
/*    */         
/* 58 */         for (BlockPos blockPos5 : BlockPos.iterate(blockPos3, blockPos4)) {
/* 59 */           set.add(blockPos5.toImmutable());
/*    */         }
/*    */         
/* 62 */         generator.replace(blockPos2, this.blockProvider.get(random, blockPos2));
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   private boolean meetsRequiredEmptyBlocks(TreeDecorator.Generator generator, BlockPos pos, Direction direction) {
/* 68 */     for (int i = 1; i <= this.requiredEmptyBlocks; i++) {
/* 69 */       BlockPos blockPos = pos.offset(direction, i);
/* 70 */       if (!generator.isAir(blockPos)) {
/* 71 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 75 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   protected TreeDecoratorType<?> getType() {
/* 80 */     return TreeDecoratorType.ATTACHED_TO_LEAVES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\treedecorator\AttachedToLeavesTreeDecorator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */