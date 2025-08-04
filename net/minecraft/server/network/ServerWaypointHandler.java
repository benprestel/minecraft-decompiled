/*     */ package net.minecraft.server.network;
/*     */ 
/*     */ import com.google.common.collect.HashBasedTable;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.google.common.collect.Table;
/*     */ import com.google.common.collect.Tables;
/*     */ import com.google.common.collect.UnmodifiableIterator;
/*     */ import java.util.HashSet;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.waypoint.ServerWaypoint;
/*     */ import net.minecraft.world.waypoint.Waypoint;
/*     */ import net.minecraft.world.waypoint.WaypointHandler;
/*     */ 
/*     */ public class ServerWaypointHandler implements WaypointHandler<ServerWaypoint> {
/*     */   private final Set<ServerWaypoint> waypoints = new HashSet<>();
/*     */   private final Set<ServerPlayerEntity> players = new HashSet<>();
/*     */   private final Table<ServerPlayerEntity, ServerWaypoint, ServerWaypoint.WaypointTracker> trackers = (Table<ServerPlayerEntity, ServerWaypoint, ServerWaypoint.WaypointTracker>)HashBasedTable.create();
/*     */   
/*     */   public void onTrack(ServerWaypoint serverWaypoint) {
/*  23 */     this.waypoints.add(serverWaypoint);
/*     */     
/*  25 */     for (ServerPlayerEntity serverPlayerEntity : this.players) {
/*  26 */       refreshTracking(serverPlayerEntity, serverWaypoint);
/*     */     }
/*     */   }
/*     */   
/*     */   public void onUpdate(ServerWaypoint serverWaypoint) {
/*  31 */     if (!this.waypoints.contains(serverWaypoint))
/*  32 */       return;  Map<ServerPlayerEntity, ServerWaypoint.WaypointTracker> map = Tables.transpose(this.trackers).row(serverWaypoint);
/*  33 */     Sets.SetView<ServerPlayerEntity> setView = Sets.difference(this.players, map.keySet());
/*     */     UnmodifiableIterator<Map.Entry<ServerPlayerEntity, ServerWaypoint.WaypointTracker>> unmodifiableIterator;
/*  35 */     for (unmodifiableIterator = ImmutableSet.copyOf(map.entrySet()).iterator(); unmodifiableIterator.hasNext(); ) { Map.Entry<ServerPlayerEntity, ServerWaypoint.WaypointTracker> entry = unmodifiableIterator.next();
/*  36 */       refreshTracking(entry.getKey(), serverWaypoint, entry.getValue()); }
/*     */ 
/*     */     
/*  39 */     for (unmodifiableIterator = setView.iterator(); unmodifiableIterator.hasNext(); ) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)unmodifiableIterator.next();
/*  40 */       refreshTracking(serverPlayerEntity, serverWaypoint); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void onUntrack(ServerWaypoint serverWaypoint) {
/*  46 */     this.trackers.column(serverWaypoint).forEach((player, tracker) -> tracker.untrack());
/*  47 */     Tables.transpose(this.trackers).row(serverWaypoint).clear();
/*  48 */     this.waypoints.remove(serverWaypoint);
/*     */   }
/*     */   
/*     */   public void addPlayer(ServerPlayerEntity player) {
/*  52 */     this.players.add(player);
/*     */     
/*  54 */     for (ServerWaypoint serverWaypoint : this.waypoints) {
/*  55 */       refreshTracking(player, serverWaypoint);
/*     */     }
/*     */     
/*  58 */     if (player.hasWaypoint()) {
/*  59 */       onTrack((ServerWaypoint)player);
/*     */     }
/*     */   }
/*     */   
/*     */   public void updatePlayerPos(ServerPlayerEntity player) {
/*  64 */     Map<ServerWaypoint, ServerWaypoint.WaypointTracker> map = this.trackers.row(player);
/*  65 */     Sets.SetView<ServerWaypoint> setView = Sets.difference(this.waypoints, map.keySet());
/*     */     UnmodifiableIterator<Map.Entry<ServerWaypoint, ServerWaypoint.WaypointTracker>> unmodifiableIterator;
/*  67 */     for (unmodifiableIterator = ImmutableSet.copyOf(map.entrySet()).iterator(); unmodifiableIterator.hasNext(); ) { Map.Entry<ServerWaypoint, ServerWaypoint.WaypointTracker> entry = unmodifiableIterator.next();
/*  68 */       refreshTracking(player, entry.getKey(), entry.getValue()); }
/*     */ 
/*     */     
/*  71 */     for (unmodifiableIterator = setView.iterator(); unmodifiableIterator.hasNext(); ) { ServerWaypoint serverWaypoint = (ServerWaypoint)unmodifiableIterator.next();
/*  72 */       refreshTracking(player, serverWaypoint); }
/*     */   
/*     */   }
/*     */   
/*     */   public void removePlayer(ServerPlayerEntity player) {
/*  77 */     this.trackers.row(player).values().removeIf(tracker -> {
/*     */           tracker.untrack();
/*     */           return true;
/*     */         });
/*  81 */     onUntrack((ServerWaypoint)player);
/*  82 */     this.players.remove(player);
/*     */   }
/*     */   
/*     */   public void clear() {
/*  86 */     this.trackers.values().forEach(ServerWaypoint.WaypointTracker::untrack);
/*  87 */     this.trackers.clear();
/*     */   }
/*     */   
/*     */   public void refreshTracking(ServerWaypoint waypoint) {
/*  91 */     for (ServerPlayerEntity serverPlayerEntity : this.players) {
/*  92 */       refreshTracking(serverPlayerEntity, waypoint);
/*     */     }
/*     */   }
/*     */   
/*     */   public Set<ServerWaypoint> getWaypoints() {
/*  97 */     return this.waypoints;
/*     */   }
/*     */   
/*     */   private static boolean isLocatorBarEnabled(ServerPlayerEntity player) {
/* 101 */     return player.getWorld().getServer().getGameRules().getBoolean(GameRules.LOCATOR_BAR);
/*     */   }
/*     */   
/*     */   private void refreshTracking(ServerPlayerEntity player, ServerWaypoint waypoint) {
/* 105 */     if (player == waypoint)
/* 106 */       return;  if (!isLocatorBarEnabled(player))
/* 107 */       return;  waypoint.createTracker(player).ifPresentOrElse(tracker -> {
/*     */           this.trackers.put(serverPlayerEntity, serverWaypoint, tracker);
/*     */           tracker.track();
/*     */         }() -> {
/*     */           ServerWaypoint.WaypointTracker waypointTracker = (ServerWaypoint.WaypointTracker)this.trackers.remove(serverPlayerEntity, serverWaypoint);
/*     */           if (waypointTracker != null) {
/*     */             waypointTracker.untrack();
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void refreshTracking(ServerPlayerEntity player, ServerWaypoint waypoint, ServerWaypoint.WaypointTracker tracker) {
/* 121 */     if (player == waypoint)
/* 122 */       return;  if (!isLocatorBarEnabled(player))
/* 123 */       return;  if (!tracker.isInvalid()) {
/* 124 */       tracker.update(); return;
/*     */     } 
/* 126 */     waypoint.createTracker(player).ifPresentOrElse(newTracker -> {
/*     */           newTracker.track();
/*     */           this.trackers.put(serverPlayerEntity, serverWaypoint, newTracker);
/*     */         }() -> {
/*     */           waypointTracker.untrack();
/*     */           this.trackers.remove(serverPlayerEntity, serverWaypoint);
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\ServerWaypointHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */