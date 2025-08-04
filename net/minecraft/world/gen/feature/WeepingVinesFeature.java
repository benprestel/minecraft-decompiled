/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import net.minecraft.block.AbstractPlantStemBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*     */ 
/*     */ public class WeepingVinesFeature
/*     */   extends Feature<DefaultFeatureConfig> {
/*     */   public WeepingVinesFeature(Codec<DefaultFeatureConfig> codec) {
/*  20 */     super(codec);
/*     */   }
/*     */   private static final Direction[] DIRECTIONS = Direction.values();
/*     */   
/*     */   public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
/*  25 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/*  26 */     BlockPos blockPos = context.getOrigin();
/*  27 */     Random random = context.getRandom();
/*  28 */     if (!structureWorldAccess.isAir(blockPos)) {
/*  29 */       return false;
/*     */     }
/*  31 */     BlockState blockState = structureWorldAccess.getBlockState(blockPos.up());
/*  32 */     if (!blockState.isOf(Blocks.NETHERRACK) && !blockState.isOf(Blocks.NETHER_WART_BLOCK)) {
/*  33 */       return false;
/*     */     }
/*  35 */     generateNetherWartBlocksInArea((WorldAccess)structureWorldAccess, random, blockPos);
/*  36 */     generateVinesInArea((WorldAccess)structureWorldAccess, random, blockPos);
/*  37 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void generateNetherWartBlocksInArea(WorldAccess world, Random random, BlockPos pos) {
/*  43 */     world.setBlockState(pos, Blocks.NETHER_WART_BLOCK.getDefaultState(), 2);
/*  44 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*  45 */     BlockPos.Mutable mutable2 = new BlockPos.Mutable();
/*     */     
/*  47 */     for (int i = 0; i < 200; i++) {
/*  48 */       mutable.set((Vec3i)pos, random.nextInt(6) - random.nextInt(6), random.nextInt(2) - random.nextInt(5), random.nextInt(6) - random.nextInt(6));
/*  49 */       if (world.isAir((BlockPos)mutable)) {
/*  50 */         int j = 0;
/*     */         
/*  52 */         for (Direction direction : DIRECTIONS) {
/*  53 */           BlockState blockState = world.getBlockState((BlockPos)mutable2.set((Vec3i)mutable, direction));
/*  54 */           if (blockState.isOf(Blocks.NETHERRACK) || blockState.isOf(Blocks.NETHER_WART_BLOCK)) {
/*  55 */             j++;
/*     */           }
/*     */           
/*  58 */           if (j > 1) {
/*     */             break;
/*     */           }
/*     */         } 
/*     */         
/*  63 */         if (j == 1) {
/*  64 */           world.setBlockState((BlockPos)mutable, Blocks.NETHER_WART_BLOCK.getDefaultState(), 2);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void generateVinesInArea(WorldAccess world, Random random, BlockPos pos) {
/*  71 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/*  73 */     for (int i = 0; i < 100; i++) {
/*  74 */       mutable.set((Vec3i)pos, random.nextInt(8) - random.nextInt(8), random.nextInt(2) - random.nextInt(7), random.nextInt(8) - random.nextInt(8));
/*  75 */       if (world.isAir((BlockPos)mutable)) {
/*  76 */         BlockState blockState = world.getBlockState(mutable.up());
/*  77 */         if (blockState.isOf(Blocks.NETHERRACK) || blockState.isOf(Blocks.NETHER_WART_BLOCK)) {
/*  78 */           int j = MathHelper.nextInt(random, 1, 8);
/*  79 */           if (random.nextInt(6) == 0) {
/*  80 */             j *= 2;
/*     */           }
/*     */           
/*  83 */           if (random.nextInt(5) == 0) {
/*  84 */             j = 1;
/*     */           }
/*     */           
/*  87 */           int k = 17;
/*  88 */           int l = 25;
/*  89 */           generateVineColumn(world, random, mutable, j, 17, 25);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void generateVineColumn(WorldAccess world, Random random, BlockPos.Mutable pos, int length, int minAge, int maxAge) {
/*  96 */     for (int i = 0; i <= length; i++) {
/*  97 */       if (world.isAir((BlockPos)pos)) {
/*  98 */         if (i == length || !world.isAir(pos.down())) {
/*  99 */           world.setBlockState((BlockPos)pos, (BlockState)Blocks.WEEPING_VINES.getDefaultState().with((Property)AbstractPlantStemBlock.AGE, Integer.valueOf(MathHelper.nextInt(random, minAge, maxAge))), 2);
/*     */ 
/*     */           
/*     */           break;
/*     */         } 
/*     */         
/* 105 */         world.setBlockState((BlockPos)pos, Blocks.WEEPING_VINES_PLANT.getDefaultState(), 2);
/*     */       } 
/*     */       
/* 108 */       pos.move(Direction.DOWN);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\WeepingVinesFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */