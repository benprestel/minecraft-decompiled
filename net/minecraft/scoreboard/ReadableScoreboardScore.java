/*    */ package net.minecraft.scoreboard;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import net.minecraft.scoreboard.number.NumberFormat;
/*    */ import net.minecraft.text.MutableText;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface ReadableScoreboardScore {
/*    */   int getScore();
/*    */   
/*    */   boolean isLocked();
/*    */   
/*    */   @Nullable
/*    */   NumberFormat getNumberFormat();
/*    */   
/*    */   default MutableText getFormattedScore(NumberFormat fallbackFormat) {
/* 17 */     return ((NumberFormat)Objects.<NumberFormat>requireNonNullElse(getNumberFormat(), fallbackFormat)).format(getScore());
/*    */   }
/*    */   
/*    */   static MutableText getFormattedScore(@Nullable ReadableScoreboardScore score, NumberFormat fallbackFormat) {
/* 21 */     return (score != null) ? score.getFormattedScore(fallbackFormat) : fallbackFormat.format(0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\ReadableScoreboardScore.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */