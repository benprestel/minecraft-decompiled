/*     */ package net.minecraft.world.gen.carver;
/*     */ 
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.gen.chunk.AquiferSampler;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunction;
/*     */ import org.apache.commons.lang3.mutable.MutableBoolean;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class Carver<C extends CarverConfig> {
/*     */   public static final Carver<CaveCarverConfig> CAVE = register("cave", new CaveCarver(CaveCarverConfig.CAVE_CODEC));
/*     */   public static final Carver<CaveCarverConfig> NETHER_CAVE = register("nether_cave", new NetherCaveCarver(CaveCarverConfig.CAVE_CODEC));
/*     */   public static final Carver<RavineCarverConfig> RAVINE = register("canyon", new RavineCarver(RavineCarverConfig.RAVINE_CODEC));
/*     */   protected static final BlockState AIR = Blocks.AIR.getDefaultState();
/*     */   protected static final BlockState CAVE_AIR = Blocks.CAVE_AIR.getDefaultState();
/*     */   protected static final FluidState WATER = Fluids.WATER.getDefaultState();
/*     */   protected static final FluidState LAVA = Fluids.LAVA.getDefaultState();
/*     */   
/*     */   private static <C extends CarverConfig, F extends Carver<C>> F register(String name, F carver) {
/*  41 */     return (F)Registry.register(Registries.CARVER, name, carver);
/*     */   }
/*     */ 
/*     */   
/*  45 */   protected Set<Fluid> carvableFluids = (Set<Fluid>)ImmutableSet.of(Fluids.WATER); private final MapCodec<ConfiguredCarver<C>> codec; public Carver(Codec<C> configCodec) { this.codec = configCodec.fieldOf("config").xmap(this::configure, ConfiguredCarver::config); }
/*     */ 
/*     */   
/*     */   public ConfiguredCarver<C> configure(C config) {
/*  49 */     return new ConfiguredCarver<>(this, config);
/*     */   }
/*     */   
/*     */   public MapCodec<ConfiguredCarver<C>> getCodec() {
/*  53 */     return this.codec;
/*     */   }
/*     */   
/*     */   public int getBranchFactor() {
/*  57 */     return 4;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean carveRegion(CarverContext context, C config, Chunk chunk, Function<BlockPos, RegistryEntry<Biome>> posToBiome, AquiferSampler aquiferSampler, double x, double y, double z, double width, double height, CarvingMask mask, SkipPredicate skipPredicate) {
/*  74 */     ChunkPos chunkPos = chunk.getPos();
/*  75 */     double d = chunkPos.getCenterX();
/*  76 */     double e = chunkPos.getCenterZ();
/*  77 */     double f = 16.0D + width * 2.0D;
/*  78 */     if (Math.abs(x - d) > f || Math.abs(z - e) > f)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 116 */       return false; }  int i = chunkPos.getStartX(); int j = chunkPos.getStartZ(); int k = Math.max(MathHelper.floor(x - width) - i - 1, 0); int l = Math.min(MathHelper.floor(x + width) - i, 15); int m = Math.max(MathHelper.floor(y - height) - 1, context.getMinY() + 1); int n = chunk.hasBelowZeroRetrogen() ? 0 : 7; int o = Math.min(MathHelper.floor(y + height) + 1, context.getMinY() + context.getHeight() - 1 - n); int p = Math.max(MathHelper.floor(z - width) - j - 1, 0); int q = Math.min(MathHelper.floor(z + width) - j, 15); boolean bl = false; BlockPos.Mutable mutable = new BlockPos.Mutable(); BlockPos.Mutable mutable2 = new BlockPos.Mutable(); for (int r = k; r <= l; r++) {
/*     */       int s = chunkPos.getOffsetX(r); double g = (s + 0.5D - x) / width; for (int t = p; t <= q; t++) {
/*     */         int u = chunkPos.getOffsetZ(t); double h = (u + 0.5D - z) / width; if (g * g + h * h < 1.0D) {
/*     */           MutableBoolean mutableBoolean = new MutableBoolean(false);
/*     */           for (int v = o; v > m; v--) {
/*     */             double w = (v - 0.5D - y) / height;
/*     */             if (!skipPredicate.shouldSkip(context, g, w, h, v) && (!mask.get(r, v, t) || isDebug((CarverConfig)config))) {
/*     */               mask.set(r, v, t);
/*     */               mutable.set(s, v, u);
/*     */               bl |= carveAtPoint(context, config, chunk, posToBiome, mask, mutable, mutable2, aquiferSampler, mutableBoolean);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 131 */     return bl; } protected boolean carveAtPoint(CarverContext context, C config, Chunk chunk, Function<BlockPos, RegistryEntry<Biome>> posToBiome, CarvingMask mask, BlockPos.Mutable pos, BlockPos.Mutable tmp, AquiferSampler aquiferSampler, MutableBoolean replacedGrassy) { BlockState blockState = chunk.getBlockState((BlockPos)pos);
/* 132 */     if (blockState.isOf(Blocks.GRASS_BLOCK) || blockState.isOf(Blocks.MYCELIUM)) {
/* 133 */       replacedGrassy.setTrue();
/*     */     }
/*     */     
/* 136 */     if (!canAlwaysCarveBlock(config, blockState) && !isDebug((CarverConfig)config)) {
/* 137 */       return false;
/*     */     }
/* 139 */     BlockState blockState2 = getState(context, config, (BlockPos)pos, aquiferSampler);
/* 140 */     if (blockState2 == null) {
/* 141 */       return false;
/*     */     }
/* 143 */     chunk.setBlockState((BlockPos)pos, blockState2);
/* 144 */     if (aquiferSampler.needsFluidTick() && !blockState2.getFluidState().isEmpty()) {
/* 145 */       chunk.markBlockForPostProcessing((BlockPos)pos);
/*     */     }
/*     */     
/* 148 */     if (replacedGrassy.isTrue()) {
/* 149 */       tmp.set((Vec3i)pos, Direction.DOWN);
/* 150 */       if (chunk.getBlockState((BlockPos)tmp).isOf(Blocks.DIRT)) {
/* 151 */         context.applyMaterialRule(posToBiome, chunk, (BlockPos)tmp, !blockState2.getFluidState().isEmpty()).ifPresent(state -> {
/*     */               chunk.setBlockState((BlockPos)mutable, state);
/*     */               
/*     */               if (!state.getFluidState().isEmpty()) {
/*     */                 chunk.markBlockForPostProcessing((BlockPos)mutable);
/*     */               }
/*     */             });
/*     */       }
/*     */     } 
/* 160 */     return true; }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private BlockState getState(CarverContext context, C config, BlockPos pos, AquiferSampler sampler) {
/* 167 */     if (pos.getY() <= ((CarverConfig)config).lavaLevel.getY(context)) {
/* 168 */       return LAVA.getBlockState();
/*     */     }
/* 170 */     BlockState blockState = sampler.apply((DensityFunction.NoisePos)new DensityFunction.UnblendedNoisePos(pos.getX(), pos.getY(), pos.getZ()), 0.0D);
/* 171 */     if (blockState == null) {
/* 172 */       return isDebug((CarverConfig)config) ? ((CarverConfig)config).debugConfig.getBarrierState() : null;
/*     */     }
/* 174 */     return isDebug((CarverConfig)config) ? getDebugState((CarverConfig)config, blockState) : blockState;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static BlockState getDebugState(CarverConfig config, BlockState state) {
/* 180 */     if (state.isOf(Blocks.AIR))
/* 181 */       return config.debugConfig.getAirState(); 
/* 182 */     if (state.isOf(Blocks.WATER)) {
/* 183 */       BlockState blockState = config.debugConfig.getWaterState();
/* 184 */       return blockState.contains((Property)Properties.WATERLOGGED) ? (BlockState)blockState.with((Property)Properties.WATERLOGGED, Boolean.valueOf(true)) : blockState;
/*     */     } 
/* 186 */     return state.isOf(Blocks.LAVA) ? config.debugConfig.getLavaState() : state;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean canAlwaysCarveBlock(C config, BlockState state) {
/* 204 */     return state.isIn(((CarverConfig)config).replaceable);
/*     */   }
/*     */   
/*     */   protected static boolean canCarveBranch(ChunkPos pos, double x, double z, int branchIndex, int branchCount, float baseWidth) {
/* 208 */     double d = pos.getCenterX();
/* 209 */     double e = pos.getCenterZ();
/* 210 */     double f = x - d;
/* 211 */     double g = z - e;
/* 212 */     double h = (branchCount - branchIndex);
/* 213 */     double i = (baseWidth + 2.0F + 16.0F);
/* 214 */     return (f * f + g * g - h * h <= i * i);
/*     */   }
/*     */   
/*     */   private static boolean isDebug(CarverConfig config) {
/* 218 */     return config.debugConfig.isDebugMode();
/*     */   }
/*     */   
/*     */   public abstract boolean carve(CarverContext paramCarverContext, C paramC, Chunk paramChunk, Function<BlockPos, RegistryEntry<Biome>> paramFunction, Random paramRandom, AquiferSampler paramAquiferSampler, ChunkPos paramChunkPos, CarvingMask paramCarvingMask);
/*     */   
/*     */   public abstract boolean shouldCarve(C paramC, Random paramRandom);
/*     */   
/*     */   public static interface SkipPredicate {
/*     */     boolean shouldSkip(CarverContext param1CarverContext, double param1Double1, double param1Double2, double param1Double3, int param1Int);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\carver\Carver.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */