/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.kinds.Const;
/*     */ import com.mojang.datafixers.kinds.IdF;
/*     */ import com.mojang.datafixers.kinds.OptionalBox;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.datafixers.util.Unit;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.BiPredicate;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.MemoryQuery;
/*     */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public class TaskTriggerer<E extends LivingEntity, M>
/*     */   implements App<TaskTriggerer.K1<E>, M>
/*     */ {
/*     */   private final TaskFunction<E, M> function;
/*     */   
/*     */   public static <E extends LivingEntity, M> TaskTriggerer<E, M> cast(App<K1<E>, M> app) {
/*  93 */     return (TaskTriggerer)app;
/*     */   }
/*     */   
/*     */   public static <E extends LivingEntity> TaskContext<E> newContext() {
/*  97 */     return new TaskContext<>();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static <E extends LivingEntity> SingleTickTask<E> task(Function<TaskContext<E>, ? extends App<K1<E>, TaskRunnable<E>>> creator) {
/* 103 */     TaskFunction<E, TaskRunnable<E>> taskFunction = getFunction(creator.apply(newContext()));
/* 104 */     return new SingleTickTask<E>(taskFunction)
/*     */       {
/*     */         public boolean trigger(ServerWorld serverWorld, E livingEntity, long l) {
/* 107 */           TaskRunnable<E> taskRunnable = this.field_40999.run(serverWorld, livingEntity, l);
/* 108 */           return (taskRunnable == null) ? false : taskRunnable.trigger(serverWorld, livingEntity, l);
/*     */         }
/*     */ 
/*     */         
/*     */         public String getName() {
/* 113 */           return "OneShot[" + this.field_40999.asString() + "]";
/*     */         }
/*     */         
/*     */         public String toString() {
/* 117 */           return getName();
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public static <E extends LivingEntity> SingleTickTask<E> runIf(TaskRunnable<? super E> predicate, TaskRunnable<? super E> task) {
/* 123 */     return task(context -> context.group(context.trigger(taskRunnable)).apply(context, ()));
/*     */   }
/*     */   
/*     */   public static <E extends LivingEntity> SingleTickTask<E> runIf(Predicate<E> predicate, SingleTickTask<? super E> task) {
/* 127 */     return runIf(predicate(predicate), task);
/*     */   }
/*     */   
/*     */   public static <E extends LivingEntity> SingleTickTask<E> predicate(Predicate<E> predicate) {
/* 131 */     return task(context -> context.point(()));
/*     */   }
/*     */   
/*     */   public static <E extends LivingEntity> SingleTickTask<E> predicate(BiPredicate<ServerWorld, E> predicate) {
/* 135 */     return task(context -> context.point(()));
/*     */   }
/*     */   
/*     */   static <E extends LivingEntity, M> TaskFunction<E, M> getFunction(App<K1<E>, M> app) {
/* 139 */     return (cast(app)).function;
/*     */   }
/*     */   
/*     */   TaskTriggerer(TaskFunction<E, M> function) {
/* 143 */     this.function = function;
/*     */   }
/*     */   
/*     */   static <E extends LivingEntity, M> TaskTriggerer<E, M> of(TaskFunction<E, M> function) {
/* 147 */     return new TaskTriggerer<>(function);
/*     */   }
/*     */   
/*     */   private static final class QueryMemory<E extends LivingEntity, F extends com.mojang.datafixers.kinds.K1, Value>
/*     */     extends TaskTriggerer<E, MemoryQueryResult<F, Value>>
/*     */   {
/*     */     QueryMemory(MemoryQuery<F, Value> query)
/*     */     {
/* 155 */       super(new TaskTriggerer.TaskFunction<E, MemoryQueryResult<F, Value>>(query) {
/*     */             public MemoryQueryResult<F, Value> run(ServerWorld serverWorld, E livingEntity, long l) {
/* 157 */               Brain<?> brain = livingEntity.getBrain();
/* 158 */               Optional<Value> optional = brain.getOptionalMemory(this.field_41023.memory());
/* 159 */               return (optional == null) ? null : this.field_41023.toQueryResult(brain, optional);
/*     */             }
/*     */ 
/*     */             
/*     */             public String asString() {
/* 164 */               return "M[" + String.valueOf(this.field_41023) + "]";
/*     */             }
/*     */             
/*     */             public String toString() {
/* 168 */               return asString(); } }); } } class null implements TaskFunction<E, MemoryQueryResult<F, Value>> { null(MemoryQuery memoryQuery) {} public MemoryQueryResult<F, Value> run(ServerWorld serverWorld, E livingEntity, long l) { Brain<?> brain = livingEntity.getBrain(); Optional<Value> optional = brain.getOptionalMemory(this.field_41023.memory()); return (optional == null) ? null : this.field_41023.toQueryResult(brain, optional); } public String asString() { return "M[" + String.valueOf(this.field_41023) + "]"; } public String toString() { return asString(); }
/*     */      }
/*     */ 
/*     */   
/*     */   private static final class Supply<E extends LivingEntity, A>
/*     */     extends TaskTriggerer<E, A>
/*     */   {
/*     */     Supply(A value) {
/* 176 */       this(value, () -> "C[" + String.valueOf(object) + "]");
/*     */     }
/*     */     
/*     */     Supply(A value, Supplier<String> nameSupplier) {
/* 180 */       super(new TaskTriggerer.TaskFunction<E, A>(value, nameSupplier)
/*     */           {
/*     */             public A run(ServerWorld world, E entity, long time) {
/* 183 */               return (A)this.field_41000;
/*     */             }
/*     */ 
/*     */             
/*     */             public String asString() {
/* 188 */               return this.field_41001.get();
/*     */             }
/*     */             
/*     */             public String toString() {
/* 192 */               return asString(); } }); } } class null implements TaskFunction<E, A> { null(Object object, Supplier supplier) {} public A run(ServerWorld world, E entity, long time) { return (A)this.field_41000; } public String asString() { return this.field_41001.get(); } public String toString() { return asString(); }
/*     */      }
/*     */ 
/*     */   
/*     */   public static final class TaskContext<E extends LivingEntity>
/*     */     implements Applicative<K1<E>, TaskContext.Mu<E>>
/*     */   {
/*     */     public <Value> Optional<Value> getOptionalValue(MemoryQueryResult<OptionalBox.Mu, Value> result) {
/* 200 */       return OptionalBox.unbox(result.getValue());
/*     */     }
/*     */     
/*     */     public <Value> Value getValue(MemoryQueryResult<IdF.Mu, Value> result) {
/* 204 */       return (Value)IdF.get(result.getValue());
/*     */     }
/*     */     
/*     */     public <Value> TaskTriggerer<E, MemoryQueryResult<OptionalBox.Mu, Value>> queryMemoryOptional(MemoryModuleType<Value> type) {
/* 208 */       return new TaskTriggerer.QueryMemory<>((MemoryQuery<OptionalBox.Mu, Value>)new MemoryQuery.Optional(type));
/*     */     }
/*     */     
/*     */     public <Value> TaskTriggerer<E, MemoryQueryResult<IdF.Mu, Value>> queryMemoryValue(MemoryModuleType<Value> type) {
/* 212 */       return new TaskTriggerer.QueryMemory<>((MemoryQuery<IdF.Mu, Value>)new MemoryQuery.Value(type));
/*     */     }
/*     */     
/*     */     public <Value> TaskTriggerer<E, MemoryQueryResult<Const.Mu<Unit>, Value>> queryMemoryAbsent(MemoryModuleType<Value> type) {
/* 216 */       return new TaskTriggerer.QueryMemory<>((MemoryQuery<Const.Mu<Unit>, Value>)new MemoryQuery.Absent(type));
/*     */     }
/*     */     
/*     */     public TaskTriggerer<E, Unit> trigger(TaskRunnable<? super E> runnable) {
/* 220 */       return new TaskTriggerer.Trigger<>(runnable);
/*     */     }
/*     */     
/*     */     public <A> TaskTriggerer<E, A> point(A object) {
/* 224 */       return new TaskTriggerer.Supply<>(object);
/*     */     }
/*     */     
/*     */     public <A> TaskTriggerer<E, A> supply(Supplier<String> nameSupplier, A value) {
/* 228 */       return new TaskTriggerer.Supply<>(value, nameSupplier);
/*     */     }
/*     */ 
/*     */     
/*     */     public <A, R> Function<App<TaskTriggerer.K1<E>, A>, App<TaskTriggerer.K1<E>, R>> lift1(App<TaskTriggerer.K1<E>, Function<A, R>> app) {
/* 233 */       return app2 -> {
/*     */           TaskTriggerer.TaskFunction<E, A> taskFunction = TaskTriggerer.getFunction(app2);
/*     */           TaskTriggerer.TaskFunction<E, Function<A, R>> taskFunction2 = TaskTriggerer.getFunction(app);
/*     */           return TaskTriggerer.of(new TaskTriggerer.TaskFunction<E, R>(this, taskFunction, taskFunction2)
/*     */               {
/*     */                 public R run(ServerWorld world, E entity, long time) {
/* 239 */                   A object = this.field_41002.run(world, entity, time);
/* 240 */                   if (object == null) {
/* 241 */                     return null;
/*     */                   }
/* 243 */                   Function<A, R> function = this.field_41003.run(world, entity, time);
/* 244 */                   return (function == null) ? null : function.apply(object);
/*     */                 }
/*     */ 
/*     */ 
/*     */                 
/*     */                 public String asString() {
/* 250 */                   return this.field_41003.asString() + " * " + this.field_41003.asString();
/*     */                 }
/*     */                 
/*     */                 public String toString() {
/* 254 */                   return asString();
/*     */                 }
/*     */               });
/*     */         };
/*     */     }
/*     */     
/*     */     public <T, R> TaskTriggerer<E, R> map(Function<? super T, ? extends R> function, App<TaskTriggerer.K1<E>, T> app) {
/* 261 */       TaskTriggerer.TaskFunction<E, T> taskFunction = TaskTriggerer.getFunction(app);
/* 262 */       return TaskTriggerer.of(new TaskTriggerer.TaskFunction<E, R>(this, taskFunction, function)
/*     */           {
/*     */             public R run(ServerWorld world, E entity, long time) {
/* 265 */               T object = this.field_41005.run(world, entity, time);
/* 266 */               return (object == null) ? null : this.field_41006.apply(object);
/*     */             }
/*     */ 
/*     */             
/*     */             public String asString() {
/* 271 */               return this.field_41005.asString() + ".map[" + this.field_41005.asString() + "]";
/*     */             }
/*     */             
/*     */             public String toString() {
/* 275 */               return asString();
/*     */             }
/*     */           });
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public <A, B, R> TaskTriggerer<E, R> ap2(App<TaskTriggerer.K1<E>, BiFunction<A, B, R>> app, App<TaskTriggerer.K1<E>, A> app2, App<TaskTriggerer.K1<E>, B> app3) {
/* 283 */       TaskTriggerer.TaskFunction<E, A> taskFunction = TaskTriggerer.getFunction(app2);
/* 284 */       TaskTriggerer.TaskFunction<E, B> taskFunction2 = TaskTriggerer.getFunction(app3);
/* 285 */       TaskTriggerer.TaskFunction<E, BiFunction<A, B, R>> taskFunction3 = TaskTriggerer.getFunction(app);
/* 286 */       return TaskTriggerer.of(new TaskTriggerer.TaskFunction<E, R>(this, taskFunction, taskFunction2, taskFunction3)
/*     */           {
/*     */             public R run(ServerWorld world, E entity, long time) {
/* 289 */               A object = this.field_41008.run(world, entity, time);
/* 290 */               if (object == null) {
/* 291 */                 return null;
/*     */               }
/* 293 */               B object2 = this.field_41009.run(world, entity, time);
/* 294 */               if (object2 == null) {
/* 295 */                 return null;
/*     */               }
/* 297 */               BiFunction<A, B, R> biFunction = this.field_41010.run(world, entity, time);
/* 298 */               return (biFunction == null) ? null : biFunction.apply(object, object2);
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public String asString() {
/* 305 */               return this.field_41010.asString() + " * " + this.field_41010.asString() + " * " + this.field_41008.asString();
/*     */             }
/*     */             
/*     */             public String toString() {
/* 309 */               return asString();
/*     */             }
/*     */           });
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public <T1, T2, T3, R> TaskTriggerer<E, R> ap3(App<TaskTriggerer.K1<E>, Function3<T1, T2, T3, R>> app, App<TaskTriggerer.K1<E>, T1> app2, App<TaskTriggerer.K1<E>, T2> app3, App<TaskTriggerer.K1<E>, T3> app4) {
/* 320 */       TaskTriggerer.TaskFunction<E, T1> taskFunction = TaskTriggerer.getFunction(app2);
/* 321 */       TaskTriggerer.TaskFunction<E, T2> taskFunction2 = TaskTriggerer.getFunction(app3);
/* 322 */       TaskTriggerer.TaskFunction<E, T3> taskFunction3 = TaskTriggerer.getFunction(app4);
/* 323 */       TaskTriggerer.TaskFunction<E, Function3<T1, T2, T3, R>> taskFunction4 = TaskTriggerer.getFunction(app);
/* 324 */       return TaskTriggerer.of(new TaskTriggerer.TaskFunction<E, R>(this, taskFunction, taskFunction2, taskFunction3, taskFunction4)
/*     */           {
/*     */             public R run(ServerWorld world, E entity, long time) {
/* 327 */               T1 object = this.field_41012.run(world, entity, time);
/* 328 */               if (object == null) {
/* 329 */                 return null;
/*     */               }
/* 331 */               T2 object2 = this.field_41013.run(world, entity, time);
/* 332 */               if (object2 == null) {
/* 333 */                 return null;
/*     */               }
/* 335 */               T3 object3 = this.field_41014.run(world, entity, time);
/* 336 */               if (object3 == null) {
/* 337 */                 return null;
/*     */               }
/* 339 */               Function3<T1, T2, T3, R> function3 = this.field_41015.run(world, entity, time);
/* 340 */               return (R)((function3 == null) ? null : function3.apply(object, object2, object3));
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public String asString() {
/* 348 */               return this.field_41015.asString() + " * " + this.field_41015.asString() + " * " + this.field_41012.asString() + " * " + this.field_41013.asString();
/*     */             }
/*     */             
/*     */             public String toString() {
/* 352 */               return asString();
/*     */             }
/*     */           });
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public <T1, T2, T3, T4, R> TaskTriggerer<E, R> ap4(App<TaskTriggerer.K1<E>, Function4<T1, T2, T3, T4, R>> app, App<TaskTriggerer.K1<E>, T1> app2, App<TaskTriggerer.K1<E>, T2> app3, App<TaskTriggerer.K1<E>, T3> app4, App<TaskTriggerer.K1<E>, T4> app5)
/*     */     {
/* 364 */       TaskTriggerer.TaskFunction<E, T1> taskFunction = TaskTriggerer.getFunction(app2);
/* 365 */       TaskTriggerer.TaskFunction<E, T2> taskFunction2 = TaskTriggerer.getFunction(app3);
/* 366 */       TaskTriggerer.TaskFunction<E, T3> taskFunction3 = TaskTriggerer.getFunction(app4);
/* 367 */       TaskTriggerer.TaskFunction<E, T4> taskFunction4 = TaskTriggerer.getFunction(app5);
/* 368 */       TaskTriggerer.TaskFunction<E, Function4<T1, T2, T3, T4, R>> taskFunction5 = TaskTriggerer.getFunction(app);
/* 369 */       return TaskTriggerer.of(new TaskTriggerer.TaskFunction<E, R>(this, taskFunction, taskFunction2, taskFunction3, taskFunction4, taskFunction5)
/*     */           {
/*     */             public R run(ServerWorld world, E entity, long time)
/*     */             {
/* 373 */               T1 object = this.field_41017.run(world, entity, time);
/* 374 */               if (object == null) {
/* 375 */                 return null;
/*     */               }
/* 377 */               T2 object2 = this.field_41018.run(world, entity, time);
/* 378 */               if (object2 == null) {
/* 379 */                 return null;
/*     */               }
/* 381 */               T3 object3 = this.field_41019.run(world, entity, time);
/* 382 */               if (object3 == null) {
/* 383 */                 return null;
/*     */               }
/* 385 */               T4 object4 = this.field_41020.run(world, entity, time);
/* 386 */               if (object4 == null) {
/* 387 */                 return null;
/*     */               }
/* 389 */               Function4<T1, T2, T3, T4, R> function4 = this.field_41021.run(world, entity, time);
/* 390 */               return (R)((function4 == null) ? null : function4.apply(object, object2, object3, object4));
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public String asString() {
/* 399 */               return this.field_41021.asString() + " * " + this.field_41021.asString() + " * " + this.field_41017.asString() + " * " + this.field_41018.asString() + " * " + this.field_41019.asString();
/*     */             }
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
/*     */             public String toString()
/*     */             {
/* 443 */               return asString(); } }); } private static final class Mu<E extends LivingEntity> implements Applicative.Mu {} } class null implements TaskFunction<E, R> { null(TaskTriggerer.TaskContext taskContext, TaskTriggerer.TaskFunction taskFunction, TaskTriggerer.TaskFunction taskFunction2) {} public R run(ServerWorld world, E entity, long time) { A object = this.field_41002.run(world, entity, time); if (object == null) return null;  Function<A, R> function = this.field_41003.run(world, entity, time); return (function == null) ? null : function.apply(object); } public String asString() { return this.field_41003.asString() + " * " + this.field_41003.asString(); } public String toString() { return asString(); } } class null implements TaskFunction<E, R> { null(TaskTriggerer.TaskContext taskContext, TaskTriggerer.TaskFunction taskFunction, Function function) {} public R run(ServerWorld world, E entity, long time) { T object = this.field_41005.run(world, entity, time); return (object == null) ? null : this.field_41006.apply(object); } public String asString() { return this.field_41005.asString() + ".map[" + this.field_41005.asString() + "]"; } public String toString() { return asString(); } } class null implements TaskFunction<E, R> { null(TaskTriggerer.TaskContext taskContext, TaskTriggerer.TaskFunction taskFunction, TaskTriggerer.TaskFunction taskFunction2, TaskTriggerer.TaskFunction taskFunction3) {} public R run(ServerWorld world, E entity, long time) { A object = this.field_41008.run(world, entity, time); if (object == null) return null;  B object2 = this.field_41009.run(world, entity, time); if (object2 == null) return null;  BiFunction<A, B, R> biFunction = this.field_41010.run(world, entity, time); return (biFunction == null) ? null : biFunction.apply(object, object2); } public String asString() { return this.field_41010.asString() + " * " + this.field_41010.asString() + " * " + this.field_41008.asString(); } public String toString() { return asString(); } } class null implements TaskFunction<E, R> { null(TaskTriggerer.TaskContext taskContext, TaskTriggerer.TaskFunction taskFunction, TaskTriggerer.TaskFunction taskFunction2, TaskTriggerer.TaskFunction taskFunction3, TaskTriggerer.TaskFunction taskFunction4) {} public R run(ServerWorld world, E entity, long time) { T1 object = this.field_41012.run(world, entity, time); if (object == null) return null;  T2 object2 = this.field_41013.run(world, entity, time); if (object2 == null) return null;  T3 object3 = this.field_41014.run(world, entity, time); if (object3 == null) return null;  Function3<T1, T2, T3, R> function3 = this.field_41015.run(world, entity, time); return (R)((function3 == null) ? null : function3.apply(object, object2, object3)); } public String asString() { return this.field_41015.asString() + " * " + this.field_41015.asString() + " * " + this.field_41012.asString() + " * " + this.field_41013.asString(); } public String toString() { return asString(); } } class null implements TaskFunction<E, R> { public String toString() { return asString(); }
/*     */ 
/*     */     
/*     */     null(TaskTriggerer.TaskContext taskContext, TaskTriggerer.TaskFunction taskFunction, TaskTriggerer.TaskFunction taskFunction2, TaskTriggerer.TaskFunction taskFunction3, TaskTriggerer.TaskFunction taskFunction4, TaskTriggerer.TaskFunction taskFunction5) {}
/*     */     
/*     */     public R run(ServerWorld world, E entity, long time) {
/*     */       T1 object = this.field_41017.run(world, entity, time);
/*     */       if (object == null)
/*     */         return null; 
/*     */       T2 object2 = this.field_41018.run(world, entity, time);
/*     */       if (object2 == null)
/*     */         return null; 
/*     */       T3 object3 = this.field_41019.run(world, entity, time);
/*     */       if (object3 == null)
/*     */         return null; 
/*     */       T4 object4 = this.field_41020.run(world, entity, time);
/*     */       if (object4 == null)
/*     */         return null; 
/*     */       Function4<T1, T2, T3, T4, R> function4 = this.field_41021.run(world, entity, time);
/*     */       return (R)((function4 == null) ? null : function4.apply(object, object2, object3, object4));
/*     */     }
/*     */     
/*     */     public String asString() {
/*     */       return this.field_41021.asString() + " * " + this.field_41021.asString() + " * " + this.field_41017.asString() + " * " + this.field_41018.asString() + " * " + this.field_41019.asString();
/*     */     } }
/*     */ 
/*     */   
/*     */   private static final class Mu<E extends LivingEntity> implements Applicative.Mu {}
/*     */   
/*     */   private static final class Trigger<E extends LivingEntity> extends TaskTriggerer<E, Unit> {
/*     */     Trigger(TaskRunnable<? super E> taskRunnable) {
/*     */       super(new TaskTriggerer.TaskFunction<E, Unit>(taskRunnable) {
/*     */             @Nullable
/*     */             public Unit run(ServerWorld serverWorld, E livingEntity, long l) {
/*     */               return this.field_41024.trigger(serverWorld, livingEntity, l) ? Unit.INSTANCE : null;
/*     */             }
/*     */             
/*     */             public String asString() {
/*     */               return "T[" + String.valueOf(this.field_41024) + "]";
/*     */             }
/*     */           });
/*     */     }
/*     */   }
/*     */   
/*     */   class null implements TaskFunction<E, Unit> {
/*     */     null(TaskRunnable taskRunnable) {}
/*     */     
/*     */     @Nullable
/*     */     public Unit run(ServerWorld serverWorld, E livingEntity, long l) {
/*     */       return this.field_41024.trigger(serverWorld, livingEntity, l) ? Unit.INSTANCE : null;
/*     */     }
/*     */     
/*     */     public String asString() {
/*     */       return "T[" + String.valueOf(this.field_41024) + "]";
/*     */     }
/*     */   }
/*     */   
/*     */   private static interface TaskFunction<E extends LivingEntity, R> {
/*     */     @Nullable
/*     */     R run(ServerWorld param1ServerWorld, E param1E, long param1Long);
/*     */     
/*     */     String asString();
/*     */   }
/*     */   
/*     */   public static final class K1<E extends LivingEntity> implements com.mojang.datafixers.kinds.K1 {}
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\TaskTriggerer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */