/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.Codec;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.gen.feature.ConfiguredFeature;
/*     */ import net.minecraft.world.gen.feature.TreeConfiguredFeatures;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class SaplingGenerator {
/*  23 */   private static final Map<String, SaplingGenerator> GENERATORS = (Map<String, SaplingGenerator>)new Object2ObjectArrayMap(); public static final Codec<SaplingGenerator> CODEC; public static final SaplingGenerator OAK = new SaplingGenerator("oak", 0.1F, Optional.empty(), Optional.empty(), Optional.of(TreeConfiguredFeatures.OAK), Optional.of(TreeConfiguredFeatures.FANCY_OAK), Optional.of(TreeConfiguredFeatures.OAK_BEES_005), Optional.of(TreeConfiguredFeatures.FANCY_OAK_BEES_005)); public static final SaplingGenerator SPRUCE = new SaplingGenerator("spruce", 0.5F, Optional.of(TreeConfiguredFeatures.MEGA_SPRUCE), Optional.of(TreeConfiguredFeatures.MEGA_PINE), Optional.of(TreeConfiguredFeatures.SPRUCE), Optional.empty(), Optional.empty(), Optional.empty()); public static final SaplingGenerator MANGROVE = new SaplingGenerator("mangrove", 0.85F, Optional.empty(), Optional.empty(), Optional.of(TreeConfiguredFeatures.MANGROVE), Optional.of(TreeConfiguredFeatures.TALL_MANGROVE), Optional.empty(), Optional.empty()); public static final SaplingGenerator AZALEA = new SaplingGenerator("azalea", Optional.empty(), Optional.of(TreeConfiguredFeatures.AZALEA_TREE), Optional.empty()); public static final SaplingGenerator BIRCH = new SaplingGenerator("birch", Optional.empty(), Optional.of(TreeConfiguredFeatures.BIRCH), Optional.of(TreeConfiguredFeatures.BIRCH_BEES_005)); public static final SaplingGenerator JUNGLE = new SaplingGenerator("jungle", Optional.of(TreeConfiguredFeatures.MEGA_JUNGLE_TREE), Optional.of(TreeConfiguredFeatures.JUNGLE_TREE_NO_VINE), Optional.empty()); public static final SaplingGenerator ACACIA = new SaplingGenerator("acacia", Optional.empty(), Optional.of(TreeConfiguredFeatures.ACACIA), Optional.empty()); public static final SaplingGenerator CHERRY = new SaplingGenerator("cherry", Optional.empty(), Optional.of(TreeConfiguredFeatures.CHERRY), Optional.of(TreeConfiguredFeatures.CHERRY_BEES_005)); public static final SaplingGenerator DARK_OAK = new SaplingGenerator("dark_oak", Optional.of(TreeConfiguredFeatures.DARK_OAK), Optional.empty(), Optional.empty()); public static final SaplingGenerator PALE_OAK = new SaplingGenerator("pale_oak", Optional.of(TreeConfiguredFeatures.PALE_OAK_BONEMEAL), Optional.empty(), Optional.empty()); static { Objects.requireNonNull(GENERATORS); CODEC = Codec.stringResolver(generator -> generator.id, GENERATORS::get); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final String id;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final float rareChance;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final Optional<RegistryKey<ConfiguredFeature<?, ?>>> megaVariant;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final Optional<RegistryKey<ConfiguredFeature<?, ?>>> rareMegaVariant;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final Optional<RegistryKey<ConfiguredFeature<?, ?>>> regularVariant;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final Optional<RegistryKey<ConfiguredFeature<?, ?>>> rareRegularVariant;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final Optional<RegistryKey<ConfiguredFeature<?, ?>>> beesVariant;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final Optional<RegistryKey<ConfiguredFeature<?, ?>>> rareBeesVariant;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SaplingGenerator(String id, Optional<RegistryKey<ConfiguredFeature<?, ?>>> megaVariant, Optional<RegistryKey<ConfiguredFeature<?, ?>>> regularVariant, Optional<RegistryKey<ConfiguredFeature<?, ?>>> beesVariant) {
/*  88 */     this(id, 0.0F, megaVariant, Optional.empty(), regularVariant, Optional.empty(), beesVariant, Optional.empty());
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
/*     */   public SaplingGenerator(String id, float rareChance, Optional<RegistryKey<ConfiguredFeature<?, ?>>> megaVariant, Optional<RegistryKey<ConfiguredFeature<?, ?>>> rareMegaVariant, Optional<RegistryKey<ConfiguredFeature<?, ?>>> regularVariant, Optional<RegistryKey<ConfiguredFeature<?, ?>>> rareRegularVariant, Optional<RegistryKey<ConfiguredFeature<?, ?>>> beesVariant, Optional<RegistryKey<ConfiguredFeature<?, ?>>> rareBeesVariant) {
/* 101 */     this.id = id;
/* 102 */     this.rareChance = rareChance;
/* 103 */     this.megaVariant = megaVariant;
/* 104 */     this.rareMegaVariant = rareMegaVariant;
/* 105 */     this.regularVariant = regularVariant;
/* 106 */     this.rareRegularVariant = rareRegularVariant;
/* 107 */     this.beesVariant = beesVariant;
/* 108 */     this.rareBeesVariant = rareBeesVariant;
/* 109 */     GENERATORS.put(id, this);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private RegistryKey<ConfiguredFeature<?, ?>> getSmallTreeFeature(Random random, boolean flowersNearby) {
/* 114 */     if (random.nextFloat() < this.rareChance) {
/* 115 */       if (flowersNearby && this.rareBeesVariant.isPresent()) {
/* 116 */         return this.rareBeesVariant.get();
/*     */       }
/*     */       
/* 119 */       if (this.rareRegularVariant.isPresent()) {
/* 120 */         return this.rareRegularVariant.get();
/*     */       }
/*     */     } 
/*     */     
/* 124 */     return (flowersNearby && this.beesVariant.isPresent()) ? this.beesVariant.get() : this.regularVariant.orElse(null);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private RegistryKey<ConfiguredFeature<?, ?>> getMegaTreeFeature(Random random) {
/* 129 */     if (this.rareMegaVariant.isPresent() && random.nextFloat() < this.rareChance)
/* 130 */       return this.rareMegaVariant.get(); 
/* 131 */     return this.megaVariant.orElse(null);
/*     */   }
/*     */   
/*     */   public boolean generate(ServerWorld world, ChunkGenerator chunkGenerator, BlockPos pos, BlockState state, Random random) {
/* 135 */     RegistryKey<ConfiguredFeature<?, ?>> registryKey = getMegaTreeFeature(random);
/* 136 */     if (registryKey != null) {
/* 137 */       RegistryEntry<ConfiguredFeature<?, ?>> registryEntry = world.getRegistryManager().getOrThrow(RegistryKeys.CONFIGURED_FEATURE).getOptional(registryKey).orElse(null);
/*     */ 
/*     */ 
/*     */       
/* 141 */       if (registryEntry != null) {
/* 142 */         for (int i = 0; i >= -1; i--) {
/* 143 */           for (int j = 0; j >= -1; j--) {
/* 144 */             if (canGenerateLargeTree(state, (BlockView)world, pos, i, j)) {
/* 145 */               ConfiguredFeature<?, ?> configuredFeature = (ConfiguredFeature<?, ?>)registryEntry.value();
/* 146 */               BlockState blockState = Blocks.AIR.getDefaultState();
/* 147 */               world.setBlockState(pos.add(i, 0, j), blockState, 260);
/* 148 */               world.setBlockState(pos.add(i + 1, 0, j), blockState, 260);
/* 149 */               world.setBlockState(pos.add(i, 0, j + 1), blockState, 260);
/* 150 */               world.setBlockState(pos.add(i + 1, 0, j + 1), blockState, 260);
/* 151 */               if (configuredFeature.generate((StructureWorldAccess)world, chunkGenerator, random, pos.add(i, 0, j))) {
/* 152 */                 return true;
/*     */               }
/*     */               
/* 155 */               world.setBlockState(pos.add(i, 0, j), state, 260);
/* 156 */               world.setBlockState(pos.add(i + 1, 0, j), state, 260);
/* 157 */               world.setBlockState(pos.add(i, 0, j + 1), state, 260);
/* 158 */               world.setBlockState(pos.add(i + 1, 0, j + 1), state, 260);
/* 159 */               return false;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 166 */     RegistryKey<ConfiguredFeature<?, ?>> registryKey2 = getSmallTreeFeature(random, areFlowersNearby((WorldAccess)world, pos));
/* 167 */     if (registryKey2 == null) {
/* 168 */       return false;
/*     */     }
/* 170 */     RegistryEntry<ConfiguredFeature<?, ?>> registryEntry2 = world.getRegistryManager().getOrThrow(RegistryKeys.CONFIGURED_FEATURE).getOptional(registryKey2).orElse(null);
/*     */ 
/*     */ 
/*     */     
/* 174 */     if (registryEntry2 == null) {
/* 175 */       return false;
/*     */     }
/* 177 */     ConfiguredFeature<?, ?> configuredFeature2 = (ConfiguredFeature<?, ?>)registryEntry2.value();
/* 178 */     BlockState blockState2 = world.getFluidState(pos).getBlockState();
/* 179 */     world.setBlockState(pos, blockState2, 260);
/* 180 */     if (configuredFeature2.generate((StructureWorldAccess)world, chunkGenerator, random, pos)) {
/* 181 */       if (world.getBlockState(pos) == blockState2) {
/* 182 */         world.updateListeners(pos, state, blockState2, 2);
/*     */       }
/*     */       
/* 185 */       return true;
/*     */     } 
/* 187 */     world.setBlockState(pos, state, 260);
/* 188 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean canGenerateLargeTree(BlockState state, BlockView world, BlockPos pos, int x, int z) {
/* 195 */     Block block = state.getBlock();
/* 196 */     return (world.getBlockState(pos.add(x, 0, z)).isOf(block) && world
/* 197 */       .getBlockState(pos.add(x + 1, 0, z)).isOf(block) && world
/* 198 */       .getBlockState(pos.add(x, 0, z + 1)).isOf(block) && world
/* 199 */       .getBlockState(pos.add(x + 1, 0, z + 1)).isOf(block));
/*     */   }
/*     */   
/*     */   private boolean areFlowersNearby(WorldAccess world, BlockPos pos) {
/* 203 */     for (BlockPos blockPos : BlockPos.Mutable.iterate(pos.down().north(2).west(2), pos.up().south(2).east(2))) {
/* 204 */       if (world.getBlockState(blockPos).isIn(BlockTags.FLOWERS)) {
/* 205 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 209 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SaplingGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */