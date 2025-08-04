/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.chunk.light.ChunkLightProvider;
/*    */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*    */ import net.minecraft.world.gen.feature.ConfiguredFeature;
/*    */ import net.minecraft.world.gen.feature.NetherConfiguredFeatures;
/*    */ 
/*    */ public class NyliumBlock extends Block implements Fertilizable {
/*    */   public MapCodec<NyliumBlock> getCodec() {
/* 23 */     return CODEC;
/*    */   }
/*    */   public static final MapCodec<NyliumBlock> CODEC = createCodec(NyliumBlock::new);
/*    */   public NyliumBlock(AbstractBlock.Settings settings) {
/* 27 */     super(settings);
/*    */   }
/*    */   
/*    */   private static boolean stayAlive(BlockState state, WorldView world, BlockPos pos) {
/* 31 */     BlockPos blockPos = pos.up();
/* 32 */     BlockState blockState = world.getBlockState(blockPos);
/* 33 */     int i = ChunkLightProvider.getRealisticOpacity(state, blockState, Direction.UP, blockState.getOpacity());
/* 34 */     return (i < 15);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 39 */     if (!stayAlive(state, (WorldView)world, pos)) {
/* 40 */       world.setBlockState(pos, Blocks.NETHERRACK.getDefaultState());
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 46 */     return world.getBlockState(pos.up()).isAir();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 51 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 56 */     BlockState blockState = world.getBlockState(pos);
/* 57 */     BlockPos blockPos = pos.up();
/* 58 */     ChunkGenerator chunkGenerator = world.getChunkManager().getChunkGenerator();
/* 59 */     Registry<ConfiguredFeature<?, ?>> registry = world.getRegistryManager().getOrThrow(RegistryKeys.CONFIGURED_FEATURE);
/* 60 */     if (blockState.isOf(Blocks.CRIMSON_NYLIUM)) {
/* 61 */       generate(registry, NetherConfiguredFeatures.CRIMSON_FOREST_VEGETATION_BONEMEAL, world, chunkGenerator, random, blockPos);
/* 62 */     } else if (blockState.isOf(Blocks.WARPED_NYLIUM)) {
/* 63 */       generate(registry, NetherConfiguredFeatures.WARPED_FOREST_VEGETATION_BONEMEAL, world, chunkGenerator, random, blockPos);
/* 64 */       generate(registry, NetherConfiguredFeatures.NETHER_SPROUTS_BONEMEAL, world, chunkGenerator, random, blockPos);
/* 65 */       if (random.nextInt(8) == 0) {
/* 66 */         generate(registry, NetherConfiguredFeatures.TWISTING_VINES_BONEMEAL, world, chunkGenerator, random, blockPos);
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private void generate(Registry<ConfiguredFeature<?, ?>> registry, RegistryKey<ConfiguredFeature<?, ?>> key, ServerWorld world, ChunkGenerator chunkGenerator, Random random, BlockPos pos) {
/* 79 */     registry.getOptional(key).ifPresent(entry -> ((ConfiguredFeature)entry.value()).generate((StructureWorldAccess)serverWorld, chunkGenerator, random, blockPos));
/*    */   }
/*    */ 
/*    */   
/*    */   public Fertilizable.FertilizableType getFertilizableType() {
/* 84 */     return Fertilizable.FertilizableType.NEIGHBOR_SPREADER;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\NyliumBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */