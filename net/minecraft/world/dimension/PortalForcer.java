/*     */ package net.minecraft.world.dimension;
/*     */ 
/*     */ import java.util.Comparator;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.NetherPortalBlock;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.BlockLocating;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.border.WorldBorder;
/*     */ import net.minecraft.world.poi.PointOfInterest;
/*     */ import net.minecraft.world.poi.PointOfInterestStorage;
/*     */ import net.minecraft.world.poi.PointOfInterestTypes;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PortalForcer
/*     */ {
/*     */   public static final int field_31810 = 3;
/*     */   private static final int field_52248 = 16;
/*     */   private static final int field_52249 = 128;
/*     */   private static final int field_31813 = 5;
/*     */   private static final int field_31814 = 4;
/*     */   private static final int field_31815 = 3;
/*     */   private static final int field_31816 = -1;
/*     */   
/*     */   public PortalForcer(ServerWorld world) {
/*  39 */     this.world = world;
/*     */   }
/*     */   private static final int field_31817 = 4; private static final int field_31818 = -1; private static final int field_31819 = 3; private static final int field_31820 = -1; private static final int field_31821 = 2; private static final int field_31822 = -1; private final ServerWorld world;
/*     */   public Optional<BlockPos> getPortalPos(BlockPos pos, boolean destIsNether, WorldBorder worldBorder) {
/*  43 */     PointOfInterestStorage pointOfInterestStorage = this.world.getPointOfInterestStorage();
/*  44 */     int i = destIsNether ? 16 : 128;
/*  45 */     pointOfInterestStorage.preloadChunks((WorldView)this.world, pos, i);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  50 */     Objects.requireNonNull(worldBorder); return pointOfInterestStorage.getInSquare(poiType -> poiType.matchesKey(PointOfInterestTypes.NETHER_PORTAL), pos, i, PointOfInterestStorage.OccupationStatus.ANY).map(PointOfInterest::getPos).filter(worldBorder::contains)
/*  51 */       .filter(portalPos -> this.world.getBlockState(portalPos).contains((Property)Properties.HORIZONTAL_AXIS))
/*  52 */       .min(Comparator.<BlockPos>comparingDouble(portalPos -> portalPos.getSquaredDistance((Vec3i)blockPos)).thenComparingInt(Vec3i::getY));
/*     */   }
/*     */   
/*     */   public Optional<BlockLocating.Rectangle> createPortal(BlockPos pos, Direction.Axis axis) {
/*  56 */     Direction direction = Direction.get(Direction.AxisDirection.POSITIVE, axis);
/*  57 */     double d = -1.0D;
/*  58 */     BlockPos blockPos = null;
/*  59 */     double e = -1.0D;
/*  60 */     BlockPos blockPos2 = null;
/*  61 */     WorldBorder worldBorder = this.world.getWorldBorder();
/*  62 */     int i = Math.min(this.world.getTopYInclusive(), this.world.getBottomY() + this.world.getLogicalHeight() - 1);
/*  63 */     int j = 1;
/*  64 */     BlockPos.Mutable mutable = pos.mutableCopy();
/*     */     
/*  66 */     for (BlockPos.Mutable mutable2 : BlockPos.iterateInSquare(pos, 16, Direction.EAST, Direction.SOUTH)) {
/*  67 */       int k = Math.min(i, this.world.getTopY(Heightmap.Type.MOTION_BLOCKING, mutable2.getX(), mutable2.getZ()));
/*  68 */       if (!worldBorder.contains((BlockPos)mutable2) || !worldBorder.contains((BlockPos)mutable2.move(direction, 1)))
/*  69 */         continue;  mutable2.move(direction.getOpposite(), 1);
/*     */       
/*  71 */       for (int l = k; l >= this.world.getBottomY(); l--) {
/*  72 */         mutable2.setY(l);
/*  73 */         if (isBlockStateValid(mutable2)) {
/*  74 */           int m = l;
/*     */           
/*  76 */           while (l > this.world.getBottomY() && isBlockStateValid(mutable2.move(Direction.DOWN))) {
/*  77 */             l--;
/*     */           }
/*     */           
/*  80 */           if (l + 4 <= i) {
/*  81 */             int n = m - l;
/*  82 */             if (n <= 0 || n >= 3) {
/*  83 */               mutable2.setY(l);
/*  84 */               if (isValidPortalPos((BlockPos)mutable2, mutable, direction, 0)) {
/*  85 */                 double f = pos.getSquaredDistance((Vec3i)mutable2);
/*  86 */                 if (isValidPortalPos((BlockPos)mutable2, mutable, direction, -1) && isValidPortalPos((BlockPos)mutable2, mutable, direction, 1) && (d == -1.0D || d > f)) {
/*  87 */                   d = f;
/*  88 */                   blockPos = mutable2.toImmutable();
/*     */                 } 
/*     */                 
/*  91 */                 if (d == -1.0D && (e == -1.0D || e > f)) {
/*  92 */                   e = f;
/*  93 */                   blockPos2 = mutable2.toImmutable();
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 103 */     if (d == -1.0D && e != -1.0D) {
/* 104 */       blockPos = blockPos2;
/* 105 */       d = e;
/*     */     } 
/*     */     
/* 108 */     if (d == -1.0D) {
/* 109 */       int k = Math.max(this.world.getBottomY() - -1, 70);
/* 110 */       int m = i - 9;
/* 111 */       if (m < k) {
/* 112 */         return Optional.empty();
/*     */       }
/*     */       
/* 115 */       blockPos = (new BlockPos(pos.getX() - direction.getOffsetX() * 1, MathHelper.clamp(pos.getY(), k, m), pos.getZ() - direction.getOffsetZ() * 1)).toImmutable();
/* 116 */       blockPos = worldBorder.clampFloored(blockPos);
/* 117 */       Direction direction2 = direction.rotateYClockwise();
/*     */       
/* 119 */       for (int l = -1; l < 2; l++) {
/* 120 */         for (int n = 0; n < 2; n++) {
/* 121 */           for (int i1 = -1; i1 < 3; i1++) {
/* 122 */             BlockState blockState = (i1 < 0) ? Blocks.OBSIDIAN.getDefaultState() : Blocks.AIR.getDefaultState();
/* 123 */             mutable.set((Vec3i)blockPos, n * direction.getOffsetX() + l * direction2.getOffsetX(), i1, n * direction.getOffsetZ() + l * direction2.getOffsetZ());
/* 124 */             this.world.setBlockState((BlockPos)mutable, blockState);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 130 */     for (int o = -1; o < 3; o++) {
/* 131 */       for (int k = -1; k < 4; k++) {
/* 132 */         if (o == -1 || o == 2 || k == -1 || k == 3) {
/* 133 */           mutable.set((Vec3i)blockPos, o * direction.getOffsetX(), k, o * direction.getOffsetZ());
/* 134 */           this.world.setBlockState((BlockPos)mutable, Blocks.OBSIDIAN.getDefaultState(), 3);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 139 */     BlockState blockState2 = (BlockState)Blocks.NETHER_PORTAL.getDefaultState().with((Property)NetherPortalBlock.AXIS, (Comparable)axis);
/*     */     
/* 141 */     for (int p = 0; p < 2; p++) {
/* 142 */       for (int k = 0; k < 3; k++) {
/* 143 */         mutable.set((Vec3i)blockPos, p * direction.getOffsetX(), k, p * direction.getOffsetZ());
/* 144 */         this.world.setBlockState((BlockPos)mutable, blockState2, 18);
/*     */       } 
/*     */     } 
/*     */     
/* 148 */     return Optional.of(new BlockLocating.Rectangle(blockPos.toImmutable(), 2, 3));
/*     */   }
/*     */   
/*     */   private boolean isBlockStateValid(BlockPos.Mutable pos) {
/* 152 */     BlockState blockState = this.world.getBlockState((BlockPos)pos);
/* 153 */     return (blockState.isReplaceable() && blockState.getFluidState().isEmpty());
/*     */   }
/*     */   
/*     */   private boolean isValidPortalPos(BlockPos pos, BlockPos.Mutable temp, Direction portalDirection, int distanceOrthogonalToPortal) {
/* 157 */     Direction direction = portalDirection.rotateYClockwise();
/*     */     
/* 159 */     for (int i = -1; i < 3; i++) {
/* 160 */       for (int j = -1; j < 4; j++) {
/* 161 */         temp.set((Vec3i)pos, portalDirection
/*     */             
/* 163 */             .getOffsetX() * i + direction.getOffsetX() * distanceOrthogonalToPortal, j, portalDirection
/*     */             
/* 165 */             .getOffsetZ() * i + direction.getOffsetZ() * distanceOrthogonalToPortal);
/*     */         
/* 167 */         if (j < 0 && !this.world.getBlockState((BlockPos)temp).isSolid()) {
/* 168 */           return false;
/*     */         }
/*     */         
/* 171 */         if (j >= 0 && !isBlockStateValid(temp)) {
/* 172 */           return false;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 177 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\dimension\PortalForcer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */