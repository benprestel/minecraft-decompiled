/*     */ package net.minecraft.world;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Stream;
/*     */ import net.fabricmc.fabric.api.blockview.v2.FabricBlockView;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface BlockView
/*     */   extends HeightLimitView, FabricBlockView
/*     */ {
/*     */   public static final int field_54147 = 16;
/*     */   
/*     */   default <T extends BlockEntity> Optional<T> getBlockEntity(BlockPos pos, BlockEntityType<T> type) {
/*  37 */     BlockEntity blockEntity = getBlockEntity(pos);
/*  38 */     return (blockEntity == null || blockEntity.getType() != type) ? Optional.empty() : Optional.of((T)blockEntity);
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
/*     */   default int getLuminance(BlockPos pos) {
/*  58 */     return getBlockState(pos).getLuminance();
/*     */   }
/*     */   
/*     */   default Stream<BlockState> getStatesInBox(Box box) {
/*  62 */     return BlockPos.stream(box).map(this::getBlockState);
/*     */   }
/*     */ 
/*     */   
/*     */   default BlockHitResult raycast(BlockStateRaycastContext context) {
/*  67 */     return raycast(context.getStart(), context.getEnd(), context, (innerContext, pos) -> {
/*     */           BlockState blockState = getBlockState(pos);
/*     */           Vec3d vec3d = innerContext.getStart().subtract(innerContext.getEnd());
/*     */           return innerContext.getStatePredicate().test(blockState) ? new BlockHitResult(innerContext.getEnd(), Direction.getFacing(vec3d.x, vec3d.y, vec3d.z), BlockPos.ofFloored((Position)innerContext.getEnd()), false) : null;
/*     */         }innerContext -> {
/*     */           Vec3d vec3d = innerContext.getStart().subtract(innerContext.getEnd());
/*     */           return BlockHitResult.createMissed(innerContext.getEnd(), Direction.getFacing(vec3d.x, vec3d.y, vec3d.z), BlockPos.ofFloored((Position)innerContext.getEnd()));
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default BlockHitResult raycast(RaycastContext context) {
/*  85 */     return raycast(context.getStart(), context.getEnd(), context, (innerContext, pos) -> {
/*     */           BlockState blockState = getBlockState(pos);
/*     */           FluidState fluidState = getFluidState(pos);
/*     */           Vec3d vec3d = innerContext.getStart();
/*     */           Vec3d vec3d2 = innerContext.getEnd();
/*     */           VoxelShape voxelShape = innerContext.getBlockShape(blockState, this, pos);
/*     */           BlockHitResult blockHitResult = raycastBlock(vec3d, vec3d2, pos, voxelShape, blockState);
/*     */           VoxelShape voxelShape2 = innerContext.getFluidShape(fluidState, this, pos);
/*     */           BlockHitResult blockHitResult2 = voxelShape2.raycast(vec3d, vec3d2, pos);
/*     */           double d = (blockHitResult == null) ? Double.MAX_VALUE : innerContext.getStart().squaredDistanceTo(blockHitResult.getPos());
/*     */           double e = (blockHitResult2 == null) ? Double.MAX_VALUE : innerContext.getStart().squaredDistanceTo(blockHitResult2.getPos());
/*     */           return (d <= e) ? blockHitResult : blockHitResult2;
/*     */         }innerContext -> {
/*     */           Vec3d vec3d = innerContext.getStart().subtract(innerContext.getEnd());
/*     */           return BlockHitResult.createMissed(innerContext.getEnd(), Direction.getFacing(vec3d.x, vec3d.y, vec3d.z), BlockPos.ofFloored((Position)innerContext.getEnd()));
/*     */         });
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   default BlockHitResult raycastBlock(Vec3d start, Vec3d end, BlockPos pos, VoxelShape shape, BlockState state) {
/* 105 */     BlockHitResult blockHitResult = shape.raycast(start, end, pos);
/* 106 */     if (blockHitResult != null) {
/* 107 */       BlockHitResult blockHitResult2 = state.getRaycastShape(this, pos).raycast(start, end, pos);
/* 108 */       if (blockHitResult2 != null && blockHitResult2.getPos().subtract(start).lengthSquared() < blockHitResult.getPos().subtract(start).lengthSquared()) {
/* 109 */         return blockHitResult.withSide(blockHitResult2.getSide());
/*     */       }
/*     */     } 
/*     */     
/* 113 */     return blockHitResult;
/*     */   }
/*     */   
/*     */   default double getDismountHeight(VoxelShape blockCollisionShape, Supplier<VoxelShape> belowBlockCollisionShapeGetter) {
/* 117 */     if (!blockCollisionShape.isEmpty()) {
/* 118 */       return blockCollisionShape.getMax(Direction.Axis.Y);
/*     */     }
/* 120 */     double d = ((VoxelShape)belowBlockCollisionShapeGetter.get()).getMax(Direction.Axis.Y);
/* 121 */     return (d >= 1.0D) ? (d - 1.0D) : Double.NEGATIVE_INFINITY;
/*     */   }
/*     */ 
/*     */   
/*     */   default double getDismountHeight(BlockPos pos) {
/* 126 */     return getDismountHeight(getBlockState(pos).getCollisionShape(this, pos), () -> {
/*     */           BlockPos blockPos2 = blockPos.down();
/*     */           return getBlockState(blockPos2).getCollisionShape(this, blockPos2);
/*     */         });
/*     */   }
/*     */   
/*     */   static <T, C> T raycast(Vec3d start, Vec3d end, C context, BiFunction<C, BlockPos, T> blockHitFactory, Function<C, T> missFactory) {
/* 133 */     if (start.equals(end)) {
/* 134 */       return missFactory.apply(context);
/*     */     }
/* 136 */     double d = MathHelper.lerp(-1.0E-7D, end.x, start.x);
/* 137 */     double e = MathHelper.lerp(-1.0E-7D, end.y, start.y);
/* 138 */     double f = MathHelper.lerp(-1.0E-7D, end.z, start.z);
/* 139 */     double g = MathHelper.lerp(-1.0E-7D, start.x, end.x);
/* 140 */     double h = MathHelper.lerp(-1.0E-7D, start.y, end.y);
/* 141 */     double i = MathHelper.lerp(-1.0E-7D, start.z, end.z);
/* 142 */     int j = MathHelper.floor(g);
/* 143 */     int k = MathHelper.floor(h);
/* 144 */     int l = MathHelper.floor(i);
/* 145 */     BlockPos.Mutable mutable = new BlockPos.Mutable(j, k, l);
/* 146 */     T object = blockHitFactory.apply(context, mutable);
/* 147 */     if (object != null) {
/* 148 */       return object;
/*     */     }
/* 150 */     double m = d - g;
/* 151 */     double n = e - h;
/* 152 */     double o = f - i;
/* 153 */     int p = MathHelper.sign(m);
/* 154 */     int q = MathHelper.sign(n);
/* 155 */     int r = MathHelper.sign(o);
/* 156 */     double s = (p == 0) ? Double.MAX_VALUE : (p / m);
/* 157 */     double t = (q == 0) ? Double.MAX_VALUE : (q / n);
/* 158 */     double u = (r == 0) ? Double.MAX_VALUE : (r / o);
/* 159 */     double v = s * ((p > 0) ? (1.0D - MathHelper.fractionalPart(g)) : MathHelper.fractionalPart(g));
/* 160 */     double w = t * ((q > 0) ? (1.0D - MathHelper.fractionalPart(h)) : MathHelper.fractionalPart(h));
/* 161 */     double x = u * ((r > 0) ? (1.0D - MathHelper.fractionalPart(i)) : MathHelper.fractionalPart(i));
/*     */     
/* 163 */     while (v <= 1.0D || w <= 1.0D || x <= 1.0D) {
/* 164 */       if (v < w) {
/* 165 */         if (v < x) {
/* 166 */           j += p;
/* 167 */           v += s;
/*     */         } else {
/* 169 */           l += r;
/* 170 */           x += u;
/*     */         } 
/* 172 */       } else if (w < x) {
/* 173 */         k += q;
/* 174 */         w += t;
/*     */       } else {
/* 176 */         l += r;
/* 177 */         x += u;
/*     */       } 
/*     */       
/* 180 */       T object2 = blockHitFactory.apply(context, mutable.set(j, k, l));
/* 181 */       if (object2 != null) {
/* 182 */         return object2;
/*     */       }
/*     */     } 
/*     */     
/* 186 */     return missFactory.apply(context);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static boolean collectCollisionsBetween(Vec3d from, Vec3d to, Box box, CollisionVisitor visitor) {
/* 192 */     Vec3d vec3d = to.subtract(from);
/* 193 */     if (vec3d.lengthSquared() < MathHelper.square(0.99999F)) {
/* 194 */       for (BlockPos blockPos : BlockPos.iterate(box)) {
/* 195 */         if (!visitor.visit(blockPos, 0)) {
/* 196 */           return false;
/*     */         }
/*     */       } 
/*     */       
/* 200 */       return true;
/*     */     } 
/* 202 */     LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
/* 203 */     Vec3d vec3d2 = box.getMinPos();
/* 204 */     Vec3d vec3d3 = vec3d2.subtract(vec3d);
/* 205 */     int i = collectCollisionsBetween((LongSet)longOpenHashSet, vec3d3, vec3d2, box, visitor);
/* 206 */     if (i < 0) {
/* 207 */       return false;
/*     */     }
/* 209 */     for (BlockPos blockPos2 : BlockPos.iterate(box)) {
/* 210 */       if (!longOpenHashSet.contains(blockPos2.asLong()) && !visitor.visit(blockPos2, i + 1)) {
/* 211 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 215 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int collectCollisionsBetween(LongSet visited, Vec3d oldPos, Vec3d newPos, Box boundingBox, CollisionVisitor visitor) {
/* 221 */     Vec3d vec3d = newPos.subtract(oldPos);
/* 222 */     int i = MathHelper.floor(oldPos.x);
/* 223 */     int j = MathHelper.floor(oldPos.y);
/* 224 */     int k = MathHelper.floor(oldPos.z);
/* 225 */     int l = MathHelper.sign(vec3d.x);
/* 226 */     int m = MathHelper.sign(vec3d.y);
/* 227 */     int n = MathHelper.sign(vec3d.z);
/* 228 */     double d = (l == 0) ? Double.MAX_VALUE : (l / vec3d.x);
/* 229 */     double e = (m == 0) ? Double.MAX_VALUE : (m / vec3d.y);
/* 230 */     double f = (n == 0) ? Double.MAX_VALUE : (n / vec3d.z);
/* 231 */     double g = d * ((l > 0) ? (1.0D - MathHelper.fractionalPart(oldPos.x)) : MathHelper.fractionalPart(oldPos.x));
/* 232 */     double h = e * ((m > 0) ? (1.0D - MathHelper.fractionalPart(oldPos.y)) : MathHelper.fractionalPart(oldPos.y));
/* 233 */     double o = f * ((n > 0) ? (1.0D - MathHelper.fractionalPart(oldPos.z)) : MathHelper.fractionalPart(oldPos.z));
/* 234 */     int p = 0;
/* 235 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 237 */     while (g <= 1.0D || h <= 1.0D || o <= 1.0D) {
/* 238 */       if (g < h) {
/* 239 */         if (g < o) {
/* 240 */           i += l;
/* 241 */           g += d;
/*     */         } else {
/* 243 */           k += n;
/* 244 */           o += f;
/*     */         } 
/* 246 */       } else if (h < o) {
/* 247 */         j += m;
/* 248 */         h += e;
/*     */       } else {
/* 250 */         k += n;
/* 251 */         o += f;
/*     */       } 
/*     */       
/* 254 */       if (p++ > 16) {
/*     */         break;
/*     */       }
/*     */       
/* 258 */       Optional<Vec3d> optional = Box.raycast(i, j, k, (i + 1), (j + 1), (k + 1), oldPos, newPos);
/* 259 */       if (optional.isEmpty())
/* 260 */         continue;  Vec3d vec3d2 = optional.get();
/* 261 */       double q = MathHelper.clamp(vec3d2.x, i + 9.999999747378752E-6D, i + 1.0D - 9.999999747378752E-6D);
/* 262 */       double r = MathHelper.clamp(vec3d2.y, j + 9.999999747378752E-6D, j + 1.0D - 9.999999747378752E-6D);
/* 263 */       double s = MathHelper.clamp(vec3d2.z, k + 9.999999747378752E-6D, k + 1.0D - 9.999999747378752E-6D);
/* 264 */       int t = MathHelper.floor(q + boundingBox.getLengthX());
/* 265 */       int u = MathHelper.floor(r + boundingBox.getLengthY());
/* 266 */       int v = MathHelper.floor(s + boundingBox.getLengthZ());
/*     */       
/* 268 */       for (int w = i; w <= t; w++) {
/* 269 */         for (int x = j; x <= u; x++) {
/* 270 */           for (int y = k; y <= v; y++) {
/* 271 */             if (visited.add(BlockPos.asLong(w, x, y)) && !visitor.visit((BlockPos)mutable.set(w, x, y), p)) {
/* 272 */               return -1;
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 280 */     return p;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   BlockEntity getBlockEntity(BlockPos paramBlockPos);
/*     */   
/*     */   BlockState getBlockState(BlockPos paramBlockPos);
/*     */   
/*     */   FluidState getFluidState(BlockPos paramBlockPos);
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface CollisionVisitor {
/*     */     boolean visit(BlockPos param1BlockPos, int param1Int);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\BlockView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */