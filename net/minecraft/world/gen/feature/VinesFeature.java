/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.VineBlock;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class VinesFeature extends Feature<DefaultFeatureConfig> {
/*    */   public VinesFeature(Codec<DefaultFeatureConfig> codec) {
/* 14 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
/* 19 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 20 */     BlockPos blockPos = context.getOrigin();
/* 21 */     context.getConfig();
/* 22 */     if (!structureWorldAccess.isAir(blockPos)) {
/* 23 */       return false;
/*    */     }
/* 25 */     for (Direction direction : Direction.values()) {
/* 26 */       if (direction != Direction.DOWN && VineBlock.shouldConnectTo((BlockView)structureWorldAccess, blockPos.offset(direction), direction)) {
/* 27 */         structureWorldAccess.setBlockState(blockPos, (BlockState)Blocks.VINE.getDefaultState().with((Property)VineBlock.getFacingProperty(direction), Boolean.valueOf(true)), 2);
/* 28 */         return true;
/*    */       } 
/*    */     } 
/*    */     
/* 32 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\VinesFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */