/*    */ package net.minecraft.advancement.criterion;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.advancement.AdvancementCriterion;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.predicate.item.ItemPredicate;
/*    */ 
/*    */ public class ItemDurabilityChangedCriterion extends AbstractCriterion<ItemDurabilityChangedCriterion.Conditions> {
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 17 */     return Conditions.CODEC;
/*    */   }
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, ItemStack stack, int durability) {
/* 21 */     trigger(player, conditions -> conditions.matches(itemStack, i));
/*    */   }
/*    */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player;
/*    */     private final Optional<ItemPredicate> item;
/*    */     
/*    */     static {
/* 27 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)ItemPredicate.CODEC.optionalFieldOf("item").forGetter(Conditions::item), (App)NumberRange.IntRange.CODEC.optionalFieldOf("durability", NumberRange.IntRange.ANY).forGetter(Conditions::durability), (App)NumberRange.IntRange.CODEC.optionalFieldOf("delta", NumberRange.IntRange.ANY).forGetter(Conditions::delta)).apply((Applicative)instance, Conditions::new));
/*    */     }
/*    */ 
/*    */     
/*    */     private final NumberRange.IntRange durability;
/*    */     
/*    */     private final NumberRange.IntRange delta;
/*    */     public static final Codec<Conditions> CODEC;
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(Optional<ItemPredicate> item, NumberRange.IntRange durability) {
/* 37 */       return create(Optional.empty(), item, durability);
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(Optional<LootContextPredicate> playerPredicate, Optional<ItemPredicate> item, NumberRange.IntRange durability) {
/* 43 */       return Criteria.ITEM_DURABILITY_CHANGED.create(new Conditions(playerPredicate, item, durability, NumberRange.IntRange.ANY));
/*    */     }
/*    */     
/*    */     public boolean matches(ItemStack stack, int durability) {
/* 47 */       if (this.item.isPresent() && !((ItemPredicate)this.item.get()).test(stack)) {
/* 48 */         return false;
/*    */       }
/* 50 */       return !this.durability.test(stack.getMaxDamage() - durability) ? false : (!!this.delta.test(stack.getDamage() - durability));
/*    */     }
/*    */     
/*    */     public Conditions(Optional<LootContextPredicate> playerPredicate, Optional<ItemPredicate> item, NumberRange.IntRange durability, NumberRange.IntRange delta) {
/*    */       this.player = playerPredicate;
/*    */       this.item = item;
/*    */       this.durability = durability;
/*    */       this.delta = delta;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/ItemDurabilityChangedCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/ItemDurabilityChangedCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/ItemDurabilityChangedCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/ItemDurabilityChangedCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/ItemDurabilityChangedCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/ItemDurabilityChangedCriterion$Conditions;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> player() {
/*    */       return this.player;
/*    */     }
/*    */     
/*    */     public Optional<ItemPredicate> item() {
/*    */       return this.item;
/*    */     }
/*    */     
/*    */     public NumberRange.IntRange durability() {
/*    */       return this.durability;
/*    */     }
/*    */     
/*    */     public NumberRange.IntRange delta() {
/*    */       return this.delta;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\ItemDurabilityChangedCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */