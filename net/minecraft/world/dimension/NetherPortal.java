/*     */ package net.minecraft.world.dimension;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.AbstractBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockLocating;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import org.apache.commons.lang3.mutable.MutableInt;
/*     */ 
/*     */ public class NetherPortal {
/*     */   private static final int MIN_WIDTH = 2;
/*     */   public static final int MAX_WIDTH = 21;
/*     */   private static final int MIN_HEIGHT = 3;
/*     */   public static final int MAX_HEIGHT = 21;
/*     */   private static final AbstractBlock.ContextPredicate IS_VALID_FRAME_BLOCK;
/*     */   private static final float FALLBACK_THRESHOLD = 4.0F;
/*     */   
/*     */   static {
/*  32 */     IS_VALID_FRAME_BLOCK = ((state, world, pos) -> state.isOf(Blocks.OBSIDIAN));
/*     */   }
/*     */   private static final double HEIGHT_STRETCH = 1.0D;
/*     */   private final Direction.Axis axis;
/*     */   private final Direction negativeDir;
/*     */   private final int foundPortalBlocks;
/*     */   private final BlockPos lowerCorner;
/*     */   private final int height;
/*     */   private final int width;
/*     */   
/*     */   private NetherPortal(Direction.Axis axis, int foundPortalBlocks, Direction negativeDir, BlockPos lowerCorner, int width, int height) {
/*  43 */     this.axis = axis;
/*  44 */     this.foundPortalBlocks = foundPortalBlocks;
/*  45 */     this.negativeDir = negativeDir;
/*  46 */     this.lowerCorner = lowerCorner;
/*  47 */     this.width = width;
/*  48 */     this.height = height;
/*     */   }
/*     */   
/*     */   public static Optional<NetherPortal> getNewPortal(WorldAccess world, BlockPos pos, Direction.Axis firstCheckedAxis) {
/*  52 */     return getOrEmpty(world, pos, areaHelper -> (areaHelper.isValid() && areaHelper.foundPortalBlocks == 0), firstCheckedAxis);
/*     */   }
/*     */   
/*     */   public static Optional<NetherPortal> getOrEmpty(WorldAccess world, BlockPos pos, Predicate<NetherPortal> validator, Direction.Axis firstCheckedAxis) {
/*  56 */     Optional<NetherPortal> optional = Optional.<NetherPortal>of(getOnAxis((BlockView)world, pos, firstCheckedAxis)).filter(validator);
/*  57 */     if (optional.isPresent()) {
/*  58 */       return optional;
/*     */     }
/*  60 */     Direction.Axis axis = (firstCheckedAxis == Direction.Axis.X) ? Direction.Axis.Z : Direction.Axis.X;
/*  61 */     return Optional.<NetherPortal>of(getOnAxis((BlockView)world, pos, axis)).filter(validator);
/*     */   }
/*     */ 
/*     */   
/*     */   public static NetherPortal getOnAxis(BlockView world, BlockPos pos, Direction.Axis axis) {
/*  66 */     Direction direction = (axis == Direction.Axis.X) ? Direction.WEST : Direction.SOUTH;
/*  67 */     BlockPos blockPos = getLowerCorner(world, direction, pos);
/*  68 */     if (blockPos == null) {
/*  69 */       return new NetherPortal(axis, 0, direction, pos, 0, 0);
/*     */     }
/*  71 */     int i = getValidatedWidth(world, blockPos, direction);
/*  72 */     if (i == 0) {
/*  73 */       return new NetherPortal(axis, 0, direction, blockPos, 0, 0);
/*     */     }
/*  75 */     MutableInt mutableInt = new MutableInt();
/*  76 */     int j = getHeight(world, blockPos, direction, i, mutableInt);
/*  77 */     return new NetherPortal(axis, mutableInt.getValue().intValue(), direction, blockPos, i, j);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static BlockPos getLowerCorner(BlockView world, Direction direction, BlockPos pow) {
/*  84 */     int i = Math.max(world.getBottomY(), pow.getY() - 21);
/*     */     
/*  86 */     while (pow.getY() > i && validStateInsidePortal(world.getBlockState(pow.down()))) {
/*  87 */       pow = pow.down();
/*     */     }
/*     */     
/*  90 */     Direction direction2 = direction.getOpposite();
/*  91 */     int j = getWidth(world, pow, direction2) - 1;
/*  92 */     return (j < 0) ? null : pow.offset(direction2, j);
/*     */   }
/*     */   
/*     */   private static int getValidatedWidth(BlockView world, BlockPos lowerCorner, Direction negativeDir) {
/*  96 */     int i = getWidth(world, lowerCorner, negativeDir);
/*  97 */     return (i < 2 || i > 21) ? 0 : i;
/*     */   }
/*     */   
/*     */   private static int getWidth(BlockView world, BlockPos lowerCorner, Direction negativeDir) {
/* 101 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 103 */     for (int i = 0; i <= 21; i++) {
/* 104 */       mutable.set((Vec3i)lowerCorner).move(negativeDir, i);
/* 105 */       BlockState blockState = world.getBlockState((BlockPos)mutable);
/* 106 */       if (!validStateInsidePortal(blockState)) {
/* 107 */         if (IS_VALID_FRAME_BLOCK.test(blockState, world, (BlockPos)mutable)) {
/* 108 */           return i;
/*     */         }
/*     */         
/*     */         break;
/*     */       } 
/* 113 */       BlockState blockState2 = world.getBlockState((BlockPos)mutable.move(Direction.DOWN));
/* 114 */       if (!IS_VALID_FRAME_BLOCK.test(blockState2, world, (BlockPos)mutable)) {
/*     */         break;
/*     */       }
/*     */     } 
/*     */     
/* 119 */     return 0;
/*     */   }
/*     */   
/*     */   private static int getHeight(BlockView world, BlockPos lowerCorner, Direction negativeDir, int width, MutableInt foundPortalBlocks) {
/* 123 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 124 */     int i = getPotentialHeight(world, lowerCorner, negativeDir, mutable, width, foundPortalBlocks);
/* 125 */     return (i < 3 || i > 21 || !isHorizontalFrameValid(world, lowerCorner, negativeDir, mutable, width, i)) ? 0 : i;
/*     */   }
/*     */   
/*     */   private static boolean isHorizontalFrameValid(BlockView world, BlockPos lowerCorner, Direction direction, BlockPos.Mutable pos, int width, int height) {
/* 129 */     for (int i = 0; i < width; i++) {
/* 130 */       BlockPos.Mutable mutable = pos.set((Vec3i)lowerCorner).move(Direction.UP, height).move(direction, i);
/* 131 */       if (!IS_VALID_FRAME_BLOCK.test(world.getBlockState((BlockPos)mutable), world, (BlockPos)mutable)) {
/* 132 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 136 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int getPotentialHeight(BlockView world, BlockPos lowerCorner, Direction negativeDir, BlockPos.Mutable pos, int width, MutableInt foundPortalBlocks) {
/* 142 */     for (int i = 0; i < 21; i++) {
/* 143 */       pos.set((Vec3i)lowerCorner).move(Direction.UP, i).move(negativeDir, -1);
/* 144 */       if (!IS_VALID_FRAME_BLOCK.test(world.getBlockState((BlockPos)pos), world, (BlockPos)pos)) {
/* 145 */         return i;
/*     */       }
/*     */       
/* 148 */       pos.set((Vec3i)lowerCorner).move(Direction.UP, i).move(negativeDir, width);
/* 149 */       if (!IS_VALID_FRAME_BLOCK.test(world.getBlockState((BlockPos)pos), world, (BlockPos)pos)) {
/* 150 */         return i;
/*     */       }
/*     */       
/* 153 */       for (int j = 0; j < width; j++) {
/* 154 */         pos.set((Vec3i)lowerCorner).move(Direction.UP, i).move(negativeDir, j);
/* 155 */         BlockState blockState = world.getBlockState((BlockPos)pos);
/* 156 */         if (!validStateInsidePortal(blockState)) {
/* 157 */           return i;
/*     */         }
/*     */         
/* 160 */         if (blockState.isOf(Blocks.NETHER_PORTAL)) {
/* 161 */           foundPortalBlocks.increment();
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 166 */     return 21;
/*     */   }
/*     */   
/*     */   private static boolean validStateInsidePortal(BlockState state) {
/* 170 */     return (state.isAir() || state.isIn(BlockTags.FIRE) || state.isOf(Blocks.NETHER_PORTAL));
/*     */   }
/*     */   
/*     */   public boolean isValid() {
/* 174 */     return (this.width >= 2 && this.width <= 21 && this.height >= 3 && this.height <= 21);
/*     */   }
/*     */   
/*     */   public void createPortal(WorldAccess world) {
/* 178 */     BlockState blockState = (BlockState)Blocks.NETHER_PORTAL.getDefaultState().with((Property)NetherPortalBlock.AXIS, (Comparable)this.axis);
/* 179 */     BlockPos.iterate(this.lowerCorner, this.lowerCorner.offset(Direction.UP, this.height - 1).offset(this.negativeDir, this.width - 1)).forEach(pos -> worldAccess.setBlockState(pos, blockState, 18));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean wasAlreadyValid() {
/* 184 */     return (isValid() && this.foundPortalBlocks == this.width * this.height);
/*     */   }
/*     */   
/*     */   public static Vec3d entityPosInPortal(BlockLocating.Rectangle portalRect, Direction.Axis portalAxis, Vec3d entityPos, EntityDimensions entityDimensions) {
/* 188 */     double g, f, d = portalRect.width - entityDimensions.width();
/* 189 */     double e = portalRect.height - entityDimensions.height();
/* 190 */     BlockPos blockPos = portalRect.lowerLeft;
/*     */     
/* 192 */     if (d > 0.0D) {
/* 193 */       f = blockPos.getComponentAlongAxis(portalAxis) + entityDimensions.width() / 2.0D;
/* 194 */       g = MathHelper.clamp(MathHelper.getLerpProgress(entityPos.getComponentAlongAxis(portalAxis) - f, 0.0D, d), 0.0D, 1.0D);
/*     */     } else {
/* 196 */       g = 0.5D;
/*     */     } 
/*     */ 
/*     */     
/* 200 */     if (e > 0.0D) {
/* 201 */       Direction.Axis axis1 = Direction.Axis.Y;
/* 202 */       f = MathHelper.clamp(MathHelper.getLerpProgress(entityPos.getComponentAlongAxis(axis1) - blockPos.getComponentAlongAxis(axis1), 0.0D, e), 0.0D, 1.0D);
/*     */     } else {
/* 204 */       f = 0.0D;
/*     */     } 
/*     */     
/* 207 */     Direction.Axis axis = (portalAxis == Direction.Axis.X) ? Direction.Axis.Z : Direction.Axis.X;
/* 208 */     double h = entityPos.getComponentAlongAxis(axis) - blockPos.getComponentAlongAxis(axis) + 0.5D;
/* 209 */     return new Vec3d(g, f, h);
/*     */   }
/*     */   
/*     */   public static Vec3d findOpenPosition(Vec3d fallback, ServerWorld world, Entity entity, EntityDimensions dimensions) {
/* 213 */     if (dimensions.width() > 4.0F || dimensions.height() > 4.0F)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 221 */       return fallback; }  double d = dimensions.height() / 2.0D; Vec3d vec3d = fallback.add(0.0D, d, 0.0D); VoxelShape voxelShape = VoxelShapes.cuboid(Box.of(vec3d, dimensions.width(), 0.0D, dimensions.width()).stretch(0.0D, 1.0D, 0.0D).expand(1.0E-6D)); Optional<Vec3d> optional = world.findClosestCollision(entity, voxelShape, vec3d, dimensions.width(), dimensions.height(), dimensions.width()); Optional<Vec3d> optional2 = optional.map(pos -> pos.subtract(0.0D, d, 0.0D)); return optional2.orElse(fallback);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\dimension\NetherPortal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */