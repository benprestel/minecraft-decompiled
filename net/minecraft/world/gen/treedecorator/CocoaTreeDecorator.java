/*    */ package net.minecraft.world.gen.treedecorator;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.CocoaBlock;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class CocoaTreeDecorator extends TreeDecorator {
/*    */   public static final MapCodec<CocoaTreeDecorator> CODEC;
/*    */   
/*    */   static {
/* 15 */     CODEC = Codec.floatRange(0.0F, 1.0F).fieldOf("probability").xmap(CocoaTreeDecorator::new, decorator -> Float.valueOf(decorator.probability));
/*    */   }
/*    */   private final float probability;
/*    */   public CocoaTreeDecorator(float probability) {
/* 19 */     this.probability = probability;
/*    */   }
/*    */ 
/*    */   
/*    */   protected TreeDecoratorType<?> getType() {
/* 24 */     return TreeDecoratorType.COCOA;
/*    */   }
/*    */ 
/*    */   
/*    */   public void generate(TreeDecorator.Generator generator) {
/* 29 */     Random random = generator.getRandom();
/* 30 */     if (random.nextFloat() >= this.probability)
/* 31 */       return;  ObjectArrayList<BlockPos> objectArrayList = generator.getLogPositions();
/* 32 */     if (objectArrayList.isEmpty())
/* 33 */       return;  int i = ((BlockPos)objectArrayList.getFirst()).getY();
/* 34 */     objectArrayList.stream().filter(pos -> (pos.getY() - i <= 2)).forEach(pos -> {
/*    */           for (Direction direction : Direction.Type.HORIZONTAL) {
/*    */             if (random.nextFloat() <= 0.25F) {
/*    */               Direction direction2 = direction.getOpposite();
/*    */               BlockPos blockPos = pos.add(direction2.getOffsetX(), 0, direction2.getOffsetZ());
/*    */               if (generator.isAir(blockPos))
/*    */                 generator.replace(blockPos, (BlockState)((BlockState)Blocks.COCOA.getDefaultState().with((Property)CocoaBlock.AGE, Integer.valueOf(random.nextInt(3)))).with((Property)CocoaBlock.FACING, (Comparable)direction)); 
/*    */             } 
/*    */           } 
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\treedecorator\CocoaTreeDecorator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */