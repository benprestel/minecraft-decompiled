/*    */ package net.minecraft.entity.ai.brain;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Const;
/*    */ import com.mojang.datafixers.kinds.IdF;
/*    */ import com.mojang.datafixers.kinds.OptionalBox;
/*    */ import com.mojang.datafixers.util.Unit;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface MemoryQuery<F extends com.mojang.datafixers.kinds.K1, Value>
/*    */ {
/*    */   MemoryModuleType<Value> memory();
/*    */   
/*    */   MemoryModuleState getState();
/*    */   
/*    */   @Nullable
/*    */   MemoryQueryResult<F, Value> toQueryResult(Brain<?> paramBrain, java.util.Optional<Value> paramOptional);
/*    */   
/*    */   public static final class Absent<Value>
/*    */     extends Record
/*    */     implements MemoryQuery<Const.Mu<Unit>, Value>
/*    */   {
/*    */     private final MemoryModuleType<Value> memory;
/*    */     
/*    */     public Absent(MemoryModuleType<Value> memoryModuleType) {
/*    */       this.memory = memoryModuleType;
/*    */     }
/*    */     
/*    */     public MemoryModuleState getState() {
/* 35 */       return MemoryModuleState.VALUE_ABSENT;
/*    */     }
/*    */     public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/ai/brain/MemoryQuery$Absent;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/entity/ai/brain/MemoryQuery$Absent;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/entity/ai/brain/MemoryQuery$Absent<TValue;>; }
/*    */     public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/ai/brain/MemoryQuery$Absent;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/entity/ai/brain/MemoryQuery$Absent;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/entity/ai/brain/MemoryQuery$Absent<TValue;>; } public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/ai/brain/MemoryQuery$Absent;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/entity/ai/brain/MemoryQuery$Absent;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	8	0	this	Lnet/minecraft/entity/ai/brain/MemoryQuery$Absent<TValue;>;
/* 40 */     } public MemoryQueryResult<Const.Mu<Unit>, Value> toQueryResult(Brain<?> brain, java.util.Optional<Value> value) { if (value.isPresent()) return null;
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
/* 75 */       return new MemoryQueryResult<>(brain, this.memory, (App<Const.Mu<Unit>, Value>)Const.create(Unit.INSTANCE)); } public MemoryModuleType<Value> memory() { return this.memory; } } public static final class Optional<Value> extends Record implements MemoryQuery<OptionalBox.Mu, Value> { private final MemoryModuleType<Value> memory; public Optional(MemoryModuleType<Value> memoryModuleType) { this.memory = memoryModuleType; } public MemoryModuleState getState() { return MemoryModuleState.REGISTERED; } public MemoryQueryResult<OptionalBox.Mu, Value> toQueryResult(Brain<?> brain, java.util.Optional<Value> value) { return new MemoryQueryResult<>(brain, this.memory, (App<OptionalBox.Mu, Value>)OptionalBox.create(value)); } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/ai/brain/MemoryQuery$Optional;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/entity/ai/brain/MemoryQuery$Optional;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/entity/ai/brain/MemoryQuery$Optional<TValue;>; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/ai/brain/MemoryQuery$Optional;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/entity/ai/brain/MemoryQuery$Optional;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/entity/ai/brain/MemoryQuery$Optional<TValue;>; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/ai/brain/MemoryQuery$Optional;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/entity/ai/brain/MemoryQuery$Optional;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/* 75 */       //   0	8	0	this	Lnet/minecraft/entity/ai/brain/MemoryQuery$Optional<TValue;>; } public MemoryModuleType<Value> memory() { return this.memory; } } public static final class Value<Value> extends Record implements MemoryQuery<IdF.Mu, Value> { public MemoryQueryResult<IdF.Mu, Value> toQueryResult(Brain<?> brain, java.util.Optional<Value> value) { return value.isEmpty() ? null : new MemoryQueryResult<>(brain, this.memory, (App<IdF.Mu, Value>)IdF.create(value.get())); }
/*    */ 
/*    */     
/*    */     private final MemoryModuleType<Value> memory;
/*    */     
/*    */     public Value(MemoryModuleType<Value> memoryModuleType) {
/*    */       this.memory = memoryModuleType;
/*    */     }
/*    */     
/*    */     public MemoryModuleState getState() {
/*    */       return MemoryModuleState.VALUE_PRESENT;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/ai/brain/MemoryQuery$Value;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/entity/ai/brain/MemoryQuery$Value;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/entity/ai/brain/MemoryQuery$Value<TValue;>;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/ai/brain/MemoryQuery$Value;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/entity/ai/brain/MemoryQuery$Value;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/entity/ai/brain/MemoryQuery$Value<TValue;>;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/ai/brain/MemoryQuery$Value;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/entity/ai/brain/MemoryQuery$Value;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	8	0	this	Lnet/minecraft/entity/ai/brain/MemoryQuery$Value<TValue;>;
/*    */     }
/*    */     
/*    */     public MemoryModuleType<Value> memory() {
/*    */       return this.memory;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\MemoryQuery.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */