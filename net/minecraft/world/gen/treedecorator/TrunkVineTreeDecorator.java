/*    */ package net.minecraft.world.gen.treedecorator;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.block.VineBlock;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class TrunkVineTreeDecorator
/*    */   extends TreeDecorator {
/* 10 */   public static final MapCodec<TrunkVineTreeDecorator> CODEC = MapCodec.unit(() -> INSTANCE); public static final TrunkVineTreeDecorator INSTANCE = new TrunkVineTreeDecorator();
/*    */ 
/*    */ 
/*    */   
/*    */   protected TreeDecoratorType<?> getType() {
/* 15 */     return TreeDecoratorType.TRUNK_VINE;
/*    */   }
/*    */ 
/*    */   
/*    */   public void generate(TreeDecorator.Generator generator) {
/* 20 */     Random random = generator.getRandom();
/* 21 */     generator.getLogPositions().forEach(pos -> {
/*    */           if (random.nextInt(3) > 0) {
/*    */             BlockPos blockPos = pos.west();
/*    */             if (generator.isAir(blockPos))
/*    */               generator.replaceWithVine(blockPos, VineBlock.EAST); 
/*    */           } 
/*    */           if (random.nextInt(3) > 0) {
/*    */             BlockPos blockPos = pos.east();
/*    */             if (generator.isAir(blockPos))
/*    */               generator.replaceWithVine(blockPos, VineBlock.WEST); 
/*    */           } 
/*    */           if (random.nextInt(3) > 0) {
/*    */             BlockPos blockPos = pos.north();
/*    */             if (generator.isAir(blockPos))
/*    */               generator.replaceWithVine(blockPos, VineBlock.SOUTH); 
/*    */           } 
/*    */           if (random.nextInt(3) > 0) {
/*    */             BlockPos blockPos = pos.south();
/*    */             if (generator.isAir(blockPos))
/*    */               generator.replaceWithVine(blockPos, VineBlock.NORTH); 
/*    */           } 
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\treedecorator\TrunkVineTreeDecorator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */