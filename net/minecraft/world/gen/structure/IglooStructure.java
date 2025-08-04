/*    */ package net.minecraft.world.gen.structure;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.structure.IglooGenerator;
/*    */ import net.minecraft.structure.StructurePiecesCollector;
/*    */ import net.minecraft.structure.StructurePiecesHolder;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.math.random.ChunkRandom;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.Heightmap;
/*    */ 
/*    */ public class IglooStructure extends Structure {
/*    */   public IglooStructure(Structure.Config config) {
/* 17 */     super(config);
/*    */   }
/*    */   public static final MapCodec<IglooStructure> CODEC = createCodec(IglooStructure::new);
/*    */   
/*    */   public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) {
/* 22 */     return getStructurePosition(context, Heightmap.Type.WORLD_SURFACE_WG, collector -> addPieces(collector, context));
/*    */   }
/*    */   
/*    */   private void addPieces(StructurePiecesCollector collector, Structure.Context context) {
/* 26 */     ChunkPos chunkPos = context.chunkPos();
/* 27 */     ChunkRandom chunkRandom = context.random();
/* 28 */     BlockPos blockPos = new BlockPos(chunkPos.getStartX(), 90, chunkPos.getStartZ());
/* 29 */     BlockRotation blockRotation = BlockRotation.random((Random)chunkRandom);
/* 30 */     IglooGenerator.addPieces(context.structureTemplateManager(), blockPos, blockRotation, (StructurePiecesHolder)collector, (Random)chunkRandom);
/*    */   }
/*    */ 
/*    */   
/*    */   public StructureType<?> getType() {
/* 35 */     return StructureType.IGLOO;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\IglooStructure.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */