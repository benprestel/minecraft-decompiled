/*    */ package net.minecraft.predicate.item;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ 
/*    */ public final class DamagePredicate extends Record implements ComponentPredicate {
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)NumberRange.IntRange.CODEC.optionalFieldOf("durability", NumberRange.IntRange.ANY).forGetter(DamagePredicate::durability), (App)NumberRange.IntRange.CODEC.optionalFieldOf("damage", NumberRange.IntRange.ANY).forGetter(DamagePredicate::damage)).apply((Applicative)instance, DamagePredicate::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final NumberRange.IntRange durability;
/*    */   private final NumberRange.IntRange damage;
/*    */   public static final Codec<DamagePredicate> CODEC;
/*    */   
/*    */   public boolean test(ComponentsAccess components) {
/* 21 */     Integer integer = (Integer)components.get(DataComponentTypes.DAMAGE);
/* 22 */     if (integer == null) {
/* 23 */       return false;
/*    */     }
/* 25 */     int i = ((Integer)components.getOrDefault(DataComponentTypes.MAX_DAMAGE, Integer.valueOf(0))).intValue();
/* 26 */     return !this.durability.test(i - integer.intValue()) ? false : (!!this.damage.test(integer.intValue()));
/*    */   }
/*    */ 
/*    */   
/*    */   public static DamagePredicate durability(NumberRange.IntRange durability) {
/* 31 */     return new DamagePredicate(durability, NumberRange.IntRange.ANY);
/*    */   }
/*    */   
/*    */   public DamagePredicate(NumberRange.IntRange intRange, NumberRange.IntRange intRange2) {
/*    */     this.durability = intRange;
/*    */     this.damage = intRange2;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/item/DamagePredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/DamagePredicate;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/item/DamagePredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/DamagePredicate;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/item/DamagePredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/item/DamagePredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public NumberRange.IntRange durability() {
/*    */     return this.durability;
/*    */   }
/*    */   
/*    */   public NumberRange.IntRange damage() {
/*    */     return this.damage;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\item\DamagePredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */