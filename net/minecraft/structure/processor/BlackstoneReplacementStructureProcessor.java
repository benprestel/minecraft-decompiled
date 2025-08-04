/*    */ package net.minecraft.structure.processor;
/*    */ 
/*    */ import com.google.common.collect.Maps;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.SlabBlock;
/*    */ import net.minecraft.block.StairsBlock;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.structure.StructurePlacementData;
/*    */ import net.minecraft.structure.StructureTemplate;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ 
/*    */ public class BlackstoneReplacementStructureProcessor
/*    */   extends StructureProcessor
/*    */ {
/* 23 */   public static final MapCodec<BlackstoneReplacementStructureProcessor> CODEC = MapCodec.unit(() -> INSTANCE); public static final BlackstoneReplacementStructureProcessor INSTANCE = new BlackstoneReplacementStructureProcessor();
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
/*    */   private final Map<Block, Block> replacementMap;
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
/*    */   private BlackstoneReplacementStructureProcessor() {
/* 53 */     this.replacementMap = (Map<Block, Block>)Util.make(Maps.newHashMap(), replacements -> {
/*    */           replacements.put(Blocks.COBBLESTONE, Blocks.BLACKSTONE); replacements.put(Blocks.MOSSY_COBBLESTONE, Blocks.BLACKSTONE); replacements.put(Blocks.STONE, Blocks.POLISHED_BLACKSTONE); replacements.put(Blocks.STONE_BRICKS, Blocks.POLISHED_BLACKSTONE_BRICKS); replacements.put(Blocks.MOSSY_STONE_BRICKS, Blocks.POLISHED_BLACKSTONE_BRICKS); replacements.put(Blocks.COBBLESTONE_STAIRS, Blocks.BLACKSTONE_STAIRS); replacements.put(Blocks.MOSSY_COBBLESTONE_STAIRS, Blocks.BLACKSTONE_STAIRS); replacements.put(Blocks.STONE_STAIRS, Blocks.POLISHED_BLACKSTONE_STAIRS); replacements.put(Blocks.STONE_BRICK_STAIRS, Blocks.POLISHED_BLACKSTONE_BRICK_STAIRS); replacements.put(Blocks.MOSSY_STONE_BRICK_STAIRS, Blocks.POLISHED_BLACKSTONE_BRICK_STAIRS); replacements.put(Blocks.COBBLESTONE_SLAB, Blocks.BLACKSTONE_SLAB); replacements.put(Blocks.MOSSY_COBBLESTONE_SLAB, Blocks.BLACKSTONE_SLAB); replacements.put(Blocks.SMOOTH_STONE_SLAB, Blocks.POLISHED_BLACKSTONE_SLAB); replacements.put(Blocks.STONE_SLAB, Blocks.POLISHED_BLACKSTONE_SLAB);
/*    */           replacements.put(Blocks.STONE_BRICK_SLAB, Blocks.POLISHED_BLACKSTONE_BRICK_SLAB);
/*    */           replacements.put(Blocks.MOSSY_STONE_BRICK_SLAB, Blocks.POLISHED_BLACKSTONE_BRICK_SLAB);
/*    */           replacements.put(Blocks.STONE_BRICK_WALL, Blocks.POLISHED_BLACKSTONE_BRICK_WALL);
/*    */           replacements.put(Blocks.MOSSY_STONE_BRICK_WALL, Blocks.POLISHED_BLACKSTONE_BRICK_WALL);
/*    */           replacements.put(Blocks.COBBLESTONE_WALL, Blocks.BLACKSTONE_WALL);
/*    */           replacements.put(Blocks.MOSSY_COBBLESTONE_WALL, Blocks.BLACKSTONE_WALL);
/*    */           replacements.put(Blocks.CHISELED_STONE_BRICKS, Blocks.CHISELED_POLISHED_BLACKSTONE);
/*    */           replacements.put(Blocks.CRACKED_STONE_BRICKS, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS);
/*    */           replacements.put(Blocks.IRON_BARS, Blocks.CHAIN);
/* 64 */         }); } public StructureTemplate.StructureBlockInfo process(WorldView world, BlockPos pos, BlockPos pivot, StructureTemplate.StructureBlockInfo originalBlockInfo, StructureTemplate.StructureBlockInfo currentBlockInfo, StructurePlacementData data) { Block block = this.replacementMap.get(currentBlockInfo.state().getBlock());
/* 65 */     if (block == null) {
/* 66 */       return currentBlockInfo;
/*    */     }
/* 68 */     BlockState blockState = currentBlockInfo.state();
/* 69 */     BlockState blockState2 = block.getDefaultState();
/* 70 */     if (blockState.contains((Property)StairsBlock.FACING)) {
/* 71 */       blockState2 = (BlockState)blockState2.with((Property)StairsBlock.FACING, blockState.get((Property)StairsBlock.FACING));
/*    */     }
/*    */     
/* 74 */     if (blockState.contains((Property)StairsBlock.HALF)) {
/* 75 */       blockState2 = (BlockState)blockState2.with((Property)StairsBlock.HALF, blockState.get((Property)StairsBlock.HALF));
/*    */     }
/*    */     
/* 78 */     if (blockState.contains((Property)SlabBlock.TYPE)) {
/* 79 */       blockState2 = (BlockState)blockState2.with((Property)SlabBlock.TYPE, blockState.get((Property)SlabBlock.TYPE));
/*    */     }
/*    */     
/* 82 */     return new StructureTemplate.StructureBlockInfo(currentBlockInfo.pos(), blockState2, currentBlockInfo.nbt()); }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected StructureProcessorType<?> getType() {
/* 88 */     return StructureProcessorType.BLACKSTONE_REPLACE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\processor\BlackstoneReplacementStructureProcessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */