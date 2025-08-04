/*    */ package net.minecraft.loot.provider.number;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.provider.score.ContextLootScoreProvider;
/*    */ import net.minecraft.loot.provider.score.LootScoreProvider;
/*    */ import net.minecraft.loot.provider.score.LootScoreProviderTypes;
/*    */ import net.minecraft.scoreboard.ReadableScoreboardScore;
/*    */ import net.minecraft.scoreboard.ScoreHolder;
/*    */ import net.minecraft.scoreboard.ScoreboardObjective;
/*    */ import net.minecraft.scoreboard.ServerScoreboard;
/*    */ import net.minecraft.util.context.ContextParameter;
/*    */ 
/*    */ public final class ScoreLootNumberProvider extends Record implements LootNumberProvider {
/*    */   static {
/* 19 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)LootScoreProviderTypes.CODEC.fieldOf("target").forGetter(ScoreLootNumberProvider::target), (App)Codec.STRING.fieldOf("score").forGetter(ScoreLootNumberProvider::score), (App)Codec.FLOAT.fieldOf("scale").orElse(Float.valueOf(1.0F)).forGetter(ScoreLootNumberProvider::scale)).apply((Applicative)instance, ScoreLootNumberProvider::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final LootScoreProvider target;
/*    */   private final String score;
/*    */   private final float scale;
/*    */   public static final MapCodec<ScoreLootNumberProvider> CODEC;
/*    */   
/*    */   public LootNumberProviderType getType() {
/* 29 */     return LootNumberProviderTypes.SCORE;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 34 */     return this.target.getRequiredParameters();
/*    */   }
/*    */   
/*    */   public static ScoreLootNumberProvider create(LootContext.EntityTarget target, String score) {
/* 38 */     return create(target, score, 1.0F);
/*    */   }
/*    */   
/*    */   public static ScoreLootNumberProvider create(LootContext.EntityTarget target, String score, float scale) {
/* 42 */     return new ScoreLootNumberProvider(ContextLootScoreProvider.create(target), score, scale);
/*    */   }
/*    */ 
/*    */   
/*    */   public float nextFloat(LootContext context) {
/* 47 */     ScoreHolder scoreHolder = this.target.getScoreHolder(context);
/* 48 */     if (scoreHolder == null) {
/* 49 */       return 0.0F;
/*    */     }
/* 51 */     ServerScoreboard serverScoreboard = context.getWorld().getScoreboard();
/* 52 */     ScoreboardObjective scoreboardObjective = serverScoreboard.getNullableObjective(this.score);
/* 53 */     if (scoreboardObjective == null) {
/* 54 */       return 0.0F;
/*    */     }
/* 56 */     ReadableScoreboardScore readableScoreboardScore = serverScoreboard.getScore(scoreHolder, scoreboardObjective);
/* 57 */     return (readableScoreboardScore == null) ? 0.0F : (readableScoreboardScore.getScore() * this.scale);
/*    */   }
/*    */   
/*    */   public ScoreLootNumberProvider(LootScoreProvider target, String score, float scale) {
/*    */     this.target = target;
/*    */     this.score = score;
/*    */     this.scale = scale;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/provider/number/ScoreLootNumberProvider;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/provider/number/ScoreLootNumberProvider;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/provider/number/ScoreLootNumberProvider;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/provider/number/ScoreLootNumberProvider;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/provider/number/ScoreLootNumberProvider;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/provider/number/ScoreLootNumberProvider;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public LootScoreProvider target() {
/*    */     return this.target;
/*    */   }
/*    */   
/*    */   public String score() {
/*    */     return this.score;
/*    */   }
/*    */   
/*    */   public float scale() {
/*    */     return this.scale;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\provider\number\ScoreLootNumberProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */