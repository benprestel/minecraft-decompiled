/*     */ package net.minecraft.scoreboard;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.datafixer.DataFixTypes;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.ScoreboardDisplayS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ScoreboardObjectiveUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ScoreboardScoreResetS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ScoreboardScoreUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.TeamS2CPacket;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.world.PersistentState;
/*     */ import net.minecraft.world.PersistentStateType;
/*     */ import net.minecraft.world.waypoint.ServerWaypoint;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ServerScoreboard
/*     */   extends Scoreboard {
/*     */   public static final PersistentStateType<ScoreboardState> STATE_TYPE;
/*     */   private final MinecraftServer server;
/*     */   private final Set<ScoreboardObjective> syncableObjectives;
/*     */   private final List<Runnable> updateListeners;
/*     */   
/*     */   public ServerScoreboard(MinecraftServer server) {
/*  34 */     this.syncableObjectives = Sets.newHashSet(); this.updateListeners = Lists.newArrayList(); this.server = server;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updateScore(ScoreHolder scoreHolder, ScoreboardObjective objective, ScoreboardScore score) {
/*  39 */     super.updateScore(scoreHolder, objective, score);
/*  40 */     if (this.syncableObjectives.contains(objective)) {
/*  41 */       this.server.getPlayerManager().sendToAll((Packet)new ScoreboardScoreUpdateS2CPacket(scoreHolder.getNameForScoreboard(), objective.getName(), score.getScore(), Optional.ofNullable(score.getDisplayText()), Optional.ofNullable(score.getNumberFormat())));
/*     */     }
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
/*  54 */     runUpdateListeners();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void resetScore(ScoreHolder scoreHolder, ScoreboardObjective objective) {
/*  59 */     super.resetScore(scoreHolder, objective);
/*  60 */     runUpdateListeners();
/*     */   }
/*     */ 
/*     */   
/*     */   public void onScoreHolderRemoved(ScoreHolder scoreHolder) {
/*  65 */     super.onScoreHolderRemoved(scoreHolder);
/*  66 */     this.server.getPlayerManager().sendToAll((Packet)new ScoreboardScoreResetS2CPacket(scoreHolder.getNameForScoreboard(), null));
/*  67 */     runUpdateListeners();
/*     */   }
/*     */ 
/*     */   
/*     */   public void onScoreRemoved(ScoreHolder scoreHolder, ScoreboardObjective objective) {
/*  72 */     super.onScoreRemoved(scoreHolder, objective);
/*  73 */     if (this.syncableObjectives.contains(objective)) {
/*  74 */       this.server.getPlayerManager().sendToAll((Packet)new ScoreboardScoreResetS2CPacket(scoreHolder.getNameForScoreboard(), objective.getName()));
/*     */     }
/*     */     
/*  77 */     runUpdateListeners();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setObjectiveSlot(ScoreboardDisplaySlot slot, @Nullable ScoreboardObjective objective) {
/*  82 */     ScoreboardObjective scoreboardObjective = getObjectiveForSlot(slot);
/*  83 */     super.setObjectiveSlot(slot, objective);
/*  84 */     if (scoreboardObjective != objective && scoreboardObjective != null) {
/*  85 */       if (countDisplaySlots(scoreboardObjective) > 0) {
/*  86 */         this.server.getPlayerManager().sendToAll((Packet)new ScoreboardDisplayS2CPacket(slot, objective));
/*     */       } else {
/*  88 */         stopSyncing(scoreboardObjective);
/*     */       } 
/*     */     }
/*     */     
/*  92 */     if (objective != null) {
/*  93 */       if (this.syncableObjectives.contains(objective)) {
/*  94 */         this.server.getPlayerManager().sendToAll((Packet)new ScoreboardDisplayS2CPacket(slot, objective));
/*     */       } else {
/*  96 */         startSyncing(objective);
/*     */       } 
/*     */     }
/*     */     
/* 100 */     runUpdateListeners();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean addScoreHolderToTeam(String scoreHolderName, Team team) {
/* 105 */     if (super.addScoreHolderToTeam(scoreHolderName, team)) {
/* 106 */       this.server.getPlayerManager().sendToAll((Packet)TeamS2CPacket.changePlayerTeam(team, scoreHolderName, TeamS2CPacket.Operation.ADD));
/* 107 */       refreshWaypointTrackingFor(scoreHolderName);
/* 108 */       runUpdateListeners();
/* 109 */       return true;
/*     */     } 
/* 111 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeScoreHolderFromTeam(String scoreHolderName, Team team) {
/* 117 */     super.removeScoreHolderFromTeam(scoreHolderName, team);
/* 118 */     this.server.getPlayerManager().sendToAll((Packet)TeamS2CPacket.changePlayerTeam(team, scoreHolderName, TeamS2CPacket.Operation.REMOVE));
/* 119 */     refreshWaypointTrackingFor(scoreHolderName);
/* 120 */     runUpdateListeners();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateObjective(ScoreboardObjective objective) {
/* 125 */     super.updateObjective(objective);
/* 126 */     runUpdateListeners();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateExistingObjective(ScoreboardObjective objective) {
/* 131 */     super.updateExistingObjective(objective);
/* 132 */     if (this.syncableObjectives.contains(objective)) {
/* 133 */       this.server.getPlayerManager().sendToAll((Packet)new ScoreboardObjectiveUpdateS2CPacket(objective, 2));
/*     */     }
/*     */     
/* 136 */     runUpdateListeners();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateRemovedObjective(ScoreboardObjective objective) {
/* 141 */     super.updateRemovedObjective(objective);
/* 142 */     if (this.syncableObjectives.contains(objective)) {
/* 143 */       stopSyncing(objective);
/*     */     }
/*     */     
/* 146 */     runUpdateListeners();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateScoreboardTeamAndPlayers(Team team) {
/* 151 */     super.updateScoreboardTeamAndPlayers(team);
/* 152 */     this.server.getPlayerManager().sendToAll((Packet)TeamS2CPacket.updateTeam(team, true));
/* 153 */     runUpdateListeners();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateScoreboardTeam(Team team) {
/* 158 */     super.updateScoreboardTeam(team);
/* 159 */     this.server.getPlayerManager().sendToAll((Packet)TeamS2CPacket.updateTeam(team, false));
/* 160 */     refreshWaypointTrackingFor(team);
/* 161 */     runUpdateListeners();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateRemovedTeam(Team team) {
/* 166 */     super.updateRemovedTeam(team);
/* 167 */     this.server.getPlayerManager().sendToAll((Packet)TeamS2CPacket.updateRemovedTeam(team));
/* 168 */     refreshWaypointTrackingFor(team);
/* 169 */     runUpdateListeners();
/*     */   }
/*     */   
/*     */   public void addUpdateListener(Runnable listener) {
/* 173 */     this.updateListeners.add(listener);
/*     */   }
/*     */   
/*     */   protected void runUpdateListeners() {
/* 177 */     for (Runnable runnable : this.updateListeners) {
/* 178 */       runnable.run();
/*     */     }
/*     */   }
/*     */   
/*     */   public List<Packet<?>> createChangePackets(ScoreboardObjective objective) {
/* 183 */     List<Packet<?>> list = Lists.newArrayList();
/* 184 */     list.add(new ScoreboardObjectiveUpdateS2CPacket(objective, 0));
/*     */     
/* 186 */     for (ScoreboardDisplaySlot scoreboardDisplaySlot : ScoreboardDisplaySlot.values()) {
/* 187 */       if (getObjectiveForSlot(scoreboardDisplaySlot) == objective) {
/* 188 */         list.add(new ScoreboardDisplayS2CPacket(scoreboardDisplaySlot, objective));
/*     */       }
/*     */     } 
/*     */     
/* 192 */     for (ScoreboardEntry scoreboardEntry : getScoreboardEntries(objective)) {
/* 193 */       list.add(new ScoreboardScoreUpdateS2CPacket(scoreboardEntry.owner(), objective.getName(), scoreboardEntry.value(), Optional.ofNullable(scoreboardEntry.display()), Optional.ofNullable(scoreboardEntry.numberFormatOverride())));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 204 */     return list;
/*     */   }
/*     */   
/*     */   public void startSyncing(ScoreboardObjective objective) {
/* 208 */     List<Packet<?>> list = createChangePackets(objective);
/*     */     
/* 210 */     for (ServerPlayerEntity serverPlayerEntity : this.server.getPlayerManager().getPlayerList()) {
/* 211 */       for (Packet<?> packet : list) {
/* 212 */         serverPlayerEntity.networkHandler.sendPacket(packet);
/*     */       }
/*     */     } 
/*     */     
/* 216 */     this.syncableObjectives.add(objective);
/*     */   }
/*     */   
/*     */   public List<Packet<?>> createRemovePackets(ScoreboardObjective objective) {
/* 220 */     List<Packet<?>> list = Lists.newArrayList();
/* 221 */     list.add(new ScoreboardObjectiveUpdateS2CPacket(objective, 1));
/*     */     
/* 223 */     for (ScoreboardDisplaySlot scoreboardDisplaySlot : ScoreboardDisplaySlot.values()) {
/* 224 */       if (getObjectiveForSlot(scoreboardDisplaySlot) == objective) {
/* 225 */         list.add(new ScoreboardDisplayS2CPacket(scoreboardDisplaySlot, objective));
/*     */       }
/*     */     } 
/*     */     
/* 229 */     return list;
/*     */   }
/*     */   
/*     */   public void stopSyncing(ScoreboardObjective objective) {
/* 233 */     List<Packet<?>> list = createRemovePackets(objective);
/*     */     
/* 235 */     for (ServerPlayerEntity serverPlayerEntity : this.server.getPlayerManager().getPlayerList()) {
/* 236 */       for (Packet<?> packet : list) {
/* 237 */         serverPlayerEntity.networkHandler.sendPacket(packet);
/*     */       }
/*     */     } 
/*     */     
/* 241 */     this.syncableObjectives.remove(objective);
/*     */   }
/*     */   
/*     */   public int countDisplaySlots(ScoreboardObjective objective) {
/* 245 */     int i = 0;
/*     */     
/* 247 */     for (ScoreboardDisplaySlot scoreboardDisplaySlot : ScoreboardDisplaySlot.values()) {
/* 248 */       if (getObjectiveForSlot(scoreboardDisplaySlot) == objective) {
/* 249 */         i++;
/*     */       }
/*     */     } 
/*     */     
/* 253 */     return i;
/*     */   }
/*     */   
/*     */   private ScoreboardState createState() {
/* 257 */     ScoreboardState scoreboardState = new ScoreboardState(this);
/* 258 */     Objects.requireNonNull(scoreboardState); addUpdateListener(scoreboardState::markDirty);
/* 259 */     return scoreboardState;
/*     */   }
/*     */   
/*     */   private ScoreboardState unpackState(ScoreboardState.Packed packedState) {
/* 263 */     ScoreboardState scoreboardState = createState();
/* 264 */     scoreboardState.unpack(packedState);
/* 265 */     return scoreboardState;
/*     */   }
/*     */   
/*     */   private void refreshWaypointTrackingFor(String playerName) {
/* 269 */     ServerPlayerEntity serverPlayerEntity = this.server.getPlayerManager().getPlayer(playerName);
/* 270 */     if (serverPlayerEntity != null) { ServerWorld serverWorld = serverPlayerEntity.getWorld(); if (serverWorld instanceof ServerWorld) { ServerWorld serverWorld1 = serverWorld;
/*     */ 
/*     */         
/* 273 */         serverWorld1.getWaypointHandler().refreshTracking((ServerWaypoint)serverPlayerEntity); }
/*     */        }
/*     */   
/*     */   }
/*     */   
/*     */   private void refreshWaypointTrackingFor(Team team) {
/* 279 */     for (ServerWorld serverWorld : this.server.getWorlds())
/* 280 */       team.getPlayerList().stream()
/*     */         
/* 282 */         .map(playerName -> this.server.getPlayerManager().getPlayer(playerName))
/* 283 */         .filter(Objects::nonNull)
/* 284 */         .forEach(player -> serverWorld.getWaypointHandler().refreshTracking((ServerWaypoint)player)); 
/*     */   }
/*     */   
/*     */   static {
/*     */     STATE_TYPE = new PersistentStateType("scoreboard", context -> context.getWorldOrThrow().getScoreboard().createState(), context -> {
/*     */           ServerScoreboard serverScoreboard = context.getWorldOrThrow().getScoreboard();
/*     */           Objects.requireNonNull(serverScoreboard);
/*     */           return (Function)ScoreboardState.Packed.CODEC.xmap(serverScoreboard::unpackState, ScoreboardState::pack);
/*     */         }DataFixTypes.SAVED_DATA_SCOREBOARD);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\ServerScoreboard.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */