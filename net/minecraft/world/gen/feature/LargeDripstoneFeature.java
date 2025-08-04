/*     */ package net.minecraft.world.gen.feature;
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.floatprovider.FloatProvider;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.TestableWorld;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.gen.feature.util.CaveSurface;
/*     */ import net.minecraft.world.gen.feature.util.DripstoneHelper;
/*     */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class LargeDripstoneFeature extends Feature<LargeDripstoneFeatureConfig> {
/*     */   public LargeDripstoneFeature(Codec<LargeDripstoneFeatureConfig> codec) {
/*  23 */     super(codec);
/*     */   }
/*     */   
/*     */   public boolean generate(FeatureContext<LargeDripstoneFeatureConfig> context) {
/*     */     WindModifier windModifier;
/*  28 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/*  29 */     BlockPos blockPos = context.getOrigin();
/*  30 */     LargeDripstoneFeatureConfig largeDripstoneFeatureConfig = (LargeDripstoneFeatureConfig)context.getConfig();
/*  31 */     Random random = context.getRandom();
/*  32 */     if (!DripstoneHelper.canGenerate((WorldAccess)structureWorldAccess, blockPos)) {
/*  33 */       return false;
/*     */     }
/*     */     
/*  36 */     Optional<CaveSurface> optional = CaveSurface.create((TestableWorld)structureWorldAccess, blockPos, largeDripstoneFeatureConfig.floorToCeilingSearchRange, DripstoneHelper::canGenerate, DripstoneHelper::canReplaceOrLava);
/*     */     
/*  38 */     if (optional.isEmpty() || !(optional.get() instanceof CaveSurface.Bounded))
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
/*  72 */       return false; }  CaveSurface.Bounded bounded = (CaveSurface.Bounded)optional.get(); if (bounded.getHeight() < 4)
/*     */       return false;  int i = (int)(bounded.getHeight() * largeDripstoneFeatureConfig.maxColumnRadiusToCaveHeightRatio); int j = MathHelper.clamp(i, largeDripstoneFeatureConfig.columnRadius.getMin(), largeDripstoneFeatureConfig.columnRadius.getMax()); int k = MathHelper.nextBetween(random, largeDripstoneFeatureConfig.columnRadius.getMin(), j); DripstoneGenerator dripstoneGenerator = createGenerator(blockPos.withY(bounded.getCeiling() - 1), false, random, k, largeDripstoneFeatureConfig.stalactiteBluntness, largeDripstoneFeatureConfig.heightScale); DripstoneGenerator dripstoneGenerator2 = createGenerator(blockPos.withY(bounded.getFloor() + 1), true, random, k, largeDripstoneFeatureConfig.stalagmiteBluntness, largeDripstoneFeatureConfig.heightScale); if (dripstoneGenerator.generateWind(largeDripstoneFeatureConfig) && dripstoneGenerator2.generateWind(largeDripstoneFeatureConfig)) {
/*     */       windModifier = new WindModifier(blockPos.getY(), random, largeDripstoneFeatureConfig.windSpeed);
/*     */     } else {
/*     */       windModifier = WindModifier.create();
/*     */     }  boolean bl = dripstoneGenerator.canGenerate(structureWorldAccess, windModifier); boolean bl2 = dripstoneGenerator2.canGenerate(structureWorldAccess, windModifier); if (bl)
/*     */       dripstoneGenerator.generate(structureWorldAccess, random, windModifier);  if (bl2)
/*     */       dripstoneGenerator2.generate(structureWorldAccess, random, windModifier); 
/*  80 */     return true; } private static DripstoneGenerator createGenerator(BlockPos pos, boolean isStalagmite, Random random, int scale, FloatProvider bluntness, FloatProvider heightScale) { return new DripstoneGenerator(pos, isStalagmite, scale, bluntness.get(random), heightScale.get(random)); }
/*     */ 
/*     */   
/*     */   private void testGeneration(StructureWorldAccess world, BlockPos pos, CaveSurface.Bounded surface, WindModifier wind) {
/*  84 */     world.setBlockState(wind.modify(pos.withY(surface.getCeiling() - 1)), Blocks.DIAMOND_BLOCK.getDefaultState(), 2);
/*  85 */     world.setBlockState(wind.modify(pos.withY(surface.getFloor() + 1)), Blocks.GOLD_BLOCK.getDefaultState(), 2);
/*     */     
/*  87 */     for (BlockPos.Mutable mutable = pos.withY(surface.getFloor() + 2).mutableCopy(); mutable.getY() < surface.getCeiling() - 1; mutable.move(Direction.UP)) {
/*  88 */       BlockPos blockPos = wind.modify((BlockPos)mutable);
/*  89 */       if (DripstoneHelper.canGenerate((WorldAccess)world, blockPos) || world.getBlockState(blockPos).isOf(Blocks.DRIPSTONE_BLOCK))
/*  90 */         world.setBlockState(blockPos, Blocks.CREEPER_HEAD.getDefaultState(), 2); 
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final class DripstoneGenerator
/*     */   {
/*     */     private BlockPos pos;
/*     */     private final boolean isStalagmite;
/*     */     private int scale;
/*     */     private final double bluntness;
/*     */     private final double heightScale;
/*     */     
/*     */     DripstoneGenerator(BlockPos pos, boolean isStalagmite, int scale, double bluntness, double heightScale) {
/* 103 */       this.pos = pos;
/* 104 */       this.isStalagmite = isStalagmite;
/* 105 */       this.scale = scale;
/* 106 */       this.bluntness = bluntness;
/* 107 */       this.heightScale = heightScale;
/*     */     }
/*     */     
/*     */     private int getBaseScale() {
/* 111 */       return scale(0.0F);
/*     */     }
/*     */     
/*     */     private int getBottomY() {
/* 115 */       return this.isStalagmite ? this.pos.getY() : (this.pos.getY() - getBaseScale());
/*     */     }
/*     */     
/*     */     private int getTopY() {
/* 119 */       return !this.isStalagmite ? this.pos.getY() : (this.pos.getY() + getBaseScale());
/*     */     }
/*     */     
/*     */     boolean canGenerate(StructureWorldAccess world, LargeDripstoneFeature.WindModifier wind) {
/* 123 */       while (this.scale > 1) {
/* 124 */         BlockPos.Mutable mutable = this.pos.mutableCopy();
/* 125 */         int i = Math.min(10, getBaseScale());
/*     */         
/* 127 */         for (int j = 0; j < i; j++) {
/* 128 */           if (world.getBlockState((BlockPos)mutable).isOf(Blocks.LAVA)) {
/* 129 */             return false;
/*     */           }
/*     */           
/* 132 */           if (DripstoneHelper.canGenerateBase(world, wind.modify((BlockPos)mutable), this.scale)) {
/* 133 */             this.pos = (BlockPos)mutable;
/* 134 */             return true;
/*     */           } 
/*     */           
/* 137 */           mutable.move(this.isStalagmite ? Direction.DOWN : Direction.UP);
/*     */         } 
/*     */         
/* 140 */         this.scale /= 2;
/*     */       } 
/*     */       
/* 143 */       return false;
/*     */     }
/*     */     
/*     */     private int scale(float height) {
/* 147 */       return (int)DripstoneHelper.scaleHeightFromRadius(height, this.scale, this.heightScale, this.bluntness);
/*     */     }
/*     */     
/*     */     void generate(StructureWorldAccess world, Random random, LargeDripstoneFeature.WindModifier wind) {
/* 151 */       for (int i = -this.scale; i <= this.scale; i++) {
/* 152 */         for (int j = -this.scale; j <= this.scale; j++) {
/* 153 */           float f = MathHelper.sqrt((i * i + j * j));
/* 154 */           if (f <= this.scale) {
/* 155 */             int k = scale(f);
/* 156 */             if (k > 0) {
/* 157 */               if (random.nextFloat() < 0.2D) {
/* 158 */                 k = (int)(k * MathHelper.nextBetween(random, 0.8F, 1.0F));
/*     */               }
/*     */               
/* 161 */               BlockPos.Mutable mutable = this.pos.add(i, 0, j).mutableCopy();
/* 162 */               boolean bl = false;
/* 163 */               int l = this.isStalagmite ? world.getTopY(Heightmap.Type.WORLD_SURFACE_WG, mutable.getX(), mutable.getZ()) : Integer.MAX_VALUE;
/*     */               
/* 165 */               for (int m = 0; m < k && mutable.getY() < l; m++) {
/* 166 */                 BlockPos blockPos = wind.modify((BlockPos)mutable);
/* 167 */                 if (DripstoneHelper.canGenerateOrLava((WorldAccess)world, blockPos)) {
/* 168 */                   bl = true;
/* 169 */                   Block block = Blocks.DRIPSTONE_BLOCK;
/* 170 */                   world.setBlockState(blockPos, block.getDefaultState(), 2);
/* 171 */                 } else if (bl && world.getBlockState(blockPos).isIn(BlockTags.BASE_STONE_OVERWORLD)) {
/*     */                   break;
/*     */                 } 
/*     */                 
/* 175 */                 mutable.move(this.isStalagmite ? Direction.UP : Direction.DOWN);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*     */     boolean generateWind(LargeDripstoneFeatureConfig config) {
/* 184 */       return (this.scale >= config.minRadiusForWind && this.bluntness >= config.minBluntnessForWind);
/*     */     }
/*     */   }
/*     */   
/*     */   private static final class WindModifier {
/*     */     private final int y;
/*     */     @Nullable
/*     */     private final Vec3d wind;
/*     */     
/*     */     WindModifier(int y, Random random, FloatProvider wind) {
/* 194 */       this.y = y;
/* 195 */       float f = wind.get(random);
/* 196 */       float g = MathHelper.nextBetween(random, 0.0F, 3.1415927F);
/* 197 */       this.wind = new Vec3d((MathHelper.cos(g) * f), 0.0D, (MathHelper.sin(g) * f));
/*     */     }
/*     */     
/*     */     private WindModifier() {
/* 201 */       this.y = 0;
/* 202 */       this.wind = null;
/*     */     }
/*     */     
/*     */     static WindModifier create() {
/* 206 */       return new WindModifier();
/*     */     }
/*     */     
/*     */     BlockPos modify(BlockPos pos) {
/* 210 */       if (this.wind == null) {
/* 211 */         return pos;
/*     */       }
/* 213 */       int i = this.y - pos.getY();
/* 214 */       Vec3d vec3d = this.wind.multiply(i);
/* 215 */       return pos.add(MathHelper.floor(vec3d.x), 0, MathHelper.floor(vec3d.z));
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\LargeDripstoneFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */