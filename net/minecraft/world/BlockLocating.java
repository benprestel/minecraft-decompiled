/*     */ package net.minecraft.world;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BlockLocating
/*     */ {
/*     */   public static Rectangle getLargestRectangle(BlockPos center, Direction.Axis primaryAxis, int primaryMaxBlocks, Direction.Axis secondaryAxis, int secondaryMaxBlocks, Predicate<BlockPos> predicate) {
/*  25 */     BlockPos.Mutable mutable = center.mutableCopy();
/*  26 */     Direction direction = Direction.get(Direction.AxisDirection.NEGATIVE, primaryAxis);
/*  27 */     Direction direction2 = direction.getOpposite();
/*  28 */     Direction direction3 = Direction.get(Direction.AxisDirection.NEGATIVE, secondaryAxis);
/*  29 */     Direction direction4 = direction3.getOpposite();
/*  30 */     int i = moveWhile(predicate, mutable.set((Vec3i)center), direction, primaryMaxBlocks);
/*  31 */     int j = moveWhile(predicate, mutable.set((Vec3i)center), direction2, primaryMaxBlocks);
/*  32 */     int k = i;
/*  33 */     IntBounds[] intBoundss = new IntBounds[k + 1 + j];
/*  34 */     intBoundss[k] = new IntBounds(
/*  35 */         moveWhile(predicate, mutable.set((Vec3i)center), direction3, secondaryMaxBlocks), moveWhile(predicate, mutable.set((Vec3i)center), direction4, secondaryMaxBlocks));
/*     */     
/*  37 */     int l = (intBoundss[k]).min;
/*     */     int m;
/*  39 */     for (m = 1; m <= i; m++) {
/*  40 */       IntBounds intBounds = intBoundss[k - m - 1];
/*  41 */       intBoundss[k - m] = new IntBounds(
/*  42 */           moveWhile(predicate, mutable.set((Vec3i)center).move(direction, m), direction3, intBounds.min), 
/*  43 */           moveWhile(predicate, mutable.set((Vec3i)center).move(direction, m), direction4, intBounds.max));
/*     */     } 
/*     */ 
/*     */     
/*  47 */     for (m = 1; m <= j; m++) {
/*  48 */       IntBounds intBounds = intBoundss[k + m - 1];
/*  49 */       intBoundss[k + m] = new IntBounds(
/*  50 */           moveWhile(predicate, mutable.set((Vec3i)center).move(direction2, m), direction3, intBounds.min), 
/*  51 */           moveWhile(predicate, mutable.set((Vec3i)center).move(direction2, m), direction4, intBounds.max));
/*     */     } 
/*     */ 
/*     */     
/*  55 */     m = 0;
/*  56 */     int n = 0;
/*  57 */     int o = 0;
/*  58 */     int p = 0;
/*  59 */     int[] is = new int[intBoundss.length];
/*     */     
/*  61 */     for (int q = l; q >= 0; q--) {
/*  62 */       for (int r = 0; r < intBoundss.length; r++) {
/*  63 */         IntBounds intBounds = intBoundss[r];
/*  64 */         int i1 = l - intBounds.min;
/*  65 */         int i2 = l + intBounds.max;
/*  66 */         is[r] = (q >= i1 && q <= i2) ? (i2 + 1 - q) : 0;
/*     */       } 
/*     */       
/*  69 */       Pair<IntBounds, Integer> pair = findLargestRectangle(is);
/*  70 */       IntBounds intBounds2 = (IntBounds)pair.getFirst();
/*  71 */       int s = 1 + intBounds2.max - intBounds2.min;
/*  72 */       int t = ((Integer)pair.getSecond()).intValue();
/*  73 */       if (s * t > o * p) {
/*  74 */         m = intBounds2.min;
/*  75 */         n = q;
/*  76 */         o = s;
/*  77 */         p = t;
/*     */       } 
/*     */     } 
/*     */     
/*  81 */     return new Rectangle(center.offset(primaryAxis, m - k).offset(secondaryAxis, n - l), o, p);
/*     */   }
/*     */   
/*     */   private static int moveWhile(Predicate<BlockPos> predicate, BlockPos.Mutable pos, Direction direction, int max) {
/*  85 */     int i = 0;
/*     */     
/*  87 */     while (i < max && predicate.test(pos.move(direction))) {
/*  88 */       i++;
/*     */     }
/*     */     
/*  91 */     return i;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @VisibleForTesting
/*     */   static Pair<IntBounds, Integer> findLargestRectangle(int[] heights) {
/* 118 */     int i = 0;
/* 119 */     int j = 0;
/* 120 */     int k = 0;
/* 121 */     IntArrayList intArrayList = new IntArrayList();
/* 122 */     intArrayList.push(0);
/*     */     
/* 124 */     for (int l = 1; l <= heights.length; l++) {
/* 125 */       int m = (l == heights.length) ? 0 : heights[l];
/*     */       
/* 127 */       while (!intArrayList.isEmpty()) {
/* 128 */         int n = heights[intArrayList.topInt()];
/* 129 */         if (m >= n) {
/* 130 */           intArrayList.push(l);
/*     */           
/*     */           break;
/*     */         } 
/* 134 */         intArrayList.popInt();
/* 135 */         int o = intArrayList.isEmpty() ? 0 : (intArrayList.topInt() + 1);
/* 136 */         if (n * (l - o) > k * (j - i)) {
/* 137 */           j = l;
/* 138 */           i = o;
/* 139 */           k = n;
/*     */         } 
/*     */       } 
/*     */       
/* 143 */       if (intArrayList.isEmpty()) {
/* 144 */         intArrayList.push(l);
/*     */       }
/*     */     } 
/*     */     
/* 148 */     return new Pair(new IntBounds(i, j - 1), Integer.valueOf(k));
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
/*     */   public static Optional<BlockPos> findColumnEnd(BlockView world, BlockPos pos, Block intermediateBlock, Direction direction, Block endBlock) {
/*     */     BlockState blockState;
/* 166 */     BlockPos.Mutable mutable = pos.mutableCopy();
/*     */ 
/*     */     
/*     */     do {
/* 170 */       mutable.move(direction);
/* 171 */       blockState = world.getBlockState((BlockPos)mutable);
/* 172 */     } while (blockState.isOf(intermediateBlock));
/*     */     
/* 174 */     if (blockState.isOf(endBlock)) return (Optional)Optional.of(mutable);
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
/* 200 */     return Optional.empty();
/*     */   }
/*     */   
/*     */   public static class IntBounds {
/*     */     public final int min;
/*     */     public final int max;
/*     */     
/*     */     public IntBounds(int min, int max) {
/*     */       this.min = min;
/*     */       this.max = max;
/*     */     }
/*     */     
/*     */     public String toString() {
/*     */       return "IntBounds{min=" + this.min + ", max=" + this.max + "}";
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Rectangle {
/*     */     public final BlockPos lowerLeft;
/*     */     public final int width;
/*     */     public final int height;
/*     */     
/*     */     public Rectangle(BlockPos lowerLeft, int width, int height) {
/*     */       this.lowerLeft = lowerLeft;
/*     */       this.width = width;
/*     */       this.height = height;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\BlockLocating.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */