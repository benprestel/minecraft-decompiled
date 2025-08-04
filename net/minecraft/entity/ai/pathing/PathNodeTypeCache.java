/*    */ package net.minecraft.entity.ai.pathing;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.HashCommon;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.BlockView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class PathNodeTypeCache {
/*    */   private static final int field_49417 = 4096;
/*    */   private static final int field_49418 = 4095;
/*    */   private final long[] positions = new long[4096];
/*    */   private final PathNodeType[] cache = new PathNodeType[4096];
/*    */   
/*    */   public PathNodeType add(BlockView world, BlockPos pos) {
/* 15 */     long l = pos.asLong();
/* 16 */     int i = hash(l);
/* 17 */     PathNodeType pathNodeType = get(i, l);
/* 18 */     return (pathNodeType != null) ? pathNodeType : compute(world, pos, i, l);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   private PathNodeType get(int index, long pos) {
/* 23 */     return (this.positions[index] == pos) ? this.cache[index] : null;
/*    */   }
/*    */   
/*    */   private PathNodeType compute(BlockView world, BlockPos pos, int index, long longPos) {
/* 27 */     PathNodeType pathNodeType = LandPathNodeMaker.getCommonNodeType(world, pos);
/* 28 */     this.positions[index] = longPos;
/* 29 */     this.cache[index] = pathNodeType;
/* 30 */     return pathNodeType;
/*    */   }
/*    */   
/*    */   public void invalidate(BlockPos pos) {
/* 34 */     long l = pos.asLong();
/* 35 */     int i = hash(l);
/* 36 */     if (this.positions[i] == l) {
/* 37 */       this.cache[i] = null;
/*    */     }
/*    */   }
/*    */   
/*    */   private static int hash(long pos) {
/* 42 */     return (int)HashCommon.mix(pos) & 0xFFF;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\pathing\PathNodeTypeCache.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */