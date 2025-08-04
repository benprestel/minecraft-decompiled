/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.gen.feature.ConfiguredFeature;
/*    */ 
/*    */ public class FungusBlock extends PlantBlock implements Fertilizable {
/*    */   public static final MapCodec<FungusBlock> CODEC;
/* 22 */   private static final VoxelShape SHAPE = Block.createColumnShape(8.0D, 0.0D, 9.0D); private static final double GROW_CHANCE = 0.4D; private final Block nylium; private final RegistryKey<ConfiguredFeature<?, ?>> featureKey; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryKey.createCodec(RegistryKeys.CONFIGURED_FEATURE).fieldOf("feature").forGetter(()), (App)Registries.BLOCK.getCodec().fieldOf("grows_on").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, FungusBlock::new)); }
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
/*    */   public MapCodec<FungusBlock> getCodec() {
/* 36 */     return CODEC;
/*    */   }
/*    */   
/*    */   public FungusBlock(RegistryKey<ConfiguredFeature<?, ?>> featureKey, Block nylium, AbstractBlock.Settings settings) {
/* 40 */     super(settings);
/* 41 */     this.featureKey = featureKey;
/* 42 */     this.nylium = nylium;
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 47 */     return SHAPE;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
/* 52 */     return (floor.isIn(BlockTags.NYLIUM) || floor.isOf(Blocks.MYCELIUM) || floor.isOf(Blocks.SOUL_SOIL) || super.canPlantOnTop(floor, world, pos));
/*    */   }
/*    */   
/*    */   private Optional<? extends RegistryEntry<ConfiguredFeature<?, ?>>> getFeatureEntry(WorldView world) {
/* 56 */     return world.getRegistryManager().getOrThrow(RegistryKeys.CONFIGURED_FEATURE).getOptional(this.featureKey);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 61 */     BlockState blockState = world.getBlockState(pos.down());
/* 62 */     return blockState.isOf(this.nylium);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 67 */     return (random.nextFloat() < 0.4D);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 73 */     getFeatureEntry((WorldView)world).ifPresent(featureEntry -> ((ConfiguredFeature)featureEntry.value()).generate((StructureWorldAccess)serverWorld, serverWorld.getChunkManager().getChunkGenerator(), random, blockPos));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\FungusBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */