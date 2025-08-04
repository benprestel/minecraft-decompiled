/*     */ package net.minecraft.server.world;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMaps;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.BiPredicate;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.datafixer.DataFixTypes;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.world.PersistentState;
/*     */ import net.minecraft.world.PersistentStateType;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class ChunkTicketManager
/*     */   extends PersistentState {
/*     */   private static final int DEFAULT_TICKETS_MAP_SIZE = 4;
/*  33 */   private static final Logger LOGGER = LogUtils.getLogger(); private static final Codec<Pair<ChunkPos, ChunkTicket>> TICKET_POS_CODEC = Codec.mapPair(ChunkPos.CODEC.fieldOf("chunk_pos"), ChunkTicket.CODEC).codec(); public static final Codec<ChunkTicketManager> CODEC; public static final PersistentStateType<ChunkTicketManager> STATE_TYPE = new PersistentStateType("chunks", ChunkTicketManager::new, CODEC, DataFixTypes.SAVED_DATA_FORCED_CHUNKS); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)TICKET_POS_CODEC.listOf().optionalFieldOf("tickets", List.of()).forGetter(ChunkTicketManager::getTickets)).apply((Applicative)instance, ChunkTicketManager::create)); }
/*     */ 
/*     */ 
/*     */   
/*     */   private final Long2ObjectOpenHashMap<List<ChunkTicket>> tickets;
/*     */   
/*     */   private final Long2ObjectOpenHashMap<List<ChunkTicket>> savedTickets;
/*     */   
/*     */   private LongSet forcedChunks;
/*     */   @Nullable
/*     */   private LevelUpdater loadingLevelUpdater;
/*     */   @Nullable
/*     */   private LevelUpdater simulationLevelUpdater;
/*     */   
/*     */   private ChunkTicketManager(Long2ObjectOpenHashMap<List<ChunkTicket>> tickets, Long2ObjectOpenHashMap<List<ChunkTicket>> savedTickets) {
/*  48 */     this.forcedChunks = (LongSet)new LongOpenHashSet(); this.tickets = tickets;
/*  49 */     this.savedTickets = savedTickets;
/*  50 */     recomputeForcedChunks();
/*     */   }
/*     */   
/*     */   public ChunkTicketManager() {
/*  54 */     this(new Long2ObjectOpenHashMap(4), new Long2ObjectOpenHashMap());
/*     */   }
/*     */   
/*     */   private static ChunkTicketManager create(List<Pair<ChunkPos, ChunkTicket>> tickets) {
/*  58 */     Long2ObjectOpenHashMap<List<ChunkTicket>> long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/*     */     
/*  60 */     for (Pair<ChunkPos, ChunkTicket> pair : tickets) {
/*  61 */       ChunkPos chunkPos = (ChunkPos)pair.getFirst();
/*     */       
/*  63 */       List<ChunkTicket> list = (List<ChunkTicket>)long2ObjectOpenHashMap.computeIfAbsent(chunkPos.toLong(), l -> new ObjectArrayList(4));
/*     */       
/*  65 */       list.add((ChunkTicket)pair.getSecond());
/*     */     } 
/*     */     
/*  68 */     return new ChunkTicketManager(new Long2ObjectOpenHashMap(4), long2ObjectOpenHashMap);
/*     */   }
/*     */   
/*     */   private List<Pair<ChunkPos, ChunkTicket>> getTickets() {
/*  72 */     List<Pair<ChunkPos, ChunkTicket>> list = new ArrayList<>();
/*  73 */     forEachTicket((pos, ticket) -> {
/*     */           if (ticket.getType().persist()) {
/*     */             list.add(new Pair(pos, ticket));
/*     */           }
/*     */         });
/*  78 */     return list;
/*     */   }
/*     */   
/*     */   private void forEachTicket(BiConsumer<ChunkPos, ChunkTicket> ticketConsumer) {
/*  82 */     forEachTicket(ticketConsumer, this.tickets);
/*  83 */     forEachTicket(ticketConsumer, this.savedTickets);
/*     */   }
/*     */   
/*     */   private static void forEachTicket(BiConsumer<ChunkPos, ChunkTicket> ticketConsumer, Long2ObjectOpenHashMap<List<ChunkTicket>> tickets) {
/*  87 */     for (ObjectIterator<Long2ObjectMap.Entry<List<ChunkTicket>>> objectIterator = Long2ObjectMaps.fastIterable((Long2ObjectMap)tickets).iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<List<ChunkTicket>> entry = objectIterator.next();
/*  88 */       ChunkPos chunkPos = new ChunkPos(entry.getLongKey());
/*     */       
/*  90 */       for (ChunkTicket chunkTicket : entry.getValue()) {
/*  91 */         ticketConsumer.accept(chunkPos, chunkTicket);
/*     */       } }
/*     */   
/*     */   }
/*     */   
/*     */   public void promoteToRealTickets() {
/*  97 */     for (ObjectIterator<Long2ObjectMap.Entry<List<ChunkTicket>>> objectIterator = Long2ObjectMaps.fastIterable((Long2ObjectMap)this.savedTickets).iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<List<ChunkTicket>> entry = objectIterator.next();
/*  98 */       for (ChunkTicket chunkTicket : entry.getValue()) {
/*  99 */         addTicket(entry.getLongKey(), chunkTicket);
/*     */       } }
/*     */ 
/*     */     
/* 103 */     this.savedTickets.clear();
/*     */   }
/*     */   
/*     */   public void setLoadingLevelUpdater(@Nullable LevelUpdater loadingLevelUpdater) {
/* 107 */     this.loadingLevelUpdater = loadingLevelUpdater;
/*     */   }
/*     */   
/*     */   public void setSimulationLevelUpdater(@Nullable LevelUpdater simulationLevelUpdater) {
/* 111 */     this.simulationLevelUpdater = simulationLevelUpdater;
/*     */   }
/*     */   
/*     */   public boolean hasTickets() {
/* 115 */     return !this.tickets.isEmpty();
/*     */   }
/*     */   
/*     */   public List<ChunkTicket> getTickets(long pos) {
/* 119 */     return (List<ChunkTicket>)this.tickets.getOrDefault(pos, List.of());
/*     */   }
/*     */   
/*     */   private List<ChunkTicket> getTicketsMutable(long pos) {
/* 123 */     return (List<ChunkTicket>)this.tickets.computeIfAbsent(pos, chunkPos -> new ObjectArrayList(4));
/*     */   }
/*     */   
/*     */   public void addTicket(ChunkTicketType type, ChunkPos pos, int radius) {
/* 127 */     ChunkTicket chunkTicket = new ChunkTicket(type, ChunkLevels.getLevelFromType(ChunkLevelType.FULL) - radius);
/* 128 */     addTicket(pos.toLong(), chunkTicket);
/*     */   }
/*     */   
/*     */   public void addTicket(ChunkTicket ticket, ChunkPos pos) {
/* 132 */     addTicket(pos.toLong(), ticket);
/*     */   }
/*     */   
/*     */   public boolean addTicket(long pos, ChunkTicket ticket) {
/* 136 */     List<ChunkTicket> list = getTicketsMutable(pos);
/*     */     
/* 138 */     for (ChunkTicket chunkTicket : list) {
/* 139 */       if (ticketsEqual(ticket, chunkTicket)) {
/* 140 */         chunkTicket.refreshExpiry();
/* 141 */         markDirty();
/* 142 */         return false;
/*     */       } 
/*     */     } 
/*     */     
/* 146 */     int i = getLevel(list, true);
/* 147 */     int j = getLevel(list, false);
/* 148 */     list.add(ticket);
/* 149 */     if (ticket.getType().isForSimulation() && ticket.getLevel() < i && this.simulationLevelUpdater != null) {
/* 150 */       this.simulationLevelUpdater.update(pos, ticket.getLevel(), true);
/*     */     }
/*     */     
/* 153 */     if (ticket.getType().isForLoading() && ticket.getLevel() < j && this.loadingLevelUpdater != null) {
/* 154 */       this.loadingLevelUpdater.update(pos, ticket.getLevel(), true);
/*     */     }
/*     */     
/* 157 */     if (ticket.getType().equals(ChunkTicketType.FORCED)) {
/* 158 */       this.forcedChunks.add(pos);
/*     */     }
/*     */     
/* 161 */     markDirty();
/* 162 */     return true;
/*     */   }
/*     */   
/*     */   private static boolean ticketsEqual(ChunkTicket a, ChunkTicket b) {
/* 166 */     return (b.getType() == a.getType() && b.getLevel() == a.getLevel());
/*     */   }
/*     */   
/*     */   public int getLevel(long pos, boolean forSimulation) {
/* 170 */     return getLevel(getTickets(pos), forSimulation);
/*     */   }
/*     */   
/*     */   private static int getLevel(List<ChunkTicket> tickets, boolean forSimulation) {
/* 174 */     ChunkTicket chunkTicket = getActiveTicket(tickets, forSimulation);
/* 175 */     return (chunkTicket == null) ? (ChunkLevels.INACCESSIBLE + 1) : chunkTicket.getLevel();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static ChunkTicket getActiveTicket(@Nullable List<ChunkTicket> tickets, boolean forSimulation) {
/* 180 */     if (tickets == null) {
/* 181 */       return null;
/*     */     }
/* 183 */     ChunkTicket chunkTicket = null;
/*     */     
/* 185 */     for (ChunkTicket chunkTicket2 : tickets) {
/* 186 */       if (chunkTicket == null || chunkTicket2.getLevel() < chunkTicket.getLevel()) {
/* 187 */         if (forSimulation && chunkTicket2.getType().isForSimulation()) {
/* 188 */           chunkTicket = chunkTicket2; continue;
/* 189 */         }  if (!forSimulation && chunkTicket2.getType().isForLoading()) {
/* 190 */           chunkTicket = chunkTicket2;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 195 */     return chunkTicket;
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeTicket(ChunkTicketType type, ChunkPos pos, int radius) {
/* 200 */     ChunkTicket chunkTicket = new ChunkTicket(type, ChunkLevels.getLevelFromType(ChunkLevelType.FULL) - radius);
/* 201 */     removeTicket(pos.toLong(), chunkTicket);
/*     */   }
/*     */   
/*     */   public void removeTicket(ChunkTicket ticket, ChunkPos pos) {
/* 205 */     removeTicket(pos.toLong(), ticket);
/*     */   }
/*     */   
/*     */   public boolean removeTicket(long pos, ChunkTicket ticket) {
/* 209 */     List<ChunkTicket> list = (List<ChunkTicket>)this.tickets.get(pos);
/* 210 */     if (list == null) {
/* 211 */       return false;
/*     */     }
/* 213 */     boolean bl = false;
/* 214 */     for (Iterator<ChunkTicket> iterator = list.iterator(); iterator.hasNext(); ) {
/*     */ 
/*     */       
/* 217 */       ChunkTicket chunkTicket = iterator.next();
/* 218 */       if (ticketsEqual(ticket, chunkTicket)) {
/* 219 */         iterator.remove();
/* 220 */         bl = true;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 225 */     if (!bl) {
/* 226 */       return false;
/*     */     }
/* 228 */     if (list.isEmpty()) {
/* 229 */       this.tickets.remove(pos);
/*     */     }
/*     */     
/* 232 */     if (ticket.getType().isForSimulation() && this.simulationLevelUpdater != null) {
/* 233 */       this.simulationLevelUpdater.update(pos, getLevel(list, true), false);
/*     */     }
/*     */     
/* 236 */     if (ticket.getType().isForLoading() && this.loadingLevelUpdater != null) {
/* 237 */       this.loadingLevelUpdater.update(pos, getLevel(list, false), false);
/*     */     }
/*     */     
/* 240 */     if (ticket.getType().equals(ChunkTicketType.FORCED)) {
/* 241 */       recomputeForcedChunks();
/*     */     }
/*     */     
/* 244 */     markDirty();
/* 245 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void recomputeForcedChunks() {
/* 251 */     this.forcedChunks = getAllChunksMatching(ticket -> ticket.getType().equals(ChunkTicketType.FORCED));
/*     */   }
/*     */   
/*     */   public String getDebugString(long pos, boolean forSimulation) {
/* 255 */     List<ChunkTicket> list = getTickets(pos);
/* 256 */     ChunkTicket chunkTicket = getActiveTicket(list, forSimulation);
/* 257 */     return (chunkTicket == null) ? "no_ticket" : chunkTicket.toString();
/*     */   }
/*     */   
/*     */   public void tick(ServerChunkLoadingManager serverChunkLoadingManager) {
/* 261 */     removeTicketsIf((long_, chunkTicket) -> {
/*     */           ChunkHolder chunkHolder = serverChunkLoadingManager.getCurrentChunkHolder(long_.longValue());
/* 263 */           boolean bl = (chunkHolder != null && !chunkHolder.isSavable() && chunkTicket.getType().isForSimulation());
/*     */           
/*     */           if (bl) {
/*     */             return false;
/*     */           }
/*     */           chunkTicket.tick();
/*     */           return chunkTicket.isExpired();
/*     */         }null);
/* 271 */     markDirty();
/*     */   }
/*     */   
/*     */   public void shutdown() {
/* 275 */     removeTicketsIf((long_, chunkTicket) -> (chunkTicket.getType() != ChunkTicketType.UNKNOWN), this.savedTickets);
/*     */   }
/*     */   
/*     */   public void removeTicketsIf(BiPredicate<Long, ChunkTicket> biPredicate, @Nullable Long2ObjectOpenHashMap<List<ChunkTicket>> transferTo) {
/* 279 */     ObjectIterator<Long2ObjectMap.Entry<List<ChunkTicket>>> objectIterator = this.tickets.long2ObjectEntrySet().fastIterator();
/* 280 */     boolean bl = false;
/*     */     
/* 282 */     while (objectIterator.hasNext()) {
/* 283 */       Long2ObjectMap.Entry<List<ChunkTicket>> entry = (Long2ObjectMap.Entry<List<ChunkTicket>>)objectIterator.next();
/* 284 */       Iterator<ChunkTicket> iterator = ((List<ChunkTicket>)entry.getValue()).iterator();
/* 285 */       long l = entry.getLongKey();
/* 286 */       boolean bl2 = false;
/* 287 */       boolean bl3 = false;
/*     */       
/* 289 */       while (iterator.hasNext()) {
/* 290 */         ChunkTicket chunkTicket = iterator.next();
/* 291 */         if (biPredicate.test(Long.valueOf(l), chunkTicket)) {
/* 292 */           if (transferTo != null) {
/*     */             
/* 294 */             List<ChunkTicket> list = (List<ChunkTicket>)transferTo.computeIfAbsent(l, pos -> new ObjectArrayList(((List)entry.getValue()).size()));
/*     */             
/* 296 */             list.add(chunkTicket);
/*     */           } 
/*     */           
/* 299 */           iterator.remove();
/* 300 */           if (chunkTicket.getType().isForLoading()) {
/* 301 */             bl3 = true;
/*     */           }
/*     */           
/* 304 */           if (chunkTicket.getType().isForSimulation()) {
/* 305 */             bl2 = true;
/*     */           }
/*     */           
/* 308 */           if (chunkTicket.getType().equals(ChunkTicketType.FORCED)) {
/* 309 */             bl = true;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 314 */       if (!bl3 && !bl2)
/* 315 */         continue;  if (bl3 && this.loadingLevelUpdater != null) {
/* 316 */         this.loadingLevelUpdater.update(l, getLevel((List<ChunkTicket>)entry.getValue(), false), false);
/*     */       }
/*     */       
/* 319 */       if (bl2 && this.simulationLevelUpdater != null) {
/* 320 */         this.simulationLevelUpdater.update(l, getLevel((List<ChunkTicket>)entry.getValue(), true), false);
/*     */       }
/*     */       
/* 323 */       markDirty();
/* 324 */       if (((List)entry.getValue()).isEmpty()) {
/* 325 */         objectIterator.remove();
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 330 */     if (bl) {
/* 331 */       recomputeForcedChunks();
/*     */     }
/*     */   }
/*     */   
/*     */   public void updateLevel(int level, ChunkTicketType type) {
/* 336 */     List<Pair<ChunkTicket, Long>> list = new ArrayList<>();
/*     */     
/* 338 */     for (ObjectIterator<Long2ObjectMap.Entry<List<ChunkTicket>>> objectIterator = this.tickets.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<List<ChunkTicket>> entry = objectIterator.next();
/* 339 */       for (ChunkTicket chunkTicket : entry.getValue()) {
/* 340 */         if (chunkTicket.getType() == type) {
/* 341 */           list.add(Pair.of(chunkTicket, Long.valueOf(entry.getLongKey())));
/*     */         }
/*     */       }  }
/*     */ 
/*     */     
/* 346 */     for (Pair<ChunkTicket, Long> pair : list) {
/* 347 */       Long long_ = (Long)pair.getSecond();
/* 348 */       ChunkTicket chunkTicket = (ChunkTicket)pair.getFirst();
/* 349 */       removeTicket(long_.longValue(), chunkTicket);
/* 350 */       ChunkTicketType chunkTicketType = chunkTicket.getType();
/* 351 */       addTicket(long_.longValue(), new ChunkTicket(chunkTicketType, level));
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean setChunkForced(ChunkPos pos, boolean forced) {
/* 356 */     ChunkTicket chunkTicket = new ChunkTicket(ChunkTicketType.FORCED, ServerChunkLoadingManager.FORCED_CHUNK_LEVEL);
/* 357 */     return forced ? addTicket(pos.toLong(), chunkTicket) : removeTicket(pos.toLong(), chunkTicket);
/*     */   }
/*     */   
/*     */   public LongSet getForcedChunks() {
/* 361 */     return this.forcedChunks;
/*     */   }
/*     */   
/*     */   private LongSet getAllChunksMatching(Predicate<ChunkTicket> predicate) {
/* 365 */     LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
/*     */     
/* 367 */     for (ObjectIterator<Long2ObjectMap.Entry<List<ChunkTicket>>> objectIterator = Long2ObjectMaps.fastIterable((Long2ObjectMap)this.tickets).iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<List<ChunkTicket>> entry = objectIterator.next();
/* 368 */       for (ChunkTicket chunkTicket : entry.getValue()) {
/* 369 */         if (predicate.test(chunkTicket)) {
/* 370 */           longOpenHashSet.add(entry.getLongKey());
/*     */         }
/*     */       }  }
/*     */ 
/*     */ 
/*     */     
/* 376 */     return (LongSet)longOpenHashSet;
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface LevelUpdater {
/*     */     void update(long param1Long, int param1Int, boolean param1Boolean);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\ChunkTicketManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */