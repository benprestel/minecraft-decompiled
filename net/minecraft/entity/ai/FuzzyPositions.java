/*     */ package net.minecraft.entity.ai;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.function.ToDoubleFunction;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ public class FuzzyPositions
/*     */ {
/*     */   private static final int GAUSS_RANGE = 10;
/*     */   
/*     */   public static BlockPos localFuzz(Random random, int horizontalRange, int verticalRange) {
/*  23 */     int i = random.nextInt(2 * horizontalRange + 1) - horizontalRange;
/*  24 */     int j = random.nextInt(2 * verticalRange + 1) - verticalRange;
/*  25 */     int k = random.nextInt(2 * horizontalRange + 1) - horizontalRange;
/*  26 */     return new BlockPos(i, j, k);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static BlockPos localFuzz(Random random, int horizontalRange, int verticalRange, int startHeight, double directionX, double directionZ, double angleRange) {
/*  38 */     double d = MathHelper.atan2(directionZ, directionX) - 1.5707963705062866D;
/*  39 */     double e = d + (2.0F * random.nextFloat() - 1.0F) * angleRange;
/*  40 */     double f = Math.sqrt(random.nextDouble()) * MathHelper.SQUARE_ROOT_OF_TWO * horizontalRange;
/*  41 */     double g = -f * Math.sin(e);
/*  42 */     double h = f * Math.cos(e);
/*  43 */     if (Math.abs(g) > horizontalRange || Math.abs(h) > horizontalRange)
/*     */     {
/*     */ 
/*     */       
/*  47 */       return null;
/*     */     }
/*     */     int i = random.nextInt(2 * verticalRange + 1) - verticalRange + startHeight;
/*     */     return BlockPos.ofFloored(g, i, h);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @VisibleForTesting
/*     */   public static BlockPos upWhile(BlockPos pos, int maxY, Predicate<BlockPos> condition) {
/*  57 */     if (condition.test(pos)) {
/*     */ 
/*     */       
/*  60 */       BlockPos.Mutable mutable = pos.mutableCopy().move(Direction.UP);
/*     */       
/*  62 */       while (mutable.getY() <= maxY && condition.test(mutable)) {
/*  63 */         mutable.move(Direction.UP);
/*     */       }
/*     */       
/*  66 */       return mutable.toImmutable();
/*     */     } 
/*     */     return pos;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @VisibleForTesting
/*     */   public static BlockPos upWhile(BlockPos pos, int extraAbove, int max, Predicate<BlockPos> condition) {
/*  77 */     if (extraAbove < 0)
/*  78 */       throw new IllegalArgumentException("aboveSolidAmount was " + extraAbove + ", expected >= 0"); 
/*  79 */     if (condition.test(pos)) {
/*     */ 
/*     */       
/*  82 */       BlockPos.Mutable mutable = pos.mutableCopy().move(Direction.UP);
/*     */       
/*  84 */       while (mutable.getY() <= max && condition.test(mutable)) {
/*  85 */         mutable.move(Direction.UP);
/*     */       }
/*     */       
/*  88 */       int i = mutable.getY();
/*     */       
/*  90 */       while (mutable.getY() <= max && mutable.getY() - i < extraAbove) {
/*  91 */         mutable.move(Direction.UP);
/*  92 */         if (condition.test(mutable)) {
/*  93 */           mutable.move(Direction.DOWN);
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*  98 */       return mutable.toImmutable();
/*     */     } 
/*     */     return pos;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Vec3d guessBestPathTarget(PathAwareEntity entity, Supplier<BlockPos> factory) {
/* 108 */     Objects.requireNonNull(entity); return guessBest(factory, entity::getPathfindingFavor);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Vec3d guessBest(Supplier<BlockPos> factory, ToDoubleFunction<BlockPos> scorer) {
/* 118 */     double d = Double.NEGATIVE_INFINITY;
/* 119 */     BlockPos blockPos = null;
/*     */     
/* 121 */     for (int i = 0; i < 10; i++) {
/* 122 */       BlockPos blockPos2 = factory.get();
/* 123 */       if (blockPos2 != null) {
/* 124 */         double e = scorer.applyAsDouble(blockPos2);
/* 125 */         if (e > d) {
/* 126 */           d = e;
/* 127 */           blockPos = blockPos2;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 132 */     return (blockPos != null) ? Vec3d.ofBottomCenter((Vec3i)blockPos) : null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static BlockPos towardTarget(PathAwareEntity entity, int horizontalRange, Random random, BlockPos fuzz) {
/* 141 */     int i = fuzz.getX();
/* 142 */     int j = fuzz.getZ();
/* 143 */     if (entity.hasPositionTarget() && horizontalRange > 1) {
/* 144 */       BlockPos blockPos = entity.getPositionTarget();
/* 145 */       if (entity.getX() > blockPos.getX()) {
/* 146 */         i -= random.nextInt(horizontalRange / 2);
/*     */       } else {
/* 148 */         i += random.nextInt(horizontalRange / 2);
/*     */       } 
/*     */       
/* 151 */       if (entity.getZ() > blockPos.getZ()) {
/* 152 */         j -= random.nextInt(horizontalRange / 2);
/*     */       } else {
/* 154 */         j += random.nextInt(horizontalRange / 2);
/*     */       } 
/*     */     } 
/*     */     
/* 158 */     return BlockPos.ofFloored(i + entity.getX(), fuzz.getY() + entity.getY(), j + entity.getZ());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\FuzzyPositions.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */