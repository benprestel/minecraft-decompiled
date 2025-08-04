/*    */ package net.minecraft.world;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*    */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkSectionPos;
/*    */ import net.minecraft.world.chunk.Chunk;
/*    */ import net.minecraft.world.chunk.ChunkSection;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ChunkSectionCache implements AutoCloseable {
/*    */   private final WorldAccess world;
/*    */   private final Long2ObjectMap<ChunkSection> cache;
/*    */   @Nullable
/*    */   private ChunkSection cachedSection;
/*    */   private long sectionPos;
/*    */   
/*    */   public ChunkSectionCache(WorldAccess world) {
/* 22 */     this.cache = (Long2ObjectMap<ChunkSection>)new Long2ObjectOpenHashMap(); this.world = world;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public ChunkSection getSection(BlockPos pos) {
/* 27 */     int i = this.world.getSectionIndex(pos.getY());
/* 28 */     if (i < 0 || i >= this.world.countVerticalSections())
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 42 */       return null; }  long l = ChunkSectionPos.toLong(pos); if (this.cachedSection == null || this.sectionPos != l) {
/*    */       this.cachedSection = (ChunkSection)this.cache.computeIfAbsent(l, l -> {
/*    */             Chunk chunk = this.world.getChunk(ChunkSectionPos.getSectionCoord(blockPos.getX()), ChunkSectionPos.getSectionCoord(blockPos.getZ())); ChunkSection chunkSection = chunk.getSection(i); chunkSection.lock(); return chunkSection;
/*    */           }); this.sectionPos = l;
/*    */     } 
/* 47 */     return this.cachedSection; } public BlockState getBlockState(BlockPos pos) { ChunkSection chunkSection = getSection(pos);
/* 48 */     if (chunkSection == null) {
/* 49 */       return Blocks.AIR.getDefaultState();
/*    */     }
/* 51 */     int i = ChunkSectionPos.getLocalCoord(pos.getX());
/* 52 */     int j = ChunkSectionPos.getLocalCoord(pos.getY());
/* 53 */     int k = ChunkSectionPos.getLocalCoord(pos.getZ());
/* 54 */     return chunkSection.getBlockState(i, j, k); }
/*    */ 
/*    */ 
/*    */   
/*    */   public void close() {
/* 59 */     for (ObjectIterator<ChunkSection> objectIterator = this.cache.values().iterator(); objectIterator.hasNext(); ) { ChunkSection chunkSection = objectIterator.next();
/* 60 */       chunkSection.unlock(); }
/*    */   
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\ChunkSectionCache.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */