/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ import net.minecraft.world.gen.feature.ConfiguredFeature;
/*    */ import net.minecraft.world.gen.feature.PlacedFeature;
/*    */ import net.minecraft.world.gen.feature.RandomPatchFeatureConfig;
/*    */ import net.minecraft.world.gen.feature.VegetationPlacedFeatures;
/*    */ 
/*    */ public class GrassBlock extends SpreadableBlock implements Fertilizable {
/*    */   public MapCodec<GrassBlock> getCodec() {
/* 23 */     return CODEC;
/*    */   }
/*    */   public static final MapCodec<GrassBlock> CODEC = createCodec(GrassBlock::new);
/*    */   public GrassBlock(AbstractBlock.Settings settings) {
/* 27 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 32 */     return world.getBlockState(pos.up()).isAir();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 37 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 42 */     BlockPos blockPos = pos.up();
/* 43 */     BlockState blockState = Blocks.SHORT_GRASS.getDefaultState();
/* 44 */     Optional<RegistryEntry.Reference<PlacedFeature>> optional = world.getRegistryManager().getOrThrow(RegistryKeys.PLACED_FEATURE).getOptional(VegetationPlacedFeatures.GRASS_BONEMEAL);
/*    */ 
/*    */     
/*    */     int i;
/*    */     
/* 49 */     label34: for (i = 0; i < 128; i++) {
/* 50 */       RegistryEntry<PlacedFeature> registryEntry; BlockPos blockPos2 = blockPos;
/*    */       
/* 52 */       for (int j = 0; j < i / 16; ) {
/* 53 */         blockPos2 = blockPos2.add(random.nextInt(3) - 1, (random.nextInt(3) - 1) * random.nextInt(3) / 2, random.nextInt(3) - 1);
/* 54 */         if (world.getBlockState(blockPos2.down()).isOf(this)) { if (world.getBlockState(blockPos2).isFullCube((BlockView)world, blockPos2))
/*    */             continue label34;  j++; }
/*    */         
/*    */         continue label34;
/*    */       } 
/* 59 */       BlockState blockState2 = world.getBlockState(blockPos2);
/* 60 */       if (blockState2.isOf(blockState.getBlock()) && random.nextInt(10) == 0) {
/* 61 */         Fertilizable fertilizable = (Fertilizable)blockState.getBlock();
/* 62 */         if (fertilizable.isFertilizable((WorldView)world, blockPos2, blockState2)) {
/* 63 */           fertilizable.grow(world, random, blockPos2, blockState2);
/*    */         }
/*    */       } 
/*    */       
/* 67 */       if (!blockState2.isAir())
/*    */         continue; 
/* 69 */       if (random.nextInt(8) == 0) {
/* 70 */         List<ConfiguredFeature<?, ?>> list = ((Biome)world.getBiome(blockPos2).value()).getGenerationSettings().getFlowerFeatures();
/* 71 */         if (list.isEmpty()) {
/*    */           continue;
/*    */         }
/*    */         
/* 75 */         int k = random.nextInt(list.size());
/* 76 */         registryEntry = ((RandomPatchFeatureConfig)((ConfiguredFeature)list.get(k)).config()).feature();
/*    */       }
/* 78 */       else if (optional.isPresent()) {
/*    */ 
/*    */ 
/*    */         
/* 82 */         registryEntry = (RegistryEntry<PlacedFeature>)optional.get();
/*    */       } else {
/*    */         continue;
/* 85 */       }  ((PlacedFeature)registryEntry.value()).generateUnregistered((StructureWorldAccess)world, world.getChunkManager().getChunkGenerator(), random, blockPos2);
/*    */       continue;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Fertilizable.FertilizableType getFertilizableType() {
/* 92 */     return Fertilizable.FertilizableType.NEIGHBOR_SPREADER;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\GrassBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */