/*     */ package net.minecraft.world.gen.structure;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function11;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.structure.StructureLiquidSettings;
/*     */ import net.minecraft.structure.pool.StructurePool;
/*     */ import net.minecraft.structure.pool.StructurePoolBasedGenerator;
/*     */ import net.minecraft.structure.pool.alias.StructurePoolAliasBinding;
/*     */ import net.minecraft.structure.pool.alias.StructurePoolAliasLookup;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.gen.HeightContext;
/*     */ import net.minecraft.world.gen.StructureTerrainAdaptation;
/*     */ import net.minecraft.world.gen.heightprovider.HeightProvider;
/*     */ 
/*     */ public final class JigsawStructure
/*     */   extends Structure {
/*  30 */   public static final DimensionPadding DEFAULT_DIMENSION_PADDING = DimensionPadding.NONE; public static final StructureLiquidSettings DEFAULT_LIQUID_SETTINGS = StructureLiquidSettings.APPLY_WATERLOGGING; public static final int MAX_SIZE = 128; public static final int field_49155 = 0; public static final int MAX_GENERATION_DEPTH = 20; public static final MapCodec<JigsawStructure> CODEC;
/*     */   private final RegistryEntry<StructurePool> startPool;
/*     */   private final Optional<Identifier> startJigsawName;
/*     */   private final int size;
/*     */   private final HeightProvider startHeight;
/*     */   private final boolean useExpansionHack;
/*     */   private final Optional<Heightmap.Type> projectStartToHeightmap;
/*     */   private final int maxDistanceFromCenter;
/*     */   private final List<StructurePoolAliasBinding> poolAliasBindings;
/*     */   private final DimensionPadding dimensionPadding;
/*     */   private final StructureLiquidSettings liquidSettings;
/*     */   
/*     */   static {
/*  43 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)configCodecBuilder(instance), (App)StructurePool.REGISTRY_CODEC.fieldOf("start_pool").forGetter(()), (App)Identifier.CODEC.optionalFieldOf("start_jigsaw_name").forGetter(()), (App)Codec.intRange(0, 20).fieldOf("size").forGetter(()), (App)HeightProvider.CODEC.fieldOf("start_height").forGetter(()), (App)Codec.BOOL.fieldOf("use_expansion_hack").forGetter(()), (App)Heightmap.Type.CODEC.optionalFieldOf("project_start_to_heightmap").forGetter(()), (App)Codec.intRange(1, 128).fieldOf("max_distance_from_center").forGetter(()), (App)Codec.list(StructurePoolAliasBinding.CODEC).optionalFieldOf("pool_aliases", List.of()).forGetter(()), (App)DimensionPadding.CODEC.optionalFieldOf("dimension_padding", DEFAULT_DIMENSION_PADDING).forGetter(()), (App)StructureLiquidSettings.codec.optionalFieldOf("liquid_settings", DEFAULT_LIQUID_SETTINGS).forGetter(())).apply((Applicative)instance, JigsawStructure::new)).validate(JigsawStructure::validate);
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
/*     */   private static DataResult<JigsawStructure> validate(JigsawStructure structure) {
/*  58 */     switch (null.field_38436[structure.getTerrainAdaptation().ordinal()]) { default: throw new MatchException(null, null);
/*     */       case 1: 
/*  60 */       case 2: case 3: case 4: case 5: break; }  int i = 12;
/*     */     
/*  62 */     if (structure.maxDistanceFromCenter + i > 128)
/*  63 */       return DataResult.error(() -> "Structure size including terrain adaptation must not exceed 128"); 
/*  64 */     return DataResult.success(structure);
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
/*     */   public JigsawStructure(Structure.Config config, RegistryEntry<StructurePool> startPool, Optional<Identifier> startJigsawName, int size, HeightProvider startHeight, boolean useExpansionHack, Optional<Heightmap.Type> projectStartToHeightmap, int maxDistanceFromCenter, List<StructurePoolAliasBinding> poolAliasBindings, DimensionPadding dimensionPadding, StructureLiquidSettings liquidSettings) {
/*  80 */     super(config);
/*  81 */     this.startPool = startPool;
/*  82 */     this.startJigsawName = startJigsawName;
/*  83 */     this.size = size;
/*  84 */     this.startHeight = startHeight;
/*  85 */     this.useExpansionHack = useExpansionHack;
/*  86 */     this.projectStartToHeightmap = projectStartToHeightmap;
/*  87 */     this.maxDistanceFromCenter = maxDistanceFromCenter;
/*  88 */     this.poolAliasBindings = poolAliasBindings;
/*  89 */     this.dimensionPadding = dimensionPadding;
/*  90 */     this.liquidSettings = liquidSettings;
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
/*     */   public JigsawStructure(Structure.Config config, RegistryEntry<StructurePool> startPool, int size, HeightProvider startHeight, boolean useExpansionHack, Heightmap.Type projectStartToHeightmap) {
/* 102 */     this(config, startPool, Optional.empty(), size, startHeight, useExpansionHack, Optional.of(projectStartToHeightmap), 80, List.of(), DEFAULT_DIMENSION_PADDING, DEFAULT_LIQUID_SETTINGS);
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
/*     */   public JigsawStructure(Structure.Config config, RegistryEntry<StructurePool> startPool, int size, HeightProvider startHeight, boolean useExpansionHack) {
/* 118 */     this(config, startPool, Optional.empty(), size, startHeight, useExpansionHack, Optional.empty(), 80, List.of(), DEFAULT_DIMENSION_PADDING, DEFAULT_LIQUID_SETTINGS);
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
/*     */   public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) {
/* 134 */     ChunkPos chunkPos = context.chunkPos();
/* 135 */     int i = this.startHeight.get((Random)context.random(), new HeightContext(context.chunkGenerator(), context.world()));
/* 136 */     BlockPos blockPos = new BlockPos(chunkPos.getStartX(), i, chunkPos.getStartZ());
/*     */     
/* 138 */     return StructurePoolBasedGenerator.generate(context, this.startPool, this.startJigsawName, this.size, blockPos, this.useExpansionHack, this.projectStartToHeightmap, this.maxDistanceFromCenter, StructurePoolAliasLookup.create(this.poolAliasBindings, blockPos, context.seed()), this.dimensionPadding, this.liquidSettings);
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
/*     */   public StructureType<?> getType() {
/* 154 */     return StructureType.JIGSAW;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public RegistryEntry<StructurePool> getStartPool() {
/* 159 */     return this.startPool;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public List<StructurePoolAliasBinding> getPoolAliasBindings() {
/* 164 */     return this.poolAliasBindings;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\JigsawStructure.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */