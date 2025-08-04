/*    */ package net.minecraft.structure.processor;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ import net.minecraft.structure.StructureTemplate;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.gen.feature.Feature;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ProtectedBlocksStructureProcessor extends StructureProcessor {
/*    */   public final TagKey<Block> protectedBlocksTag;
/*    */   
/*    */   static {
/* 17 */     CODEC = TagKey.codec(RegistryKeys.BLOCK).xmap(ProtectedBlocksStructureProcessor::new, processor -> processor.protectedBlocksTag).fieldOf("value");
/*    */   }
/*    */   public static final MapCodec<ProtectedBlocksStructureProcessor> CODEC;
/*    */   public ProtectedBlocksStructureProcessor(TagKey<Block> protectedBlocksTag) {
/* 21 */     this.protectedBlocksTag = protectedBlocksTag;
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
/* 34 */     return Feature.notInBlockTagPredicate(this.protectedBlocksTag).test(world.getBlockState(currentBlockInfo.pos())) ? currentBlockInfo : null;
/*    */   }
/*    */ 
/*    */   
/*    */   protected StructureProcessorType<?> getType() {
/* 39 */     return StructureProcessorType.PROTECTED_BLOCKS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\processor\ProtectedBlocksStructureProcessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */