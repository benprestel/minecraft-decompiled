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
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.MemoryQuery;
/*     */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*     */ import net.minecraft.server.world.ServerWorld;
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
/*     */ public final class TaskContext<E extends LivingEntity>
/*     */   implements Applicative<TaskTriggerer.K1<E>, TaskTriggerer.TaskContext.Mu<E>>
/*     */ {
/*     */   public <Value> Optional<Value> getOptionalValue(MemoryQueryResult<OptionalBox.Mu, Value> result) {
/* 200 */     return OptionalBox.unbox(result.getValue());
/*     */   }
/*     */   
/*     */   public <Value> Value getValue(MemoryQueryResult<IdF.Mu, Value> result) {
/* 204 */     return (Value)IdF.get(result.getValue());
/*     */   }
/*     */   
/*     */   public <Value> TaskTriggerer<E, MemoryQueryResult<OptionalBox.Mu, Value>> queryMemoryOptional(MemoryModuleType<Value> type) {
/* 208 */     return new TaskTriggerer.QueryMemory<>((MemoryQuery<OptionalBox.Mu, Value>)new MemoryQuery.Optional(type));
/*     */   }
/*     */   
/*     */   public <Value> TaskTriggerer<E, MemoryQueryResult<IdF.Mu, Value>> queryMemoryValue(MemoryModuleType<Value> type) {
/* 212 */     return new TaskTriggerer.QueryMemory<>((MemoryQuery<IdF.Mu, Value>)new MemoryQuery.Value(type));
/*     */   }
/*     */   
/*     */   public <Value> TaskTriggerer<E, MemoryQueryResult<Const.Mu<Unit>, Value>> queryMemoryAbsent(MemoryModuleType<Value> type) {
/* 216 */     return new TaskTriggerer.QueryMemory<>((MemoryQuery<Const.Mu<Unit>, Value>)new MemoryQuery.Absent(type));
/*     */   }
/*     */   
/*     */   public TaskTriggerer<E, Unit> trigger(TaskRunnable<? super E> runnable) {
/* 220 */     return new TaskTriggerer.Trigger<>(runnable);
/*     */   }
/*     */   
/*     */   public <A> TaskTriggerer<E, A> point(A object) {
/* 224 */     return new TaskTriggerer.Supply<>(object);
/*     */   }
/*     */   
/*     */   public <A> TaskTriggerer<E, A> supply(Supplier<String> nameSupplier, A value) {
/* 228 */     return new TaskTriggerer.Supply<>(value, nameSupplier);
/*     */   }
/*     */ 
/*     */   
/*     */   public <A, R> Function<App<TaskTriggerer.K1<E>, A>, App<TaskTriggerer.K1<E>, R>> lift1(App<TaskTriggerer.K1<E>, Function<A, R>> app) {
/* 233 */     return app2 -> {
/*     */         TaskTriggerer.TaskFunction<E, A> taskFunction = TaskTriggerer.getFunction(app2);
/*     */         TaskTriggerer.TaskFunction<E, Function<A, R>> taskFunction2 = TaskTriggerer.getFunction(app);
/*     */         return TaskTriggerer.of(new TaskTriggerer.TaskFunction<E, R>(this, taskFunction, taskFunction2)
/*     */             {
/*     */               public R run(ServerWorld world, E entity, long time) {
/* 239 */                 A object = this.field_41002.run(world, entity, time);
/* 240 */                 if (object == null) {
/* 241 */                   return null;
/*     */                 }
/* 243 */                 Function<A, R> function = this.field_41003.run(world, entity, time);
/* 244 */                 return (function == null) ? null : function.apply(object);
/*     */               }
/*     */ 
/*     */ 
/*     */               
/*     */               public String asString() {
/* 250 */                 return this.field_41003.asString() + " * " + this.field_41003.asString();
/*     */               }
/*     */               
/*     */               public String toString() {
/* 254 */                 return asString();
/*     */               }
/*     */             });
/*     */       };
/*     */   }
/*     */   
/*     */   public <T, R> TaskTriggerer<E, R> map(Function<? super T, ? extends R> function, App<TaskTriggerer.K1<E>, T> app) {
/* 261 */     TaskTriggerer.TaskFunction<E, T> taskFunction = TaskTriggerer.getFunction(app);
/* 262 */     return TaskTriggerer.of(new TaskTriggerer.TaskFunction<E, R>(this, taskFunction, function)
/*     */         {
/*     */           public R run(ServerWorld world, E entity, long time) {
/* 265 */             T object = this.field_41005.run(world, entity, time);
/* 266 */             return (object == null) ? null : this.field_41006.apply(object);
/*     */           }
/*     */ 
/*     */           
/*     */           public String asString() {
/* 271 */             return this.field_41005.asString() + ".map[" + this.field_41005.asString() + "]";
/*     */           }
/*     */           
/*     */           public String toString() {
/* 275 */             return asString();
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <A, B, R> TaskTriggerer<E, R> ap2(App<TaskTriggerer.K1<E>, BiFunction<A, B, R>> app, App<TaskTriggerer.K1<E>, A> app2, App<TaskTriggerer.K1<E>, B> app3) {
/* 283 */     TaskTriggerer.TaskFunction<E, A> taskFunction = TaskTriggerer.getFunction(app2);
/* 284 */     TaskTriggerer.TaskFunction<E, B> taskFunction2 = TaskTriggerer.getFunction(app3);
/* 285 */     TaskTriggerer.TaskFunction<E, BiFunction<A, B, R>> taskFunction3 = TaskTriggerer.getFunction(app);
/* 286 */     return TaskTriggerer.of(new TaskTriggerer.TaskFunction<E, R>(this, taskFunction, taskFunction2, taskFunction3)
/*     */         {
/*     */           public R run(ServerWorld world, E entity, long time) {
/* 289 */             A object = this.field_41008.run(world, entity, time);
/* 290 */             if (object == null) {
/* 291 */               return null;
/*     */             }
/* 293 */             B object2 = this.field_41009.run(world, entity, time);
/* 294 */             if (object2 == null) {
/* 295 */               return null;
/*     */             }
/* 297 */             BiFunction<A, B, R> biFunction = this.field_41010.run(world, entity, time);
/* 298 */             return (biFunction == null) ? null : biFunction.apply(object, object2);
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public String asString() {
/* 305 */             return this.field_41010.asString() + " * " + this.field_41010.asString() + " * " + this.field_41008.asString();
/*     */           }
/*     */           
/*     */           public String toString() {
/* 309 */             return asString();
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public <T1, T2, T3, R> TaskTriggerer<E, R> ap3(App<TaskTriggerer.K1<E>, Function3<T1, T2, T3, R>> app, App<TaskTriggerer.K1<E>, T1> app2, App<TaskTriggerer.K1<E>, T2> app3, App<TaskTriggerer.K1<E>, T3> app4) {
/* 320 */     TaskTriggerer.TaskFunction<E, T1> taskFunction = TaskTriggerer.getFunction(app2);
/* 321 */     TaskTriggerer.TaskFunction<E, T2> taskFunction2 = TaskTriggerer.getFunction(app3);
/* 322 */     TaskTriggerer.TaskFunction<E, T3> taskFunction3 = TaskTriggerer.getFunction(app4);
/* 323 */     TaskTriggerer.TaskFunction<E, Function3<T1, T2, T3, R>> taskFunction4 = TaskTriggerer.getFunction(app);
/* 324 */     return TaskTriggerer.of(new TaskTriggerer.TaskFunction<E, R>(this, taskFunction, taskFunction2, taskFunction3, taskFunction4)
/*     */         {
/*     */           public R run(ServerWorld world, E entity, long time) {
/* 327 */             T1 object = this.field_41012.run(world, entity, time);
/* 328 */             if (object == null) {
/* 329 */               return null;
/*     */             }
/* 331 */             T2 object2 = this.field_41013.run(world, entity, time);
/* 332 */             if (object2 == null) {
/* 333 */               return null;
/*     */             }
/* 335 */             T3 object3 = this.field_41014.run(world, entity, time);
/* 336 */             if (object3 == null) {
/* 337 */               return null;
/*     */             }
/* 339 */             Function3<T1, T2, T3, R> function3 = this.field_41015.run(world, entity, time);
/* 340 */             return (R)((function3 == null) ? null : function3.apply(object, object2, object3));
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public String asString() {
/* 348 */             return this.field_41015.asString() + " * " + this.field_41015.asString() + " * " + this.field_41012.asString() + " * " + this.field_41013.asString();
/*     */           }
/*     */           
/*     */           public String toString() {
/* 352 */             return asString();
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public <T1, T2, T3, T4, R> TaskTriggerer<E, R> ap4(App<TaskTriggerer.K1<E>, Function4<T1, T2, T3, T4, R>> app, App<TaskTriggerer.K1<E>, T1> app2, App<TaskTriggerer.K1<E>, T2> app3, App<TaskTriggerer.K1<E>, T3> app4, App<TaskTriggerer.K1<E>, T4> app5) {
/* 364 */     TaskTriggerer.TaskFunction<E, T1> taskFunction = TaskTriggerer.getFunction(app2);
/* 365 */     TaskTriggerer.TaskFunction<E, T2> taskFunction2 = TaskTriggerer.getFunction(app3);
/* 366 */     TaskTriggerer.TaskFunction<E, T3> taskFunction3 = TaskTriggerer.getFunction(app4);
/* 367 */     TaskTriggerer.TaskFunction<E, T4> taskFunction4 = TaskTriggerer.getFunction(app5);
/* 368 */     TaskTriggerer.TaskFunction<E, Function4<T1, T2, T3, T4, R>> taskFunction5 = TaskTriggerer.getFunction(app);
/* 369 */     return TaskTriggerer.of(new TaskTriggerer.TaskFunction<E, R>(this, taskFunction, taskFunction2, taskFunction3, taskFunction4, taskFunction5)
/*     */         {
/*     */           public R run(ServerWorld world, E entity, long time)
/*     */           {
/* 373 */             T1 object = this.field_41017.run(world, entity, time);
/* 374 */             if (object == null) {
/* 375 */               return null;
/*     */             }
/* 377 */             T2 object2 = this.field_41018.run(world, entity, time);
/* 378 */             if (object2 == null) {
/* 379 */               return null;
/*     */             }
/* 381 */             T3 object3 = this.field_41019.run(world, entity, time);
/* 382 */             if (object3 == null) {
/* 383 */               return null;
/*     */             }
/* 385 */             T4 object4 = this.field_41020.run(world, entity, time);
/* 386 */             if (object4 == null) {
/* 387 */               return null;
/*     */             }
/* 389 */             Function4<T1, T2, T3, T4, R> function4 = this.field_41021.run(world, entity, time);
/* 390 */             return (R)((function4 == null) ? null : function4.apply(object, object2, object3, object4));
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public String asString() {
/* 399 */             return this.field_41021.asString() + " * " + this.field_41021.asString() + " * " + this.field_41017.asString() + " * " + this.field_41018.asString() + " * " + this.field_41019.asString();
/*     */           }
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
/*     */           public String toString() {
/* 443 */             return asString();
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   private static final class Mu<E extends LivingEntity> implements Applicative.Mu {}
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\TaskTriggerer$TaskContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */