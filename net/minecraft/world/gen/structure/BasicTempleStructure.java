/*    */ package net.minecraft.world.gen.structure;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.structure.StructurePiece;
/*    */ import net.minecraft.structure.StructurePiecesCollector;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.math.random.ChunkRandom;
/*    */ import net.minecraft.world.Heightmap;
/*    */ 
/*    */ public abstract class BasicTempleStructure extends Structure {
/*    */   private final Constructor constructor;
/*    */   private final int width;
/*    */   private final int height;
/*    */   
/*    */   protected BasicTempleStructure(Constructor constructor, int width, int height, Structure.Config config) {
/* 16 */     super(config);
/* 17 */     this.constructor = constructor;
/* 18 */     this.width = width;
/* 19 */     this.height = height;
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) {
/* 24 */     if (getMinCornerHeight(context, this.width, this.height) < context.chunkGenerator().getSeaLevel())
/* 25 */       return Optional.empty(); 
/* 26 */     return getStructurePosition(context, Heightmap.Type.WORLD_SURFACE_WG, collector -> addPieces(collector, context));
/*    */   }
/*    */   
/*    */   private void addPieces(StructurePiecesCollector collector, Structure.Context context) {
/* 30 */     ChunkPos chunkPos = context.chunkPos();
/* 31 */     collector.addPiece(this.constructor.construct(context.random(), chunkPos.getStartX(), chunkPos.getStartZ()));
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   protected static interface Constructor {
/*    */     StructurePiece construct(ChunkRandom param1ChunkRandom, int param1Int1, int param1Int2);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\BasicTempleStructure.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */