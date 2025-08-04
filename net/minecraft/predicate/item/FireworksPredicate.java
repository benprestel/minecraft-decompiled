/*    */ package net.minecraft.predicate.item;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.component.ComponentType;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.FireworkExplosionComponent;
/*    */ import net.minecraft.component.type.FireworksComponent;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ import net.minecraft.predicate.collection.CollectionPredicate;
/*    */ import net.minecraft.predicate.component.ComponentSubPredicate;
/*    */ 
/*    */ public final class FireworksPredicate extends Record implements ComponentSubPredicate<FireworksComponent> {
/*    */   static {
/* 18 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)CollectionPredicate.createCodec(FireworkExplosionPredicate.Predicate.CODEC).optionalFieldOf("explosions").forGetter(FireworksPredicate::explosions), (App)NumberRange.IntRange.CODEC.optionalFieldOf("flight_duration", NumberRange.IntRange.ANY).forGetter(FireworksPredicate::flightDuration)).apply((Applicative)instance, FireworksPredicate::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final Optional<CollectionPredicate<FireworkExplosionComponent, FireworkExplosionPredicate.Predicate>> explosions;
/*    */   private final NumberRange.IntRange flightDuration;
/*    */   public static final Codec<FireworksPredicate> CODEC;
/*    */   
/*    */   public ComponentType<FireworksComponent> getComponentType() {
/* 27 */     return DataComponentTypes.FIREWORKS;
/*    */   }
/*    */   
/*    */   public boolean test(FireworksComponent fireworksComponent) {
/* 31 */     if (this.explosions.isPresent() && !((CollectionPredicate)this.explosions.get()).test(fireworksComponent.explosions()))
/* 32 */       return false; 
/* 33 */     return !!this.flightDuration.test(fireworksComponent.flightDuration());
/*    */   }
/*    */   
/*    */   public FireworksPredicate(Optional<CollectionPredicate<FireworkExplosionComponent, FireworkExplosionPredicate.Predicate>> optional, NumberRange.IntRange intRange) {
/*    */     this.explosions = optional;
/*    */     this.flightDuration = intRange;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/item/FireworksPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/FireworksPredicate;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/item/FireworksPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/FireworksPredicate;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/item/FireworksPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/item/FireworksPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Optional<CollectionPredicate<FireworkExplosionComponent, FireworkExplosionPredicate.Predicate>> explosions() {
/*    */     return this.explosions;
/*    */   }
/*    */   
/*    */   public NumberRange.IntRange flightDuration() {
/*    */     return this.flightDuration;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\item\FireworksPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */