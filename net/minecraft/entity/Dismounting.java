/*     */ package net.minecraft.entity;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.CollisionView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class Dismounting {
/*     */   public static int[][] getDismountOffsets(Direction movementDirection) {
/*  19 */     Direction direction = movementDirection.rotateYClockwise();
/*  20 */     Direction direction2 = direction.getOpposite();
/*  21 */     Direction direction3 = movementDirection.getOpposite();
/*  22 */     return new int[][] { { direction
/*  23 */           .getOffsetX(), direction.getOffsetZ() }, { direction2
/*  24 */           .getOffsetX(), direction2.getOffsetZ() }, { direction3
/*  25 */           .getOffsetX() + direction.getOffsetX(), direction3.getOffsetZ() + direction.getOffsetZ() }, { direction3
/*  26 */           .getOffsetX() + direction2.getOffsetX(), direction3.getOffsetZ() + direction2.getOffsetZ() }, { movementDirection
/*  27 */           .getOffsetX() + direction.getOffsetX(), movementDirection.getOffsetZ() + direction.getOffsetZ() }, { movementDirection
/*  28 */           .getOffsetX() + direction2.getOffsetX(), movementDirection.getOffsetZ() + direction2.getOffsetZ() }, { direction3
/*  29 */           .getOffsetX(), direction3.getOffsetZ() }, { movementDirection
/*  30 */           .getOffsetX(), movementDirection.getOffsetZ() } };
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean canDismountInBlock(double height) {
/*  35 */     return (!Double.isInfinite(height) && height < 1.0D);
/*     */   }
/*     */   
/*     */   public static boolean canPlaceEntityAt(CollisionView world, LivingEntity entity, Box targetBox) {
/*  39 */     Iterable<VoxelShape> iterable = world.getBlockCollisions(entity, targetBox); for (VoxelShape voxelShape : iterable) {
/*  40 */       if (!voxelShape.isEmpty()) {
/*  41 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  45 */     return !!world.getWorldBorder().contains(targetBox);
/*     */   }
/*     */   
/*     */   public static boolean canPlaceEntityAt(CollisionView world, Vec3d offset, LivingEntity entity, EntityPose pose) {
/*  49 */     return canPlaceEntityAt(world, entity, entity.getBoundingBox(pose).offset(offset));
/*     */   }
/*     */   
/*     */   public static VoxelShape getCollisionShape(BlockView world, BlockPos pos) {
/*  53 */     BlockState blockState = world.getBlockState(pos);
/*  54 */     if (blockState.isIn(BlockTags.CLIMBABLE) || (blockState.getBlock() instanceof TrapdoorBlock && ((Boolean)blockState.get((Property)TrapdoorBlock.OPEN)).booleanValue()))
/*     */     {
/*  56 */       return VoxelShapes.empty(); } 
/*     */     return blockState.getCollisionShape(world, pos);
/*     */   }
/*     */   public static double getCeilingHeight(BlockPos pos, int maxDistance, Function<BlockPos, VoxelShape> collisionShapeGetter) {
/*  60 */     BlockPos.Mutable mutable = pos.mutableCopy();
/*  61 */     int i = 0;
/*     */     
/*  63 */     while (i < maxDistance) {
/*  64 */       VoxelShape voxelShape = collisionShapeGetter.apply(mutable);
/*  65 */       if (!voxelShape.isEmpty()) {
/*  66 */         return (pos.getY() + i) + voxelShape.getMin(Direction.Axis.Y);
/*     */       }
/*     */       
/*  69 */       i++;
/*  70 */       mutable.move(Direction.UP);
/*     */     } 
/*     */     
/*  73 */     return Double.POSITIVE_INFINITY;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static Vec3d findRespawnPos(EntityType<?> entityType, CollisionView world, BlockPos pos, boolean ignoreInvalidPos) {
/*  78 */     if (ignoreInvalidPos && entityType.isInvalidSpawn(world.getBlockState(pos))) {
/*  79 */       return null;
/*     */     }
/*  81 */     double d = world.getDismountHeight(getCollisionShape((BlockView)world, pos), () -> getCollisionShape((BlockView)collisionView, blockPos.down()));
/*  82 */     if (!canDismountInBlock(d))
/*  83 */       return null; 
/*  84 */     if (ignoreInvalidPos && d <= 0.0D && entityType.isInvalidSpawn(world.getBlockState(pos.down()))) {
/*  85 */       return null;
/*     */     }
/*  87 */     Vec3d vec3d = Vec3d.ofCenter((Vec3i)pos, d);
/*  88 */     Box box = entityType.getDimensions().getBoxAt(vec3d);
/*     */     
/*  90 */     Iterable<VoxelShape> iterable = world.getBlockCollisions(null, box); for (VoxelShape voxelShape : iterable) {
/*  91 */       if (!voxelShape.isEmpty()) {
/*  92 */         return null;
/*     */       }
/*     */     } 
/*     */     
/*  96 */     if (entityType == EntityType.PLAYER && (
/*  97 */       world.getBlockState(pos).isIn(BlockTags.INVALID_SPAWN_INSIDE) || world.getBlockState(pos.up()).isIn(BlockTags.INVALID_SPAWN_INSIDE)))
/*     */     {
/*     */       
/* 100 */       return null; }  if (!world.getWorldBorder().contains(box)) return null;  return vec3d;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\Dismounting.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */