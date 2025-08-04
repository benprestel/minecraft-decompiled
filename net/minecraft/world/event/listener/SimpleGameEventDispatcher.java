/*     */ package net.minecraft.world.event.listener;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Sets;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SimpleGameEventDispatcher
/*     */   implements GameEventDispatcher
/*     */ {
/*     */   private final List<GameEventListener> listeners;
/*     */   private final Set<GameEventListener> toRemove;
/*     */   private final List<GameEventListener> toAdd;
/*     */   private boolean dispatching;
/*     */   private final ServerWorld world;
/*     */   private final int ySectionCoord;
/*     */   private final DisposalCallback disposalCallback;
/*     */   
/*     */   public SimpleGameEventDispatcher(ServerWorld world, int ySectionCoord, DisposalCallback disposalCallback) {
/*  33 */     this.listeners = Lists.newArrayList(); this.toRemove = Sets.newHashSet(); this.toAdd = Lists.newArrayList(); this.world = world;
/*  34 */     this.ySectionCoord = ySectionCoord;
/*  35 */     this.disposalCallback = disposalCallback;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/*  40 */     return this.listeners.isEmpty();
/*     */   }
/*     */ 
/*     */   
/*     */   public void addListener(GameEventListener listener) {
/*  45 */     if (this.dispatching) {
/*  46 */       this.toAdd.add(listener);
/*     */     } else {
/*  48 */       this.listeners.add(listener);
/*     */     } 
/*     */     
/*  51 */     DebugInfoSender.sendGameEventListener((World)this.world, listener);
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeListener(GameEventListener listener) {
/*  56 */     if (this.dispatching) {
/*  57 */       this.toRemove.add(listener);
/*     */     } else {
/*  59 */       this.listeners.remove(listener);
/*     */     } 
/*     */     
/*  62 */     if (this.listeners.isEmpty()) {
/*  63 */       this.disposalCallback.apply(this.ySectionCoord);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean dispatch(RegistryEntry<GameEvent> event, Vec3d pos, GameEvent.Emitter emitter, GameEventDispatcher.DispatchCallback callback) {
/*  69 */     this.dispatching = true;
/*  70 */     boolean bl = false;
/*     */     
/*     */     try {
/*  73 */       for (Iterator<GameEventListener> iterator = this.listeners.iterator(); iterator.hasNext(); ) {
/*     */ 
/*     */         
/*  76 */         GameEventListener gameEventListener = iterator.next();
/*  77 */         if (this.toRemove.remove(gameEventListener)) {
/*  78 */           iterator.remove(); continue;
/*     */         } 
/*  80 */         Optional<Vec3d> optional = dispatchTo(this.world, pos, gameEventListener);
/*  81 */         if (optional.isPresent()) {
/*  82 */           callback.visit(gameEventListener, optional.get());
/*  83 */           bl = true;
/*     */         } 
/*     */       } 
/*     */     } finally {
/*     */       
/*  88 */       this.dispatching = false;
/*     */     } 
/*     */     
/*  91 */     if (!this.toAdd.isEmpty()) {
/*  92 */       this.listeners.addAll(this.toAdd);
/*  93 */       this.toAdd.clear();
/*     */     } 
/*     */     
/*  96 */     if (!this.toRemove.isEmpty()) {
/*  97 */       this.listeners.removeAll(this.toRemove);
/*  98 */       this.toRemove.clear();
/*     */     } 
/*     */     
/* 101 */     return bl;
/*     */   }
/*     */   
/*     */   private static Optional<Vec3d> dispatchTo(ServerWorld world, Vec3d listenerPos, GameEventListener listener) {
/* 105 */     Optional<Vec3d> optional = listener.getPositionSource().getPos((World)world);
/* 106 */     if (optional.isEmpty()) {
/* 107 */       return Optional.empty();
/*     */     }
/* 109 */     double d = BlockPos.ofFloored((Position)optional.get()).getSquaredDistance((Vec3i)BlockPos.ofFloored((Position)listenerPos));
/* 110 */     int i = listener.getRange() * listener.getRange();
/* 111 */     return (d > i) ? Optional.empty() : optional;
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface DisposalCallback {
/*     */     void apply(int param1Int);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\event\listener\SimpleGameEventDispatcher.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */