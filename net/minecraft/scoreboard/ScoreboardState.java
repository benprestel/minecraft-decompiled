/*    */ package net.minecraft.scoreboard;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ 
/*    */ public class ScoreboardState extends PersistentState {
/*    */   public static final String SCOREBOARD_KEY = "scoreboard";
/*    */   
/*    */   public ScoreboardState(Scoreboard scoreboard) {
/* 15 */     this.scoreboard = scoreboard;
/*    */   }
/*    */   private final Scoreboard scoreboard;
/*    */   public void unpack(Packed packed) {
/* 19 */     Objects.requireNonNull(this.scoreboard); packed.objectives().forEach(this.scoreboard::addObjective);
/* 20 */     Objects.requireNonNull(this.scoreboard); packed.scores().forEach(this.scoreboard::addEntry);
/* 21 */     packed.displaySlots().forEach((slot, objectiveName) -> {
/*    */           ScoreboardObjective scoreboardObjective = this.scoreboard.getNullableObjective(objectiveName);
/*    */           this.scoreboard.setObjectiveSlot(slot, scoreboardObjective);
/*    */         });
/* 25 */     Objects.requireNonNull(this.scoreboard); packed.teams().forEach(this.scoreboard::addTeam);
/*    */   }
/*    */   
/*    */   public Packed pack() {
/* 29 */     Map<ScoreboardDisplaySlot, String> map = new EnumMap<>(ScoreboardDisplaySlot.class);
/*    */     
/* 31 */     for (ScoreboardDisplaySlot scoreboardDisplaySlot : ScoreboardDisplaySlot.values()) {
/* 32 */       ScoreboardObjective scoreboardObjective = this.scoreboard.getObjectiveForSlot(scoreboardDisplaySlot);
/* 33 */       if (scoreboardObjective != null) {
/* 34 */         map.put(scoreboardDisplaySlot, scoreboardObjective.getName());
/*    */       }
/*    */     } 
/*    */     
/* 38 */     return new Packed(this.scoreboard
/* 39 */         .getObjectives().stream().map(ScoreboardObjective::pack).toList(), this.scoreboard
/* 40 */         .pack(), map, this.scoreboard
/*    */         
/* 42 */         .getTeams().stream().map(Team::pack).toList());
/*    */   }
/*    */   
/*    */   public static final class Packed extends Record { private final List<ScoreboardObjective.Packed> objectives;
/*    */     private final List<Scoreboard.PackedEntry> scores;
/*    */     private final Map<ScoreboardDisplaySlot, String> displaySlots;
/*    */     
/*    */     static {
/* 50 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)ScoreboardObjective.Packed.CODEC.listOf().optionalFieldOf("Objectives", List.of()).forGetter(Packed::objectives), (App)Scoreboard.PackedEntry.CODEC.listOf().optionalFieldOf("PlayerScores", List.of()).forGetter(Packed::scores), (App)Codec.unboundedMap((Codec)ScoreboardDisplaySlot.CODEC, (Codec)Codec.STRING).optionalFieldOf("DisplaySlots", Map.of()).forGetter(Packed::displaySlots), (App)Team.Packed.CODEC.listOf().optionalFieldOf("Teams", List.of()).forGetter(Packed::teams)).apply((Applicative)instance, Packed::new));
/*    */     }
/*    */     
/*    */     private final List<Team.Packed> teams;
/*    */     public static final Codec<Packed> CODEC;
/*    */     
/*    */     public Packed(List<ScoreboardObjective.Packed> list, List<Scoreboard.PackedEntry> list2, Map<ScoreboardDisplaySlot, String> map, List<Team.Packed> list3) {
/*    */       this.objectives = list;
/*    */       this.scores = list2;
/*    */       this.displaySlots = map;
/*    */       this.teams = list3;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/scoreboard/ScoreboardState$Packed;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/scoreboard/ScoreboardState$Packed;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/scoreboard/ScoreboardState$Packed;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/scoreboard/ScoreboardState$Packed;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/scoreboard/ScoreboardState$Packed;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/scoreboard/ScoreboardState$Packed;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public List<ScoreboardObjective.Packed> objectives() {
/*    */       return this.objectives;
/*    */     }
/*    */     
/*    */     public List<Scoreboard.PackedEntry> scores() {
/*    */       return this.scores;
/*    */     }
/*    */     
/*    */     public Map<ScoreboardDisplaySlot, String> displaySlots() {
/*    */       return this.displaySlots;
/*    */     }
/*    */     
/*    */     public List<Team.Packed> teams() {
/*    */       return this.teams;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\ScoreboardState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */