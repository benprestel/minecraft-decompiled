/*    */ package net.minecraft.loot.condition;
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Map;
/*    */ import java.util.Set;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.operator.BoundedIntUnaryOperator;
/*    */ import net.minecraft.scoreboard.ReadableScoreboardScore;
/*    */ import net.minecraft.scoreboard.Scoreboard;
/*    */ import net.minecraft.scoreboard.ScoreboardObjective;
/*    */ import net.minecraft.scoreboard.ServerScoreboard;
/*    */ import net.minecraft.util.context.ContextParameter;
/*    */ 
/*    */ public final class EntityScoresLootCondition extends Record implements LootCondition {
/*    */   static {
/* 22 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.unboundedMap((Codec)Codec.STRING, BoundedIntUnaryOperator.CODEC).fieldOf("scores").forGetter(EntityScoresLootCondition::scores), (App)LootContext.EntityTarget.CODEC.fieldOf("entity").forGetter(EntityScoresLootCondition::entity)).apply((Applicative)instance, EntityScoresLootCondition::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final Map<String, BoundedIntUnaryOperator> scores;
/*    */   private final LootContext.EntityTarget entity;
/*    */   public static final MapCodec<EntityScoresLootCondition> CODEC;
/*    */   
/*    */   public LootConditionType getType() {
/* 31 */     return LootConditionTypes.ENTITY_SCORES;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 37 */     return (Set<ContextParameter<?>>)Stream.concat(Stream.of(this.entity.getParameter()), this.scores.values().stream().flatMap(operator -> operator.getRequiredParameters().stream())).collect(ImmutableSet.toImmutableSet());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean test(LootContext lootContext) {
/* 43 */     Entity entity = (Entity)lootContext.get(this.entity.getParameter());
/* 44 */     if (entity == null) {
/* 45 */       return false;
/*    */     }
/* 47 */     ServerScoreboard serverScoreboard = lootContext.getWorld().getScoreboard();
/*    */     
/* 49 */     for (Map.Entry<String, BoundedIntUnaryOperator> entry : this.scores.entrySet()) {
/* 50 */       if (!entityScoreIsInRange(lootContext, entity, (Scoreboard)serverScoreboard, entry.getKey(), entry.getValue())) {
/* 51 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 55 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean entityScoreIsInRange(LootContext context, Entity entity, Scoreboard scoreboard, String objectiveName, BoundedIntUnaryOperator range) {
/* 60 */     ScoreboardObjective scoreboardObjective = scoreboard.getNullableObjective(objectiveName);
/* 61 */     if (scoreboardObjective == null) {
/* 62 */       return false;
/*    */     }
/* 64 */     ReadableScoreboardScore readableScoreboardScore = scoreboard.getScore((ScoreHolder)entity, scoreboardObjective);
/* 65 */     return (readableScoreboardScore == null) ? false : range.test(context, readableScoreboardScore.getScore());
/*    */   }
/*    */ 
/*    */   
/*    */   public static class Builder
/*    */     implements LootCondition.Builder
/*    */   {
/*    */     private final ImmutableMap.Builder<String, BoundedIntUnaryOperator> scores;
/*    */     
/*    */     private final LootContext.EntityTarget target;
/*    */ 
/*    */     
/*    */     public Builder(LootContext.EntityTarget target) {
/* 78 */       this.scores = ImmutableMap.builder(); this.target = target;
/*    */     }
/*    */     
/*    */     public Builder score(String name, BoundedIntUnaryOperator value) {
/* 82 */       this.scores.put(name, value);
/* 83 */       return this;
/*    */     }
/*    */     
/*    */     public LootCondition build()
/*    */     {
/* 88 */       return new EntityScoresLootCondition((Map<String, BoundedIntUnaryOperator>)this.scores.build(), this.target); } } public static Builder create(LootContext.EntityTarget target) { return new Builder(target); }
/*    */ 
/*    */   
/*    */   public EntityScoresLootCondition(Map<String, BoundedIntUnaryOperator> scores, LootContext.EntityTarget target) {
/*    */     this.scores = scores;
/*    */     this.entity = target;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/condition/EntityScoresLootCondition;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/EntityScoresLootCondition;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/condition/EntityScoresLootCondition;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/EntityScoresLootCondition;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/condition/EntityScoresLootCondition;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/condition/EntityScoresLootCondition;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Map<String, BoundedIntUnaryOperator> scores() {
/*    */     return this.scores;
/*    */   }
/*    */   
/*    */   public LootContext.EntityTarget entity() {
/*    */     return this.entity;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\EntityScoresLootCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */