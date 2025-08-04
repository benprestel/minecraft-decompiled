/*    */ package net.minecraft.entity.ai.brain;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.K1;
/*    */ import java.util.Optional;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class MemoryQueryResult<F extends K1, Value>
/*    */ {
/*    */   private final Brain<?> brain;
/*    */   private final MemoryModuleType<Value> memory;
/*    */   private final App<F, Value> value;
/*    */   
/*    */   public MemoryQueryResult(Brain<?> brain, MemoryModuleType<Value> memory, App<F, Value> value) {
/* 25 */     this.brain = brain;
/* 26 */     this.memory = memory;
/* 27 */     this.value = value;
/*    */   }
/*    */   
/*    */   public App<F, Value> getValue() {
/* 31 */     return this.value;
/*    */   }
/*    */   
/*    */   public void remember(Value value) {
/* 35 */     this.brain.remember(this.memory, Optional.of(value));
/*    */   }
/*    */   
/*    */   public void remember(Optional<Value> value) {
/* 39 */     this.brain.remember(this.memory, value);
/*    */   }
/*    */   
/*    */   public void remember(Value value, long expiry) {
/* 43 */     this.brain.remember(this.memory, value, expiry);
/*    */   }
/*    */   
/*    */   public void forget() {
/* 47 */     this.brain.forget(this.memory);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\MemoryQueryResult.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */