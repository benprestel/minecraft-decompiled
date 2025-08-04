/*     */ package net.minecraft.entity.ai.brain;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.google.common.collect.UnmodifiableIterator;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.MapLike;
/*     */ import com.mojang.serialization.RecordBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.sensor.Sensor;
/*     */ import net.minecraft.entity.ai.brain.sensor.SensorType;
/*     */ import net.minecraft.entity.ai.brain.task.MultiTickTask;
/*     */ import net.minecraft.entity.ai.brain.task.Task;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.annotation.Debug;
/*     */ import org.apache.commons.lang3.mutable.MutableObject;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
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
/*     */ 
/*     */ 
/*     */ public class Brain<E extends LivingEntity>
/*     */ {
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final Supplier<Codec<Brain<E>>> codecSupplier;
/*     */   private static final int ACTIVITY_REFRESH_COOLDOWN = 20;
/*     */   
/*     */   public static <E extends LivingEntity> Profile<E> createProfile(Collection<? extends MemoryModuleType<?>> memoryModules, Collection<? extends SensorType<? extends Sensor<? super E>>> sensors) {
/*  76 */     return new Profile<>(memoryModules, sensors);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static <E extends LivingEntity> Codec<Brain<E>> createBrainCodec(Collection<? extends MemoryModuleType<?>> memoryModules, Collection<? extends SensorType<? extends Sensor<? super E>>> sensors) {
/*  82 */     MutableObject<Codec<Brain<E>>> mutableObject = new MutableObject();
/*  83 */     mutableObject.setValue((new MapCodec<Brain<E>>(memoryModules, sensors, mutableObject)
/*     */         {
/*     */           public <T> Stream<T> keys(DynamicOps<T> ops)
/*     */           {
/*  87 */             return this.field_24658.stream()
/*  88 */               .flatMap(memoryType -> memoryType.getCodec().map(()).stream())
/*  89 */               .map(id -> dynamicOps.createString(id.toString()));
/*     */           }
/*     */ 
/*     */           
/*     */           public <T> DataResult<Brain<E>> decode(DynamicOps<T> ops, MapLike<T> map) {
/*  94 */             MutableObject<DataResult<ImmutableList.Builder<Brain.MemoryEntry<?>>>> mutableObject = new MutableObject(DataResult.success(ImmutableList.builder()));
/*  95 */             map.entries().forEach(pair -> {
/*     */                   DataResult<MemoryModuleType<?>> dataResult = Registries.MEMORY_MODULE_TYPE.getCodec().parse(dynamicOps, pair.getFirst());
/*     */                   DataResult<? extends Brain.MemoryEntry<?>> dataResult2 = dataResult.flatMap(());
/*     */                   mutableObject.setValue(((DataResult)mutableObject.getValue()).apply2(ImmutableList.Builder::add, dataResult2));
/*     */                 });
/* 100 */             Objects.requireNonNull(Brain.LOGGER); ImmutableList<Brain.MemoryEntry<?>> immutableList = ((DataResult)mutableObject.getValue()).resultOrPartial(Brain.LOGGER::error).map(ImmutableList.Builder::build).orElseGet(ImmutableList::of);
/*     */ 
/*     */ 
/*     */             
/* 104 */             Objects.requireNonNull(this.field_24660); return DataResult.success(new Brain<>(this.field_24658, this.field_24659, immutableList, this.field_24660::getValue));
/*     */           }
/*     */           
/*     */           private <T, U> DataResult<Brain.MemoryEntry<U>> parse(MemoryModuleType<U> memoryType, DynamicOps<T> ops, T value) {
/* 108 */             return ((DataResult)memoryType.getCodec().map(DataResult::success).orElseGet(() -> DataResult.error(())))
/* 109 */               .flatMap(codec -> codec.parse(dynamicOps, object))
/* 110 */               .map(data -> new Brain.MemoryEntry(memoryModuleType, Optional.of(data)));
/*     */           }
/*     */           
/*     */           public <T> RecordBuilder<T> encode(Brain<E> brain, DynamicOps<T> dynamicOps, RecordBuilder<T> recordBuilder) {
/* 114 */             brain.streamMemories().forEach(entry -> entry.serialize(dynamicOps, recordBuilder));
/* 115 */             return recordBuilder;
/*     */           }
/* 118 */         }).fieldOf("memories").codec());
/*     */ 
/*     */     
/* 121 */     return (Codec<Brain<E>>)mutableObject.getValue();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 130 */   private final Map<MemoryModuleType<?>, Optional<? extends Memory<?>>> memories = Maps.newHashMap(); private final Map<SensorType<? extends Sensor<? super E>>, Sensor<? super E>> sensors = Maps.newLinkedHashMap(); private final Map<Integer, Map<Activity, Set<Task<? super E>>>> tasks = Maps.newTreeMap(); private Schedule schedule = Schedule.EMPTY; private final Map<Activity, Set<Pair<MemoryModuleType<?>, MemoryModuleState>>> requiredActivityMemories = Maps.newHashMap(); private final Map<Activity, Set<MemoryModuleType<?>>> forgettingActivityMemories = Maps.newHashMap(); private Set<Activity> coreActivities = Sets.newHashSet(); private final Set<Activity> possibleActivities = Sets.newHashSet(); private Activity defaultActivity = Activity.IDLE; private long activityStartTime = -9999L; public Brain(Collection<? extends MemoryModuleType<?>> memories, Collection<? extends SensorType<? extends Sensor<? super E>>> sensors, ImmutableList<MemoryEntry<?>> memoryEntries, Supplier<Codec<Brain<E>>> codecSupplier) { this.codecSupplier = codecSupplier;
/*     */     
/* 132 */     for (MemoryModuleType<?> memoryModuleType : memories) {
/* 133 */       this.memories.put(memoryModuleType, Optional.empty());
/*     */     }
/*     */     
/* 136 */     for (SensorType<? extends Sensor<? super E>> sensorType : sensors) {
/* 137 */       this.sensors.put(sensorType, sensorType.create());
/*     */     }
/*     */     
/* 140 */     for (Sensor<? super E> sensor : this.sensors.values()) {
/* 141 */       for (MemoryModuleType<?> memoryModuleType2 : (Iterable<MemoryModuleType<?>>)sensor.getOutputMemoryModules()) {
/* 142 */         this.memories.put(memoryModuleType2, Optional.empty());
/*     */       }
/*     */     } 
/*     */     
/* 146 */     for (UnmodifiableIterator<MemoryEntry> unmodifiableIterator = memoryEntries.iterator(); unmodifiableIterator.hasNext(); ) { MemoryEntry<?> memoryEntry = unmodifiableIterator.next();
/* 147 */       memoryEntry.apply(this); }
/*     */      }
/*     */ 
/*     */   
/*     */   public <T> DataResult<T> encode(DynamicOps<T> ops) {
/* 152 */     return ((Codec)this.codecSupplier.get()).encodeStart(ops, this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Stream<MemoryEntry<?>> streamMemories() {
/* 159 */     return this.memories.entrySet().stream().map(entry -> MemoryEntry.of((MemoryModuleType)entry.getKey(), (Optional<? extends Memory<?>>)entry.getValue()));
/*     */   }
/*     */   
/*     */   public boolean hasMemoryModule(MemoryModuleType<?> type) {
/* 163 */     return isMemoryInState(type, MemoryModuleState.VALUE_PRESENT);
/*     */   }
/*     */   
/*     */   public void forgetAll() {
/* 167 */     this.memories.keySet().forEach(type -> this.memories.put(type, Optional.empty()));
/*     */   }
/*     */   
/*     */   public <U> void forget(MemoryModuleType<U> type) {
/* 171 */     remember(type, Optional.empty());
/*     */   }
/*     */   
/*     */   public <U> void remember(MemoryModuleType<U> type, @Nullable U value) {
/* 175 */     remember(type, Optional.ofNullable(value));
/*     */   }
/*     */   
/*     */   public <U> void remember(MemoryModuleType<U> type, U value, long expiry) {
/* 179 */     setMemory(type, Optional.of(Memory.timed(value, expiry)));
/*     */   }
/*     */   
/*     */   public <U> void remember(MemoryModuleType<U> type, Optional<? extends U> value) {
/* 183 */     setMemory(type, value.map(Memory::permanent));
/*     */   }
/*     */   
/*     */   <U> void setMemory(MemoryModuleType<U> type, Optional<? extends Memory<?>> memory) {
/* 187 */     if (this.memories.containsKey(type)) {
/* 188 */       if (memory.isPresent() && isEmptyCollection(((Memory)memory.get()).getValue())) {
/* 189 */         forget(type);
/*     */       } else {
/* 191 */         this.memories.put(type, memory);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public <U> Optional<U> getOptionalRegisteredMemory(MemoryModuleType<U> type) {
/* 197 */     Optional<? extends Memory<?>> optional = this.memories.get(type);
/* 198 */     if (optional == null) {
/* 199 */       throw new IllegalStateException("Unregistered memory fetched: " + String.valueOf(type));
/*     */     }
/* 201 */     return optional.map(Memory::getValue);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <U> Optional<U> getOptionalMemory(MemoryModuleType<U> type) {
/* 207 */     Optional<? extends Memory<?>> optional = this.memories.get(type);
/* 208 */     return (optional == null) ? null : optional.map(Memory::getValue);
/*     */   }
/*     */   
/*     */   public <U> long getMemoryExpiry(MemoryModuleType<U> type) {
/* 212 */     Optional<? extends Memory<?>> optional = this.memories.get(type);
/* 213 */     return ((Long)optional.<Long>map(Memory::getExpiry).orElse(Long.valueOf(0L))).longValue();
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   @Debug
/*     */   public Map<MemoryModuleType<?>, Optional<? extends Memory<?>>> getMemories() {
/* 219 */     return this.memories;
/*     */   }
/*     */   
/*     */   public <U> boolean hasMemoryModuleWithValue(MemoryModuleType<U> type, U value) {
/* 223 */     return !hasMemoryModule(type) ? false : getOptionalRegisteredMemory(type).filter(memoryValue -> memoryValue.equals(object)).isPresent();
/*     */   }
/*     */   
/*     */   public boolean isMemoryInState(MemoryModuleType<?> type, MemoryModuleState state) {
/* 227 */     Optional<? extends Memory<?>> optional = this.memories.get(type);
/* 228 */     if (optional == null)
/* 229 */       return false; 
/* 230 */     return (state == MemoryModuleState.REGISTERED || (state == MemoryModuleState.VALUE_PRESENT && optional
/* 231 */       .isPresent()) || (state == MemoryModuleState.VALUE_ABSENT && optional
/* 232 */       .isEmpty()));
/*     */   }
/*     */   
/*     */   public Schedule getSchedule() {
/* 236 */     return this.schedule;
/*     */   }
/*     */   
/*     */   public void setSchedule(Schedule schedule) {
/* 240 */     this.schedule = schedule;
/*     */   }
/*     */   
/*     */   public void setCoreActivities(Set<Activity> coreActivities) {
/* 244 */     this.coreActivities = coreActivities;
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   @Debug
/*     */   public Set<Activity> getPossibleActivities() {
/* 250 */     return this.possibleActivities;
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   @Debug
/*     */   public List<Task<? super E>> getRunningTasks() {
/* 256 */     ObjectArrayList<Task<? super E>> objectArrayList = new ObjectArrayList();
/*     */     
/* 258 */     for (Map<Activity, Set<Task<? super E>>> map : this.tasks.values()) {
/* 259 */       for (Set<Task<? super E>> set : map.values()) {
/* 260 */         for (Task<? super E> task : set) {
/* 261 */           if (task.getStatus() == MultiTickTask.Status.RUNNING) {
/* 262 */             objectArrayList.add(task);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 268 */     return (List<Task<? super E>>)objectArrayList;
/*     */   }
/*     */   
/*     */   public void resetPossibleActivities() {
/* 272 */     resetPossibleActivities(this.defaultActivity);
/*     */   }
/*     */   
/*     */   public Optional<Activity> getFirstPossibleNonCoreActivity() {
/* 276 */     for (Activity activity : this.possibleActivities) {
/* 277 */       if (!this.coreActivities.contains(activity)) {
/* 278 */         return Optional.of(activity);
/*     */       }
/*     */     } 
/*     */     
/* 282 */     return Optional.empty();
/*     */   }
/*     */   
/*     */   public void doExclusively(Activity activity) {
/* 286 */     if (canDoActivity(activity)) {
/* 287 */       resetPossibleActivities(activity);
/*     */     } else {
/* 289 */       resetPossibleActivities();
/*     */     } 
/*     */   }
/*     */   
/*     */   private void resetPossibleActivities(Activity except) {
/* 294 */     if (hasActivity(except))
/* 295 */       return;  forgetIrrelevantMemories(except);
/* 296 */     this.possibleActivities.clear();
/* 297 */     this.possibleActivities.addAll(this.coreActivities);
/* 298 */     this.possibleActivities.add(except);
/*     */   }
/*     */ 
/*     */   
/*     */   private void forgetIrrelevantMemories(Activity except) {
/* 303 */     for (Activity activity : this.possibleActivities) {
/* 304 */       if (activity != except) {
/* 305 */         Set<MemoryModuleType<?>> set = this.forgettingActivityMemories.get(activity);
/* 306 */         if (set != null) {
/* 307 */           for (MemoryModuleType<?> memoryModuleType : set) {
/* 308 */             forget(memoryModuleType);
/*     */           }
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void refreshActivities(long timeOfDay, long time) {
/* 316 */     if (time - this.activityStartTime > 20L) {
/* 317 */       this.activityStartTime = time;
/* 318 */       Activity activity = getSchedule().getActivityForTime((int)(timeOfDay % 24000L));
/* 319 */       if (!this.possibleActivities.contains(activity)) {
/* 320 */         doExclusively(activity);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void resetPossibleActivities(List<Activity> activities) {
/* 326 */     for (Activity activity : activities) {
/* 327 */       if (canDoActivity(activity)) {
/* 328 */         resetPossibleActivities(activity);
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setDefaultActivity(Activity activity) {
/* 335 */     this.defaultActivity = activity;
/*     */   }
/*     */   
/*     */   public void setTaskList(Activity activity, int begin, ImmutableList<? extends Task<? super E>> list) {
/* 339 */     setTaskList(activity, indexTaskList(begin, list));
/*     */   }
/*     */   
/*     */   public void setTaskList(Activity activity, int begin, ImmutableList<? extends Task<? super E>> tasks, MemoryModuleType<?> memoryType) {
/* 343 */     ImmutableSet immutableSet1 = ImmutableSet.of(Pair.of(memoryType, MemoryModuleState.VALUE_PRESENT));
/* 344 */     ImmutableSet immutableSet2 = ImmutableSet.of(memoryType);
/* 345 */     setTaskList(activity, indexTaskList(begin, tasks), (Set<Pair<MemoryModuleType<?>, MemoryModuleState>>)immutableSet1, (Set<MemoryModuleType<?>>)immutableSet2);
/*     */   }
/*     */   
/*     */   public void setTaskList(Activity activity, ImmutableList<? extends Pair<Integer, ? extends Task<? super E>>> indexedTasks) {
/* 349 */     setTaskList(activity, indexedTasks, (Set<Pair<MemoryModuleType<?>, MemoryModuleState>>)ImmutableSet.of(), Sets.newHashSet());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTaskList(Activity activity, int begin, ImmutableList<? extends Task<? super E>> tasks, Set<Pair<MemoryModuleType<?>, MemoryModuleState>> requiredMemories) {
/* 355 */     setTaskList(activity, indexTaskList(begin, tasks), requiredMemories);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTaskList(Activity activity, ImmutableList<? extends Pair<Integer, ? extends Task<? super E>>> indexedTasks, Set<Pair<MemoryModuleType<?>, MemoryModuleState>> requiredMemories) {
/* 363 */     setTaskList(activity, indexedTasks, requiredMemories, Sets.newHashSet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTaskList(Activity activity, ImmutableList<? extends Pair<Integer, ? extends Task<? super E>>> indexedTasks, Set<Pair<MemoryModuleType<?>, MemoryModuleState>> requiredMemories, Set<MemoryModuleType<?>> forgettingMemories) {
/* 372 */     this.requiredActivityMemories.put(activity, requiredMemories);
/* 373 */     if (!forgettingMemories.isEmpty()) {
/* 374 */       this.forgettingActivityMemories.put(activity, forgettingMemories);
/*     */     }
/*     */     
/* 377 */     for (UnmodifiableIterator<Pair<Integer, ? extends Task<? super E>>> unmodifiableIterator = indexedTasks.iterator(); unmodifiableIterator.hasNext(); ) { Pair<Integer, ? extends Task<? super E>> pair = unmodifiableIterator.next();
/* 378 */       ((Set<Task>)((Map<Activity, Set<Task>>)this.tasks.computeIfAbsent((Integer)pair.getFirst(), index -> Maps.newHashMap())).computeIfAbsent(activity, activity2 -> Sets.newLinkedHashSet()))
/* 379 */         .add((Task)pair.getSecond()); }
/*     */   
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public void clear() {
/* 385 */     this.tasks.clear();
/*     */   }
/*     */   
/*     */   public boolean hasActivity(Activity activity) {
/* 389 */     return this.possibleActivities.contains(activity);
/*     */   }
/*     */   
/*     */   public Brain<E> copy() {
/* 393 */     Brain<E> brain = new Brain(this.memories.keySet(), this.sensors.keySet(), ImmutableList.of(), this.codecSupplier);
/*     */     
/* 395 */     for (Map.Entry<MemoryModuleType<?>, Optional<? extends Memory<?>>> entry : this.memories.entrySet()) {
/* 396 */       MemoryModuleType<?> memoryModuleType = entry.getKey();
/* 397 */       if (((Optional)entry.getValue()).isPresent()) {
/* 398 */         brain.memories.put(memoryModuleType, entry.getValue());
/*     */       }
/*     */     } 
/*     */     
/* 402 */     return brain;
/*     */   }
/*     */   
/*     */   public void tick(ServerWorld world, E entity) {
/* 406 */     tickMemories();
/* 407 */     tickSensors(world, entity);
/* 408 */     startTasks(world, entity);
/* 409 */     updateTasks(world, entity);
/*     */   }
/*     */   
/*     */   private void tickSensors(ServerWorld world, E entity) {
/* 413 */     for (Sensor<? super E> sensor : this.sensors.values()) {
/* 414 */       sensor.tick(world, (LivingEntity)entity);
/*     */     }
/*     */   }
/*     */   
/*     */   private void tickMemories() {
/* 419 */     for (Map.Entry<MemoryModuleType<?>, Optional<? extends Memory<?>>> entry : this.memories.entrySet()) {
/* 420 */       if (((Optional)entry.getValue()).isPresent()) {
/* 421 */         Memory<?> memory = ((Optional<Memory>)entry.getValue()).get();
/* 422 */         if (memory.isExpired()) {
/* 423 */           forget(entry.getKey());
/*     */         }
/*     */         
/* 426 */         memory.tick();
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void stopAllTasks(ServerWorld world, E entity) {
/* 432 */     long l = entity.getWorld().getTime();
/*     */     
/* 434 */     for (Task<? super E> task : getRunningTasks()) {
/* 435 */       task.stop(world, (LivingEntity)entity, l);
/*     */     }
/*     */   }
/*     */   
/*     */   private void startTasks(ServerWorld world, E entity) {
/* 440 */     long l = world.getTime();
/*     */     
/* 442 */     for (Map<Activity, Set<Task<? super E>>> map : this.tasks.values()) {
/* 443 */       for (Map.Entry<Activity, Set<Task<? super E>>> entry : map.entrySet()) {
/* 444 */         Activity activity = entry.getKey();
/* 445 */         if (this.possibleActivities.contains(activity)) {
/* 446 */           Set<Task<? super E>> set = entry.getValue(); for (Task<? super E> task : set) {
/* 447 */             if (task.getStatus() == MultiTickTask.Status.STOPPED) {
/* 448 */               task.tryStarting(world, (LivingEntity)entity, l);
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updateTasks(ServerWorld world, E entity) {
/* 457 */     long l = world.getTime();
/*     */     
/* 459 */     for (Task<? super E> task : getRunningTasks()) {
/* 460 */       task.tick(world, (LivingEntity)entity, l);
/*     */     }
/*     */   }
/*     */   
/*     */   private boolean canDoActivity(Activity activity) {
/* 465 */     if (!this.requiredActivityMemories.containsKey(activity)) {
/* 466 */       return false;
/*     */     }
/* 468 */     for (Pair<MemoryModuleType<?>, MemoryModuleState> pair : this.requiredActivityMemories.get(activity)) {
/* 469 */       MemoryModuleType<?> memoryModuleType = (MemoryModuleType)pair.getFirst();
/* 470 */       MemoryModuleState memoryModuleState = (MemoryModuleState)pair.getSecond();
/* 471 */       if (!isMemoryInState(memoryModuleType, memoryModuleState)) {
/* 472 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 476 */     return true;
/*     */   }
/*     */   private static final class MemoryEntry<U> {
/*     */     private final MemoryModuleType<U> type;
/*     */     private final Optional<? extends Memory<U>> data;
/* 481 */     static <U> MemoryEntry<U> of(MemoryModuleType<U> type, Optional<? extends Memory<?>> data) { return new MemoryEntry<>(type, (Optional)data); } MemoryEntry(MemoryModuleType<U> type, Optional<? extends Memory<U>> data) { this.type = type; this.data = data; } void apply(Brain<?> brain) { brain.setMemory(this.type, this.data); } public <T> void serialize(DynamicOps<T> ops, RecordBuilder<T> builder) { this.type.getCodec().ifPresent(codec -> this.data.ifPresent(())); } } private boolean isEmptyCollection(Object value) { return (value instanceof Collection && ((Collection)value).isEmpty()); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   ImmutableList<? extends Pair<Integer, ? extends Task<? super E>>> indexTaskList(int begin, ImmutableList<? extends Task<? super E>> tasks) {
/* 488 */     int i = begin;
/* 489 */     ImmutableList.Builder<Pair<Integer, ? extends Task<? super E>>> builder = ImmutableList.builder();
/*     */     
/* 491 */     for (UnmodifiableIterator<Task<? super E>> unmodifiableIterator = tasks.iterator(); unmodifiableIterator.hasNext(); ) { Task<? super E> task = unmodifiableIterator.next();
/* 492 */       builder.add(Pair.of(Integer.valueOf(i++), task)); }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 543 */     return builder.build(); } public static final class Profile<E extends LivingEntity> { public Brain<E> deserialize(Dynamic<?> data) { Objects.requireNonNull(Brain.LOGGER); return this.codec.parse(data).resultOrPartial(Brain.LOGGER::error).orElseGet(() -> new Brain<>(this.memoryModules, this.sensors, ImmutableList.of(), ())); }
/*     */ 
/*     */     
/*     */     private final Collection<? extends MemoryModuleType<?>> memoryModules;
/*     */     private final Collection<? extends SensorType<? extends Sensor<? super E>>> sensors;
/*     */     private final Codec<Brain<E>> codec;
/*     */     
/*     */     Profile(Collection<? extends MemoryModuleType<?>> memoryModules, Collection<? extends SensorType<? extends Sensor<? super E>>> sensors) {
/*     */       this.memoryModules = memoryModules;
/*     */       this.sensors = sensors;
/*     */       this.codec = Brain.createBrainCodec(memoryModules, sensors);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\Brain.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */