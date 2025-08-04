/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class VoidStartPlatformFeature
/*    */   extends Feature<DefaultFeatureConfig> {
/*    */   private static final BlockPos START_BLOCK = new BlockPos(8, 3, 8);
/*    */   private static final ChunkPos START_CHUNK = new ChunkPos(START_BLOCK);
/*    */   private static final int MAX_RADIUS = 16;
/*    */   private static final int field_31521 = 1;
/*    */   
/*    */   public VoidStartPlatformFeature(Codec<DefaultFeatureConfig> codec) {
/* 18 */     super(codec);
/*    */   }
/*    */   
/*    */   private static int getDistance(int x1, int z1, int x2, int z2) {
/* 22 */     return Math.max(Math.abs(x1 - x2), Math.abs(z1 - z2));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
/* 27 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 28 */     ChunkPos chunkPos = new ChunkPos(context.getOrigin());
/* 29 */     if (getDistance(chunkPos.x, chunkPos.z, START_CHUNK.x, START_CHUNK.z) > 1) {
/* 30 */       return true;
/*    */     }
/* 32 */     BlockPos blockPos = START_BLOCK.withY(context.getOrigin().getY() + START_BLOCK.getY());
/* 33 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*    */     
/* 35 */     for (int i = chunkPos.getStartZ(); i <= chunkPos.getEndZ(); i++) {
/* 36 */       for (int j = chunkPos.getStartX(); j <= chunkPos.getEndX(); j++) {
/* 37 */         if (getDistance(blockPos.getX(), blockPos.getZ(), j, i) <= 16) {
/* 38 */           mutable.set(j, blockPos.getY(), i);
/* 39 */           if (mutable.equals(blockPos)) {
/* 40 */             structureWorldAccess.setBlockState((BlockPos)mutable, Blocks.COBBLESTONE.getDefaultState(), 2);
/*    */           } else {
/* 42 */             structureWorldAccess.setBlockState((BlockPos)mutable, Blocks.STONE.getDefaultState(), 2);
/*    */           } 
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 48 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\VoidStartPlatformFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */