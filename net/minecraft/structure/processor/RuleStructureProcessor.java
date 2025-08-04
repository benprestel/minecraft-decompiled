/*    */ package net.minecraft.structure.processor;
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import com.google.common.collect.UnmodifiableIterator;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.structure.StructurePlacementData;
/*    */ import net.minecraft.structure.StructureTemplate;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class RuleStructureProcessor extends StructureProcessor {
/*    */   public static final MapCodec<RuleStructureProcessor> CODEC;
/*    */   
/*    */   static {
/* 19 */     CODEC = StructureProcessorRule.CODEC.listOf().fieldOf("rules").xmap(RuleStructureProcessor::new, processor -> processor.rules);
/*    */   }
/*    */   private final ImmutableList<StructureProcessorRule> rules;
/*    */   public RuleStructureProcessor(List<? extends StructureProcessorRule> rules) {
/* 23 */     this.rules = ImmutableList.copyOf(rules);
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
/*    */   @Nullable
/*    */   public StructureTemplate.StructureBlockInfo process(WorldView world, BlockPos pos, BlockPos pivot, StructureTemplate.StructureBlockInfo originalBlockInfo, StructureTemplate.StructureBlockInfo currentBlockInfo, StructurePlacementData data) {
/* 36 */     Random random = Random.create(MathHelper.hashCode((Vec3i)currentBlockInfo.pos()));
/* 37 */     BlockState blockState = world.getBlockState(currentBlockInfo.pos());
/*    */     
/* 39 */     for (UnmodifiableIterator<StructureProcessorRule> unmodifiableIterator = this.rules.iterator(); unmodifiableIterator.hasNext(); ) { StructureProcessorRule structureProcessorRule = unmodifiableIterator.next();
/* 40 */       if (structureProcessorRule.test(currentBlockInfo.state(), blockState, originalBlockInfo.pos(), currentBlockInfo.pos(), pivot, random))
/*    */       {
/* 42 */         return new StructureTemplate.StructureBlockInfo(currentBlockInfo.pos(), structureProcessorRule.getOutputState(), structureProcessorRule.getOutputNbt(random, currentBlockInfo.nbt()));
/*    */       } }
/*    */ 
/*    */ 
/*    */     
/* 47 */     return currentBlockInfo;
/*    */   }
/*    */ 
/*    */   
/*    */   protected StructureProcessorType<?> getType() {
/* 52 */     return StructureProcessorType.RULE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\processor\RuleStructureProcessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */