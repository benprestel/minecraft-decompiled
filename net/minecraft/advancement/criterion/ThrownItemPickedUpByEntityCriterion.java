/*    */ package net.minecraft.advancement.criterion;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.advancement.AdvancementCriterion;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicateValidator;
/*    */ import net.minecraft.predicate.item.ItemPredicate;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ 
/*    */ public class ThrownItemPickedUpByEntityCriterion extends AbstractCriterion<ThrownItemPickedUpByEntityCriterion.Conditions> {
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 20 */     return Conditions.CODEC;
/*    */   }
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, ItemStack stack, @Nullable Entity entity) {
/* 24 */     LootContext lootContext = EntityPredicate.createAdvancementEntityLootContext(player, entity);
/* 25 */     trigger(player, conditions -> conditions.test(serverPlayerEntity, itemStack, lootContext));
/*    */   }
/*    */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player;
/*    */     private final Optional<ItemPredicate> item;
/*    */     
/*    */     static {
/* 31 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)ItemPredicate.CODEC.optionalFieldOf("item").forGetter(Conditions::item), (App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("entity").forGetter(Conditions::entity)).apply((Applicative)instance, Conditions::new));
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     private final Optional<LootContextPredicate> entity;
/*    */     
/*    */     public static final Codec<Conditions> CODEC;
/*    */ 
/*    */     
/*    */     public static AdvancementCriterion<Conditions> createThrownItemPickedUpByEntity(LootContextPredicate player, Optional<ItemPredicate> item, Optional<LootContextPredicate> entity) {
/* 42 */       return Criteria.THROWN_ITEM_PICKED_UP_BY_ENTITY.create(new Conditions(Optional.of(player), item, entity));
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     public static AdvancementCriterion<Conditions> createThrownItemPickedUpByPlayer(Optional<LootContextPredicate> playerPredicate, Optional<ItemPredicate> item, Optional<LootContextPredicate> entity) {
/* 48 */       return Criteria.THROWN_ITEM_PICKED_UP_BY_PLAYER.create(new Conditions(playerPredicate, item, entity));
/*    */     }
/*    */     
/*    */     public boolean test(ServerPlayerEntity player, ItemStack stack, LootContext entity) {
/* 52 */       if (this.item.isPresent() && !((ItemPredicate)this.item.get()).test(stack))
/* 53 */         return false; 
/* 54 */       return !(this.entity.isPresent() && !((LootContextPredicate)this.entity.get()).test(entity));
/*    */     }
/*    */ 
/*    */     
/*    */     public void validate(LootContextPredicateValidator validator) {
/* 59 */       super.validate(validator);
/* 60 */       validator.validateEntityPredicate(this.entity, "entity");
/*    */     }
/*    */     
/*    */     public Conditions(Optional<LootContextPredicate> playerPredicate, Optional<ItemPredicate> item, Optional<LootContextPredicate> entity) {
/*    */       this.player = playerPredicate;
/*    */       this.item = item;
/*    */       this.entity = entity;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/ThrownItemPickedUpByEntityCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/ThrownItemPickedUpByEntityCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/ThrownItemPickedUpByEntityCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/ThrownItemPickedUpByEntityCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/ThrownItemPickedUpByEntityCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/ThrownItemPickedUpByEntityCriterion$Conditions;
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
/*    */     public Optional<LootContextPredicate> entity() {
/*    */       return this.entity;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\ThrownItemPickedUpByEntityCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */