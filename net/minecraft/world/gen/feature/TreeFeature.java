/*     */ package net.minecraft.world.gen.feature;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.serialization.Codec;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.OptionalInt;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiConsumer;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.structure.StructureTemplate;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.BitSetVoxelSet;
/*     */ import net.minecraft.util.shape.VoxelSet;
/*     */ import net.minecraft.world.ModifiableWorld;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.TestableWorld;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*     */ import net.minecraft.world.gen.foliage.FoliagePlacer;
/*     */ import net.minecraft.world.gen.root.RootPlacer;
/*     */ import net.minecraft.world.gen.treedecorator.TreeDecorator;
/*     */ 
/*     */ public class TreeFeature extends Feature<TreeFeatureConfig> {
/*     */   private static final int FORCE_STATE_AND_NOTIFY_ALL = 19;
/*     */   
/*     */   public TreeFeature(Codec<TreeFeatureConfig> codec) {
/*  38 */     super(codec);
/*     */   }
/*     */   
/*     */   public static boolean isVine(TestableWorld world, BlockPos pos) {
/*  42 */     return world.testBlockState(pos, state -> state.isOf(Blocks.VINE));
/*     */   }
/*     */   
/*     */   public static boolean isAirOrLeaves(TestableWorld world, BlockPos pos) {
/*  46 */     return world.testBlockState(pos, state -> (state.isAir() || state.isIn(BlockTags.LEAVES)));
/*     */   }
/*     */   
/*     */   private static void setBlockStateWithoutUpdatingNeighbors(ModifiableWorld world, BlockPos pos, BlockState state) {
/*  50 */     world.setBlockState(pos, state, 19);
/*     */   }
/*     */   
/*     */   public static boolean canReplace(TestableWorld world, BlockPos pos) {
/*  54 */     return world.testBlockState(pos, state -> (state.isAir() || state.isIn(BlockTags.REPLACEABLE_BY_TREES)));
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
/*     */   private boolean generate(StructureWorldAccess world, Random random, BlockPos pos, BiConsumer<BlockPos, BlockState> rootPlacerReplacer, BiConsumer<BlockPos, BlockState> trunkPlacerReplacer, FoliagePlacer.BlockPlacer blockPlacer, TreeFeatureConfig config) {
/*  66 */     int i = config.trunkPlacer.getHeight(random);
/*  67 */     int j = config.foliagePlacer.getRandomHeight(random, i, config);
/*  68 */     int k = i - j;
/*  69 */     int l = config.foliagePlacer.getRandomRadius(random, k);
/*  70 */     BlockPos blockPos = config.rootPlacer.<BlockPos>map(rootPlacer -> rootPlacer.trunkOffset(blockPos, random)).orElse(pos);
/*  71 */     int m = Math.min(pos.getY(), blockPos.getY());
/*  72 */     int n = Math.max(pos.getY(), blockPos.getY()) + i + 1;
/*  73 */     if (m < world.getBottomY() + 1 || n > world.getTopYInclusive() + 1)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  88 */       return false; }  OptionalInt optionalInt = config.minimumSize.getMinClippedHeight(); int o = getTopPosition((TestableWorld)world, i, blockPos, config); if (o < i && (optionalInt.isEmpty() || o < optionalInt.getAsInt()))
/*     */       return false;  if (config.rootPlacer.isPresent() && !((RootPlacer)config.rootPlacer.get()).generate((TestableWorld)world, rootPlacerReplacer, random, pos, blockPos, config))
/*     */       return false; 
/*     */     List<FoliagePlacer.TreeNode> list = config.trunkPlacer.generate((TestableWorld)world, trunkPlacerReplacer, random, o, blockPos, config);
/*     */     list.forEach(node -> treeFeatureConfig.foliagePlacer.generate((TestableWorld)structureWorldAccess, blockPlacer, random, treeFeatureConfig, i, node, j, k));
/*  93 */     return true; } private int getTopPosition(TestableWorld world, int height, BlockPos pos, TreeFeatureConfig config) { BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/*  95 */     for (int i = 0; i <= height + 1; i++) {
/*  96 */       int j = config.minimumSize.getRadius(height, i);
/*     */       
/*  98 */       for (int k = -j; k <= j; k++) {
/*  99 */         for (int l = -j; l <= j; l++) {
/* 100 */           mutable.set((Vec3i)pos, k, i, l);
/* 101 */           if (!config.trunkPlacer.canReplaceOrIsLog(world, (BlockPos)mutable) || (!config.ignoreVines && isVine(world, (BlockPos)mutable))) {
/* 102 */             return i - 2;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 108 */     return height; }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void setBlockState(ModifiableWorld world, BlockPos pos, BlockState state) {
/* 113 */     setBlockStateWithoutUpdatingNeighbors(world, pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean generate(FeatureContext<TreeFeatureConfig> context) {
/* 118 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 119 */     Random random = context.getRandom();
/* 120 */     BlockPos blockPos = context.getOrigin();
/* 121 */     TreeFeatureConfig treeFeatureConfig = (TreeFeatureConfig)context.getConfig();
/* 122 */     Set<BlockPos> set = Sets.newHashSet();
/* 123 */     Set<BlockPos> set2 = Sets.newHashSet();
/* 124 */     Set<BlockPos> set3 = Sets.newHashSet();
/* 125 */     Set<BlockPos> set4 = Sets.newHashSet();
/* 126 */     BiConsumer<BlockPos, BlockState> biConsumer = (pos, state) -> {
/*     */         set.add(pos.toImmutable());
/*     */         structureWorldAccess.setBlockState(pos, state, 19);
/*     */       };
/* 130 */     BiConsumer<BlockPos, BlockState> biConsumer2 = (pos, state) -> {
/*     */         set.add(pos.toImmutable());
/*     */         structureWorldAccess.setBlockState(pos, state, 19);
/*     */       };
/* 134 */     FoliagePlacer.BlockPlacer blockPlacer = new FoliagePlacer.BlockPlacer(this, set3, structureWorldAccess)
/*     */       {
/*     */         public void placeBlock(BlockPos pos, BlockState state) {
/* 137 */           this.field_42838.add(pos.toImmutable());
/* 138 */           this.field_42839.setBlockState(pos, state, 19);
/*     */         }
/*     */ 
/*     */         
/*     */         public boolean hasPlacedBlock(BlockPos pos) {
/* 143 */           return this.field_42838.contains(pos);
/*     */         }
/*     */       };
/* 146 */     BiConsumer<BlockPos, BlockState> biConsumer3 = (pos, state) -> {
/*     */         set.add(pos.toImmutable());
/*     */         structureWorldAccess.setBlockState(pos, state, 19);
/*     */       };
/* 150 */     boolean bl = generate(structureWorldAccess, random, blockPos, biConsumer, biConsumer2, blockPlacer, treeFeatureConfig);
/* 151 */     if (!bl || (set2.isEmpty() && set3.isEmpty()))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 163 */       return false; }  if (!treeFeatureConfig.decorators.isEmpty()) {
/*     */       TreeDecorator.Generator generator = new TreeDecorator.Generator((TestableWorld)structureWorldAccess, biConsumer3, random, set2, set3, set); treeFeatureConfig.decorators.forEach(decorator -> decorator.generate(generator));
/*     */     } 
/*     */     return ((Boolean)BlockBox.encompassPositions(Iterables.concat(set, set2, set3, set4)).map(box -> {
/*     */           VoxelSet voxelSet = placeLogsAndLeaves((WorldAccess)structureWorldAccess, box, set, set2, set3);
/*     */           StructureTemplate.updateCorner((WorldAccess)structureWorldAccess, 3, voxelSet, box.getMinX(), box.getMinY(), box.getMinZ());
/*     */           return Boolean.valueOf(true);
/* 170 */         }).orElse(Boolean.valueOf(false))).booleanValue(); } private static VoxelSet placeLogsAndLeaves(WorldAccess world, BlockBox box, Set<BlockPos> trunkPositions, Set<BlockPos> decorationPositions, Set<BlockPos> rootPositions) { BitSetVoxelSet bitSetVoxelSet = new BitSetVoxelSet(box.getBlockCountX(), box.getBlockCountY(), box.getBlockCountZ());
/* 171 */     int i = 7;
/* 172 */     List<Set<BlockPos>> list = Lists.newArrayList();
/*     */     
/* 174 */     for (int j = 0; j < 7; j++) {
/* 175 */       list.add(Sets.newHashSet());
/*     */     }
/*     */     
/* 178 */     for (BlockPos blockPos : Lists.newArrayList((Iterable)Sets.union(decorationPositions, rootPositions))) {
/* 179 */       if (box.contains((Vec3i)blockPos)) {
/* 180 */         bitSetVoxelSet.set(blockPos.getX() - box.getMinX(), blockPos.getY() - box.getMinY(), blockPos.getZ() - box.getMinZ());
/*     */       }
/*     */     } 
/*     */     
/* 184 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 185 */     int k = 0;
/* 186 */     ((Set<BlockPos>)list.get(0)).addAll(trunkPositions);
/*     */     
/*     */     while (true) {
/* 189 */       if (k < 7 && ((Set)list.get(k)).isEmpty())
/*     */       
/*     */       { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 227 */         k++; continue; }  if (k >= 7)
/*     */         return (VoxelSet)bitSetVoxelSet;  Iterator<BlockPos> iterator = ((Set<BlockPos>)list.get(k)).iterator(); BlockPos blockPos2 = iterator.next(); iterator.remove(); if (!box.contains((Vec3i)blockPos2))
/*     */         continue;  if (k != 0) { BlockState blockState = world.getBlockState(blockPos2); setBlockStateWithoutUpdatingNeighbors((ModifiableWorld)world, blockPos2, (BlockState)blockState.with((Property)Properties.DISTANCE_1_7, Integer.valueOf(k))); }  bitSetVoxelSet.set(blockPos2.getX() - box.getMinX(), blockPos2.getY() - box.getMinY(), blockPos2.getZ() - box.getMinZ()); for (Direction direction : Direction.values()) { mutable.set((Vec3i)blockPos2, direction); if (box.contains((Vec3i)mutable)) { int l = mutable.getX() - box.getMinX(); int m = mutable.getY() - box.getMinY(); int n = mutable.getZ() - box.getMinZ(); if (!bitSetVoxelSet.contains(l, m, n)) { BlockState blockState2 = world.getBlockState((BlockPos)mutable); OptionalInt optionalInt = LeavesBlock.getOptionalDistanceFromLog(blockState2); if (!optionalInt.isEmpty()) { int o = Math.min(optionalInt.getAsInt(), k + 1); if (o < 7) { ((Set<BlockPos>)list.get(o)).add(mutable.toImmutable()); k = Math.min(k, o); }  }  }  }
/*     */          }
/*     */     
/* 232 */     }  } public static List<BlockPos> getLeafLitterPositions(TreeDecorator.Generator decoratorGenerator) { List<BlockPos> list = Lists.newArrayList();
/* 233 */     ObjectArrayList<BlockPos> objectArrayList1 = decoratorGenerator.getRootPositions();
/* 234 */     ObjectArrayList<BlockPos> objectArrayList2 = decoratorGenerator.getLogPositions();
/* 235 */     if (objectArrayList1.isEmpty()) {
/* 236 */       list.addAll((Collection<? extends BlockPos>)objectArrayList2);
/* 237 */     } else if (!objectArrayList2.isEmpty() && ((BlockPos)objectArrayList1.get(0)).getY() == ((BlockPos)objectArrayList2.get(0)).getY()) {
/* 238 */       list.addAll((Collection<? extends BlockPos>)objectArrayList2);
/* 239 */       list.addAll((Collection<? extends BlockPos>)objectArrayList1);
/*     */     } else {
/* 241 */       list.addAll((Collection<? extends BlockPos>)objectArrayList1);
/*     */     } 
/*     */     
/* 244 */     return list; }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\TreeFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */