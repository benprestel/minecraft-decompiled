/*    */ package net.minecraft.world.gen.root;
/*    */ 
/*    */ import com.mojang.datafixers.Products;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiConsumer;
/*    */ import net.minecraft.block.AbstractBlock;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.tag.FluidTags;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.TestableWorld;
/*    */ import net.minecraft.world.gen.feature.TreeFeature;
/*    */ import net.minecraft.world.gen.feature.TreeFeatureConfig;
/*    */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*    */ 
/*    */ public abstract class RootPlacer {
/*    */   public static final Codec<RootPlacer> TYPE_CODEC = Registries.ROOT_PLACER_TYPE.getCodec().dispatch(RootPlacer::getType, RootPlacerType::getCodec);
/*    */   protected final IntProvider trunkOffsetY;
/*    */   
/*    */   protected static <P extends RootPlacer> Products.P3<RecordCodecBuilder.Mu<P>, IntProvider, BlockStateProvider, Optional<AboveRootPlacement>> createCodecParts(RecordCodecBuilder.Instance<P> instance) {
/* 29 */     return instance.group((App)IntProvider.VALUE_CODEC
/* 30 */         .fieldOf("trunk_offset_y").forGetter(rootPlacer -> rootPlacer.trunkOffsetY), (App)BlockStateProvider.TYPE_CODEC
/* 31 */         .fieldOf("root_provider").forGetter(rootPlacer -> rootPlacer.rootProvider), (App)AboveRootPlacement.CODEC
/* 32 */         .optionalFieldOf("above_root_placement").forGetter(rootPlacer -> rootPlacer.aboveRootPlacement));
/*    */   }
/*    */   protected final BlockStateProvider rootProvider; protected final Optional<AboveRootPlacement> aboveRootPlacement;
/*    */   
/*    */   public RootPlacer(IntProvider trunkOffsetY, BlockStateProvider rootProvider, Optional<AboveRootPlacement> aboveRootPlacement) {
/* 37 */     this.trunkOffsetY = trunkOffsetY;
/* 38 */     this.rootProvider = rootProvider;
/* 39 */     this.aboveRootPlacement = aboveRootPlacement;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected boolean canGrowThrough(TestableWorld world, BlockPos pos) {
/* 49 */     return TreeFeature.canReplace(world, pos);
/*    */   }
/*    */   
/*    */   protected void placeRoots(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, BlockPos pos, TreeFeatureConfig config) {
/* 53 */     if (!canGrowThrough(world, pos))
/* 54 */       return;  replacer.accept(pos, applyWaterlogging(world, pos, this.rootProvider.get(random, pos)));
/* 55 */     if (this.aboveRootPlacement.isPresent()) {
/* 56 */       AboveRootPlacement aboveRootPlacement = this.aboveRootPlacement.get();
/* 57 */       BlockPos blockPos = pos.up();
/* 58 */       if (random.nextFloat() < aboveRootPlacement.aboveRootPlacementChance() && world.testBlockState(blockPos, AbstractBlock.AbstractBlockState::isAir)) {
/* 59 */         replacer.accept(blockPos, applyWaterlogging(world, blockPos, aboveRootPlacement.aboveRootProvider().get(random, blockPos)));
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState applyWaterlogging(TestableWorld world, BlockPos pos, BlockState state) {
/* 66 */     if (state.contains((Property)Properties.WATERLOGGED)) {
/* 67 */       boolean bl = world.testFluidState(pos, fluidState -> fluidState.isIn(FluidTags.WATER));
/* 68 */       return (BlockState)state.with((Property)Properties.WATERLOGGED, Boolean.valueOf(bl));
/*    */     } 
/* 70 */     return state;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockPos trunkOffset(BlockPos pos, Random random) {
/* 75 */     return pos.up(this.trunkOffsetY.get(random));
/*    */   }
/*    */   
/*    */   protected abstract RootPlacerType<?> getType();
/*    */   
/*    */   public abstract boolean generate(TestableWorld paramTestableWorld, BiConsumer<BlockPos, BlockState> paramBiConsumer, Random paramRandom, BlockPos paramBlockPos1, BlockPos paramBlockPos2, TreeFeatureConfig paramTreeFeatureConfig);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\root\RootPlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */