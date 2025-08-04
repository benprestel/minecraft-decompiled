/*    */ package net.minecraft.structure.processor;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.structure.StructurePlacementData;
/*    */ import net.minecraft.structure.StructureTemplate;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class BlockRotStructureProcessor extends StructureProcessor {
/*    */   static {
/* 20 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryCodecs.entryList(RegistryKeys.BLOCK).optionalFieldOf("rottable_blocks").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("integrity").forGetter(())).apply((Applicative)instance, BlockRotStructureProcessor::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<BlockRotStructureProcessor> CODEC;
/*    */   
/*    */   private final Optional<RegistryEntryList<Block>> rottableBlocks;
/*    */   private final float integrity;
/*    */   
/*    */   public BlockRotStructureProcessor(RegistryEntryList<Block> rottableBlocks, float integrity) {
/* 30 */     this(Optional.of(rottableBlocks), integrity);
/*    */   }
/*    */   
/*    */   public BlockRotStructureProcessor(float integrity) {
/* 34 */     this(Optional.empty(), integrity);
/*    */   }
/*    */   
/*    */   private BlockRotStructureProcessor(Optional<RegistryEntryList<Block>> rottableBlocks, float integrity) {
/* 38 */     this.integrity = integrity;
/* 39 */     this.rottableBlocks = rottableBlocks;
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
/* 52 */     Random random = data.getRandom(currentBlockInfo.pos());
/* 53 */     if ((this.rottableBlocks.isPresent() && !originalBlockInfo.state().isIn(this.rottableBlocks.get())) || random.nextFloat() <= this.integrity)
/*    */     {
/*    */       
/* 56 */       return currentBlockInfo; } 
/*    */     return null;
/*    */   }
/*    */   
/*    */   protected StructureProcessorType<?> getType() {
/* 61 */     return StructureProcessorType.BLOCK_ROT;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\processor\BlockRotStructureProcessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */