/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.K1;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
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
/*     */ final class QueryMemory<E extends LivingEntity, F extends K1, Value>
/*     */   extends TaskTriggerer<E, MemoryQueryResult<F, Value>>
/*     */ {
/*     */   QueryMemory(MemoryQuery<F, Value> query) {
/* 155 */     super(new TaskTriggerer.TaskFunction<E, MemoryQueryResult<F, Value>>(query) {
/*     */           public MemoryQueryResult<F, Value> run(ServerWorld serverWorld, E livingEntity, long l) {
/* 157 */             Brain<?> brain = livingEntity.getBrain();
/* 158 */             Optional<Value> optional = brain.getOptionalMemory(this.field_41023.memory());
/* 159 */             return (optional == null) ? null : this.field_41023.toQueryResult(brain, optional);
/*     */           }
/*     */ 
/*     */           
/*     */           public String asString() {
/* 164 */             return "M[" + String.valueOf(this.field_41023) + "]";
/*     */           }
/*     */           
/*     */           public String toString() {
/* 168 */             return asString();
/*     */           }
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\TaskTriggerer$QueryMemory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */