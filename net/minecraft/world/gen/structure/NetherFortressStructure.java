/*    */ package net.minecraft.world.gen.structure;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.structure.NetherFortressGenerator;
/*    */ import net.minecraft.structure.StructurePiece;
/*    */ import net.minecraft.structure.StructurePiecesCollector;
/*    */ import net.minecraft.structure.StructurePiecesHolder;
/*    */ import net.minecraft.util.collection.Pool;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.biome.SpawnSettings;
/*    */ 
/*    */ 
/*    */ public class NetherFortressStructure
/*    */   extends Structure
/*    */ {
/*    */   public static final Pool<SpawnSettings.SpawnEntry> MONSTER_SPAWNS = Pool.builder().add(new SpawnSettings.SpawnEntry(EntityType.BLAZE, 2, 3), 10).add(new SpawnSettings.SpawnEntry(EntityType.ZOMBIFIED_PIGLIN, 4, 4), 5).add(new SpawnSettings.SpawnEntry(EntityType.WITHER_SKELETON, 5, 5), 8).add(new SpawnSettings.SpawnEntry(EntityType.SKELETON, 5, 5), 2).add(new SpawnSettings.SpawnEntry(EntityType.MAGMA_CUBE, 4, 4), 3).build();
/*    */   public static final MapCodec<NetherFortressStructure> CODEC = createCodec(NetherFortressStructure::new);
/*    */   
/*    */   public NetherFortressStructure(Structure.Config config) {
/* 26 */     super(config);
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) {
/* 31 */     ChunkPos chunkPos = context.chunkPos();
/* 32 */     BlockPos blockPos = new BlockPos(chunkPos.getStartX(), 64, chunkPos.getStartZ());
/* 33 */     return Optional.of(new Structure.StructurePosition(blockPos, collector -> addPieces(collector, context)));
/*    */   }
/*    */   
/*    */   private static void addPieces(StructurePiecesCollector collector, Structure.Context context) {
/* 37 */     NetherFortressGenerator.Start start = new NetherFortressGenerator.Start((Random)context.random(), context.chunkPos().getOffsetX(2), context.chunkPos().getOffsetZ(2));
/* 38 */     collector.addPiece((StructurePiece)start);
/* 39 */     start.fillOpenings((StructurePiece)start, (StructurePiecesHolder)collector, (Random)context.random());
/* 40 */     List<StructurePiece> list = start.pieces;
/*    */     
/* 42 */     while (!list.isEmpty()) {
/* 43 */       int i = context.random().nextInt(list.size());
/* 44 */       StructurePiece structurePiece = list.remove(i);
/* 45 */       structurePiece.fillOpenings((StructurePiece)start, (StructurePiecesHolder)collector, (Random)context.random());
/*    */     } 
/*    */     
/* 48 */     collector.shiftInto((Random)context.random(), 48, 70);
/*    */   }
/*    */ 
/*    */   
/*    */   public StructureType<?> getType() {
/* 53 */     return StructureType.FORTRESS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\NetherFortressStructure.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */