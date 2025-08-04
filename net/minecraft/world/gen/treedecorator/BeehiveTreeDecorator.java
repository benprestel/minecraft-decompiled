/*    */ package net.minecraft.world.gen.treedecorator;
/*    */ import com.mojang.serialization.Codec;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.entity.BeehiveBlockEntity;
/*    */ import net.minecraft.block.entity.BlockEntityType;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class BeehiveTreeDecorator extends TreeDecorator {
/*    */   public static final MapCodec<BeehiveTreeDecorator> CODEC;
/* 21 */   private static final Direction BEE_NEST_FACE = Direction.SOUTH; private static final Direction[] GENERATE_DIRECTIONS; static { CODEC = Codec.floatRange(0.0F, 1.0F).fieldOf("probability").xmap(BeehiveTreeDecorator::new, decorator -> Float.valueOf(decorator.probability)); }
/*    */   
/*    */   private final float probability;
/*    */   static {
/* 25 */     GENERATE_DIRECTIONS = (Direction[])Direction.Type.HORIZONTAL.stream().filter(direction -> (direction != BEE_NEST_FACE.getOpposite())).toArray(i -> new Direction[i]);
/*    */   }
/*    */ 
/*    */   
/*    */   public BeehiveTreeDecorator(float probability) {
/* 30 */     this.probability = probability;
/*    */   }
/*    */ 
/*    */   
/*    */   protected TreeDecoratorType<?> getType() {
/* 35 */     return TreeDecoratorType.BEEHIVE;
/*    */   }
/*    */ 
/*    */   
/*    */   public void generate(TreeDecorator.Generator generator) {
/* 40 */     ObjectArrayList<BlockPos> objectArrayList1 = generator.getLeavesPositions();
/* 41 */     ObjectArrayList<BlockPos> objectArrayList2 = generator.getLogPositions();
/* 42 */     if (objectArrayList2.isEmpty())
/* 43 */       return;  Random random = generator.getRandom();
/* 44 */     if (random.nextFloat() >= this.probability)
/* 45 */       return;  int i = !objectArrayList1.isEmpty() ? Math.max(((BlockPos)objectArrayList1.getFirst()).getY() - 1, ((BlockPos)objectArrayList2.getFirst()).getY() + 1) : Math.min(((BlockPos)objectArrayList2.getFirst()).getY() + 1 + random.nextInt(3), ((BlockPos)objectArrayList2.getLast()).getY());
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 51 */     List<BlockPos> list3 = (List<BlockPos>)objectArrayList2.stream().filter(pos -> (pos.getY() == i)).flatMap(pos -> { Objects.requireNonNull(pos); return Stream.<Direction>of(GENERATE_DIRECTIONS).map(pos::offset); }).collect(Collectors.toList());
/* 52 */     if (list3.isEmpty())
/* 53 */       return;  Util.shuffle(list3, random);
/* 54 */     Optional<BlockPos> optional = list3.stream().filter(pos -> (generator.isAir(pos) && generator.isAir(pos.offset(BEE_NEST_FACE)))).findFirst();
/* 55 */     if (optional.isEmpty())
/* 56 */       return;  generator.replace(optional.get(), (BlockState)Blocks.BEE_NEST.getDefaultState().with((Property)BeehiveBlock.FACING, (Comparable)BEE_NEST_FACE));
/* 57 */     generator.getWorld().getBlockEntity(optional.get(), BlockEntityType.BEEHIVE).ifPresent(blockEntity -> {
/*    */           int i = 2 + random.nextInt(2);
/*    */           for (int j = 0; j < i; j++)
/*    */             blockEntity.addBee(BeehiveBlockEntity.BeeData.create(random.nextInt(599))); 
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\treedecorator\BeehiveTreeDecorator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */