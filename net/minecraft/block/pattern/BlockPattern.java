/*     */ package net.minecraft.block.pattern;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.base.MoreObjects;
/*     */ import com.google.common.cache.CacheBuilder;
/*     */ import com.google.common.cache.CacheLoader;
/*     */ import com.google.common.cache.LoadingCache;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BlockPattern {
/*     */   private final Predicate<CachedBlockPosition>[][][] pattern;
/*     */   private final int depth;
/*     */   private final int height;
/*     */   private final int width;
/*     */   
/*     */   public BlockPattern(Predicate<CachedBlockPosition>[][][] pattern) {
/*  22 */     this.pattern = pattern;
/*  23 */     this.depth = pattern.length;
/*  24 */     if (this.depth > 0) {
/*  25 */       this.height = (pattern[0]).length;
/*  26 */       if (this.height > 0) {
/*  27 */         this.width = (pattern[0][0]).length;
/*     */       } else {
/*  29 */         this.width = 0;
/*     */       } 
/*     */     } else {
/*  32 */       this.height = 0;
/*  33 */       this.width = 0;
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getDepth() {
/*  38 */     return this.depth;
/*     */   }
/*     */   
/*     */   public int getHeight() {
/*  42 */     return this.height;
/*     */   }
/*     */   
/*     */   public int getWidth() {
/*  46 */     return this.width;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public Predicate<CachedBlockPosition>[][][] getPattern() {
/*  51 */     return this.pattern;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   @VisibleForTesting
/*     */   public Result testTransform(WorldView world, BlockPos frontTopLeft, Direction forwards, Direction up) {
/*  57 */     LoadingCache<BlockPos, CachedBlockPosition> loadingCache = makeCache(world, false);
/*  58 */     return testTransform(frontTopLeft, forwards, up, loadingCache);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private Result testTransform(BlockPos frontTopLeft, Direction forwards, Direction up, LoadingCache<BlockPos, CachedBlockPosition> cache) {
/*  63 */     for (int i = 0; i < this.width; i++) {
/*  64 */       for (int j = 0; j < this.height; j++) {
/*  65 */         for (int k = 0; k < this.depth; k++) {
/*  66 */           if (!this.pattern[k][j][i].test((CachedBlockPosition)cache.getUnchecked(translate(frontTopLeft, forwards, up, i, j, k)))) {
/*  67 */             return null;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  73 */     return new Result(frontTopLeft, forwards, up, cache, this.width, this.height, this.depth);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Result searchAround(WorldView world, BlockPos pos) {
/*  78 */     LoadingCache<BlockPos, CachedBlockPosition> loadingCache = makeCache(world, false);
/*  79 */     int i = Math.max(Math.max(this.width, this.height), this.depth);
/*     */     
/*  81 */     for (BlockPos blockPos : BlockPos.iterate(pos, pos.add(i - 1, i - 1, i - 1))) {
/*  82 */       for (Direction direction : Direction.values()) {
/*  83 */         for (Direction direction2 : Direction.values()) {
/*  84 */           if (direction2 != direction && direction2 != direction.getOpposite()) {
/*  85 */             Result result = testTransform(blockPos, direction, direction2, loadingCache);
/*  86 */             if (result != null) {
/*  87 */               return result;
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  94 */     return null;
/*     */   }
/*     */   
/*     */   public static LoadingCache<BlockPos, CachedBlockPosition> makeCache(WorldView world, boolean forceLoad) {
/*  98 */     return CacheBuilder.newBuilder().build(new BlockStateCacheLoader(world, forceLoad));
/*     */   }
/*     */   
/*     */   protected static BlockPos translate(BlockPos pos, Direction forwards, Direction up, int offsetLeft, int offsetDown, int offsetForwards) {
/* 102 */     if (forwards == up || forwards == up.getOpposite())
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 112 */       throw new IllegalArgumentException("Invalid forwards & up combination"); } 
/*     */     Vec3i vec3i = new Vec3i(forwards.getOffsetX(), forwards.getOffsetY(), forwards.getOffsetZ());
/*     */     Vec3i vec3i2 = new Vec3i(up.getOffsetX(), up.getOffsetY(), up.getOffsetZ());
/*     */     Vec3i vec3i3 = vec3i.crossProduct(vec3i2);
/*     */     return pos.add(vec3i2.getX() * -offsetDown + vec3i3.getX() * offsetLeft + vec3i.getX() * offsetForwards, vec3i2.getY() * -offsetDown + vec3i3.getY() * offsetLeft + vec3i.getY() * offsetForwards, vec3i2.getZ() * -offsetDown + vec3i3.getZ() * offsetLeft + vec3i.getZ() * offsetForwards);
/*     */   }
/*     */   private static class BlockStateCacheLoader extends CacheLoader<BlockPos, CachedBlockPosition> { private final WorldView world;
/*     */     
/*     */     public BlockStateCacheLoader(WorldView world, boolean forceLoad) {
/* 121 */       this.world = world;
/* 122 */       this.forceLoad = forceLoad;
/*     */     }
/*     */     private final boolean forceLoad;
/*     */     public CachedBlockPosition load(BlockPos blockPos) {
/* 126 */       return new CachedBlockPosition(this.world, blockPos, this.forceLoad);
/*     */     } }
/*     */ 
/*     */   
/*     */   public static class Result {
/*     */     private final BlockPos frontTopLeft;
/*     */     private final Direction forwards;
/*     */     private final Direction up;
/*     */     private final LoadingCache<BlockPos, CachedBlockPosition> cache;
/*     */     private final int width;
/*     */     private final int height;
/*     */     private final int depth;
/*     */     
/*     */     public Result(BlockPos frontTopLeft, Direction forwards, Direction up, LoadingCache<BlockPos, CachedBlockPosition> cache, int width, int height, int depth) {
/* 140 */       this.frontTopLeft = frontTopLeft;
/* 141 */       this.forwards = forwards;
/* 142 */       this.up = up;
/* 143 */       this.cache = cache;
/* 144 */       this.width = width;
/* 145 */       this.height = height;
/* 146 */       this.depth = depth;
/*     */     }
/*     */     
/*     */     public BlockPos getFrontTopLeft() {
/* 150 */       return this.frontTopLeft;
/*     */     }
/*     */     
/*     */     public Direction getForwards() {
/* 154 */       return this.forwards;
/*     */     }
/*     */     
/*     */     public Direction getUp() {
/* 158 */       return this.up;
/*     */     }
/*     */     
/*     */     public int getWidth() {
/* 162 */       return this.width;
/*     */     }
/*     */     
/*     */     public int getHeight() {
/* 166 */       return this.height;
/*     */     }
/*     */     
/*     */     public int getDepth() {
/* 170 */       return this.depth;
/*     */     }
/*     */     
/*     */     public CachedBlockPosition translate(int offsetLeft, int offsetDown, int offsetForwards) {
/* 174 */       return (CachedBlockPosition)this.cache.getUnchecked(BlockPattern.translate(this.frontTopLeft, getForwards(), getUp(), offsetLeft, offsetDown, offsetForwards));
/*     */     }
/*     */     
/*     */     public String toString() {
/* 178 */       return MoreObjects.toStringHelper(this).add("up", this.up).add("forwards", this.forwards).add("frontTopLeft", this.frontTopLeft).toString();
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\pattern\BlockPattern.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */