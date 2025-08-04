/*    */ package net.minecraft.world.gen.treedecorator;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.gen.feature.Feature;
/*    */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*    */ 
/*    */ public class AlterGroundTreeDecorator extends TreeDecorator {
/*    */   public static final MapCodec<AlterGroundTreeDecorator> CODEC;
/*    */   
/*    */   static {
/* 13 */     CODEC = BlockStateProvider.TYPE_CODEC.fieldOf("provider").xmap(AlterGroundTreeDecorator::new, decorator -> decorator.provider);
/*    */   }
/*    */   private final BlockStateProvider provider;
/*    */   public AlterGroundTreeDecorator(BlockStateProvider provider) {
/* 17 */     this.provider = provider;
/*    */   }
/*    */ 
/*    */   
/*    */   protected TreeDecoratorType<?> getType() {
/* 22 */     return TreeDecoratorType.ALTER_GROUND;
/*    */   }
/*    */ 
/*    */   
/*    */   public void generate(TreeDecorator.Generator generator) {
/* 27 */     List<BlockPos> list = TreeFeature.getLeafLitterPositions(generator);
/* 28 */     if (list.isEmpty())
/* 29 */       return;  int i = ((BlockPos)list.get(0)).getY();
/* 30 */     list.stream().filter(pos -> (pos.getY() == i)).forEach(pos -> {
/*    */           setArea(generator, pos.west().north());
/*    */           setArea(generator, pos.east(2).north());
/*    */           setArea(generator, pos.west().south(2));
/*    */           setArea(generator, pos.east(2).south(2));
/*    */           for (int i = 0; i < 5; i++) {
/*    */             int j = generator.getRandom().nextInt(64);
/*    */             int k = j % 8;
/*    */             int l = j / 8;
/*    */             if (k == 0 || k == 7 || l == 0 || l == 7) {
/*    */               setArea(generator, pos.add(-3 + k, 0, -3 + l));
/*    */             }
/*    */           } 
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private void setArea(TreeDecorator.Generator generator, BlockPos origin) {
/* 49 */     for (int i = -2; i <= 2; i++) {
/* 50 */       for (int j = -2; j <= 2; j++) {
/* 51 */         if (Math.abs(i) != 2 || Math.abs(j) != 2) {
/* 52 */           setColumn(generator, origin.add(i, 0, j));
/*    */         }
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   private void setColumn(TreeDecorator.Generator generator, BlockPos origin) {
/* 59 */     for (int i = 2; i >= -3; i--) {
/* 60 */       BlockPos blockPos = origin.up(i);
/* 61 */       if (Feature.isSoil(generator.getWorld(), blockPos)) {
/* 62 */         generator.replace(blockPos, this.provider.get(generator.getRandom(), origin));
/*    */         
/*    */         break;
/*    */       } 
/* 66 */       if (!generator.isAir(blockPos) && i < 0)
/*    */         break; 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\treedecorator\AlterGroundTreeDecorator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */