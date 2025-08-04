/*     */ package net.minecraft.world.event;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Emitter
/*     */   extends Record
/*     */ {
/*     */   @Nullable
/*     */   private final Entity sourceEntity;
/*     */   @Nullable
/*     */   private final BlockState affectedState;
/*     */   
/*     */   public Emitter(@Nullable Entity entity, @Nullable BlockState blockState) {
/*     */     this.sourceEntity = entity;
/*     */     this.affectedState = blockState;
/*     */   }
/*     */   
/*     */   public static Emitter of(@Nullable Entity sourceEntity) {
/*  94 */     return new Emitter(sourceEntity, null);
/*     */   }
/*     */   
/*     */   public static Emitter of(@Nullable BlockState affectedState) {
/*  98 */     return new Emitter(null, affectedState);
/*     */   }
/*     */   
/*     */   public static Emitter of(@Nullable Entity sourceEntity, @Nullable BlockState affectedState) {
/* 102 */     return new Emitter(sourceEntity, affectedState);
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/event/GameEvent$Emitter;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/event/GameEvent$Emitter;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/event/GameEvent$Emitter;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/event/GameEvent$Emitter;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/event/GameEvent$Emitter;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/world/event/GameEvent$Emitter;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Entity sourceEntity() {
/*     */     return this.sourceEntity;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public BlockState affectedState() {
/*     */     return this.affectedState;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\event\GameEvent$Emitter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */