/*     */ package net.minecraft.scoreboard;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMaps;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.EnumMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.scoreboard.number.NumberFormat;
/*     */ import net.minecraft.text.Text;
/*     */ import org.apache.commons.lang3.mutable.MutableBoolean;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class Scoreboard
/*     */ {
/*     */   public static final String field_47542 = "#";
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final Object2ObjectMap<String, ScoreboardObjective> objectives = (Object2ObjectMap<String, ScoreboardObjective>)new Object2ObjectOpenHashMap(16, 0.5F);
/*     */   private final Reference2ObjectMap<ScoreboardCriterion, List<ScoreboardObjective>> objectivesByCriterion = (Reference2ObjectMap<ScoreboardCriterion, List<ScoreboardObjective>>)new Reference2ObjectOpenHashMap();
/*     */   
/*     */   @Nullable
/*     */   public ScoreboardObjective getNullableObjective(@Nullable String name) {
/*  41 */     return (ScoreboardObjective)this.objectives.get(name);
/*     */   }
/*     */ 
/*     */   
/*     */   private final Map<String, Scores> scores = (Map<String, Scores>)new Object2ObjectOpenHashMap(16, 0.5F);
/*     */   
/*     */   private final Map<ScoreboardDisplaySlot, ScoreboardObjective> objectiveSlots = new EnumMap<>(ScoreboardDisplaySlot.class);
/*     */   private final Object2ObjectMap<String, Team> teams = (Object2ObjectMap<String, Team>)new Object2ObjectOpenHashMap();
/*     */   private final Object2ObjectMap<String, Team> teamsByScoreHolder = (Object2ObjectMap<String, Team>)new Object2ObjectOpenHashMap();
/*     */   
/*     */   public ScoreboardObjective addObjective(String name, ScoreboardCriterion criterion, Text displayName, ScoreboardCriterion.RenderType renderType, boolean displayAutoUpdate, @Nullable NumberFormat numberFormat) {
/*  52 */     if (this.objectives.containsKey(name)) {
/*  53 */       throw new IllegalArgumentException("An objective with the name '" + name + "' already exists!");
/*     */     }
/*  55 */     ScoreboardObjective scoreboardObjective = new ScoreboardObjective(this, name, criterion, displayName, renderType, displayAutoUpdate, numberFormat);
/*  56 */     ((List<ScoreboardObjective>)this.objectivesByCriterion.computeIfAbsent(criterion, criterion2 -> Lists.newArrayList())).add(scoreboardObjective);
/*  57 */     this.objectives.put(name, scoreboardObjective);
/*  58 */     updateObjective(scoreboardObjective);
/*  59 */     return scoreboardObjective;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void forEachScore(ScoreboardCriterion criterion, ScoreHolder scoreHolder, Consumer<ScoreAccess> action) {
/*  66 */     ((List)this.objectivesByCriterion.getOrDefault(criterion, Collections.emptyList())).forEach(objective -> consumer.accept(getOrCreateScore(scoreHolder, objective, true)));
/*     */   }
/*     */   
/*     */   private Scores getScores(String scoreHolderName) {
/*  70 */     return this.scores.computeIfAbsent(scoreHolderName, name -> new Scores());
/*     */   }
/*     */   
/*     */   public ScoreAccess getOrCreateScore(ScoreHolder scoreHolder, ScoreboardObjective objective) {
/*  74 */     return getOrCreateScore(scoreHolder, objective, false);
/*     */   }
/*     */   
/*     */   public ScoreAccess getOrCreateScore(ScoreHolder scoreHolder, ScoreboardObjective objective, boolean forceWritable) {
/*  78 */     boolean bl = (forceWritable || !objective.getCriterion().isReadOnly());
/*  79 */     Scores scores = getScores(scoreHolder.getNameForScoreboard());
/*  80 */     MutableBoolean mutableBoolean = new MutableBoolean();
/*  81 */     ScoreboardScore scoreboardScore = scores.getOrCreate(objective, score -> mutableBoolean.setTrue());
/*  82 */     return new ScoreAccess(this, scoreboardScore, bl, mutableBoolean, objective, scoreHolder)
/*     */       {
/*     */         public int getScore() {
/*  85 */           return this.field_47543.getScore();
/*     */         }
/*     */ 
/*     */         
/*     */         public void setScore(int score) {
/*  90 */           if (!this.field_47544) {
/*  91 */             throw new IllegalStateException("Cannot modify read-only score");
/*     */           }
/*  93 */           boolean bl = this.field_47545.isTrue();
/*  94 */           if (this.field_47546.shouldDisplayAutoUpdate()) {
/*  95 */             Text text = this.field_47547.getDisplayName();
/*  96 */             if (text != null && !text.equals(this.field_47543.getDisplayText())) {
/*  97 */               this.field_47543.setDisplayText(text);
/*  98 */               bl = true;
/*     */             } 
/*     */           } 
/*     */           
/* 102 */           if (score != this.field_47543.getScore()) {
/* 103 */             this.field_47543.setScore(score);
/* 104 */             bl = true;
/*     */           } 
/*     */           
/* 107 */           if (bl) {
/* 108 */             update();
/*     */           }
/*     */         }
/*     */ 
/*     */ 
/*     */         
/*     */         @Nullable
/*     */         public Text getDisplayText() {
/* 116 */           return this.field_47543.getDisplayText();
/*     */         }
/*     */ 
/*     */         
/*     */         public void setDisplayText(@Nullable Text text) {
/* 121 */           if (this.field_47545.isTrue() || !Objects.equals(text, this.field_47543.getDisplayText())) {
/* 122 */             this.field_47543.setDisplayText(text);
/* 123 */             update();
/*     */           } 
/*     */         }
/*     */ 
/*     */         
/*     */         public void setNumberFormat(@Nullable NumberFormat numberFormat) {
/* 129 */           this.field_47543.setNumberFormat(numberFormat);
/* 130 */           update();
/*     */         }
/*     */ 
/*     */         
/*     */         public boolean isLocked() {
/* 135 */           return this.field_47543.isLocked();
/*     */         }
/*     */ 
/*     */         
/*     */         public void unlock() {
/* 140 */           setLocked(false);
/*     */         }
/*     */ 
/*     */         
/*     */         public void lock() {
/* 145 */           setLocked(true);
/*     */         }
/*     */         
/*     */         private void setLocked(boolean locked) {
/* 149 */           this.field_47543.setLocked(locked);
/* 150 */           if (this.field_47545.isTrue()) {
/* 151 */             update();
/*     */           }
/*     */           
/* 154 */           this.field_47548.resetScore(this.field_47547, this.field_47546);
/*     */         }
/*     */         
/*     */         private void update() {
/* 158 */           this.field_47548.updateScore(this.field_47547, this.field_47546, this.field_47543);
/* 159 */           this.field_47545.setFalse();
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ReadableScoreboardScore getScore(ScoreHolder scoreHolder, ScoreboardObjective objective) {
/* 166 */     Scores scores = this.scores.get(scoreHolder.getNameForScoreboard());
/* 167 */     return (scores != null) ? scores.get(objective) : null;
/*     */   }
/*     */   
/*     */   public Collection<ScoreboardEntry> getScoreboardEntries(ScoreboardObjective objective) {
/* 171 */     List<ScoreboardEntry> list = new ArrayList<>();
/* 172 */     this.scores.forEach((scoreHolderName, scores) -> {
/*     */           ScoreboardScore scoreboardScore = scores.get(scoreboardObjective);
/*     */           if (scoreboardScore != null) {
/*     */             list.add(new ScoreboardEntry(scoreHolderName, scoreboardScore.getScore(), scoreboardScore.getDisplayText(), scoreboardScore.getNumberFormat()));
/*     */           }
/*     */         });
/* 178 */     return list;
/*     */   }
/*     */   
/*     */   public Collection<ScoreboardObjective> getObjectives() {
/* 182 */     return (Collection<ScoreboardObjective>)this.objectives.values();
/*     */   }
/*     */   
/*     */   public Collection<String> getObjectiveNames() {
/* 186 */     return (Collection<String>)this.objectives.keySet();
/*     */   }
/*     */   
/*     */   public Collection<ScoreHolder> getKnownScoreHolders() {
/* 190 */     return this.scores.keySet().stream().map(ScoreHolder::fromName).toList();
/*     */   }
/*     */   
/*     */   public void removeScores(ScoreHolder scoreHolder) {
/* 194 */     Scores scores = this.scores.remove(scoreHolder.getNameForScoreboard());
/* 195 */     if (scores != null) {
/* 196 */       onScoreHolderRemoved(scoreHolder);
/*     */     }
/*     */   }
/*     */   
/*     */   public void removeScore(ScoreHolder scoreHolder, ScoreboardObjective objective) {
/* 201 */     Scores scores = this.scores.get(scoreHolder.getNameForScoreboard());
/* 202 */     if (scores != null) {
/* 203 */       boolean bl = scores.remove(objective);
/* 204 */       if (!scores.hasScores()) {
/* 205 */         Scores scores2 = this.scores.remove(scoreHolder.getNameForScoreboard());
/* 206 */         if (scores2 != null) {
/* 207 */           onScoreHolderRemoved(scoreHolder);
/*     */         }
/* 209 */       } else if (bl) {
/* 210 */         onScoreRemoved(scoreHolder, objective);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public Object2IntMap<ScoreboardObjective> getScoreHolderObjectives(ScoreHolder scoreHolder) {
/* 216 */     Scores scores = this.scores.get(scoreHolder.getNameForScoreboard());
/* 217 */     return (scores != null) ? scores.getScoresAsIntMap() : Object2IntMaps.emptyMap();
/*     */   }
/*     */   
/*     */   public void removeObjective(ScoreboardObjective objective) {
/* 221 */     this.objectives.remove(objective.getName());
/*     */     
/* 223 */     for (ScoreboardDisplaySlot scoreboardDisplaySlot : ScoreboardDisplaySlot.values()) {
/* 224 */       if (getObjectiveForSlot(scoreboardDisplaySlot) == objective) {
/* 225 */         setObjectiveSlot(scoreboardDisplaySlot, null);
/*     */       }
/*     */     } 
/*     */     
/* 229 */     List<ScoreboardObjective> list = (List<ScoreboardObjective>)this.objectivesByCriterion.get(objective.getCriterion());
/* 230 */     if (list != null) {
/* 231 */       list.remove(objective);
/*     */     }
/*     */     
/* 234 */     for (Scores scores : this.scores.values()) {
/* 235 */       scores.remove(objective);
/*     */     }
/*     */     
/* 238 */     updateRemovedObjective(objective);
/*     */   }
/*     */   
/*     */   public void setObjectiveSlot(ScoreboardDisplaySlot slot, @Nullable ScoreboardObjective objective) {
/* 242 */     this.objectiveSlots.put(slot, objective);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ScoreboardObjective getObjectiveForSlot(ScoreboardDisplaySlot slot) {
/* 247 */     return this.objectiveSlots.get(slot);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Team getTeam(String name) {
/* 252 */     return (Team)this.teams.get(name);
/*     */   }
/*     */   
/*     */   public Team addTeam(String name) {
/* 256 */     Team team = getTeam(name);
/* 257 */     if (team != null) {
/* 258 */       LOGGER.warn("Requested creation of existing team '{}'", name);
/* 259 */       return team;
/*     */     } 
/* 261 */     team = new Team(this, name);
/* 262 */     this.teams.put(name, team);
/* 263 */     updateScoreboardTeamAndPlayers(team);
/* 264 */     return team;
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeTeam(Team team) {
/* 269 */     this.teams.remove(team.getName());
/*     */     
/* 271 */     for (String string : team.getPlayerList()) {
/* 272 */       this.teamsByScoreHolder.remove(string);
/*     */     }
/*     */     
/* 275 */     updateRemovedTeam(team);
/*     */   }
/*     */   
/*     */   public boolean addScoreHolderToTeam(String scoreHolderName, Team team) {
/* 279 */     if (getScoreHolderTeam(scoreHolderName) != null) {
/* 280 */       clearTeam(scoreHolderName);
/*     */     }
/*     */     
/* 283 */     this.teamsByScoreHolder.put(scoreHolderName, team);
/* 284 */     return team.getPlayerList().add(scoreHolderName);
/*     */   }
/*     */   
/*     */   public boolean clearTeam(String scoreHolderName) {
/* 288 */     Team team = getScoreHolderTeam(scoreHolderName);
/* 289 */     if (team != null) {
/* 290 */       removeScoreHolderFromTeam(scoreHolderName, team);
/* 291 */       return true;
/*     */     } 
/* 293 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeScoreHolderFromTeam(String scoreHolderName, Team team) {
/* 298 */     if (getScoreHolderTeam(scoreHolderName) != team) {
/* 299 */       throw new IllegalStateException("Player is either on another team or not on any team. Cannot remove from team '" + team.getName() + "'.");
/*     */     }
/* 301 */     this.teamsByScoreHolder.remove(scoreHolderName);
/* 302 */     team.getPlayerList().remove(scoreHolderName);
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<String> getTeamNames() {
/* 307 */     return (Collection<String>)this.teams.keySet();
/*     */   }
/*     */   
/*     */   public Collection<Team> getTeams() {
/* 311 */     return (Collection<Team>)this.teams.values();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Team getScoreHolderTeam(String scoreHolderName) {
/* 316 */     return (Team)this.teamsByScoreHolder.get(scoreHolderName);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateObjective(ScoreboardObjective objective) {}
/*     */ 
/*     */   
/*     */   public void updateExistingObjective(ScoreboardObjective objective) {}
/*     */ 
/*     */   
/*     */   public void updateRemovedObjective(ScoreboardObjective objective) {}
/*     */ 
/*     */   
/*     */   protected void updateScore(ScoreHolder scoreHolder, ScoreboardObjective objective, ScoreboardScore score) {}
/*     */ 
/*     */   
/*     */   protected void resetScore(ScoreHolder scoreHolder, ScoreboardObjective objective) {}
/*     */ 
/*     */   
/*     */   public void onScoreHolderRemoved(ScoreHolder scoreHolder) {}
/*     */ 
/*     */   
/*     */   public void onScoreRemoved(ScoreHolder scoreHolder, ScoreboardObjective objective) {}
/*     */ 
/*     */   
/*     */   public void updateScoreboardTeamAndPlayers(Team team) {}
/*     */ 
/*     */   
/*     */   public void updateScoreboardTeam(Team team) {}
/*     */ 
/*     */   
/*     */   public void updateRemovedTeam(Team team) {}
/*     */   
/*     */   public void clearDeadEntity(Entity entity) {
/* 350 */     if (entity instanceof net.minecraft.entity.player.PlayerEntity || entity.isAlive())
/* 351 */       return;  removeScores((ScoreHolder)entity);
/* 352 */     clearTeam(entity.getNameForScoreboard());
/*     */   }
/*     */ 
/*     */   
/*     */   protected List<PackedEntry> pack() {
/* 357 */     return this.scores.entrySet().stream()
/*     */ 
/*     */       
/* 360 */       .flatMap(entry -> {
/*     */           String string = (String)entry.getKey();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           return ((Scores)entry.getValue()).getScores().entrySet().stream().map(());
/* 370 */         }).toList();
/*     */   }
/*     */   
/*     */   protected void addEntry(PackedEntry packedEntry) {
/* 374 */     ScoreboardObjective scoreboardObjective = getNullableObjective(packedEntry.objective);
/* 375 */     if (scoreboardObjective == null) {
/* 376 */       LOGGER.error("Unknown objective {} for name {}, ignoring", packedEntry.objective, packedEntry.owner); return;
/*     */     } 
/* 378 */     getScores(packedEntry.owner).put(scoreboardObjective, packedEntry.score);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addTeam(Team.Packed packedTeam) {
/* 383 */     Team team = addTeam(packedTeam.name());
/* 384 */     Objects.requireNonNull(team); packedTeam.displayName().ifPresent(team::setDisplayName);
/* 385 */     Objects.requireNonNull(team); packedTeam.color().ifPresent(team::setColor);
/* 386 */     team.setFriendlyFireAllowed(packedTeam.allowFriendlyFire());
/* 387 */     team.setShowFriendlyInvisibles(packedTeam.seeFriendlyInvisibles());
/* 388 */     team.setPrefix(packedTeam.memberNamePrefix());
/* 389 */     team.setSuffix(packedTeam.memberNameSuffix());
/* 390 */     team.setNameTagVisibilityRule(packedTeam.nameTagVisibility());
/* 391 */     team.setDeathMessageVisibilityRule(packedTeam.deathMessageVisibility());
/* 392 */     team.setCollisionRule(packedTeam.collisionRule());
/*     */     
/* 394 */     for (String string : packedTeam.players()) {
/* 395 */       addScoreHolderToTeam(string, team);
/*     */     }
/*     */   }
/*     */   
/*     */   protected void addObjective(ScoreboardObjective.Packed packedObjective) {
/* 400 */     addObjective(packedObjective.name(), packedObjective.criteria(), packedObjective.displayName(), packedObjective.renderType(), packedObjective.displayAutoUpdate(), packedObjective.numberFormat().orElse(null));
/*     */   }
/*     */ 
/*     */   
/*     */   public static final class PackedEntry
/*     */     extends Record
/*     */   {
/*     */     final String owner;
/*     */     
/*     */     final String objective;
/*     */     
/*     */     static {
/* 412 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("Name").forGetter(PackedEntry::owner), (App)Codec.STRING.fieldOf("Objective").forGetter(PackedEntry::objective), (App)ScoreboardScore.CODEC.forGetter(PackedEntry::score)).apply((Applicative)instance, PackedEntry::new));
/*     */     }
/*     */     
/*     */     final ScoreboardScore score;
/*     */     public static final Codec<PackedEntry> CODEC;
/*     */     
/*     */     public PackedEntry(String string, String string2, ScoreboardScore scoreboardScore) {
/*     */       this.owner = string;
/*     */       this.objective = string2;
/*     */       this.score = scoreboardScore;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/scoreboard/Scoreboard$PackedEntry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/scoreboard/Scoreboard$PackedEntry;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/scoreboard/Scoreboard$PackedEntry;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/scoreboard/Scoreboard$PackedEntry;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/scoreboard/Scoreboard$PackedEntry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/scoreboard/Scoreboard$PackedEntry;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public String owner() {
/*     */       return this.owner;
/*     */     }
/*     */     
/*     */     public String objective() {
/*     */       return this.objective;
/*     */     }
/*     */     
/*     */     public ScoreboardScore score() {
/*     */       return this.score;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\Scoreboard.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */