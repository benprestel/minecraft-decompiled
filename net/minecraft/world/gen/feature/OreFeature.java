/*     */ package net.minecraft.world.gen.feature;
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.BitSet;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.ChunkSectionCache;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.chunk.ChunkSection;
/*     */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*     */ 
/*     */ public class OreFeature extends Feature<OreFeatureConfig> {
/*     */   public OreFeature(Codec<OreFeatureConfig> codec) {
/*  19 */     super(codec);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean generate(FeatureContext<OreFeatureConfig> context) {
/*  24 */     Random random = context.getRandom();
/*  25 */     BlockPos blockPos = context.getOrigin();
/*  26 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/*  27 */     OreFeatureConfig oreFeatureConfig = (OreFeatureConfig)context.getConfig();
/*  28 */     float f = random.nextFloat() * 3.1415927F;
/*  29 */     float g = oreFeatureConfig.size / 8.0F;
/*  30 */     int i = MathHelper.ceil((oreFeatureConfig.size / 16.0F * 2.0F + 1.0F) / 2.0F);
/*  31 */     double d = blockPos.getX() + Math.sin(f) * g;
/*  32 */     double e = blockPos.getX() - Math.sin(f) * g;
/*  33 */     double h = blockPos.getZ() + Math.cos(f) * g;
/*  34 */     double j = blockPos.getZ() - Math.cos(f) * g;
/*  35 */     int k = 2;
/*  36 */     double l = (blockPos.getY() + random.nextInt(3) - 2);
/*  37 */     double m = (blockPos.getY() + random.nextInt(3) - 2);
/*  38 */     int n = blockPos.getX() - MathHelper.ceil(g) - i;
/*  39 */     int o = blockPos.getY() - 2 - i;
/*  40 */     int p = blockPos.getZ() - MathHelper.ceil(g) - i;
/*  41 */     int q = 2 * (MathHelper.ceil(g) + i);
/*  42 */     int r = 2 * (2 + i);
/*     */     
/*  44 */     for (int s = n; s <= n + q; s++) {
/*  45 */       for (int t = p; t <= p + q; t++) {
/*  46 */         if (o <= structureWorldAccess.getTopY(Heightmap.Type.OCEAN_FLOOR_WG, s, t)) {
/*  47 */           return generateVeinPart(structureWorldAccess, random, oreFeatureConfig, d, e, h, j, l, m, n, o, p, q, r);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  52 */     return false;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean generateVeinPart(StructureWorldAccess world, Random random, OreFeatureConfig config, double startX, double endX, double startZ, double endZ, double startY, double endY, int x, int y, int z, int horizontalSize, int verticalSize) {
/*  71 */     int i = 0;
/*  72 */     BitSet bitSet = new BitSet(horizontalSize * verticalSize * horizontalSize);
/*  73 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*  74 */     int j = config.size;
/*  75 */     double[] ds = new double[j * 4];
/*     */     int k;
/*  77 */     for (k = 0; k < j; k++) {
/*  78 */       float f = k / j;
/*  79 */       double d = MathHelper.lerp(f, startX, endX);
/*  80 */       double e = MathHelper.lerp(f, startY, endY);
/*  81 */       double g = MathHelper.lerp(f, startZ, endZ);
/*  82 */       double h = random.nextDouble() * j / 16.0D;
/*  83 */       double l = ((MathHelper.sin(3.1415927F * f) + 1.0F) * h + 1.0D) / 2.0D;
/*  84 */       ds[k * 4 + 0] = d;
/*  85 */       ds[k * 4 + 1] = e;
/*  86 */       ds[k * 4 + 2] = g;
/*  87 */       ds[k * 4 + 3] = l;
/*     */     } 
/*     */     
/*  90 */     for (k = 0; k < j - 1; k++) {
/*  91 */       if (ds[k * 4 + 3] > 0.0D) {
/*  92 */         for (int m = k + 1; m < j; m++) {
/*  93 */           if (ds[m * 4 + 3] > 0.0D) {
/*  94 */             double d = ds[k * 4 + 0] - ds[m * 4 + 0];
/*  95 */             double e = ds[k * 4 + 1] - ds[m * 4 + 1];
/*  96 */             double g = ds[k * 4 + 2] - ds[m * 4 + 2];
/*  97 */             double h = ds[k * 4 + 3] - ds[m * 4 + 3];
/*  98 */             if (h * h > d * d + e * e + g * g) {
/*  99 */               if (h > 0.0D) {
/* 100 */                 ds[m * 4 + 3] = -1.0D;
/*     */               } else {
/* 102 */                 ds[k * 4 + 3] = -1.0D;
/*     */               } 
/*     */             }
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 110 */     ChunkSectionCache chunkSectionCache = new ChunkSectionCache((WorldAccess)world); 
/* 111 */     try { for (int m = 0; m < j; m++) {
/* 112 */         double d = ds[m * 4 + 3];
/* 113 */         if (d >= 0.0D) {
/* 114 */           double e = ds[m * 4 + 0];
/* 115 */           double g = ds[m * 4 + 1];
/* 116 */           double h = ds[m * 4 + 2];
/* 117 */           int n = Math.max(MathHelper.floor(e - d), x);
/* 118 */           int o = Math.max(MathHelper.floor(g - d), y);
/* 119 */           int p = Math.max(MathHelper.floor(h - d), z);
/* 120 */           int q = Math.max(MathHelper.floor(e + d), n);
/* 121 */           int r = Math.max(MathHelper.floor(g + d), o);
/* 122 */           int s = Math.max(MathHelper.floor(h + d), p);
/*     */           
/* 124 */           for (int t = n; t <= q; t++) {
/* 125 */             double u = (t + 0.5D - e) / d;
/* 126 */             if (u * u < 1.0D) {
/* 127 */               for (int v = o; v <= r; v++) {
/* 128 */                 double w = (v + 0.5D - g) / d;
/* 129 */                 if (u * u + w * w < 1.0D) {
/* 130 */                   for (int aa = p; aa <= s; aa++) {
/* 131 */                     double ab = (aa + 0.5D - h) / d;
/* 132 */                     if (u * u + w * w + ab * ab < 1.0D && !world.isOutOfHeightLimit(v)) {
/* 133 */                       int ac = t - x + (v - y) * horizontalSize + (aa - z) * horizontalSize * verticalSize;
/* 134 */                       if (!bitSet.get(ac)) {
/* 135 */                         bitSet.set(ac);
/* 136 */                         mutable.set(t, v, aa);
/* 137 */                         if (world.isValidForSetBlock((BlockPos)mutable)) {
/* 138 */                           ChunkSection chunkSection = chunkSectionCache.getSection((BlockPos)mutable);
/* 139 */                           if (chunkSection != null) {
/* 140 */                             int ad = ChunkSectionPos.getLocalCoord(t);
/* 141 */                             int ae = ChunkSectionPos.getLocalCoord(v);
/* 142 */                             int af = ChunkSectionPos.getLocalCoord(aa);
/* 143 */                             BlockState blockState = chunkSection.getBlockState(ad, ae, af);
/*     */                             
/* 145 */                             for (OreFeatureConfig.Target target : config.targets) {
/* 146 */                               Objects.requireNonNull(chunkSectionCache); if (shouldPlace(blockState, chunkSectionCache::getBlockState, random, config, target, mutable)) {
/* 147 */                                 chunkSection.setBlockState(ad, ae, af, target.state, false);
/* 148 */                                 i++;
/*     */                                 
/*     */                                 break;
/*     */                               } 
/*     */                             } 
/*     */                           } 
/*     */                         } 
/*     */                       } 
/*     */                     } 
/*     */                   } 
/*     */                 }
/*     */               } 
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 165 */       chunkSectionCache.close(); } catch (Throwable throwable) { try { chunkSectionCache.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  return (i > 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean shouldPlace(BlockState state, Function<BlockPos, BlockState> posToState, Random random, OreFeatureConfig config, OreFeatureConfig.Target target, BlockPos.Mutable pos) {
/* 171 */     if (!target.target.test(state, random)) {
/* 172 */       return false;
/*     */     }
/* 174 */     return shouldNotDiscard(random, config.discardOnAirChance) ? true : (!isExposedToAir(posToState, (BlockPos)pos));
/*     */   }
/*     */ 
/*     */   
/*     */   protected static boolean shouldNotDiscard(Random random, float chance) {
/* 179 */     if (chance <= 0.0F) {
/* 180 */       return true;
/*     */     }
/* 182 */     return (chance >= 1.0F) ? false : ((random.nextFloat() >= chance));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\OreFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */