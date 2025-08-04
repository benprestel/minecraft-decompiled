/*    */ package net.minecraft.world.gen.structure;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.structure.BuriedTreasureGenerator;
/*    */ import net.minecraft.structure.StructurePiece;
/*    */ import net.minecraft.structure.StructurePiecesCollector;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.Heightmap;
/*    */ 
/*    */ public class BuriedTreasureStructure extends Structure {
/*    */   public BuriedTreasureStructure(Structure.Config config) {
/* 14 */     super(config);
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) {
/* 19 */     return getStructurePosition(context, Heightmap.Type.OCEAN_FLOOR_WG, collector -> addPieces(collector, context));
/*    */   }
/*    */   public static final MapCodec<BuriedTreasureStructure> CODEC = createCodec(BuriedTreasureStructure::new);
/*    */   private static void addPieces(StructurePiecesCollector collector, Structure.Context context) {
/* 23 */     BlockPos blockPos = new BlockPos(context.chunkPos().getOffsetX(9), 90, context.chunkPos().getOffsetZ(9));
/* 24 */     collector.addPiece((StructurePiece)new BuriedTreasureGenerator.Piece(blockPos));
/*    */   }
/*    */ 
/*    */   
/*    */   public StructureType<?> getType() {
/* 29 */     return StructureType.BURIED_TREASURE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\BuriedTreasureStructure.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */