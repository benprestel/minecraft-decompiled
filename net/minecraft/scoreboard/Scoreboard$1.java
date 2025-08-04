/*     */ package net.minecraft.scoreboard;
/*     */ 
/*     */ import java.util.Objects;
/*     */ import net.minecraft.scoreboard.number.NumberFormat;
/*     */ import net.minecraft.text.Text;
/*     */ import org.apache.commons.lang3.mutable.MutableBoolean;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   implements ScoreAccess
/*     */ {
/*     */   null(Scoreboard scoreboard, ScoreboardScore scoreboardScore, boolean bl, MutableBoolean mutableBoolean, ScoreboardObjective scoreboardObjective, ScoreHolder scoreHolder) {}
/*     */   
/*     */   public int getScore() {
/*  85 */     return this.field_47543.getScore();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setScore(int score) {
/*  90 */     if (!this.field_47544) {
/*  91 */       throw new IllegalStateException("Cannot modify read-only score");
/*     */     }
/*  93 */     boolean bl = this.field_47545.isTrue();
/*  94 */     if (this.field_47546.shouldDisplayAutoUpdate()) {
/*  95 */       Text text = this.field_47547.getDisplayName();
/*  96 */       if (text != null && !text.equals(this.field_47543.getDisplayText())) {
/*  97 */         this.field_47543.setDisplayText(text);
/*  98 */         bl = true;
/*     */       } 
/*     */     } 
/*     */     
/* 102 */     if (score != this.field_47543.getScore()) {
/* 103 */       this.field_47543.setScore(score);
/* 104 */       bl = true;
/*     */     } 
/*     */     
/* 107 */     if (bl) {
/* 108 */       update();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Text getDisplayText() {
/* 116 */     return this.field_47543.getDisplayText();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDisplayText(@Nullable Text text) {
/* 121 */     if (this.field_47545.isTrue() || !Objects.equals(text, this.field_47543.getDisplayText())) {
/* 122 */       this.field_47543.setDisplayText(text);
/* 123 */       update();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setNumberFormat(@Nullable NumberFormat numberFormat) {
/* 129 */     this.field_47543.setNumberFormat(numberFormat);
/* 130 */     update();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isLocked() {
/* 135 */     return this.field_47543.isLocked();
/*     */   }
/*     */ 
/*     */   
/*     */   public void unlock() {
/* 140 */     setLocked(false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void lock() {
/* 145 */     setLocked(true);
/*     */   }
/*     */   
/*     */   private void setLocked(boolean locked) {
/* 149 */     this.field_47543.setLocked(locked);
/* 150 */     if (this.field_47545.isTrue()) {
/* 151 */       update();
/*     */     }
/*     */     
/* 154 */     this.field_47548.resetScore(this.field_47547, this.field_47546);
/*     */   }
/*     */   
/*     */   private void update() {
/* 158 */     this.field_47548.updateScore(this.field_47547, this.field_47546, this.field_47543);
/* 159 */     this.field_47545.setFalse();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\Scoreboard$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */