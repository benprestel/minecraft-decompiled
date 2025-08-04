/*    */ package net.minecraft.world.gen.treedecorator;
/*    */ import com.mojang.serialization.Codec;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.CreakingHeartBlock;
/*    */ import net.minecraft.block.enums.CreakingHeartState;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class CreakingHeartTreeDecorator extends TreeDecorator {
/*    */   public static final MapCodec<CreakingHeartTreeDecorator> CODEC;
/*    */   
/*    */   static {
/* 20 */     CODEC = Codec.floatRange(0.0F, 1.0F).fieldOf("probability").xmap(CreakingHeartTreeDecorator::new, treeDecorator -> Float.valueOf(treeDecorator.probability));
/*    */   }
/*    */   private final float probability;
/*    */   public CreakingHeartTreeDecorator(float probability) {
/* 24 */     this.probability = probability;
/*    */   }
/*    */ 
/*    */   
/*    */   protected TreeDecoratorType<?> getType() {
/* 29 */     return TreeDecoratorType.CREAKING_HEART;
/*    */   }
/*    */ 
/*    */   
/*    */   public void generate(TreeDecorator.Generator generator) {
/* 34 */     Random random = generator.getRandom();
/* 35 */     ObjectArrayList<BlockPos> objectArrayList = generator.getLogPositions();
/* 36 */     if (objectArrayList.isEmpty())
/* 37 */       return;  if (random.nextFloat() >= this.probability)
/* 38 */       return;  List<BlockPos> list2 = new ArrayList<>((Collection<? extends BlockPos>)objectArrayList);
/* 39 */     Util.shuffle(list2, random);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 48 */     Optional<BlockPos> optional = list2.stream().filter(pos -> { for (Direction direction : Direction.values()) { if (!generator.matches(pos.offset(direction), ())) return false;  }  return true; }).findFirst();
/* 49 */     if (optional.isEmpty())
/* 50 */       return;  generator.replace(optional.get(), (BlockState)((BlockState)Blocks.CREAKING_HEART.getDefaultState().with((Property)CreakingHeartBlock.ACTIVE, (Comparable)CreakingHeartState.DORMANT)).with((Property)CreakingHeartBlock.NATURAL, Boolean.valueOf(true)));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\treedecorator\CreakingHeartTreeDecorator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */