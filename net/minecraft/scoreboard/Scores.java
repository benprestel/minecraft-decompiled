/*    */ package net.minecraft.scoreboard;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*    */ import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
/*    */ import java.util.Collections;
/*    */ import java.util.Map;
/*    */ import java.util.function.Consumer;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ class Scores {
/*    */   private final Reference2ObjectOpenHashMap<ScoreboardObjective, ScoreboardScore> scores = new Reference2ObjectOpenHashMap(16, 0.5F);
/*    */   
/*    */   @Nullable
/*    */   public ScoreboardScore get(ScoreboardObjective objective) {
/* 16 */     return (ScoreboardScore)this.scores.get(objective);
/*    */   }
/*    */   
/*    */   public ScoreboardScore getOrCreate(ScoreboardObjective objective, Consumer<ScoreboardScore> scoreConsumer) {
/* 20 */     return (ScoreboardScore)this.scores.computeIfAbsent(objective, objective2 -> {
/*    */           ScoreboardScore scoreboardScore = new ScoreboardScore();
/*    */           consumer.accept(scoreboardScore);
/*    */           return scoreboardScore;
/*    */         });
/*    */   }
/*    */   
/*    */   public boolean remove(ScoreboardObjective objective) {
/* 28 */     return (this.scores.remove(objective) != null);
/*    */   }
/*    */   
/*    */   public boolean hasScores() {
/* 32 */     return !this.scores.isEmpty();
/*    */   }
/*    */   
/*    */   public Object2IntMap<ScoreboardObjective> getScoresAsIntMap() {
/* 36 */     Object2IntOpenHashMap object2IntOpenHashMap = new Object2IntOpenHashMap();
/* 37 */     this.scores.forEach((objective, score) -> object2IntMap.put(objective, score.getScore()));
/* 38 */     return (Object2IntMap<ScoreboardObjective>)object2IntOpenHashMap;
/*    */   }
/*    */   
/*    */   void put(ScoreboardObjective objective, ScoreboardScore score) {
/* 42 */     this.scores.put(objective, score);
/*    */   }
/*    */   
/*    */   Map<ScoreboardObjective, ScoreboardScore> getScores() {
/* 46 */     return Collections.unmodifiableMap((Map<? extends ScoreboardObjective, ? extends ScoreboardScore>)this.scores);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\Scores.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */