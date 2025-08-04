/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.gen.feature.ConfiguredFeature;
/*     */ 
/*     */ public class MushroomPlantBlock extends PlantBlock implements Fertilizable {
/*  21 */   private static final VoxelShape SHAPE = Block.createColumnShape(6.0D, 0.0D, 6.0D); public static final MapCodec<MushroomPlantBlock> CODEC; private final RegistryKey<ConfiguredFeature<?, ?>> featureKey; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryKey.createCodec(RegistryKeys.CONFIGURED_FEATURE).fieldOf("feature").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, MushroomPlantBlock::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapCodec<MushroomPlantBlock> getCodec() {
/*  31 */     return CODEC;
/*     */   }
/*     */   
/*     */   public MushroomPlantBlock(RegistryKey<ConfiguredFeature<?, ?>> featureKey, AbstractBlock.Settings settings) {
/*  35 */     super(settings);
/*  36 */     this.featureKey = featureKey;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  41 */     return SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  46 */     if (random.nextInt(25) == 0) {
/*  47 */       int i = 5;
/*  48 */       int j = 4;
/*     */       
/*  50 */       for (BlockPos blockPos : BlockPos.iterate(pos.add(-4, -1, -4), pos.add(4, 1, 4))) {
/*  51 */         if (world.getBlockState(blockPos).isOf(this) && --i <= 0) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/*  58 */       BlockPos blockPos2 = pos.add(random.nextInt(3) - 1, random.nextInt(2) - random.nextInt(2), random.nextInt(3) - 1);
/*     */       
/*  60 */       for (int k = 0; k < 4; k++) {
/*  61 */         if (world.isAir(blockPos2) && state.canPlaceAt((WorldView)world, blockPos2)) {
/*  62 */           pos = blockPos2;
/*     */         }
/*     */         
/*  65 */         blockPos2 = pos.add(random.nextInt(3) - 1, random.nextInt(2) - random.nextInt(2), random.nextInt(3) - 1);
/*     */       } 
/*     */       
/*  68 */       if (world.isAir(blockPos2) && state.canPlaceAt((WorldView)world, blockPos2)) {
/*  69 */         world.setBlockState(blockPos2, state, 2);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
/*  76 */     return floor.isOpaqueFullCube();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  81 */     BlockPos blockPos = pos.down();
/*  82 */     BlockState blockState = world.getBlockState(blockPos);
/*  83 */     return blockState.isIn(BlockTags.MUSHROOM_GROW_BLOCK) ? true : ((world.getBaseLightLevel(pos, 0) < 13 && canPlantOnTop(blockState, (BlockView)world, blockPos)));
/*     */   }
/*     */   
/*     */   public boolean trySpawningBigMushroom(ServerWorld world, BlockPos pos, BlockState state, Random random) {
/*  87 */     Optional<? extends RegistryEntry<ConfiguredFeature<?, ?>>> optional = world.getRegistryManager().getOrThrow(RegistryKeys.CONFIGURED_FEATURE).getOptional(this.featureKey);
/*     */ 
/*     */     
/*  90 */     if (optional.isEmpty()) {
/*  91 */       return false;
/*     */     }
/*  93 */     world.removeBlock(pos, false);
/*  94 */     if (((ConfiguredFeature)((RegistryEntry)optional.get()).value()).generate((StructureWorldAccess)world, world.getChunkManager().getChunkGenerator(), random, pos)) {
/*  95 */       return true;
/*     */     }
/*  97 */     world.setBlockState(pos, state, 3);
/*  98 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 105 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 110 */     return (random.nextFloat() < 0.4D);
/*     */   }
/*     */ 
/*     */   
/*     */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 115 */     trySpawningBigMushroom(world, pos, state, random);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\MushroomPlantBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */