/*    */ package net.minecraft.structure.processor;
/*    */ 
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.command.argument.BlockArgumentParser;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.structure.StructurePlacementData;
/*    */ import net.minecraft.structure.StructureTemplate;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.WorldView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ 
/*    */ public class JigsawReplacementStructureProcessor
/*    */   extends StructureProcessor
/*    */ {
/* 21 */   private static final Logger LOGGER = LogUtils.getLogger(); public static final MapCodec<JigsawReplacementStructureProcessor> CODEC = MapCodec.unit(() -> INSTANCE); public static final JigsawReplacementStructureProcessor INSTANCE = new JigsawReplacementStructureProcessor();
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
/*    */   @Nullable
/*    */   public StructureTemplate.StructureBlockInfo process(WorldView world, BlockPos pos, BlockPos pivot, StructureTemplate.StructureBlockInfo originalBlockInfo, StructureTemplate.StructureBlockInfo currentBlockInfo, StructurePlacementData data) {
/* 38 */     BlockState blockState = currentBlockInfo.state();
/* 39 */     if (blockState.isOf(Blocks.JIGSAW)) {
/* 40 */       BlockState blockState2; if (currentBlockInfo.nbt() == null) {
/* 41 */         LOGGER.warn("Jigsaw block at {} is missing nbt, will not replace", pos);
/* 42 */         return currentBlockInfo;
/*    */       } 
/* 44 */       String string = currentBlockInfo.nbt().getString("final_state", "minecraft:air");
/*    */ 
/*    */       
/*    */       try {
/* 48 */         BlockArgumentParser.BlockResult blockResult = BlockArgumentParser.block(world.createCommandRegistryWrapper(RegistryKeys.BLOCK), string, true);
/* 49 */         blockState2 = blockResult.blockState();
/* 50 */       } catch (CommandSyntaxException commandSyntaxException) {
/* 51 */         LOGGER.error("Failed to parse jigsaw replacement state '{}' at {}: {}", new Object[] { string, pos, commandSyntaxException.getMessage() });
/* 52 */         return null;
/*    */       } 
/*    */       
/* 55 */       return blockState2.isOf(Blocks.STRUCTURE_VOID) ? null : new StructureTemplate.StructureBlockInfo(currentBlockInfo.pos(), blockState2, null);
/*    */     } 
/*    */     
/* 58 */     return currentBlockInfo;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected StructureProcessorType<?> getType() {
/* 64 */     return StructureProcessorType.JIGSAW_REPLACEMENT;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\processor\JigsawReplacementStructureProcessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */