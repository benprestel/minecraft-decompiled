/*     */ package net.minecraft.world.timer;
/*     */ 
/*     */ import com.google.common.collect.HashBasedTable;
/*     */ import com.google.common.collect.Table;
/*     */ import com.google.common.primitives.UnsignedLong;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.Comparator;
/*     */ import java.util.Objects;
/*     */ import java.util.PriorityQueue;
/*     */ import java.util.Queue;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import net.minecraft.nbt.NbtOps;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class Timer<T>
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final String CALLBACK_KEY = "Callback";
/*     */   private static final String NAME_KEY = "Name";
/*     */   private static final String TRIGGER_TIME_KEY = "TriggerTime";
/*     */   private final TimerCallbackSerializer<T> callback;
/*     */   
/*     */   private static <T> Comparator<Event<T>> createEventComparator() {
/*  32 */     return Comparator.comparingLong(event -> event.triggerTime).thenComparing(event -> event.id);
/*     */   }
/*     */   
/*     */   public Timer(TimerCallbackSerializer<T> timerCallbackSerializer, Stream<? extends Dynamic<?>> nbts) {
/*  36 */     this(timerCallbackSerializer);
/*  37 */     this.events.clear();
/*  38 */     this.eventsByName.clear();
/*  39 */     this.eventCounter = UnsignedLong.ZERO;
/*  40 */     nbts.forEach(nbt -> {
/*     */           NbtElement nbtElement = (NbtElement)nbt.convert((DynamicOps)NbtOps.INSTANCE).getValue();
/*     */           if (nbtElement instanceof NbtCompound) {
/*     */             NbtCompound nbtCompound = (NbtCompound)nbtElement;
/*     */             addEvent(nbtCompound);
/*     */           } else {
/*     */             LOGGER.warn("Invalid format of events: {}", nbtElement);
/*     */           } 
/*     */         });
/*     */   }
/*     */   
/*  51 */   private final Queue<Event<T>> events = new PriorityQueue<>((Comparator)createEventComparator()); private UnsignedLong eventCounter = UnsignedLong.ZERO; private final Table<String, Long, Event<T>> eventsByName = (Table<String, Long, Event<T>>)HashBasedTable.create(); public Timer(TimerCallbackSerializer<T> timerCallbackSerializer) { this.callback = timerCallbackSerializer; }
/*     */ 
/*     */   
/*     */   public void processEvents(T server, long time) {
/*     */     while (true) {
/*  56 */       Event<T> event = this.events.peek();
/*  57 */       if (event == null || event.triggerTime > time) {
/*     */         break;
/*     */       }
/*     */       
/*  61 */       this.events.remove();
/*  62 */       this.eventsByName.remove(event.name, Long.valueOf(time));
/*  63 */       event.callback.call(server, this, time);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setEvent(String name, long triggerTime, TimerCallback<T> callback) {
/*  68 */     if (this.eventsByName.contains(name, Long.valueOf(triggerTime)))
/*  69 */       return;  this.eventCounter = this.eventCounter.plus(UnsignedLong.ONE);
/*  70 */     Event<T> event = new Event<>(triggerTime, this.eventCounter, name, callback);
/*  71 */     this.eventsByName.put(name, Long.valueOf(triggerTime), event);
/*  72 */     this.events.add(event);
/*     */   }
/*     */ 
/*     */   
/*     */   public int remove(String name) {
/*  77 */     Collection<Event<T>> collection = this.eventsByName.row(name).values();
/*  78 */     Objects.requireNonNull(this.events); collection.forEach(this.events::remove);
/*  79 */     int i = collection.size();
/*  80 */     collection.clear();
/*  81 */     return i;
/*     */   }
/*     */   
/*     */   public Set<String> getEventNames() {
/*  85 */     return Collections.unmodifiableSet(this.eventsByName.rowKeySet());
/*     */   }
/*     */   
/*     */   private void addEvent(NbtCompound nbt) {
/*  89 */     TimerCallback<T> timerCallback = nbt.get("Callback", this.callback.getCodec()).orElse(null);
/*  90 */     if (timerCallback != null) {
/*  91 */       String string = nbt.getString("Name", "");
/*  92 */       long l = nbt.getLong("TriggerTime", 0L);
/*  93 */       setEvent(string, l, timerCallback);
/*     */     } 
/*     */   }
/*     */   
/*     */   private NbtCompound serialize(Event<T> event) {
/*  98 */     NbtCompound nbtCompound = new NbtCompound();
/*  99 */     nbtCompound.putString("Name", event.name);
/* 100 */     nbtCompound.putLong("TriggerTime", event.triggerTime);
/* 101 */     nbtCompound.put("Callback", this.callback.getCodec(), event.callback);
/* 102 */     return nbtCompound;
/*     */   }
/*     */   
/*     */   public NbtList toNbt() {
/* 106 */     NbtList nbtList = new NbtList();
/* 107 */     Objects.requireNonNull(nbtList); this.events.stream().sorted(createEventComparator()).map(this::serialize).forEach(nbtList::add);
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
/* 122 */     return nbtList;
/*     */   }
/*     */   
/*     */   public static class Event<T> {
/*     */     public final long triggerTime;
/*     */     public final UnsignedLong id;
/*     */     public final String name;
/*     */     public final TimerCallback<T> callback;
/*     */     
/*     */     Event(long triggerTime, UnsignedLong id, String name, TimerCallback<T> callback) {
/*     */       this.triggerTime = triggerTime;
/*     */       this.id = id;
/*     */       this.name = name;
/*     */       this.callback = callback;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\timer\Timer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */