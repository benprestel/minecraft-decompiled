/*    */ package net.minecraft.world.gen.structure;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.tag.BiomeTags;
/*    */ import net.minecraft.structure.OceanMonumentGenerator;
/*    */ import net.minecraft.structure.StructurePiece;
/*    */ import net.minecraft.structure.StructurePiecesCollector;
/*    */ import net.minecraft.structure.StructurePiecesList;
/*    */ import net.minecraft.util.math.BlockBox;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.CheckedRandom;
/*    */ import net.minecraft.util.math.random.ChunkRandom;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.math.random.RandomSeed;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ 
/*    */ public class OceanMonumentStructure extends Structure {
/*    */   public OceanMonumentStructure(Structure.Config config) {
/* 25 */     super(config);
/*    */   }
/*    */   public static final MapCodec<OceanMonumentStructure> CODEC = createCodec(OceanMonumentStructure::new);
/*    */   
/*    */   public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) {
/* 30 */     int i = context.chunkPos().getOffsetX(9);
/* 31 */     int j = context.chunkPos().getOffsetZ(9);
/*    */     
/* 33 */     Set<RegistryEntry<Biome>> set = context.biomeSource().getBiomesInArea(i, context.chunkGenerator().getSeaLevel(), j, 29, context.noiseConfig().getMultiNoiseSampler());
/* 34 */     for (RegistryEntry<Biome> registryEntry : set) {
/* 35 */       if (!registryEntry.isIn(BiomeTags.REQUIRED_OCEAN_MONUMENT_SURROUNDING)) {
/* 36 */         return Optional.empty();
/*    */       }
/*    */     } 
/*    */     
/* 40 */     return getStructurePosition(context, Heightmap.Type.OCEAN_FLOOR_WG, collector -> addPieces(collector, context));
/*    */   }
/*    */   
/*    */   private static StructurePiece createBasePiece(ChunkPos pos, ChunkRandom random) {
/* 44 */     int i = pos.getStartX() - 29;
/* 45 */     int j = pos.getStartZ() - 29;
/* 46 */     Direction direction = Direction.Type.HORIZONTAL.random((Random)random);
/* 47 */     return (StructurePiece)new OceanMonumentGenerator.Base((Random)random, i, j, direction);
/*    */   }
/*    */   
/*    */   private static void addPieces(StructurePiecesCollector collector, Structure.Context context) {
/* 51 */     collector.addPiece(createBasePiece(context.chunkPos(), context.random()));
/*    */   }
/*    */   
/*    */   public static StructurePiecesList modifyPiecesOnRead(ChunkPos pos, long worldSeed, StructurePiecesList pieces) {
/* 55 */     if (pieces.isEmpty()) {
/* 56 */       return pieces;
/*    */     }
/* 58 */     ChunkRandom chunkRandom = new ChunkRandom((Random)new CheckedRandom(RandomSeed.getSeed()));
/* 59 */     chunkRandom.setCarverSeed(worldSeed, pos.x, pos.z);
/* 60 */     StructurePiece structurePiece = pieces.pieces().get(0);
/* 61 */     BlockBox blockBox = structurePiece.getBoundingBox();
/* 62 */     int i = blockBox.getMinX();
/* 63 */     int j = blockBox.getMinZ();
/* 64 */     Direction direction = Direction.Type.HORIZONTAL.random((Random)chunkRandom);
/* 65 */     Direction direction2 = Objects.<Direction>requireNonNullElse(structurePiece.getFacing(), direction);
/* 66 */     OceanMonumentGenerator.Base base = new OceanMonumentGenerator.Base((Random)chunkRandom, i, j, direction2);
/* 67 */     StructurePiecesCollector structurePiecesCollector = new StructurePiecesCollector();
/* 68 */     structurePiecesCollector.addPiece((StructurePiece)base);
/* 69 */     return structurePiecesCollector.toList();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public StructureType<?> getType() {
/* 75 */     return StructureType.OCEAN_MONUMENT;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\OceanMonumentStructure.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */