/*    */ package net.minecraft.world.dimension;
/*    */ import java.util.Optional;
/*    */ import java.util.OptionalLong;
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.util.math.intprovider.ConstantIntProvider;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*    */ 
/*    */ public class DimensionTypeRegistrar {
/*    */   public static void bootstrap(Registerable<DimensionType> dimensionTypeRegisterable) {
/* 12 */     dimensionTypeRegisterable.register(DimensionTypes.OVERWORLD, new DimensionType(
/*    */ 
/*    */           
/* 15 */           OptionalLong.empty(), true, false, false, true, 1.0D, true, false, -64, 384, 384, BlockTags.INFINIBURN_OVERWORLD, DimensionTypes.OVERWORLD_ID, 0.0F, 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 29 */           Optional.of(Integer.valueOf(192)), new DimensionType.MonsterSettings(false, true, 
/* 30 */             (IntProvider)UniformIntProvider.create(0, 7), 0)));
/*    */ 
/*    */     
/* 33 */     dimensionTypeRegisterable.register(DimensionTypes.THE_NETHER, new DimensionType(
/*    */ 
/*    */           
/* 36 */           OptionalLong.of(18000L), false, true, true, false, 8.0D, false, true, 0, 256, 128, BlockTags.INFINIBURN_NETHER, DimensionTypes.THE_NETHER_ID, 0.1F, 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 50 */           Optional.empty(), new DimensionType.MonsterSettings(true, false, 
/* 51 */             (IntProvider)ConstantIntProvider.create(7), 15)));
/*    */ 
/*    */     
/* 54 */     dimensionTypeRegisterable.register(DimensionTypes.THE_END, new DimensionType(
/*    */ 
/*    */           
/* 57 */           OptionalLong.of(6000L), false, false, false, false, 1.0D, false, false, 0, 256, 256, BlockTags.INFINIBURN_END, DimensionTypes.THE_END_ID, 0.0F, 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 71 */           Optional.empty(), new DimensionType.MonsterSettings(false, true, 
/* 72 */             (IntProvider)UniformIntProvider.create(0, 7), 0)));
/*    */ 
/*    */     
/* 75 */     dimensionTypeRegisterable.register(DimensionTypes.OVERWORLD_CAVES, new DimensionType(
/*    */ 
/*    */           
/* 78 */           OptionalLong.empty(), true, true, false, true, 1.0D, true, false, -64, 384, 384, BlockTags.INFINIBURN_OVERWORLD, DimensionTypes.OVERWORLD_ID, 0.0F, 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 92 */           Optional.of(Integer.valueOf(192)), new DimensionType.MonsterSettings(false, true, 
/* 93 */             (IntProvider)UniformIntProvider.create(0, 7), 0)));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\dimension\DimensionTypeRegistrar.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */