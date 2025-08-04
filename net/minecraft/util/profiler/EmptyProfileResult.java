/*    */ package net.minecraft.util.profiler;
/*    */ 
/*    */ import java.nio.file.Path;
/*    */ import java.util.Collections;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EmptyProfileResult
/*    */   implements ProfileResult
/*    */ {
/*    */   public static final EmptyProfileResult INSTANCE = new EmptyProfileResult();
/*    */   
/*    */   public List<ProfilerTiming> getTimings(String parentPath) {
/* 15 */     return Collections.emptyList();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean save(Path path) {
/* 20 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public long getStartTime() {
/* 25 */     return 0L;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getStartTick() {
/* 30 */     return 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public long getEndTime() {
/* 35 */     return 0L;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getEndTick() {
/* 40 */     return 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getRootTimings() {
/* 45 */     return "";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\EmptyProfileResult.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */