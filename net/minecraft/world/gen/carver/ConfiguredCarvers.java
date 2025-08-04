/*    */ package net.minecraft.world.gen.carver;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.math.floatprovider.ConstantFloatProvider;
/*    */ import net.minecraft.util.math.floatprovider.FloatProvider;
/*    */ import net.minecraft.util.math.floatprovider.TrapezoidFloatProvider;
/*    */ import net.minecraft.util.math.floatprovider.UniformFloatProvider;
/*    */ import net.minecraft.world.gen.YOffset;
/*    */ import net.minecraft.world.gen.heightprovider.HeightProvider;
/*    */ import net.minecraft.world.gen.heightprovider.UniformHeightProvider;
/*    */ 
/*    */ public class ConfiguredCarvers {
/*    */   public static final RegistryKey<ConfiguredCarver<?>> CAVE = register("cave");
/*    */   public static final RegistryKey<ConfiguredCarver<?>> CAVE_EXTRA_UNDERGROUND = register("cave_extra_underground");
/*    */   
/*    */   private static RegistryKey<ConfiguredCarver<?>> register(String id) {
/* 24 */     return RegistryKey.of(RegistryKeys.CONFIGURED_CARVER, Identifier.ofVanilla(id));
/*    */   }
/*    */   public static final RegistryKey<ConfiguredCarver<?>> CANYON = register("canyon"); public static final RegistryKey<ConfiguredCarver<?>> NETHER_CAVE = register("nether_cave");
/*    */   public static void bootstrap(Registerable<ConfiguredCarver<?>> carverRegisterable) {
/* 28 */     RegistryEntryLookup<Block> registryEntryLookup = carverRegisterable.getRegistryLookup(RegistryKeys.BLOCK);
/*    */ 
/*    */ 
/*    */     
/* 32 */     carverRegisterable.register(CAVE, Carver.CAVE.configure(new CaveCarverConfig(0.15F, 
/*    */ 
/*    */             
/* 35 */             (HeightProvider)UniformHeightProvider.create(YOffset.aboveBottom(8), YOffset.fixed(180)), 
/* 36 */             (FloatProvider)UniformFloatProvider.create(0.1F, 0.9F), 
/* 37 */             YOffset.aboveBottom(8), 
/* 38 */             CarverDebugConfig.create(false, Blocks.CRIMSON_BUTTON.getDefaultState()), (RegistryEntryList<Block>)registryEntryLookup
/* 39 */             .getOrThrow(BlockTags.OVERWORLD_CARVER_REPLACEABLES), 
/* 40 */             (FloatProvider)UniformFloatProvider.create(0.7F, 1.4F), 
/* 41 */             (FloatProvider)UniformFloatProvider.create(0.8F, 1.3F), 
/* 42 */             (FloatProvider)UniformFloatProvider.create(-1.0F, -0.4F))));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 49 */     carverRegisterable.register(CAVE_EXTRA_UNDERGROUND, Carver.CAVE.configure(new CaveCarverConfig(0.07F, 
/*    */ 
/*    */             
/* 52 */             (HeightProvider)UniformHeightProvider.create(YOffset.aboveBottom(8), YOffset.fixed(47)), 
/* 53 */             (FloatProvider)UniformFloatProvider.create(0.1F, 0.9F), 
/* 54 */             YOffset.aboveBottom(8), 
/* 55 */             CarverDebugConfig.create(false, Blocks.OAK_BUTTON.getDefaultState()), (RegistryEntryList<Block>)registryEntryLookup
/* 56 */             .getOrThrow(BlockTags.OVERWORLD_CARVER_REPLACEABLES), 
/* 57 */             (FloatProvider)UniformFloatProvider.create(0.7F, 1.4F), 
/* 58 */             (FloatProvider)UniformFloatProvider.create(0.8F, 1.3F), 
/* 59 */             (FloatProvider)UniformFloatProvider.create(-1.0F, -0.4F))));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 66 */     carverRegisterable.register(CANYON, Carver.RAVINE.configure(new RavineCarverConfig(0.01F, 
/*    */ 
/*    */             
/* 69 */             (HeightProvider)UniformHeightProvider.create(YOffset.fixed(10), YOffset.fixed(67)), 
/* 70 */             (FloatProvider)ConstantFloatProvider.create(3.0F), 
/* 71 */             YOffset.aboveBottom(8), 
/* 72 */             CarverDebugConfig.create(false, Blocks.WARPED_BUTTON.getDefaultState()), (RegistryEntryList<Block>)registryEntryLookup
/* 73 */             .getOrThrow(BlockTags.OVERWORLD_CARVER_REPLACEABLES), 
/* 74 */             (FloatProvider)UniformFloatProvider.create(-0.125F, 0.125F), new RavineCarverConfig.Shape(
/*    */               
/* 76 */               (FloatProvider)UniformFloatProvider.create(0.75F, 1.0F), (FloatProvider)TrapezoidFloatProvider.create(0.0F, 6.0F, 2.0F), 3, (FloatProvider)UniformFloatProvider.create(0.75F, 1.0F), 1.0F, 0.0F))));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 84 */     carverRegisterable.register(NETHER_CAVE, Carver.NETHER_CAVE.configure(new CaveCarverConfig(0.2F, 
/*    */ 
/*    */             
/* 87 */             (HeightProvider)UniformHeightProvider.create(YOffset.fixed(0), YOffset.belowTop(1)), 
/* 88 */             (FloatProvider)ConstantFloatProvider.create(0.5F), 
/* 89 */             YOffset.aboveBottom(10), (RegistryEntryList<Block>)registryEntryLookup
/* 90 */             .getOrThrow(BlockTags.NETHER_CARVER_REPLACEABLES), 
/* 91 */             (FloatProvider)ConstantFloatProvider.create(1.0F), 
/* 92 */             (FloatProvider)ConstantFloatProvider.create(1.0F), 
/* 93 */             (FloatProvider)ConstantFloatProvider.create(-0.7F))));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\carver\ConfiguredCarvers.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */