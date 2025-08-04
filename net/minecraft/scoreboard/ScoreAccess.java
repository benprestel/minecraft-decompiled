/*    */ package net.minecraft.scoreboard;
/*    */ 
/*    */ import net.minecraft.scoreboard.number.NumberFormat;
/*    */ import net.minecraft.text.Text;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface ScoreAccess {
/*    */   int getScore();
/*    */   
/*    */   void setScore(int paramInt);
/*    */   
/*    */   default int incrementScore(int amount) {
/* 13 */     int i = getScore() + amount;
/* 14 */     setScore(i);
/* 15 */     return i;
/*    */   }
/*    */   
/*    */   default int incrementScore() {
/* 19 */     return incrementScore(1);
/*    */   }
/*    */   
/*    */   default void resetScore() {
/* 23 */     setScore(0);
/*    */   }
/*    */   
/*    */   boolean isLocked();
/*    */   
/*    */   void unlock();
/*    */   
/*    */   void lock();
/*    */   
/*    */   @Nullable
/*    */   Text getDisplayText();
/*    */   
/*    */   void setDisplayText(@Nullable Text paramText);
/*    */   
/*    */   void setNumberFormat(@Nullable NumberFormat paramNumberFormat);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\ScoreAccess.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */