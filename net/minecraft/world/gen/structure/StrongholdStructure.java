/*    */ package net.minecraft.world.gen.structure;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.structure.StrongholdGenerator;
/*    */ import net.minecraft.structure.StructurePiece;
/*    */ import net.minecraft.structure.StructurePiecesCollector;
/*    */ import net.minecraft.structure.StructurePiecesHolder;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class StrongholdStructure extends Structure {
/*    */   public StrongholdStructure(Structure.Config config) {
/* 14 */     super(config);
/*    */   }
/*    */   public static final MapCodec<StrongholdStructure> CODEC = createCodec(StrongholdStructure::new);
/*    */   
/*    */   public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) {
/* 19 */     return Optional.of(new Structure.StructurePosition(context.chunkPos().getStartPos(), collector -> addPieces(collector, context)));
/*    */   }
/*    */   private static void addPieces(StructurePiecesCollector collector, Structure.Context context) {
/*    */     StrongholdGenerator.Start start;
/* 23 */     int i = 0;
/*    */ 
/*    */     
/*    */     do {
/* 27 */       collector.clear();
/* 28 */       context.random().setCarverSeed(context.seed() + i++, (context.chunkPos()).x, (context.chunkPos()).z);
/* 29 */       StrongholdGenerator.init();
/* 30 */       start = new StrongholdGenerator.Start((Random)context.random(), context.chunkPos().getOffsetX(2), context.chunkPos().getOffsetZ(2));
/* 31 */       collector.addPiece((StructurePiece)start);
/* 32 */       start.fillOpenings((StructurePiece)start, (StructurePiecesHolder)collector, (Random)context.random());
/* 33 */       List<StructurePiece> list = start.pieces;
/*    */       
/* 35 */       while (!list.isEmpty()) {
/* 36 */         int j = context.random().nextInt(list.size());
/* 37 */         StructurePiece structurePiece = list.remove(j);
/* 38 */         structurePiece.fillOpenings((StructurePiece)start, (StructurePiecesHolder)collector, (Random)context.random());
/*    */       } 
/*    */       
/* 41 */       collector.shiftInto(context.chunkGenerator().getSeaLevel(), context.chunkGenerator().getMinimumY(), (Random)context.random(), 10);
/* 42 */     } while (collector.isEmpty() || start.portalRoom == null);
/*    */   }
/*    */ 
/*    */   
/*    */   public StructureType<?> getType() {
/* 47 */     return StructureType.STRONGHOLD;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\StrongholdStructure.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */