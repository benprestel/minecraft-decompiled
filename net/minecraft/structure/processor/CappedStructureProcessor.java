/*    */ package net.minecraft.structure.processor;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*    */ import it.unimi.dsi.fastutil.ints.IntIterator;
/*    */ import java.util.List;
/*    */ import net.minecraft.structure.StructureTemplate;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.ServerWorldAccess;
/*    */ 
/*    */ public class CappedStructureProcessor extends StructureProcessor {
/*    */   public static final MapCodec<CappedStructureProcessor> CODEC;
/*    */   private final StructureProcessor delegate;
/*    */   private final IntProvider limit;
/*    */   
/*    */   static {
/* 19 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)StructureProcessorType.CODEC.fieldOf("delegate").forGetter(()), (App)IntProvider.POSITIVE_CODEC.fieldOf("limit").forGetter(())).apply((Applicative)instance, CappedStructureProcessor::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public CappedStructureProcessor(StructureProcessor delegate, IntProvider limit) {
/* 29 */     this.delegate = delegate;
/* 30 */     this.limit = limit;
/*    */   }
/*    */ 
/*    */   
/*    */   protected StructureProcessorType<?> getType() {
/* 35 */     return StructureProcessorType.CAPPED;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final List<StructureTemplate.StructureBlockInfo> reprocess(ServerWorldAccess world, BlockPos pos, BlockPos pivot, List<StructureTemplate.StructureBlockInfo> originalBlockInfos, List<StructureTemplate.StructureBlockInfo> currentBlockInfos, StructurePlacementData data) {
/* 47 */     if (this.limit.getMax() == 0 || currentBlockInfos.isEmpty())
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 81 */       return currentBlockInfos; }  if (originalBlockInfos.size() != currentBlockInfos.size()) { Util.logErrorOrPause("Original block info list not in sync with processed list, skipping processing. Original size: " + originalBlockInfos.size() + ", Processed size: " + currentBlockInfos.size()); return currentBlockInfos; }  Random random = Random.create(world.toServerWorld().getSeed()).nextSplitter().split(pos); int i = Math.min(this.limit.get(random), currentBlockInfos.size()); if (i < 1) return currentBlockInfos;  IntArrayList intArrayList = Util.shuffle(IntStream.range(0, currentBlockInfos.size()), random); IntIterator intIterator = intArrayList.intIterator(); int j = 0; while (intIterator.hasNext() && j < i) { int k = intIterator.nextInt(); StructureTemplate.StructureBlockInfo structureBlockInfo = originalBlockInfos.get(k); StructureTemplate.StructureBlockInfo structureBlockInfo2 = currentBlockInfos.get(k); StructureTemplate.StructureBlockInfo structureBlockInfo3 = this.delegate.process((WorldView)world, pos, pivot, structureBlockInfo, structureBlockInfo2, data); if (structureBlockInfo3 != null && !structureBlockInfo2.equals(structureBlockInfo3)) { j++; currentBlockInfos.set(k, structureBlockInfo3); }  }  return currentBlockInfos;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\processor\CappedStructureProcessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */