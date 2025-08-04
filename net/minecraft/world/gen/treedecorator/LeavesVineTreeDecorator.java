/*    */ package net.minecraft.world.gen.treedecorator;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.VineBlock;
/*    */ import net.minecraft.state.property.BooleanProperty;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class LeavesVineTreeDecorator extends TreeDecorator {
/*    */   public static final MapCodec<LeavesVineTreeDecorator> CODEC;
/*    */   
/*    */   static {
/* 13 */     CODEC = Codec.floatRange(0.0F, 1.0F).fieldOf("probability").xmap(LeavesVineTreeDecorator::new, treeDecorator -> Float.valueOf(treeDecorator.probability));
/*    */   }
/*    */   private final float probability;
/*    */   
/*    */   protected TreeDecoratorType<?> getType() {
/* 18 */     return TreeDecoratorType.LEAVE_VINE;
/*    */   }
/*    */   
/*    */   public LeavesVineTreeDecorator(float probability) {
/* 22 */     this.probability = probability;
/*    */   }
/*    */ 
/*    */   
/*    */   public void generate(TreeDecorator.Generator generator) {
/* 27 */     Random random = generator.getRandom();
/* 28 */     generator.getLeavesPositions().forEach(pos -> {
/*    */           if (random.nextFloat() < this.probability) {
/*    */             BlockPos blockPos = pos.west();
/*    */             if (generator.isAir(blockPos)) {
/*    */               placeVines(blockPos, VineBlock.EAST, generator);
/*    */             }
/*    */           } 
/*    */           if (random.nextFloat() < this.probability) {
/*    */             BlockPos blockPos = pos.east();
/*    */             if (generator.isAir(blockPos)) {
/*    */               placeVines(blockPos, VineBlock.WEST, generator);
/*    */             }
/*    */           } 
/*    */           if (random.nextFloat() < this.probability) {
/*    */             BlockPos blockPos = pos.north();
/*    */             if (generator.isAir(blockPos)) {
/*    */               placeVines(blockPos, VineBlock.SOUTH, generator);
/*    */             }
/*    */           } 
/*    */           if (random.nextFloat() < this.probability) {
/*    */             BlockPos blockPos = pos.south();
/*    */             if (generator.isAir(blockPos)) {
/*    */               placeVines(blockPos, VineBlock.NORTH, generator);
/*    */             }
/*    */           } 
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static void placeVines(BlockPos pos, BooleanProperty faceProperty, TreeDecorator.Generator generator) {
/* 63 */     generator.replaceWithVine(pos, faceProperty);
/* 64 */     int i = 4;
/*    */     
/* 66 */     for (pos = pos.down(); generator.isAir(pos) && i > 0; i--) {
/* 67 */       generator.replaceWithVine(pos, faceProperty);
/* 68 */       pos = pos.down();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\treedecorator\LeavesVineTreeDecorator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */