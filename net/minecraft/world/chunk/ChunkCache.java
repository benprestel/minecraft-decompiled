/*     */ package net.minecraft.world.chunk;
/*     */ 
/*     */ import com.google.common.base.Suppliers;
/*     */ import java.util.List;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.CollisionView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.BiomeKeys;
/*     */ import net.minecraft.world.border.WorldBorder;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ChunkCache implements CollisionView {
/*     */   protected final int minX;
/*     */   protected final int minZ;
/*     */   protected final Chunk[][] chunks;
/*     */   protected boolean empty;
/*     */   protected final World world;
/*     */   private final Supplier<RegistryEntry<Biome>> plainsEntryGetter;
/*     */   
/*     */   public ChunkCache(World world, BlockPos minPos, BlockPos maxPos) {
/*  36 */     this.world = world;
/*  37 */     this.plainsEntryGetter = (Supplier<RegistryEntry<Biome>>)Suppliers.memoize(() -> world.getRegistryManager().getOrThrow(RegistryKeys.BIOME).getOrThrow(BiomeKeys.PLAINS));
/*  38 */     this.minX = ChunkSectionPos.getSectionCoord(minPos.getX());
/*  39 */     this.minZ = ChunkSectionPos.getSectionCoord(minPos.getZ());
/*  40 */     int i = ChunkSectionPos.getSectionCoord(maxPos.getX());
/*  41 */     int j = ChunkSectionPos.getSectionCoord(maxPos.getZ());
/*  42 */     this.chunks = new Chunk[i - this.minX + 1][j - this.minZ + 1];
/*  43 */     ChunkManager chunkManager = world.getChunkManager();
/*  44 */     this.empty = true;
/*     */     int k;
/*  46 */     for (k = this.minX; k <= i; k++) {
/*  47 */       for (int l = this.minZ; l <= j; l++) {
/*  48 */         this.chunks[k - this.minX][l - this.minZ] = chunkManager.getWorldChunk(k, l);
/*     */       }
/*     */     } 
/*     */     
/*  52 */     for (k = ChunkSectionPos.getSectionCoord(minPos.getX()); k <= ChunkSectionPos.getSectionCoord(maxPos.getX()); k++) {
/*  53 */       for (int l = ChunkSectionPos.getSectionCoord(minPos.getZ()); l <= ChunkSectionPos.getSectionCoord(maxPos.getZ()); l++) {
/*  54 */         Chunk chunk = this.chunks[k - this.minX][l - this.minZ];
/*  55 */         if (chunk != null && !chunk.areSectionsEmptyBetween(minPos.getY(), maxPos.getY())) {
/*  56 */           this.empty = false;
/*     */           return;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private Chunk getChunk(BlockPos pos) {
/*  64 */     return getChunk(ChunkSectionPos.getSectionCoord(pos.getX()), ChunkSectionPos.getSectionCoord(pos.getZ()));
/*     */   }
/*     */   
/*     */   private Chunk getChunk(int chunkX, int chunkZ) {
/*  68 */     int i = chunkX - this.minX;
/*  69 */     int j = chunkZ - this.minZ;
/*  70 */     if (i < 0 || i >= this.chunks.length || j < 0 || j >= (this.chunks[i]).length)
/*     */     {
/*     */ 
/*     */       
/*  74 */       return new EmptyChunk(this.world, new ChunkPos(chunkX, chunkZ), this.plainsEntryGetter.get()); } 
/*     */     Chunk chunk = this.chunks[i][j];
/*     */     return (chunk != null) ? chunk : new EmptyChunk(this.world, new ChunkPos(chunkX, chunkZ), this.plainsEntryGetter.get());
/*     */   }
/*     */   
/*     */   public WorldBorder getWorldBorder() {
/*  80 */     return this.world.getWorldBorder();
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockView getChunkAsView(int chunkX, int chunkZ) {
/*  85 */     return (BlockView)getChunk(chunkX, chunkZ);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<VoxelShape> getEntityCollisions(@Nullable Entity entity, Box box) {
/*  90 */     return List.of();
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockEntity getBlockEntity(BlockPos pos) {
/*  96 */     Chunk chunk = getChunk(pos);
/*  97 */     return chunk.getBlockEntity(pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getBlockState(BlockPos pos) {
/* 102 */     if (isOutOfHeightLimit(pos)) {
/* 103 */       return Blocks.AIR.getDefaultState();
/*     */     }
/* 105 */     Chunk chunk = getChunk(pos);
/* 106 */     return chunk.getBlockState(pos);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FluidState getFluidState(BlockPos pos) {
/* 112 */     if (isOutOfHeightLimit(pos)) {
/* 113 */       return Fluids.EMPTY.getDefaultState();
/*     */     }
/* 115 */     Chunk chunk = getChunk(pos);
/* 116 */     return chunk.getFluidState(pos);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getBottomY() {
/* 122 */     return this.world.getBottomY();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 127 */     return this.world.getHeight();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\ChunkCache.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */