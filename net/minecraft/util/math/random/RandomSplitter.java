/*    */ package net.minecraft.util.math.random;
/*    */ 
/*    */ import com.google.common.annotations.VisibleForTesting;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface RandomSplitter
/*    */ {
/*    */   default Random split(BlockPos pos) {
/* 13 */     return split(pos.getX(), pos.getY(), pos.getZ());
/*    */   }
/*    */   
/*    */   default Random split(Identifier seed) {
/* 17 */     return split(seed.toString());
/*    */   }
/*    */   
/*    */   Random split(String paramString);
/*    */   
/*    */   Random split(long paramLong);
/*    */   
/*    */   Random split(int paramInt1, int paramInt2, int paramInt3);
/*    */   
/*    */   @VisibleForTesting
/*    */   void addDebugInfo(StringBuilder paramStringBuilder);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\random\RandomSplitter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */