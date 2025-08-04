/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.world.HeightLimitView;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.chunk.ProtoChunk;
/*    */ import net.minecraft.world.gen.HeightContext;
/*    */ import net.minecraft.world.gen.carver.CarvingMask;
/*    */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*    */ 
/*    */ public class FeaturePlacementContext
/*    */   extends HeightContext {
/*    */   private final StructureWorldAccess world;
/*    */   
/*    */   public FeaturePlacementContext(StructureWorldAccess world, ChunkGenerator generator, Optional<PlacedFeature> placedFeature) {
/* 20 */     super(generator, (HeightLimitView)world);
/* 21 */     this.world = world;
/* 22 */     this.generator = generator;
/* 23 */     this.placedFeature = placedFeature;
/*    */   }
/*    */   private final ChunkGenerator generator; private final Optional<PlacedFeature> placedFeature;
/*    */   public int getTopY(Heightmap.Type heightmap, int x, int z) {
/* 27 */     return this.world.getTopY(heightmap, x, z);
/*    */   }
/*    */   
/*    */   public CarvingMask getOrCreateCarvingMask(ChunkPos chunkPos) {
/* 31 */     return ((ProtoChunk)this.world.getChunk(chunkPos.x, chunkPos.z)).getOrCreateCarvingMask();
/*    */   }
/*    */   
/*    */   public BlockState getBlockState(BlockPos pos) {
/* 35 */     return this.world.getBlockState(pos);
/*    */   }
/*    */   
/*    */   public int getBottomY() {
/* 39 */     return this.world.getBottomY();
/*    */   }
/*    */   
/*    */   public StructureWorldAccess getWorld() {
/* 43 */     return this.world;
/*    */   }
/*    */   
/*    */   public Optional<PlacedFeature> getPlacedFeature() {
/* 47 */     return this.placedFeature;
/*    */   }
/*    */   
/*    */   public ChunkGenerator getChunkGenerator() {
/* 51 */     return this.generator;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\FeaturePlacementContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */