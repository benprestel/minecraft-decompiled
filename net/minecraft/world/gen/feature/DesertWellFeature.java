/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.BrushableBlockEntity;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.predicate.block.BlockStatePredicate;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*     */ 
/*     */ public class DesertWellFeature extends Feature<DefaultFeatureConfig> {
/*     */   private static final BlockStatePredicate CAN_GENERATE = BlockStatePredicate.forBlock(Blocks.SAND);
/*     */   private final BlockState sand;
/*     */   private final BlockState slab;
/*     */   private final BlockState wall;
/*     */   private final BlockState fluidInside;
/*     */   
/*     */   public DesertWellFeature(Codec<DefaultFeatureConfig> codec) {
/*  26 */     super(codec); this.sand = Blocks.SAND.getDefaultState(); this.slab = Blocks.SANDSTONE_SLAB.getDefaultState(); this.wall = Blocks.SANDSTONE.getDefaultState(); this.fluidInside = Blocks.WATER.getDefaultState();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
/*  31 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/*  32 */     BlockPos blockPos = context.getOrigin();
/*  33 */     blockPos = blockPos.up();
/*     */     
/*  35 */     while (structureWorldAccess.isAir(blockPos) && blockPos.getY() > structureWorldAccess.getBottomY() + 2) {
/*  36 */       blockPos = blockPos.down();
/*     */     }
/*     */     
/*  39 */     if (!CAN_GENERATE.test(structureWorldAccess.getBlockState(blockPos)))
/*  40 */       return false; 
/*     */     int i;
/*  42 */     for (i = -2; i <= 2; i++) {
/*  43 */       for (int k = -2; k <= 2; k++) {
/*  44 */         if (structureWorldAccess.isAir(blockPos.add(i, -1, k)) && structureWorldAccess.isAir(blockPos.add(i, -2, k))) {
/*  45 */           return false;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  50 */     for (i = -2; i <= 0; i++) {
/*  51 */       for (int k = -2; k <= 2; k++) {
/*  52 */         for (int m = -2; m <= 2; m++) {
/*  53 */           structureWorldAccess.setBlockState(blockPos.add(k, i, m), this.wall, 2);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  58 */     structureWorldAccess.setBlockState(blockPos, this.fluidInside, 2);
/*     */     
/*  60 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/*  61 */       structureWorldAccess.setBlockState(blockPos.offset(direction), this.fluidInside, 2);
/*     */     }
/*     */     
/*  64 */     BlockPos blockPos2 = blockPos.down();
/*  65 */     structureWorldAccess.setBlockState(blockPos2, this.sand, 2);
/*     */     
/*  67 */     for (Direction direction2 : Direction.Type.HORIZONTAL) {
/*  68 */       structureWorldAccess.setBlockState(blockPos2.offset(direction2), this.sand, 2);
/*     */     }
/*     */     int j;
/*  71 */     for (j = -2; j <= 2; j++) {
/*  72 */       for (int k = -2; k <= 2; k++) {
/*  73 */         if (j == -2 || j == 2 || k == -2 || k == 2) {
/*  74 */           structureWorldAccess.setBlockState(blockPos.add(j, 1, k), this.wall, 2);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  79 */     structureWorldAccess.setBlockState(blockPos.add(2, 1, 0), this.slab, 2);
/*  80 */     structureWorldAccess.setBlockState(blockPos.add(-2, 1, 0), this.slab, 2);
/*  81 */     structureWorldAccess.setBlockState(blockPos.add(0, 1, 2), this.slab, 2);
/*  82 */     structureWorldAccess.setBlockState(blockPos.add(0, 1, -2), this.slab, 2);
/*     */     
/*  84 */     for (j = -1; j <= 1; j++) {
/*  85 */       for (int k = -1; k <= 1; k++) {
/*  86 */         if (j == 0 && k == 0) {
/*  87 */           structureWorldAccess.setBlockState(blockPos.add(j, 4, k), this.wall, 2);
/*     */         } else {
/*  89 */           structureWorldAccess.setBlockState(blockPos.add(j, 4, k), this.slab, 2);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  94 */     for (j = 1; j <= 3; j++) {
/*  95 */       structureWorldAccess.setBlockState(blockPos.add(-1, j, -1), this.wall, 2);
/*  96 */       structureWorldAccess.setBlockState(blockPos.add(-1, j, 1), this.wall, 2);
/*  97 */       structureWorldAccess.setBlockState(blockPos.add(1, j, -1), this.wall, 2);
/*  98 */       structureWorldAccess.setBlockState(blockPos.add(1, j, 1), this.wall, 2);
/*     */     } 
/*     */     
/* 101 */     BlockPos blockPos3 = blockPos; List<BlockPos> list = List.of(blockPos3, blockPos3.east(), blockPos3.south(), blockPos3.west(), blockPos3.north());
/* 102 */     Random random = context.getRandom();
/* 103 */     generateSuspiciousSand(structureWorldAccess, ((BlockPos)Util.getRandom(list, random)).down(1));
/* 104 */     generateSuspiciousSand(structureWorldAccess, ((BlockPos)Util.getRandom(list, random)).down(2));
/* 105 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void generateSuspiciousSand(StructureWorldAccess world, BlockPos pos) {
/* 110 */     world.setBlockState(pos, Blocks.SUSPICIOUS_SAND.getDefaultState(), 3);
/*     */     
/* 112 */     world.getBlockEntity(pos, BlockEntityType.BRUSHABLE_BLOCK).ifPresent(blockEntity -> blockEntity.setLootTable(LootTables.DESERT_WELL_ARCHAEOLOGY, blockPos.asLong()));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\DesertWellFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */