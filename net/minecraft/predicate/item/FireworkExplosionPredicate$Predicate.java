/*    */ package net.minecraft.predicate.item;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.component.type.FireworkExplosionComponent;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Predicate
/*    */   extends Record
/*    */   implements Predicate<FireworkExplosionComponent>
/*    */ {
/*    */   private final Optional<FireworkExplosionComponent.Type> shape;
/*    */   private final Optional<Boolean> twinkle;
/*    */   private final Optional<Boolean> trail;
/*    */   public static final Codec<Predicate> CODEC;
/*    */   
/*    */   static {
/* 27 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)FireworkExplosionComponent.Type.CODEC.optionalFieldOf("shape").forGetter(Predicate::shape), (App)Codec.BOOL.optionalFieldOf("has_twinkle").forGetter(Predicate::twinkle), (App)Codec.BOOL.optionalFieldOf("has_trail").forGetter(Predicate::trail)).apply((Applicative)instance, Predicate::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<Boolean> trail() {
/*    */     return this.trail;
/*    */   }
/*    */   
/*    */   public boolean test(FireworkExplosionComponent fireworkExplosionComponent) {
/* 36 */     if (this.shape.isPresent() && this.shape.get() != fireworkExplosionComponent.shape()) {
/* 37 */       return false;
/*    */     }
/* 39 */     if (this.twinkle.isPresent() && ((Boolean)this.twinkle.get()).booleanValue() != fireworkExplosionComponent.hasTwinkle())
/* 40 */       return false; 
/* 41 */     return !(this.trail.isPresent() && ((Boolean)this.trail.get()).booleanValue() != fireworkExplosionComponent.hasTrail());
/*    */   }
/*    */   
/*    */   public Optional<Boolean> twinkle() {
/*    */     return this.twinkle;
/*    */   }
/*    */   
/*    */   public Optional<FireworkExplosionComponent.Type> shape() {
/*    */     return this.shape;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/item/FireworkExplosionPredicate$Predicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/item/FireworkExplosionPredicate$Predicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/item/FireworkExplosionPredicate$Predicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/FireworkExplosionPredicate$Predicate;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/item/FireworkExplosionPredicate$Predicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/FireworkExplosionPredicate$Predicate;
/*    */   }
/*    */   
/*    */   public Predicate(Optional<FireworkExplosionComponent.Type> optional, Optional<Boolean> optional2, Optional<Boolean> optional3) {
/*    */     this.shape = optional;
/*    */     this.twinkle = optional2;
/*    */     this.trail = optional3;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\item\FireworkExplosionPredicate$Predicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */