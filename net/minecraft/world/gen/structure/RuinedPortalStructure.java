/*     */ package net.minecraft.world.gen.structure;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function8;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.structure.RuinedPortalStructurePiece;
/*     */ import net.minecraft.structure.StructurePiece;
/*     */ import net.minecraft.structure.StructurePiecesCollector;
/*     */ import net.minecraft.structure.StructureTemplate;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.ChunkRandom;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.source.BiomeCoords;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.gen.chunk.VerticalBlockSample;
/*     */ import net.minecraft.world.gen.noise.NoiseConfig;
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
/*     */ public class RuinedPortalStructure
/*     */   extends Structure
/*     */ {
/*  52 */   private static final String[] COMMON_PORTAL_STRUCTURE_IDS = new String[] { "ruined_portal/portal_1", "ruined_portal/portal_2", "ruined_portal/portal_3", "ruined_portal/portal_4", "ruined_portal/portal_5", "ruined_portal/portal_6", "ruined_portal/portal_7", "ruined_portal/portal_8", "ruined_portal/portal_9", "ruined_portal/portal_10" }; private static final String[] RARE_PORTAL_STRUCTURE_IDS = new String[] { "ruined_portal/giant_portal_1", "ruined_portal/giant_portal_2", "ruined_portal/giant_portal_3" }; private static final float RARE_PORTAL_CHANCE = 0.05F; private static final int MIN_BLOCKS_ABOVE_WORLD_BOTTOM = 15; private final List<Setup> setups; public static final MapCodec<RuinedPortalStructure> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)configCodecBuilder(instance), (App)Codecs.nonEmptyList(Setup.CODEC.listOf()).fieldOf("setups").forGetter(())).apply((Applicative)instance, RuinedPortalStructure::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RuinedPortalStructure(Structure.Config config, List<Setup> setups) {
/*  59 */     super(config);
/*  60 */     this.setups = setups;
/*     */   }
/*     */   
/*     */   public RuinedPortalStructure(Structure.Config config, Setup setup) {
/*  64 */     this(config, List.of(setup));
/*     */   }
/*     */   
/*     */   public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) {
/*     */     Identifier identifier;
/*  69 */     RuinedPortalStructurePiece.Properties properties = new RuinedPortalStructurePiece.Properties();
/*  70 */     ChunkRandom chunkRandom = context.random();
/*  71 */     Setup setup = null;
/*  72 */     if (this.setups.size() > 1) {
/*  73 */       float f = 0.0F;
/*     */       
/*  75 */       for (Setup setup2 : this.setups) {
/*  76 */         f += setup2.weight();
/*     */       }
/*     */       
/*  79 */       float g = chunkRandom.nextFloat();
/*     */       
/*  81 */       for (Setup setup3 : this.setups) {
/*  82 */         g -= setup3.weight() / f;
/*  83 */         if (g < 0.0F) {
/*  84 */           setup = setup3;
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } else {
/*  89 */       setup = this.setups.get(0);
/*     */     } 
/*     */     
/*  92 */     if (setup == null) {
/*  93 */       throw new IllegalStateException();
/*     */     }
/*  95 */     Setup setup4 = setup;
/*  96 */     properties.airPocket = shouldPlaceAirPocket(chunkRandom, setup4.airPocketProbability());
/*  97 */     properties.mossiness = setup4.mossiness();
/*  98 */     properties.overgrown = setup4.overgrown();
/*  99 */     properties.vines = setup4.vines();
/* 100 */     properties.replaceWithBlackstone = setup4.replaceWithBlackstone();
/*     */     
/* 102 */     if (chunkRandom.nextFloat() < 0.05F) {
/* 103 */       identifier = Identifier.ofVanilla(RARE_PORTAL_STRUCTURE_IDS[chunkRandom.nextInt(RARE_PORTAL_STRUCTURE_IDS.length)]);
/*     */     } else {
/* 105 */       identifier = Identifier.ofVanilla(COMMON_PORTAL_STRUCTURE_IDS[chunkRandom.nextInt(COMMON_PORTAL_STRUCTURE_IDS.length)]);
/*     */     } 
/*     */     
/* 108 */     StructureTemplate structureTemplate = context.structureTemplateManager().getTemplateOrBlank(identifier);
/* 109 */     BlockRotation blockRotation = (BlockRotation)Util.getRandom((Object[])BlockRotation.values(), (Random)chunkRandom);
/* 110 */     BlockMirror blockMirror = (chunkRandom.nextFloat() < 0.5F) ? BlockMirror.NONE : BlockMirror.FRONT_BACK;
/* 111 */     BlockPos blockPos = new BlockPos(structureTemplate.getSize().getX() / 2, 0, structureTemplate.getSize().getZ() / 2);
/* 112 */     ChunkGenerator chunkGenerator = context.chunkGenerator();
/* 113 */     HeightLimitView heightLimitView = context.world();
/* 114 */     NoiseConfig noiseConfig = context.noiseConfig();
/* 115 */     BlockPos blockPos2 = context.chunkPos().getStartPos();
/* 116 */     BlockBox blockBox = structureTemplate.calculateBoundingBox(blockPos2, blockRotation, blockPos, blockMirror);
/* 117 */     BlockPos blockPos3 = blockBox.getCenter();
/* 118 */     int i = chunkGenerator.getHeight(blockPos3.getX(), blockPos3.getZ(), RuinedPortalStructurePiece.getHeightmapType(setup4.placement()), heightLimitView, noiseConfig) - 1;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 123 */     int j = getFloorHeight((Random)chunkRandom, chunkGenerator, setup4.placement(), properties.airPocket, i, blockBox.getBlockCountY(), blockBox, heightLimitView, noiseConfig);
/*     */     
/* 125 */     BlockPos blockPos4 = new BlockPos(blockPos2.getX(), j, blockPos2.getZ());
/*     */ 
/*     */     
/* 128 */     return Optional.of(new Structure.StructurePosition(blockPos4, collector -> {
/*     */             if (setup.canBeCold()) {
/*     */               properties.cold = isColdAt(blockPos, context.chunkGenerator().getBiomeSource().getBiome(BiomeCoords.fromBlock(blockPos.getX()), BiomeCoords.fromBlock(blockPos.getY()), BiomeCoords.fromBlock(blockPos.getZ()), noiseConfig.getMultiNoiseSampler()), chunkGenerator.getSeaLevel());
/*     */             }
/*     */             collector.addPiece((StructurePiece)new RuinedPortalStructurePiece(context.structureTemplateManager(), blockPos, setup.placement(), properties, identifier, structureTemplate, blockRotation, blockMirror, blockPos2));
/*     */           }));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean shouldPlaceAirPocket(ChunkRandom random, float probability) {
/* 157 */     if (probability == 0.0F) {
/* 158 */       return false;
/*     */     }
/* 160 */     return (probability == 1.0F) ? true : ((random.nextFloat() < probability));
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isColdAt(BlockPos pos, RegistryEntry<Biome> biome, int seaLevel) {
/* 165 */     return ((Biome)biome.value()).isCold(pos, seaLevel);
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
/*     */   private static int getFloorHeight(Random random, ChunkGenerator chunkGenerator, RuinedPortalStructurePiece.VerticalPlacement verticalPlacement, boolean airPocket, int height, int blockCountY, BlockBox box, HeightLimitView world, NoiseConfig noiseConfig) {
/* 179 */     int j, i = world.getBottomY() + 15;
/*     */     
/* 181 */     if (verticalPlacement == RuinedPortalStructurePiece.VerticalPlacement.IN_NETHER) {
/* 182 */       if (airPocket) {
/* 183 */         j = MathHelper.nextBetween(random, 32, 100);
/* 184 */       } else if (random.nextFloat() < 0.5F) {
/* 185 */         j = MathHelper.nextBetween(random, 27, 29);
/*     */       } else {
/* 187 */         j = MathHelper.nextBetween(random, 29, 100);
/*     */       } 
/* 189 */     } else if (verticalPlacement == RuinedPortalStructurePiece.VerticalPlacement.IN_MOUNTAIN) {
/* 190 */       int k = height - blockCountY;
/* 191 */       j = choosePlacementHeight(random, 70, k);
/* 192 */     } else if (verticalPlacement == RuinedPortalStructurePiece.VerticalPlacement.UNDERGROUND) {
/* 193 */       int k = height - blockCountY;
/* 194 */       j = choosePlacementHeight(random, i, k);
/* 195 */     } else if (verticalPlacement == RuinedPortalStructurePiece.VerticalPlacement.PARTLY_BURIED) {
/* 196 */       j = height - blockCountY + MathHelper.nextBetween(random, 2, 8);
/*     */     } else {
/* 198 */       j = height;
/*     */     } 
/*     */     
/* 201 */     ImmutableList immutableList = ImmutableList.of(new BlockPos(box
/* 202 */           .getMinX(), 0, box.getMinZ()), new BlockPos(box
/* 203 */           .getMaxX(), 0, box.getMinZ()), new BlockPos(box
/* 204 */           .getMinX(), 0, box.getMaxZ()), new BlockPos(box
/* 205 */           .getMaxX(), 0, box.getMaxZ()));
/*     */ 
/*     */     
/* 208 */     List<VerticalBlockSample> list2 = (List<VerticalBlockSample>)immutableList.stream().map(pos -> chunkGenerator.getColumnSample(pos.getX(), pos.getZ(), heightLimitView, noiseConfig)).collect(Collectors.toList());
/*     */     
/* 210 */     Heightmap.Type type = (verticalPlacement == RuinedPortalStructurePiece.VerticalPlacement.ON_OCEAN_FLOOR) ? Heightmap.Type.OCEAN_FLOOR_WG : Heightmap.Type.WORLD_SURFACE_WG;
/*     */ 
/*     */     
/*     */     int l;
/*     */     
/* 215 */     label40: for (l = j; l > i; l--)
/* 216 */     { int m = 0;
/*     */       
/* 218 */       for (VerticalBlockSample verticalBlockSample : list2)
/* 219 */       { BlockState blockState = verticalBlockSample.getState(l);
/* 220 */         if (type.getBlockPredicate().test(blockState) && 
/* 221 */           ++m == 3)
/* 222 */           break label40;  }  }  return l;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int choosePlacementHeight(Random random, int min, int max) {
/* 232 */     return (min < max) ? MathHelper.nextBetween(random, min, max) : max;
/*     */   }
/*     */   public static final class Setup extends Record
/*     */   {
/*     */     private final RuinedPortalStructurePiece.VerticalPlacement placement; private final float airPocketProbability; private final float mossiness; private final boolean overgrown; private final boolean vines; private final boolean canBeCold; private final boolean replaceWithBlackstone; private final float weight; public static final Codec<Setup> CODEC; public Setup(RuinedPortalStructurePiece.VerticalPlacement verticalPlacement, float f, float g, boolean bl, boolean bl2, boolean bl3, boolean bl4, float h) { this.placement = verticalPlacement;
/*     */       this.airPocketProbability = f;
/*     */       this.mossiness = g;
/*     */       this.overgrown = bl;
/*     */       this.vines = bl2;
/*     */       this.canBeCold = bl3;
/*     */       this.replaceWithBlackstone = bl4;
/*     */       this.weight = h; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/structure/RuinedPortalStructure$Setup;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/structure/RuinedPortalStructure$Setup; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/structure/RuinedPortalStructure$Setup;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/structure/RuinedPortalStructure$Setup; } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/structure/RuinedPortalStructure$Setup;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/structure/RuinedPortalStructure$Setup;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public RuinedPortalStructurePiece.VerticalPlacement placement() {
/*     */       return this.placement;
/*     */     } public float airPocketProbability() {
/*     */       return this.airPocketProbability;
/*     */     } public float mossiness() {
/*     */       return this.mossiness;
/* 251 */     } static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)RuinedPortalStructurePiece.VerticalPlacement.CODEC.fieldOf("placement").forGetter(Setup::placement), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("air_pocket_probability").forGetter(Setup::airPocketProbability), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("mossiness").forGetter(Setup::mossiness), (App)Codec.BOOL.fieldOf("overgrown").forGetter(Setup::overgrown), (App)Codec.BOOL.fieldOf("vines").forGetter(Setup::vines), (App)Codec.BOOL.fieldOf("can_be_cold").forGetter(Setup::canBeCold), (App)Codec.BOOL.fieldOf("replace_with_blackstone").forGetter(Setup::replaceWithBlackstone), (App)Codecs.POSITIVE_FLOAT.fieldOf("weight").forGetter(Setup::weight)).apply((Applicative)instance, Setup::new)); } public boolean overgrown() { return this.overgrown; } public boolean vines() {
/*     */       return this.vines;
/*     */     } public boolean canBeCold() {
/*     */       return this.canBeCold;
/*     */     } public boolean replaceWithBlackstone() {
/*     */       return this.replaceWithBlackstone;
/*     */     } public float weight() {
/*     */       return this.weight;
/*     */     }
/*     */   } public StructureType<?> getType() {
/* 261 */     return StructureType.RUINED_PORTAL;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\RuinedPortalStructure.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */