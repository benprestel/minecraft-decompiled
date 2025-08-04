/*     */ package net.minecraft.world.gen.root;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.function.BiConsumer;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.TestableWorld;
/*     */ import net.minecraft.world.gen.feature.TreeFeatureConfig;
/*     */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*     */ 
/*     */ public class MangroveRootPlacer extends RootPlacer {
/*     */   public static final int field_38769 = 8;
/*     */   public static final int field_38770 = 15;
/*     */   public static final MapCodec<MangroveRootPlacer> CODEC;
/*     */   private final MangroveRootPlacement mangroveRootPlacement;
/*     */   
/*     */   static {
/*  22 */     CODEC = RecordCodecBuilder.mapCodec(instance -> createCodecParts(instance).and((App)MangroveRootPlacement.CODEC.fieldOf("mangrove_root_placement").forGetter(())).apply((Applicative)instance, MangroveRootPlacer::new));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MangroveRootPlacer(IntProvider trunkOffsetY, BlockStateProvider rootProvider, Optional<AboveRootPlacement> aboveRootPlacement, MangroveRootPlacement mangroveRootPlacement) {
/*  31 */     super(trunkOffsetY, rootProvider, aboveRootPlacement);
/*  32 */     this.mangroveRootPlacement = mangroveRootPlacement;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean generate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, BlockPos pos, BlockPos trunkPos, TreeFeatureConfig config) {
/*  39 */     List<BlockPos> list = Lists.newArrayList();
/*  40 */     BlockPos.Mutable mutable = pos.mutableCopy();
/*     */     
/*  42 */     while (mutable.getY() < trunkPos.getY()) {
/*  43 */       if (!canGrowThrough(world, (BlockPos)mutable)) {
/*  44 */         return false;
/*     */       }
/*     */       
/*  47 */       mutable.move(Direction.UP);
/*     */     } 
/*     */     
/*  50 */     list.add(trunkPos.down());
/*     */     
/*  52 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/*  53 */       BlockPos blockPos = trunkPos.offset(direction);
/*  54 */       List<BlockPos> list2 = Lists.newArrayList();
/*  55 */       if (!canGrow(world, random, blockPos, direction, trunkPos, list2, 0)) {
/*  56 */         return false;
/*     */       }
/*     */       
/*  59 */       list.addAll(list2);
/*  60 */       list.add(trunkPos.offset(direction));
/*     */     } 
/*     */     
/*  63 */     for (BlockPos blockPos2 : list) {
/*  64 */       placeRoots(world, replacer, random, blockPos2, config);
/*     */     }
/*     */     
/*  67 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean canGrow(TestableWorld world, Random random, BlockPos pos, Direction direction, BlockPos origin, List<BlockPos> offshootPositions, int rootLength) {
/*  73 */     int i = this.mangroveRootPlacement.maxRootLength();
/*  74 */     if (rootLength == i || offshootPositions.size() > i)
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
/*  86 */       return false; }  List<BlockPos> list = getOffshootPositions(pos, direction, random, origin); for (BlockPos blockPos : list) {
/*     */       if (canGrowThrough(world, blockPos)) {
/*     */         offshootPositions.add(blockPos); if (!canGrow(world, random, blockPos, direction, origin, offshootPositions, rootLength + 1))
/*     */           return false; 
/*     */       } 
/*  91 */     }  return true; } protected List<BlockPos> getOffshootPositions(BlockPos pos, Direction direction, Random random, BlockPos origin) { BlockPos blockPos = pos.down();
/*  92 */     BlockPos blockPos2 = pos.offset(direction);
/*  93 */     int i = pos.getManhattanDistance((Vec3i)origin);
/*  94 */     int j = this.mangroveRootPlacement.maxRootWidth();
/*  95 */     float f = this.mangroveRootPlacement.randomSkewChance();
/*  96 */     if (i > j - 3 && i <= j)
/*  97 */       return (random.nextFloat() < f) ? List.<BlockPos>of(blockPos, blockPos2.down()) : List.<BlockPos>of(blockPos); 
/*  98 */     if (i > j)
/*  99 */       return List.of(blockPos); 
/* 100 */     if (random.nextFloat() < f) {
/* 101 */       return List.of(blockPos);
/*     */     }
/* 103 */     return random.nextBoolean() ? List.<BlockPos>of(blockPos2) : List.<BlockPos>of(blockPos); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean canGrowThrough(TestableWorld world, BlockPos pos) {
/* 109 */     return (super.canGrowThrough(world, pos) || world.testBlockState(pos, state -> state.isIn(this.mangroveRootPlacement.canGrowThrough())));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void placeRoots(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, BlockPos pos, TreeFeatureConfig config) {
/* 114 */     if (world.testBlockState(pos, state -> state.isIn(this.mangroveRootPlacement.muddyRootsIn()))) {
/* 115 */       BlockState blockState = this.mangroveRootPlacement.muddyRootsProvider().get(random, pos);
/* 116 */       replacer.accept(pos, applyWaterlogging(world, pos, blockState));
/*     */     } else {
/* 118 */       super.placeRoots(world, replacer, random, pos, config);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected RootPlacerType<?> getType() {
/* 124 */     return RootPlacerType.MANGROVE_ROOT_PLACER;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\root\MangroveRootPlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */