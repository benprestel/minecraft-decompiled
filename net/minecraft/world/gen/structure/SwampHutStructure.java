/*    */ package net.minecraft.world.gen.structure;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.structure.StructurePiece;
/*    */ import net.minecraft.structure.StructurePiecesCollector;
/*    */ import net.minecraft.structure.SwampHutGenerator;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.Heightmap;
/*    */ 
/*    */ public class SwampHutStructure extends Structure {
/*    */   public SwampHutStructure(Structure.Config config) {
/* 13 */     super(config);
/*    */   }
/*    */   public static final MapCodec<SwampHutStructure> CODEC = createCodec(SwampHutStructure::new);
/*    */   
/*    */   public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) {
/* 18 */     return getStructurePosition(context, Heightmap.Type.WORLD_SURFACE_WG, collector -> addPieces(collector, context));
/*    */   }
/*    */   
/*    */   private static void addPieces(StructurePiecesCollector collector, Structure.Context context) {
/* 22 */     collector.addPiece((StructurePiece)new SwampHutGenerator((Random)context.random(), context.chunkPos().getStartX(), context.chunkPos().getStartZ()));
/*    */   }
/*    */ 
/*    */   
/*    */   public StructureType<?> getType() {
/* 27 */     return StructureType.SWAMP_HUT;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\SwampHutStructure.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */