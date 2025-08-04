/*     */ package net.minecraft.structure.processor;
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.StairsBlock;
/*     */ import net.minecraft.block.enums.BlockHalf;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.structure.StructurePlacementData;
/*     */ import net.minecraft.structure.StructureTemplate;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BlockAgeStructureProcessor extends StructureProcessor {
/*     */   public static final MapCodec<BlockAgeStructureProcessor> CODEC;
/*     */   private static final float field_31681 = 0.5F;
/*  23 */   private static final BlockState[] AGEABLE_SLABS = new BlockState[] { Blocks.STONE_SLAB.getDefaultState(), Blocks.STONE_BRICK_SLAB.getDefaultState() }; private static final float field_31682 = 0.5F; private static final float field_31683 = 0.15F; private final float mossiness; static { CODEC = Codec.FLOAT.fieldOf("mossiness").xmap(BlockAgeStructureProcessor::new, processor -> Float.valueOf(processor.mossiness)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockAgeStructureProcessor(float mossiness) {
/*  31 */     this.mossiness = mossiness;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public StructureTemplate.StructureBlockInfo process(WorldView world, BlockPos pos, BlockPos pivot, StructureTemplate.StructureBlockInfo originalBlockInfo, StructureTemplate.StructureBlockInfo currentBlockInfo, StructurePlacementData data) {
/*  44 */     Random random = data.getRandom(currentBlockInfo.pos());
/*  45 */     BlockState blockState = currentBlockInfo.state();
/*  46 */     BlockPos blockPos = currentBlockInfo.pos();
/*  47 */     BlockState blockState2 = null;
/*  48 */     if (blockState.isOf(Blocks.STONE_BRICKS) || blockState.isOf(Blocks.STONE) || blockState.isOf(Blocks.CHISELED_STONE_BRICKS)) {
/*  49 */       blockState2 = processBlocks(random);
/*  50 */     } else if (blockState.isIn(BlockTags.STAIRS)) {
/*  51 */       blockState2 = processStairs(random, currentBlockInfo.state());
/*  52 */     } else if (blockState.isIn(BlockTags.SLABS)) {
/*  53 */       blockState2 = processSlabs(random);
/*  54 */     } else if (blockState.isIn(BlockTags.WALLS)) {
/*  55 */       blockState2 = processWalls(random);
/*  56 */     } else if (blockState.isOf(Blocks.OBSIDIAN)) {
/*  57 */       blockState2 = processObsidian(random);
/*     */     } 
/*     */     
/*  60 */     return (blockState2 != null) ? new StructureTemplate.StructureBlockInfo(blockPos, blockState2, currentBlockInfo.nbt()) : currentBlockInfo;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private BlockState processBlocks(Random random) {
/*  65 */     if (random.nextFloat() >= 0.5F) {
/*  66 */       return null;
/*     */     }
/*  68 */     BlockState[] blockStates = { Blocks.CRACKED_STONE_BRICKS.getDefaultState(), randomStairProperties(random, Blocks.STONE_BRICK_STAIRS) };
/*  69 */     BlockState[] blockStates2 = { Blocks.MOSSY_STONE_BRICKS.getDefaultState(), randomStairProperties(random, Blocks.MOSSY_STONE_BRICK_STAIRS) };
/*  70 */     return process(random, blockStates, blockStates2);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private BlockState processStairs(Random random, BlockState state) {
/*  76 */     Direction direction = (Direction)state.get((Property)StairsBlock.FACING);
/*  77 */     BlockHalf blockHalf = (BlockHalf)state.get((Property)StairsBlock.HALF);
/*  78 */     if (random.nextFloat() >= 0.5F) {
/*  79 */       return null;
/*     */     }
/*     */ 
/*     */     
/*  83 */     BlockState[] blockStates = { (BlockState)((BlockState)Blocks.MOSSY_STONE_BRICK_STAIRS.getDefaultState().with((Property)StairsBlock.FACING, (Comparable)direction)).with((Property)StairsBlock.HALF, (Comparable)blockHalf), Blocks.MOSSY_STONE_BRICK_SLAB.getDefaultState() };
/*     */     
/*  85 */     return process(random, AGEABLE_SLABS, blockStates);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private BlockState processSlabs(Random random) {
/*  91 */     return (random.nextFloat() < this.mossiness) ? Blocks.MOSSY_STONE_BRICK_SLAB.getDefaultState() : null;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private BlockState processWalls(Random random) {
/*  96 */     return (random.nextFloat() < this.mossiness) ? Blocks.MOSSY_STONE_BRICK_WALL.getDefaultState() : null;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private BlockState processObsidian(Random random) {
/* 101 */     return (random.nextFloat() < 0.15F) ? Blocks.CRYING_OBSIDIAN.getDefaultState() : null;
/*     */   }
/*     */   
/*     */   private static BlockState randomStairProperties(Random random, Block stairs) {
/* 105 */     return (BlockState)((BlockState)stairs.getDefaultState()
/* 106 */       .with((Property)StairsBlock.FACING, (Comparable)Direction.Type.HORIZONTAL.random(random)))
/* 107 */       .with((Property)StairsBlock.HALF, (Comparable)Util.getRandom((Object[])BlockHalf.values(), random));
/*     */   }
/*     */   
/*     */   private BlockState process(Random random, BlockState[] regularStates, BlockState[] mossyStates) {
/* 111 */     return (random.nextFloat() < this.mossiness) ? randomState(random, mossyStates) : randomState(random, regularStates);
/*     */   }
/*     */   
/*     */   private static BlockState randomState(Random random, BlockState[] states) {
/* 115 */     return states[random.nextInt(states.length)];
/*     */   }
/*     */ 
/*     */   
/*     */   protected StructureProcessorType<?> getType() {
/* 120 */     return StructureProcessorType.BLOCK_AGE;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\processor\BlockAgeStructureProcessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */