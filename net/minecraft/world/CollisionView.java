/*     */ package net.minecraft.world;
/*     */ 
/*     */ import com.google.common.collect.Iterables;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.Stream;
/*     */ import java.util.stream.StreamSupport;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.ShapeContext;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.util.function.BooleanBiFunction;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.border.WorldBorder;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface CollisionView
/*     */   extends BlockView
/*     */ {
/*     */   default boolean doesNotIntersectEntities(@Nullable Entity except, VoxelShape shape) {
/*  34 */     return true;
/*     */   }
/*     */   
/*     */   default boolean canPlace(BlockState state, BlockPos pos, ShapeContext context) {
/*  38 */     VoxelShape voxelShape = state.getCollisionShape(this, pos, context);
/*  39 */     return (voxelShape.isEmpty() || doesNotIntersectEntities(null, voxelShape.offset((Vec3i)pos)));
/*     */   }
/*     */   
/*     */   default boolean doesNotIntersectEntities(Entity entity) {
/*  43 */     return doesNotIntersectEntities(entity, VoxelShapes.cuboid(entity.getBoundingBox()));
/*     */   }
/*     */   
/*     */   default boolean isSpaceEmpty(Box box) {
/*  47 */     return isSpaceEmpty(null, box);
/*     */   }
/*     */   
/*     */   default boolean isSpaceEmpty(Entity entity) {
/*  51 */     return isSpaceEmpty(entity, entity.getBoundingBox());
/*     */   }
/*     */   
/*     */   default boolean isSpaceEmpty(@Nullable Entity entity, Box box) {
/*  55 */     return isSpaceEmpty(entity, box, false);
/*     */   }
/*     */   
/*     */   default boolean isSpaceEmpty(@Nullable Entity entity, Box box, boolean checkFluid) {
/*  59 */     Iterable<VoxelShape> iterable = checkFluid ? getBlockOrFluidCollisions(entity, box) : getBlockCollisions(entity, box); for (VoxelShape voxelShape : iterable) {
/*  60 */       if (!voxelShape.isEmpty()) {
/*  61 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  65 */     if (!getEntityCollisions(entity, box).isEmpty())
/*  66 */       return false; 
/*  67 */     if (entity != null) {
/*     */ 
/*     */       
/*  70 */       VoxelShape voxelShape2 = getWorldBorderCollisions(entity, box);
/*  71 */       return (voxelShape2 == null || !VoxelShapes.matchesAnywhere(voxelShape2, VoxelShapes.cuboid(box), BooleanBiFunction.AND));
/*     */     } 
/*     */     return true;
/*     */   }
/*     */   default boolean isBlockSpaceEmpty(@Nullable Entity entity, Box box) {
/*  76 */     for (VoxelShape voxelShape : getBlockCollisions(entity, box)) {
/*  77 */       if (!voxelShape.isEmpty()) {
/*  78 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  82 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   default Iterable<VoxelShape> getCollisions(@Nullable Entity entity, Box box) {
/*  88 */     List<VoxelShape> list = getEntityCollisions(entity, box);
/*  89 */     Iterable<VoxelShape> iterable = getBlockCollisions(entity, box);
/*  90 */     return list.isEmpty() ? iterable : Iterables.concat(list, iterable);
/*     */   }
/*     */   
/*     */   default Iterable<VoxelShape> getCollisions(@Nullable Entity entity, Box box, Vec3d pos) {
/*  94 */     List<VoxelShape> list = getEntityCollisions(entity, box);
/*  95 */     Iterable<VoxelShape> iterable = getBlockOrFluidCollisions(ShapeContext.ofCollision(entity, pos.y), box);
/*  96 */     return list.isEmpty() ? iterable : Iterables.concat(list, iterable);
/*     */   }
/*     */   
/*     */   default Iterable<VoxelShape> getBlockCollisions(@Nullable Entity entity, Box box) {
/* 100 */     return getBlockOrFluidCollisions((entity == null) ? ShapeContext.absent() : ShapeContext.of(entity), box);
/*     */   }
/*     */   
/*     */   default Iterable<VoxelShape> getBlockOrFluidCollisions(@Nullable Entity entity, Box box) {
/* 104 */     return getBlockOrFluidCollisions((entity == null) ? ShapeContext.absent() : ShapeContext.of(entity, true), box);
/*     */   }
/*     */   
/*     */   private Iterable<VoxelShape> getBlockOrFluidCollisions(ShapeContext shapeContext, Box box) {
/* 108 */     return () -> new BlockCollisionSpliterator(this, shapeContext, box, false, ());
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private VoxelShape getWorldBorderCollisions(Entity entity, Box box) {
/* 113 */     WorldBorder worldBorder = getWorldBorder();
/* 114 */     return worldBorder.canCollide(entity, box) ? worldBorder.asVoxelShape() : null;
/*     */   }
/*     */   
/*     */   default BlockHitResult getCollisionsIncludingWorldBorder(RaycastContext context) {
/* 118 */     BlockHitResult blockHitResult = raycast(context);
/* 119 */     WorldBorder worldBorder = getWorldBorder();
/* 120 */     if (worldBorder.contains(context.getStart()) && !worldBorder.contains(blockHitResult.getPos())) {
/* 121 */       Vec3d vec3d = blockHitResult.getPos().subtract(context.getStart());
/* 122 */       Direction direction = Direction.getFacing(vec3d.x, vec3d.y, vec3d.z);
/* 123 */       Vec3d vec3d2 = worldBorder.clamp(blockHitResult.getPos());
/* 124 */       return new BlockHitResult(vec3d2, direction, BlockPos.ofFloored((Position)vec3d2), false, true);
/*     */     } 
/* 126 */     return blockHitResult;
/*     */   }
/*     */ 
/*     */   
/*     */   default boolean canCollide(@Nullable Entity entity, Box box) {
/* 131 */     BlockCollisionSpliterator<VoxelShape> blockCollisionSpliterator = new BlockCollisionSpliterator<>(this, entity, box, true, (pos, voxelShape) -> voxelShape);
/*     */     
/* 133 */     while (blockCollisionSpliterator.hasNext()) {
/* 134 */       if (!((VoxelShape)blockCollisionSpliterator.next()).isEmpty()) {
/* 135 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 139 */     return false;
/*     */   }
/*     */   
/*     */   default Optional<BlockPos> findSupportingBlockPos(Entity entity, Box box) {
/* 143 */     BlockPos blockPos = null;
/* 144 */     double d = Double.MAX_VALUE;
/* 145 */     BlockCollisionSpliterator<BlockPos> blockCollisionSpliterator = new BlockCollisionSpliterator<>(this, entity, box, false, (pos, voxelShape) -> pos);
/*     */     
/* 147 */     while (blockCollisionSpliterator.hasNext()) {
/* 148 */       BlockPos blockPos2 = (BlockPos)blockCollisionSpliterator.next();
/* 149 */       double e = blockPos2.getSquaredDistance((Position)entity.getPos());
/* 150 */       if (e < d || (e == d && (blockPos == null || blockPos.compareTo((Vec3i)blockPos2) < 0))) {
/* 151 */         blockPos = blockPos2.toImmutable();
/* 152 */         d = e;
/*     */       } 
/*     */     } 
/*     */     
/* 156 */     return Optional.ofNullable(blockPos);
/*     */   }
/*     */   
/*     */   default Optional<Vec3d> findClosestCollision(@Nullable Entity entity, VoxelShape shape, Vec3d target, double x, double y, double z) {
/* 160 */     if (shape.isEmpty()) {
/* 161 */       return Optional.empty();
/*     */     }
/* 163 */     Box box = shape.getBoundingBox().expand(x, y, z);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 168 */     VoxelShape voxelShape = StreamSupport.stream(getBlockCollisions(entity, box).spliterator(), false).filter(collision -> (getWorldBorder() == null || getWorldBorder().contains(collision.getBoundingBox()))).flatMap(collision -> collision.getBoundingBoxes().stream()).map(box -> box.expand(d / 2.0D, e / 2.0D, f / 2.0D)).map(VoxelShapes::cuboid).reduce(VoxelShapes.empty(), VoxelShapes::union);
/*     */     
/* 170 */     VoxelShape voxelShape2 = VoxelShapes.combineAndSimplify(shape, voxelShape, BooleanBiFunction.ONLY_FIRST);
/* 171 */     return voxelShape2.getClosestPointTo(target);
/*     */   }
/*     */   
/*     */   WorldBorder getWorldBorder();
/*     */   
/*     */   @Nullable
/*     */   BlockView getChunkAsView(int paramInt1, int paramInt2);
/*     */   
/*     */   List<VoxelShape> getEntityCollisions(@Nullable Entity paramEntity, Box paramBox);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\CollisionView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */