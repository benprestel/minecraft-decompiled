/*    */ package net.minecraft.structure.processor;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.structure.StructurePlacementData;
/*    */ import net.minecraft.structure.StructureTemplate;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.ServerWorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class StructureProcessor
/*    */ {
/*    */   @Nullable
/*    */   public StructureTemplate.StructureBlockInfo process(WorldView world, BlockPos pos, BlockPos pivot, StructureTemplate.StructureBlockInfo originalBlockInfo, StructureTemplate.StructureBlockInfo currentBlockInfo, StructurePlacementData data) {
/* 21 */     return currentBlockInfo;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected abstract StructureProcessorType<?> getType();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<StructureTemplate.StructureBlockInfo> reprocess(ServerWorldAccess world, BlockPos pos, BlockPos pivot, List<StructureTemplate.StructureBlockInfo> originalBlockInfos, List<StructureTemplate.StructureBlockInfo> currentBlockInfos, StructurePlacementData data) {
/* 34 */     return currentBlockInfos;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\processor\StructureProcessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */