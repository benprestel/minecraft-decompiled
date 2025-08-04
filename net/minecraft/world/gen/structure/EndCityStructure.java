/*    */ package net.minecraft.world.gen.structure;
/*    */ import com.google.common.collect.Lists;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.structure.EndCityGenerator;
/*    */ import net.minecraft.structure.StructurePiece;
/*    */ import net.minecraft.structure.StructurePiecesCollector;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class EndCityStructure extends Structure {
/*    */   public EndCityStructure(Structure.Config config) {
/* 17 */     super(config);
/*    */   }
/*    */   public static final MapCodec<EndCityStructure> CODEC = createCodec(EndCityStructure::new);
/*    */   
/*    */   public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) {
/* 22 */     BlockRotation blockRotation = BlockRotation.random((Random)context.random());
/* 23 */     BlockPos blockPos = getShiftedPos(context, blockRotation);
/* 24 */     if (blockPos.getY() < 60)
/* 25 */       return Optional.empty(); 
/* 26 */     return Optional.of(new Structure.StructurePosition(blockPos, collector -> addPieces(collector, blockPos, blockRotation, context)));
/*    */   }
/*    */   
/*    */   private void addPieces(StructurePiecesCollector collector, BlockPos pos, BlockRotation rotation, Structure.Context context) {
/* 30 */     List<StructurePiece> list = Lists.newArrayList();
/* 31 */     EndCityGenerator.addPieces(context.structureTemplateManager(), pos, rotation, list, (Random)context.random());
/* 32 */     Objects.requireNonNull(collector); list.forEach(collector::addPiece);
/*    */   }
/*    */ 
/*    */   
/*    */   public StructureType<?> getType() {
/* 37 */     return StructureType.END_CITY;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\EndCityStructure.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */