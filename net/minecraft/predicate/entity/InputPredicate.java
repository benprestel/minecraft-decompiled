/*    */ package net.minecraft.predicate.entity;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function7;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.util.PlayerInput;
/*    */ 
/*    */ public final class InputPredicate extends Record {
/*    */   private final Optional<Boolean> forward;
/*    */   private final Optional<Boolean> backward;
/*    */   private final Optional<Boolean> left;
/*    */   private final Optional<Boolean> right;
/*    */   
/*    */   static {
/* 18 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.BOOL.optionalFieldOf("forward").forGetter(InputPredicate::forward), (App)Codec.BOOL.optionalFieldOf("backward").forGetter(InputPredicate::backward), (App)Codec.BOOL.optionalFieldOf("left").forGetter(InputPredicate::left), (App)Codec.BOOL.optionalFieldOf("right").forGetter(InputPredicate::right), (App)Codec.BOOL.optionalFieldOf("jump").forGetter(InputPredicate::jump), (App)Codec.BOOL.optionalFieldOf("sneak").forGetter(InputPredicate::sneak), (App)Codec.BOOL.optionalFieldOf("sprint").forGetter(InputPredicate::sprint)).apply((Applicative)instance, InputPredicate::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final Optional<Boolean> jump;
/*    */   
/*    */   private final Optional<Boolean> sneak;
/*    */   
/*    */   private final Optional<Boolean> sprint;
/*    */   
/*    */   public static final Codec<InputPredicate> CODEC;
/*    */   
/*    */   public boolean matches(PlayerInput playerInput) {
/* 31 */     return (keyMatches(this.forward, playerInput.forward()) && 
/* 32 */       keyMatches(this.backward, playerInput.backward()) && 
/* 33 */       keyMatches(this.left, playerInput.left()) && 
/* 34 */       keyMatches(this.right, playerInput.right()) && 
/* 35 */       keyMatches(this.jump, playerInput.jump()) && 
/* 36 */       keyMatches(this.sneak, playerInput.sneak()) && 
/* 37 */       keyMatches(this.sprint, playerInput.sprint()));
/*    */   }
/*    */   
/*    */   private boolean keyMatches(Optional<Boolean> keyPressed, boolean inputPressed) {
/* 41 */     return ((Boolean)keyPressed.<Boolean>map(pressed -> Boolean.valueOf((pressed.booleanValue() == bl))).orElse(Boolean.valueOf(true))).booleanValue();
/*    */   }
/*    */   
/*    */   public InputPredicate(Optional<Boolean> optional, Optional<Boolean> optional2, Optional<Boolean> optional3, Optional<Boolean> optional4, Optional<Boolean> optional5, Optional<Boolean> optional6, Optional<Boolean> optional7) {
/*    */     this.forward = optional;
/*    */     this.backward = optional2;
/*    */     this.left = optional3;
/*    */     this.right = optional4;
/*    */     this.jump = optional5;
/*    */     this.sneak = optional6;
/*    */     this.sprint = optional7;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/InputPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/InputPredicate;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/InputPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/InputPredicate;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/InputPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/entity/InputPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Optional<Boolean> forward() {
/*    */     return this.forward;
/*    */   }
/*    */   
/*    */   public Optional<Boolean> backward() {
/*    */     return this.backward;
/*    */   }
/*    */   
/*    */   public Optional<Boolean> left() {
/*    */     return this.left;
/*    */   }
/*    */   
/*    */   public Optional<Boolean> right() {
/*    */     return this.right;
/*    */   }
/*    */   
/*    */   public Optional<Boolean> jump() {
/*    */     return this.jump;
/*    */   }
/*    */   
/*    */   public Optional<Boolean> sneak() {
/*    */     return this.sneak;
/*    */   }
/*    */   
/*    */   public Optional<Boolean> sprint() {
/*    */     return this.sprint;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\InputPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */