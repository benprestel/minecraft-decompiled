/*    */ package net.minecraft.world.gen.treedecorator;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*    */ 
/*    */ public class AttachedToLogsTreeDecorator extends TreeDecorator {
/*    */   static {
/* 16 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.floatRange(0.0F, 1.0F).fieldOf("probability").forGetter(()), (App)BlockStateProvider.TYPE_CODEC.fieldOf("block_provider").forGetter(()), (App)Codecs.nonEmptyList(Direction.CODEC.listOf()).fieldOf("directions").forGetter(())).apply((Applicative)instance, AttachedToLogsTreeDecorator::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<AttachedToLogsTreeDecorator> CODEC;
/*    */   
/*    */   private final float probability;
/*    */   
/*    */   private final BlockStateProvider blockProvider;
/*    */   private final List<Direction> directions;
/*    */   
/*    */   public AttachedToLogsTreeDecorator(float probability, BlockStateProvider blockProvider, List<Direction> directions) {
/* 28 */     this.probability = probability;
/* 29 */     this.blockProvider = blockProvider;
/* 30 */     this.directions = directions;
/*    */   }
/*    */ 
/*    */   
/*    */   public void generate(TreeDecorator.Generator generator) {
/* 35 */     Random random = generator.getRandom();
/*    */     
/* 37 */     for (BlockPos blockPos : Util.copyShuffled(generator.getLogPositions(), random)) {
/* 38 */       Direction direction = (Direction)Util.getRandom(this.directions, random);
/* 39 */       BlockPos blockPos2 = blockPos.offset(direction);
/* 40 */       if (random.nextFloat() <= this.probability && generator.isAir(blockPos2)) {
/* 41 */         generator.replace(blockPos2, this.blockProvider.get(random, blockPos2));
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected TreeDecoratorType<?> getType() {
/* 48 */     return TreeDecoratorType.ATTACHED_TO_LOGS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\treedecorator\AttachedToLogsTreeDecorator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */