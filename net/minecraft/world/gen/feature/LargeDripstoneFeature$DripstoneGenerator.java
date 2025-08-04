/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.gen.feature.util.DripstoneHelper;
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
/*     */ final class DripstoneGenerator
/*     */ {
/*     */   private BlockPos pos;
/*     */   private final boolean isStalagmite;
/*     */   private int scale;
/*     */   private final double bluntness;
/*     */   private final double heightScale;
/*     */   
/*     */   DripstoneGenerator(BlockPos pos, boolean isStalagmite, int scale, double bluntness, double heightScale) {
/* 103 */     this.pos = pos;
/* 104 */     this.isStalagmite = isStalagmite;
/* 105 */     this.scale = scale;
/* 106 */     this.bluntness = bluntness;
/* 107 */     this.heightScale = heightScale;
/*     */   }
/*     */   
/*     */   private int getBaseScale() {
/* 111 */     return scale(0.0F);
/*     */   }
/*     */   
/*     */   private int getBottomY() {
/* 115 */     return this.isStalagmite ? this.pos.getY() : (this.pos.getY() - getBaseScale());
/*     */   }
/*     */   
/*     */   private int getTopY() {
/* 119 */     return !this.isStalagmite ? this.pos.getY() : (this.pos.getY() + getBaseScale());
/*     */   }
/*     */   
/*     */   boolean canGenerate(StructureWorldAccess world, LargeDripstoneFeature.WindModifier wind) {
/* 123 */     while (this.scale > 1) {
/* 124 */       BlockPos.Mutable mutable = this.pos.mutableCopy();
/* 125 */       int i = Math.min(10, getBaseScale());
/*     */       
/* 127 */       for (int j = 0; j < i; j++) {
/* 128 */         if (world.getBlockState((BlockPos)mutable).isOf(Blocks.LAVA)) {
/* 129 */           return false;
/*     */         }
/*     */         
/* 132 */         if (DripstoneHelper.canGenerateBase(world, wind.modify((BlockPos)mutable), this.scale)) {
/* 133 */           this.pos = (BlockPos)mutable;
/* 134 */           return true;
/*     */         } 
/*     */         
/* 137 */         mutable.move(this.isStalagmite ? Direction.DOWN : Direction.UP);
/*     */       } 
/*     */       
/* 140 */       this.scale /= 2;
/*     */     } 
/*     */     
/* 143 */     return false;
/*     */   }
/*     */   
/*     */   private int scale(float height) {
/* 147 */     return (int)DripstoneHelper.scaleHeightFromRadius(height, this.scale, this.heightScale, this.bluntness);
/*     */   }
/*     */   
/*     */   void generate(StructureWorldAccess world, Random random, LargeDripstoneFeature.WindModifier wind) {
/* 151 */     for (int i = -this.scale; i <= this.scale; i++) {
/* 152 */       for (int j = -this.scale; j <= this.scale; j++) {
/* 153 */         float f = MathHelper.sqrt((i * i + j * j));
/* 154 */         if (f <= this.scale) {
/* 155 */           int k = scale(f);
/* 156 */           if (k > 0) {
/* 157 */             if (random.nextFloat() < 0.2D) {
/* 158 */               k = (int)(k * MathHelper.nextBetween(random, 0.8F, 1.0F));
/*     */             }
/*     */             
/* 161 */             BlockPos.Mutable mutable = this.pos.add(i, 0, j).mutableCopy();
/* 162 */             boolean bl = false;
/* 163 */             int l = this.isStalagmite ? world.getTopY(Heightmap.Type.WORLD_SURFACE_WG, mutable.getX(), mutable.getZ()) : Integer.MAX_VALUE;
/*     */             
/* 165 */             for (int m = 0; m < k && mutable.getY() < l; m++) {
/* 166 */               BlockPos blockPos = wind.modify((BlockPos)mutable);
/* 167 */               if (DripstoneHelper.canGenerateOrLava((WorldAccess)world, blockPos)) {
/* 168 */                 bl = true;
/* 169 */                 Block block = Blocks.DRIPSTONE_BLOCK;
/* 170 */                 world.setBlockState(blockPos, block.getDefaultState(), 2);
/* 171 */               } else if (bl && world.getBlockState(blockPos).isIn(BlockTags.BASE_STONE_OVERWORLD)) {
/*     */                 break;
/*     */               } 
/*     */               
/* 175 */               mutable.move(this.isStalagmite ? Direction.UP : Direction.DOWN);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   boolean generateWind(LargeDripstoneFeatureConfig config) {
/* 184 */     return (this.scale >= config.minRadiusForWind && this.bluntness >= config.minBluntnessForWind);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\LargeDripstoneFeature$DripstoneGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */