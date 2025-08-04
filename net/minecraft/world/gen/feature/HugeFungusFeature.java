/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import net.minecraft.block.AbstractBlock;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.ModifiableWorld;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*     */ 
/*     */ public class HugeFungusFeature extends Feature<HugeFungusFeatureConfig> {
/*     */   public HugeFungusFeature(Codec<HugeFungusFeatureConfig> codec) {
/*  21 */     super(codec);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean generate(FeatureContext<HugeFungusFeatureConfig> context) {
/*  26 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/*  27 */     BlockPos blockPos = context.getOrigin();
/*  28 */     Random random = context.getRandom();
/*  29 */     ChunkGenerator chunkGenerator = context.getGenerator();
/*  30 */     HugeFungusFeatureConfig hugeFungusFeatureConfig = (HugeFungusFeatureConfig)context.getConfig();
/*  31 */     Block block = hugeFungusFeatureConfig.validBaseBlock.getBlock();
/*  32 */     BlockPos blockPos2 = null;
/*  33 */     BlockState blockState = structureWorldAccess.getBlockState(blockPos.down());
/*  34 */     if (blockState.isOf(block)) {
/*  35 */       blockPos2 = blockPos;
/*     */     }
/*     */     
/*  38 */     if (blockPos2 == null) {
/*  39 */       return false;
/*     */     }
/*  41 */     int i = MathHelper.nextInt(random, 4, 13);
/*  42 */     if (random.nextInt(12) == 0) {
/*  43 */       i *= 2;
/*     */     }
/*     */     
/*  46 */     if (!hugeFungusFeatureConfig.planted) {
/*  47 */       int j = chunkGenerator.getWorldHeight();
/*  48 */       if (blockPos2.getY() + i + 1 >= j) {
/*  49 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  53 */     boolean bl = (!hugeFungusFeatureConfig.planted && random.nextFloat() < 0.06F);
/*  54 */     structureWorldAccess.setBlockState(blockPos, Blocks.AIR.getDefaultState(), 260);
/*  55 */     generateStem(structureWorldAccess, random, hugeFungusFeatureConfig, blockPos2, i, bl);
/*  56 */     generateHat(structureWorldAccess, random, hugeFungusFeatureConfig, blockPos2, i, bl);
/*  57 */     return true;
/*     */   }
/*     */   private static final float field_31507 = 0.06F;
/*     */   
/*     */   private static boolean isReplaceable(StructureWorldAccess world, BlockPos pos, HugeFungusFeatureConfig config, boolean checkConfig) {
/*  62 */     if (world.testBlockState(pos, AbstractBlock.AbstractBlockState::isReplaceable)) {
/*  63 */       return true;
/*     */     }
/*  65 */     return checkConfig ? config.replaceableBlocks.test(world, pos) : false;
/*     */   }
/*     */ 
/*     */   
/*     */   private void generateStem(StructureWorldAccess world, Random random, HugeFungusFeatureConfig config, BlockPos pos, int stemHeight, boolean thickStem) {
/*  70 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*  71 */     BlockState blockState = config.stemState;
/*  72 */     int i = thickStem ? 1 : 0;
/*     */     
/*  74 */     for (int j = -i; j <= i; j++) {
/*  75 */       for (int k = -i; k <= i; k++) {
/*  76 */         boolean bl = (thickStem && MathHelper.abs(j) == i && MathHelper.abs(k) == i);
/*     */         
/*  78 */         for (int l = 0; l < stemHeight; l++) {
/*  79 */           mutable.set((Vec3i)pos, j, l, k);
/*  80 */           if (isReplaceable(world, (BlockPos)mutable, config, true)) {
/*  81 */             if (config.planted) {
/*  82 */               if (!world.getBlockState(mutable.down()).isAir()) {
/*  83 */                 world.breakBlock((BlockPos)mutable, true);
/*     */               }
/*     */               
/*  86 */               world.setBlockState((BlockPos)mutable, blockState, 3);
/*  87 */             } else if (bl) {
/*  88 */               if (random.nextFloat() < 0.1F) {
/*  89 */                 setBlockState((ModifiableWorld)world, (BlockPos)mutable, blockState);
/*     */               }
/*     */             } else {
/*  92 */               setBlockState((ModifiableWorld)world, (BlockPos)mutable, blockState);
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void generateHat(StructureWorldAccess world, Random random, HugeFungusFeatureConfig config, BlockPos pos, int hatHeight, boolean thickStem) {
/* 101 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 102 */     boolean bl = config.hatState.isOf(Blocks.NETHER_WART_BLOCK);
/* 103 */     int i = Math.min(random.nextInt(1 + hatHeight / 3) + 5, hatHeight);
/* 104 */     int j = hatHeight - i;
/*     */     
/* 106 */     for (int k = j; k <= hatHeight; k++) {
/* 107 */       int l = (k < hatHeight - random.nextInt(3)) ? 2 : 1;
/* 108 */       if (i > 8 && k < j + 4) {
/* 109 */         l = 3;
/*     */       }
/*     */       
/* 112 */       if (thickStem) {
/* 113 */         l++;
/*     */       }
/*     */       
/* 116 */       for (int m = -l; m <= l; m++) {
/* 117 */         for (int n = -l; n <= l; n++) {
/* 118 */           boolean bl2 = (m == -l || m == l);
/* 119 */           boolean bl3 = (n == -l || n == l);
/* 120 */           boolean bl4 = (!bl2 && !bl3 && k != hatHeight);
/* 121 */           boolean bl5 = (bl2 && bl3);
/* 122 */           boolean bl6 = (k < j + 3);
/* 123 */           mutable.set((Vec3i)pos, m, k, n);
/* 124 */           if (isReplaceable(world, (BlockPos)mutable, config, false)) {
/* 125 */             if (config.planted && !world.getBlockState(mutable.down()).isAir()) {
/* 126 */               world.breakBlock((BlockPos)mutable, true);
/*     */             }
/*     */             
/* 129 */             if (bl6) {
/* 130 */               if (!bl4) {
/* 131 */                 placeWithOptionalVines((WorldAccess)world, random, (BlockPos)mutable, config.hatState, bl);
/*     */               }
/* 133 */             } else if (bl4) {
/* 134 */               placeHatBlock((WorldAccess)world, random, config, mutable, 0.1F, 0.2F, bl ? 0.1F : 0.0F);
/* 135 */             } else if (bl5) {
/* 136 */               placeHatBlock((WorldAccess)world, random, config, mutable, 0.01F, 0.7F, bl ? 0.083F : 0.0F);
/*     */             } else {
/* 138 */               placeHatBlock((WorldAccess)world, random, config, mutable, 5.0E-4F, 0.98F, bl ? 0.07F : 0.0F);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void placeHatBlock(WorldAccess world, Random random, HugeFungusFeatureConfig config, BlockPos.Mutable pos, float decorationChance, float generationChance, float vineChance) {
/* 149 */     if (random.nextFloat() < decorationChance) {
/* 150 */       setBlockState((ModifiableWorld)world, (BlockPos)pos, config.decorationState);
/* 151 */     } else if (random.nextFloat() < generationChance) {
/* 152 */       setBlockState((ModifiableWorld)world, (BlockPos)pos, config.hatState);
/* 153 */       if (random.nextFloat() < vineChance) {
/* 154 */         generateVines((BlockPos)pos, world, random);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private void placeWithOptionalVines(WorldAccess world, Random random, BlockPos pos, BlockState state, boolean vines) {
/* 160 */     if (world.getBlockState(pos.down()).isOf(state.getBlock())) {
/* 161 */       setBlockState((ModifiableWorld)world, pos, state);
/* 162 */     } else if (random.nextFloat() < 0.15D) {
/* 163 */       setBlockState((ModifiableWorld)world, pos, state);
/* 164 */       if (vines && random.nextInt(11) == 0) {
/* 165 */         generateVines(pos, world, random);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void generateVines(BlockPos pos, WorldAccess world, Random random) {
/* 171 */     BlockPos.Mutable mutable = pos.mutableCopy().move(Direction.DOWN);
/* 172 */     if (!world.isAir((BlockPos)mutable))
/* 173 */       return;  int i = MathHelper.nextInt(random, 1, 5);
/* 174 */     if (random.nextInt(7) == 0) {
/* 175 */       i *= 2;
/*     */     }
/*     */     
/* 178 */     int j = 23;
/* 179 */     int k = 25;
/* 180 */     WeepingVinesFeature.generateVineColumn(world, random, mutable, i, 23, 25);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\HugeFungusFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */