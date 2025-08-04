/*    */ package net.minecraft.world;
/*    */ 
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.biome.ColorResolver;
/*    */ import net.minecraft.world.chunk.light.LightingProvider;
/*    */ 
/*    */ public interface BlockRenderView extends BlockView {
/*    */   float getBrightness(Direction paramDirection, boolean paramBoolean);
/*    */   
/*    */   LightingProvider getLightingProvider();
/*    */   
/*    */   int getColor(BlockPos paramBlockPos, ColorResolver paramColorResolver);
/*    */   
/*    */   default int getLightLevel(LightType type, BlockPos pos) {
/* 16 */     return getLightingProvider().get(type).getLightLevel(pos);
/*    */   }
/*    */   
/*    */   default int getBaseLightLevel(BlockPos pos, int ambientDarkness) {
/* 20 */     return getLightingProvider().getLight(pos, ambientDarkness);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   default boolean isSkyVisible(BlockPos pos) {
/* 32 */     return (getLightLevel(LightType.SKY, pos) >= 15);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\BlockRenderView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */