/*     */ package net.minecraft.world.chunk.light;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.util.collection.PackedIntegerArray;
/*     */ import net.minecraft.util.collection.PaletteStorage;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.chunk.ChunkSection;
/*     */ 
/*     */ 
/*     */ public class ChunkSkyLight
/*     */ {
/*     */   private static final int field_44711 = 16;
/*     */   public static final int field_44710 = -2147483648;
/*     */   private final int minY;
/*     */   
/*     */   public ChunkSkyLight(HeightLimitView heightLimitView) {
/*  27 */     this.reusableBlockPos1 = new BlockPos.Mutable(); this.reusableBlockPos2 = new BlockPos.Mutable(); this.minY = heightLimitView.getBottomY() - 1;
/*  28 */     int i = heightLimitView.getTopYInclusive() + 1;
/*  29 */     int j = MathHelper.ceilLog2(i - this.minY + 1);
/*  30 */     this.palette = (PaletteStorage)new PackedIntegerArray(j, 256);
/*     */   }
/*     */   private final PaletteStorage palette; private final BlockPos.Mutable reusableBlockPos1; private final BlockPos.Mutable reusableBlockPos2;
/*     */   public void refreshSurfaceY(Chunk chunk) {
/*  34 */     int i = chunk.getHighestNonEmptySection();
/*  35 */     if (i == -1) {
/*  36 */       fill(this.minY); return;
/*     */     } 
/*  38 */     for (int j = 0; j < 16; j++) {
/*  39 */       for (int k = 0; k < 16; k++) {
/*  40 */         int l = Math.max(calculateSurfaceY(chunk, i, k, j), this.minY);
/*  41 */         set(getPackedIndex(k, j), l);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private int calculateSurfaceY(Chunk chunk, int topSectionIndex, int localX, int localZ) {
/*  48 */     int i = ChunkSectionPos.getBlockCoord(chunk.sectionIndexToCoord(topSectionIndex) + 1);
/*  49 */     BlockPos.Mutable mutable = this.reusableBlockPos1.set(localX, i, localZ);
/*  50 */     BlockPos.Mutable mutable2 = this.reusableBlockPos2.set((Vec3i)mutable, Direction.DOWN);
/*  51 */     BlockState blockState = Blocks.AIR.getDefaultState();
/*     */     
/*  53 */     for (int j = topSectionIndex; j >= 0; j--) {
/*  54 */       ChunkSection chunkSection = chunk.getSection(j);
/*  55 */       if (chunkSection.isEmpty()) {
/*  56 */         blockState = Blocks.AIR.getDefaultState();
/*  57 */         int k = chunk.sectionIndexToCoord(j);
/*  58 */         mutable.setY(ChunkSectionPos.getBlockCoord(k));
/*  59 */         mutable2.setY(mutable.getY() - 1);
/*     */       } else {
/*  61 */         for (int k = 15; k >= 0; k--) {
/*  62 */           BlockState blockState2 = chunkSection.getBlockState(localX, k, localZ);
/*  63 */           if (faceBlocksLight(blockState, blockState2)) {
/*  64 */             return mutable.getY();
/*     */           }
/*     */           
/*  67 */           blockState = blockState2;
/*  68 */           mutable.set((Vec3i)mutable2);
/*  69 */           mutable2.move(Direction.DOWN);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  74 */     return this.minY;
/*     */   }
/*     */   
/*     */   public boolean isSkyLightAccessible(BlockView blockView, int localX, int y, int localZ) {
/*  78 */     int i = y + 1;
/*  79 */     int j = getPackedIndex(localX, localZ);
/*  80 */     int k = get(j);
/*  81 */     if (i < k) {
/*  82 */       return false;
/*     */     }
/*  84 */     BlockPos.Mutable mutable1 = this.reusableBlockPos1.set(localX, y + 1, localZ);
/*  85 */     BlockState blockState = blockView.getBlockState((BlockPos)mutable1);
/*  86 */     BlockPos.Mutable mutable2 = this.reusableBlockPos2.set(localX, y, localZ);
/*  87 */     BlockState blockState2 = blockView.getBlockState((BlockPos)mutable2);
/*  88 */     if (isSkyLightAccessible(blockView, j, k, (BlockPos)mutable1, blockState, (BlockPos)mutable2, blockState2)) {
/*  89 */       return true;
/*     */     }
/*  91 */     BlockPos.Mutable mutable3 = this.reusableBlockPos1.set(localX, y - 1, localZ);
/*  92 */     BlockState blockState3 = blockView.getBlockState((BlockPos)mutable3);
/*  93 */     return isSkyLightAccessible(blockView, j, k, (BlockPos)mutable2, blockState2, (BlockPos)mutable3, blockState3);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isSkyLightAccessible(BlockView blockView, int packedIndex, int value, BlockPos upperPos, BlockState upperState, BlockPos lowerPos, BlockState lowerState) {
/* 101 */     int i = upperPos.getY();
/* 102 */     if (faceBlocksLight(upperState, lowerState)) {
/* 103 */       if (i > value) {
/* 104 */         set(packedIndex, i);
/* 105 */         return true;
/*     */       } 
/* 107 */     } else if (i == value) {
/* 108 */       set(packedIndex, locateLightBlockingBlockBelow(blockView, lowerPos, lowerState));
/* 109 */       return true;
/*     */     } 
/*     */     
/* 112 */     return false;
/*     */   }
/*     */   
/*     */   private int locateLightBlockingBlockBelow(BlockView blockView, BlockPos pos, BlockState blockState) {
/* 116 */     BlockPos.Mutable mutable = this.reusableBlockPos1.set((Vec3i)pos);
/* 117 */     BlockPos.Mutable mutable2 = this.reusableBlockPos2.set((Vec3i)pos, Direction.DOWN);
/* 118 */     BlockState blockState2 = blockState;
/*     */     
/* 120 */     while (mutable2.getY() >= this.minY) {
/* 121 */       BlockState blockState3 = blockView.getBlockState((BlockPos)mutable2);
/* 122 */       if (faceBlocksLight(blockState2, blockState3)) {
/* 123 */         return mutable.getY();
/*     */       }
/*     */       
/* 126 */       blockState2 = blockState3;
/* 127 */       mutable.set((Vec3i)mutable2);
/* 128 */       mutable2.move(Direction.DOWN);
/*     */     } 
/*     */     
/* 131 */     return this.minY;
/*     */   }
/*     */   
/*     */   private static boolean faceBlocksLight(BlockState upper, BlockState lower) {
/* 135 */     if (lower.getOpacity() != 0) {
/* 136 */       return true;
/*     */     }
/* 138 */     VoxelShape voxelShape = ChunkLightProvider.getOpaqueShape(upper, Direction.DOWN);
/* 139 */     VoxelShape voxelShape2 = ChunkLightProvider.getOpaqueShape(lower, Direction.UP);
/* 140 */     return VoxelShapes.unionCoversFullCube(voxelShape, voxelShape2);
/*     */   }
/*     */ 
/*     */   
/*     */   public int get(int localX, int localZ) {
/* 145 */     int i = get(getPackedIndex(localX, localZ));
/* 146 */     return convertMinY(i);
/*     */   }
/*     */   
/*     */   public int getMaxSurfaceY() {
/* 150 */     int i = Integer.MIN_VALUE;
/*     */     
/* 152 */     for (int j = 0; j < this.palette.getSize(); j++) {
/* 153 */       int k = this.palette.get(j);
/* 154 */       if (k > i) {
/* 155 */         i = k;
/*     */       }
/*     */     } 
/*     */     
/* 159 */     return convertMinY(i + this.minY);
/*     */   }
/*     */   
/*     */   private void fill(int y) {
/* 163 */     int i = y - this.minY;
/*     */     
/* 165 */     for (int j = 0; j < this.palette.getSize(); j++) {
/* 166 */       this.palette.set(j, i);
/*     */     }
/*     */   }
/*     */   
/*     */   private void set(int index, int y) {
/* 171 */     this.palette.set(index, y - this.minY);
/*     */   }
/*     */   
/*     */   private int get(int index) {
/* 175 */     return this.palette.get(index) + this.minY;
/*     */   }
/*     */   
/*     */   private int convertMinY(int y) {
/* 179 */     return (y == this.minY) ? Integer.MIN_VALUE : y;
/*     */   }
/*     */   
/*     */   private static int getPackedIndex(int localX, int localZ) {
/* 183 */     return localX + localZ * 16;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\light\ChunkSkyLight.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */