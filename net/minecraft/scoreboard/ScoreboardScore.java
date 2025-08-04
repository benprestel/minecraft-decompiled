/*    */ package net.minecraft.scoreboard;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.scoreboard.number.NumberFormat;
/*    */ import net.minecraft.scoreboard.number.NumberFormatTypes;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.TextCodecs;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ScoreboardScore implements ReadableScoreboardScore {
/*    */   static {
/* 15 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.INT.optionalFieldOf("Score", Integer.valueOf(0)).forGetter(ScoreboardScore::getScore), (App)Codec.BOOL.optionalFieldOf("Locked", Boolean.valueOf(false)).forGetter(ScoreboardScore::isLocked), (App)TextCodecs.CODEC.optionalFieldOf("display").forGetter(()), (App)NumberFormatTypes.CODEC.optionalFieldOf("format").forGetter(())).apply((Applicative)instance, ScoreboardScore::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<ScoreboardScore> CODEC;
/*    */   
/*    */   private int score;
/*    */   
/*    */   private boolean locked;
/*    */   
/*    */   @Nullable
/*    */   private Text displayText;
/*    */   @Nullable
/*    */   private NumberFormat numberFormat;
/*    */   
/*    */   public ScoreboardScore() {
/* 31 */     this.locked = true;
/*    */   }
/*    */   private ScoreboardScore(int score, boolean locked, Optional<Text> displayText, Optional<NumberFormat> numberFormat) {
/* 34 */     this.locked = true; this.score = score;
/* 35 */     this.locked = locked;
/* 36 */     this.displayText = displayText.orElse(null);
/* 37 */     this.numberFormat = numberFormat.orElse(null);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getScore() {
/* 42 */     return this.score;
/*    */   }
/*    */   
/*    */   public void setScore(int score) {
/* 46 */     this.score = score;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isLocked() {
/* 51 */     return this.locked;
/*    */   }
/*    */   
/*    */   public void setLocked(boolean locked) {
/* 55 */     this.locked = locked;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Text getDisplayText() {
/* 60 */     return this.displayText;
/*    */   }
/*    */   
/*    */   public void setDisplayText(@Nullable Text text) {
/* 64 */     this.displayText = text;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public NumberFormat getNumberFormat() {
/* 70 */     return this.numberFormat;
/*    */   }
/*    */   
/*    */   public void setNumberFormat(@Nullable NumberFormat numberFormat) {
/* 74 */     this.numberFormat = numberFormat;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\ScoreboardScore.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */