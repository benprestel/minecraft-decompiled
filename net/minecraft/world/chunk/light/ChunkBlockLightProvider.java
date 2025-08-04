/*     */ package net.minecraft.world.chunk.light;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.chunk.ChunkProvider;
/*     */ 
/*     */ public final class ChunkBlockLightProvider extends ChunkLightProvider<BlockLightStorage.Data, BlockLightStorage> {
/*     */   private final BlockPos.Mutable mutablePos;
/*     */   
/*     */   public ChunkBlockLightProvider(ChunkProvider chunkProvider) {
/*  16 */     this(chunkProvider, new BlockLightStorage(chunkProvider));
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public ChunkBlockLightProvider(ChunkProvider chunkProvider, BlockLightStorage blockLightStorage) {
/*  21 */     super(chunkProvider, blockLightStorage); this.mutablePos = new BlockPos.Mutable();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_51529(long blockPos) {
/*  26 */     long l = ChunkSectionPos.fromBlockPos(blockPos);
/*  27 */     if (!this.lightStorage.hasSection(l))
/*  28 */       return;  BlockState blockState = getStateForLighting((BlockPos)this.mutablePos.set(blockPos));
/*  29 */     int i = getLightSourceLuminance(blockPos, blockState);
/*  30 */     int j = this.lightStorage.get(blockPos);
/*  31 */     if (i < j) {
/*  32 */       this.lightStorage.set(blockPos, 0);
/*  33 */       method_51565(blockPos, ChunkLightProvider.class_8531.packWithAllDirectionsSet(j));
/*     */     } else {
/*  35 */       method_51565(blockPos, field_44731);
/*     */     } 
/*     */     
/*  38 */     if (i > 0) {
/*  39 */       method_51566(blockPos, ChunkLightProvider.class_8531.method_51573(i, isTrivialForLighting(blockState)));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void method_51531(long blockPos, long packed, int lightLevel) {
/*  46 */     BlockState blockState = null;
/*     */     
/*  48 */     for (Direction direction : DIRECTIONS) {
/*  49 */       if (ChunkLightProvider.class_8531.isDirectionBitSet(packed, direction)) {
/*  50 */         long l = BlockPos.offset(blockPos, direction);
/*  51 */         if (this.lightStorage.hasSection(ChunkSectionPos.fromBlockPos(l))) {
/*  52 */           int i = this.lightStorage.get(l);
/*  53 */           int j = lightLevel - 1;
/*  54 */           if (j > i) {
/*  55 */             this.mutablePos.set(l);
/*  56 */             BlockState blockState2 = getStateForLighting((BlockPos)this.mutablePos);
/*  57 */             int k = lightLevel - getOpacity(blockState2);
/*  58 */             if (k > i) {
/*  59 */               if (blockState == null) {
/*  60 */                 blockState = ChunkLightProvider.class_8531.isTrivial(packed) ? Blocks.AIR.getDefaultState() : getStateForLighting((BlockPos)this.mutablePos.set(blockPos));
/*     */               }
/*     */               
/*  63 */               if (!shapesCoverFullCube(blockState, blockState2, direction)) {
/*  64 */                 this.lightStorage.set(l, k);
/*  65 */                 if (k > 1) {
/*  66 */                   method_51566(l, ChunkLightProvider.class_8531.packWithOneDirectionCleared(k, isTrivialForLighting(blockState2), direction.getOpposite()));
/*     */                 }
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_51530(long blockPos, long packed) {
/*  78 */     int i = ChunkLightProvider.class_8531.getLightLevel(packed);
/*     */     
/*  80 */     for (Direction direction : DIRECTIONS) {
/*  81 */       if (ChunkLightProvider.class_8531.isDirectionBitSet(packed, direction)) {
/*  82 */         long l = BlockPos.offset(blockPos, direction);
/*  83 */         if (this.lightStorage.hasSection(ChunkSectionPos.fromBlockPos(l))) {
/*  84 */           int j = this.lightStorage.get(l);
/*  85 */           if (j != 0) {
/*  86 */             if (j <= i - 1) {
/*  87 */               BlockState blockState = getStateForLighting((BlockPos)this.mutablePos.set(l));
/*  88 */               int k = getLightSourceLuminance(l, blockState);
/*  89 */               this.lightStorage.set(l, 0);
/*  90 */               if (k < j) {
/*  91 */                 method_51565(l, ChunkLightProvider.class_8531.packWithOneDirectionCleared(j, direction.getOpposite()));
/*     */               }
/*     */               
/*  94 */               if (k > 0) {
/*  95 */                 method_51566(l, ChunkLightProvider.class_8531.method_51573(k, isTrivialForLighting(blockState)));
/*     */               }
/*     */             } else {
/*  98 */               method_51566(l, ChunkLightProvider.class_8531.method_51579(j, false, direction.getOpposite()));
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private int getLightSourceLuminance(long blockPos, BlockState blockState) {
/* 107 */     int i = blockState.getLuminance();
/* 108 */     return (i > 0 && this.lightStorage.isSectionInEnabledColumn(ChunkSectionPos.fromBlockPos(blockPos))) ? i : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void propagateLight(ChunkPos chunkPos) {
/* 113 */     setColumnEnabled(chunkPos, true);
/* 114 */     LightSourceView lightSourceView = this.chunkProvider.getChunk(chunkPos.x, chunkPos.z);
/* 115 */     if (lightSourceView != null)
/* 116 */       lightSourceView.forEachLightSource((blockPos, blockState) -> {
/*     */             int i = blockState.getLuminance();
/*     */             method_51566(blockPos.asLong(), ChunkLightProvider.class_8531.method_51573(i, isTrivialForLighting(blockState)));
/*     */           }); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\light\ChunkBlockLightProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */