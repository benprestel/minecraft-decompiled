/*     */ package net.minecraft.world.gen.blockpredicate;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.List;
/*     */ import java.util.function.BiPredicate;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ 
/*     */ public interface BlockPredicate extends BiPredicate<StructureWorldAccess, BlockPos> {
/*     */   public static final Codec<BlockPredicate> BASE_CODEC = Registries.BLOCK_PREDICATE_TYPE.getCodec().dispatch(BlockPredicate::getType, BlockPredicateType::codec);
/*     */   public static final BlockPredicate IS_AIR = matchingBlocks(new Block[] { Blocks.AIR });
/*     */   public static final BlockPredicate IS_AIR_OR_WATER = matchingBlocks(new Block[] { Blocks.AIR, Blocks.WATER });
/*     */   
/*     */   BlockPredicateType<?> getType();
/*     */   
/*     */   static BlockPredicate allOf(List<BlockPredicate> predicates) {
/*  27 */     return new AllOfBlockPredicate(predicates);
/*     */   }
/*     */   
/*     */   static BlockPredicate allOf(BlockPredicate... predicates) {
/*  31 */     return allOf(List.of(predicates));
/*     */   }
/*     */   
/*     */   static BlockPredicate bothOf(BlockPredicate first, BlockPredicate second) {
/*  35 */     return allOf(List.of(first, second));
/*     */   }
/*     */   
/*     */   static BlockPredicate anyOf(List<BlockPredicate> predicates) {
/*  39 */     return new AnyOfBlockPredicate(predicates);
/*     */   }
/*     */   
/*     */   static BlockPredicate anyOf(BlockPredicate... predicates) {
/*  43 */     return anyOf(List.of(predicates));
/*     */   }
/*     */   
/*     */   static BlockPredicate eitherOf(BlockPredicate first, BlockPredicate second) {
/*  47 */     return anyOf(List.of(first, second));
/*     */   }
/*     */   
/*     */   static BlockPredicate matchingBlocks(Vec3i offset, List<Block> blocks) {
/*  51 */     return new MatchingBlocksBlockPredicate(offset, (RegistryEntryList<Block>)RegistryEntryList.of(Block::getRegistryEntry, blocks));
/*     */   }
/*     */   
/*     */   static BlockPredicate matchingBlocks(List<Block> blocks) {
/*  55 */     return matchingBlocks(Vec3i.ZERO, blocks);
/*     */   }
/*     */   
/*     */   static BlockPredicate matchingBlocks(Vec3i offset, Block... blocks) {
/*  59 */     return matchingBlocks(offset, List.of(blocks));
/*     */   }
/*     */   
/*     */   static BlockPredicate matchingBlocks(Block... blocks) {
/*  63 */     return matchingBlocks(Vec3i.ZERO, blocks);
/*     */   }
/*     */   
/*     */   static BlockPredicate matchingBlockTag(Vec3i offset, TagKey<Block> tag) {
/*  67 */     return new MatchingBlockTagPredicate(offset, tag);
/*     */   }
/*     */   
/*     */   static BlockPredicate matchingBlockTag(TagKey<Block> offset) {
/*  71 */     return matchingBlockTag(Vec3i.ZERO, offset);
/*     */   }
/*     */   
/*     */   static BlockPredicate matchingFluids(Vec3i offset, List<Fluid> fluids) {
/*  75 */     return new MatchingFluidsBlockPredicate(offset, (RegistryEntryList<Fluid>)RegistryEntryList.of(Fluid::getRegistryEntry, fluids));
/*     */   }
/*     */   
/*     */   static BlockPredicate matchingFluids(Vec3i offset, Fluid... fluids) {
/*  79 */     return matchingFluids(offset, List.of(fluids));
/*     */   }
/*     */   
/*     */   static BlockPredicate matchingFluids(Fluid... fluids) {
/*  83 */     return matchingFluids(Vec3i.ZERO, fluids);
/*     */   }
/*     */   
/*     */   static BlockPredicate not(BlockPredicate predicate) {
/*  87 */     return new NotBlockPredicate(predicate);
/*     */   }
/*     */   
/*     */   static BlockPredicate replaceable(Vec3i offset) {
/*  91 */     return new ReplaceableBlockPredicate(offset);
/*     */   }
/*     */   
/*     */   static BlockPredicate replaceable() {
/*  95 */     return replaceable(Vec3i.ZERO);
/*     */   }
/*     */   
/*     */   static BlockPredicate wouldSurvive(BlockState state, Vec3i offset) {
/*  99 */     return new WouldSurviveBlockPredicate(offset, state);
/*     */   }
/*     */   
/*     */   static BlockPredicate hasSturdyFace(Vec3i offset, Direction face) {
/* 103 */     return new HasSturdyFacePredicate(offset, face);
/*     */   }
/*     */   
/*     */   static BlockPredicate hasSturdyFace(Direction face) {
/* 107 */     return hasSturdyFace(Vec3i.ZERO, face);
/*     */   }
/*     */   
/*     */   static BlockPredicate solid(Vec3i offset) {
/* 111 */     return new SolidBlockPredicate(offset);
/*     */   }
/*     */   
/*     */   static BlockPredicate solid() {
/* 115 */     return solid(Vec3i.ZERO);
/*     */   }
/*     */   
/*     */   static BlockPredicate noFluid() {
/* 119 */     return noFluid(Vec3i.ZERO);
/*     */   }
/*     */   
/*     */   static BlockPredicate noFluid(Vec3i offset) {
/* 123 */     return matchingFluids(offset, new Fluid[] { Fluids.EMPTY });
/*     */   }
/*     */   
/*     */   static BlockPredicate insideWorldBounds(Vec3i offset) {
/* 127 */     return new InsideWorldBoundsBlockPredicate(offset);
/*     */   }
/*     */   
/*     */   static BlockPredicate alwaysTrue() {
/* 131 */     return AlwaysTrueBlockPredicate.instance;
/*     */   }
/*     */   
/*     */   static BlockPredicate unobstructed(Vec3i offset) {
/* 135 */     return new UnobstructedBlockPredicate(offset);
/*     */   }
/*     */   
/*     */   static BlockPredicate unobstructed() {
/* 139 */     return unobstructed(Vec3i.ZERO);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\blockpredicate\BlockPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */