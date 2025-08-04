/*    */ package net.minecraft.world.gen.structure;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.structure.ShipwreckGenerator;
/*    */ import net.minecraft.structure.StructurePiecesCollector;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.math.BlockBox;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.Heightmap;
/*    */ 
/*    */ public class ShipwreckStructure extends Structure {
/*    */   static {
/* 16 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)configCodecBuilder(instance), (App)Codec.BOOL.fieldOf("is_beached").forGetter(())).apply((Applicative)instance, ShipwreckStructure::new));
/*    */   }
/*    */   public static final MapCodec<ShipwreckStructure> CODEC;
/*    */   public final boolean beached;
/*    */   
/*    */   public ShipwreckStructure(Structure.Config config, boolean beached) {
/* 22 */     super(config);
/* 23 */     this.beached = beached;
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) {
/* 28 */     Heightmap.Type type = this.beached ? Heightmap.Type.WORLD_SURFACE_WG : Heightmap.Type.OCEAN_FLOOR_WG;
/* 29 */     return getStructurePosition(context, type, collector -> addPieces(collector, context));
/*    */   }
/*    */   
/*    */   private void addPieces(StructurePiecesCollector collector, Structure.Context context) {
/* 33 */     BlockRotation blockRotation = BlockRotation.random((Random)context.random());
/* 34 */     BlockPos blockPos = new BlockPos(context.chunkPos().getStartX(), 90, context.chunkPos().getStartZ());
/*    */     
/* 36 */     ShipwreckGenerator.Piece piece = ShipwreckGenerator.addParts(context.structureTemplateManager(), blockPos, blockRotation, (StructurePiecesHolder)collector, (Random)context.random(), this.beached);
/*    */     
/* 38 */     if (piece.isTooLargeForNormalGeneration()) {
/* 39 */       int j; BlockBox blockBox = piece.getBoundingBox();
/*    */       
/* 41 */       if (this.beached) {
/* 42 */         int i = Structure.getMinCornerHeight(context, blockBox.getMinX(), blockBox.getBlockCountX(), blockBox.getMinZ(), blockBox.getBlockCountZ());
/* 43 */         j = piece.findGroundedY(i, (Random)context.random());
/*    */       } else {
/* 45 */         j = Structure.getAverageCornerHeights(context, blockBox.getMinX(), blockBox.getBlockCountX(), blockBox.getMinZ(), blockBox.getBlockCountZ());
/*    */       } 
/*    */       
/* 48 */       piece.setY(j);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public StructureType<?> getType() {
/* 54 */     return StructureType.SHIPWRECK;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\ShipwreckStructure.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */