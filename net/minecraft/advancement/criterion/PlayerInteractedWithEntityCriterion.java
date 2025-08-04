/*    */ package net.minecraft.advancement.criterion;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.advancement.AdvancementCriterion;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicateValidator;
/*    */ import net.minecraft.predicate.item.ItemPredicate;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ 
/*    */ public class PlayerInteractedWithEntityCriterion extends AbstractCriterion<PlayerInteractedWithEntityCriterion.Conditions> {
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 19 */     return Conditions.CODEC;
/*    */   }
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, ItemStack stack, Entity entity) {
/* 23 */     LootContext lootContext = EntityPredicate.createAdvancementEntityLootContext(player, entity);
/* 24 */     trigger(player, conditions -> conditions.test(itemStack, lootContext));
/*    */   }
/*    */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player;
/*    */     private final Optional<ItemPredicate> item;
/*    */     
/*    */     static {
/* 30 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)ItemPredicate.CODEC.optionalFieldOf("item").forGetter(Conditions::item), (App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("entity").forGetter(Conditions::entity)).apply((Applicative)instance, Conditions::new));
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     private final Optional<LootContextPredicate> entity;
/*    */     
/*    */     public static final Codec<Conditions> CODEC;
/*    */ 
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(Optional<LootContextPredicate> playerPredicate, ItemPredicate.Builder item, Optional<LootContextPredicate> entity) {
/* 41 */       return Criteria.PLAYER_INTERACTED_WITH_ENTITY.create(new Conditions(playerPredicate, Optional.of(item.build()), entity));
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     public static AdvancementCriterion<Conditions> createPlayerShearedEquipment(Optional<LootContextPredicate> playerPredicate, ItemPredicate.Builder item, Optional<LootContextPredicate> entity) {
/* 47 */       return Criteria.PLAYER_SHEARED_EQUIPMENT.create(new Conditions(playerPredicate, Optional.of(item.build()), entity));
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     public static AdvancementCriterion<Conditions> createPlayerShearedEquipment(ItemPredicate.Builder item, Optional<LootContextPredicate> entity) {
/* 53 */       return Criteria.PLAYER_SHEARED_EQUIPMENT.create(new Conditions(Optional.empty(), Optional.of(item.build()), entity));
/*    */     }
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(ItemPredicate.Builder item, Optional<LootContextPredicate> entity) {
/* 57 */       return create(Optional.empty(), item, entity);
/*    */     }
/*    */     
/*    */     public boolean test(ItemStack stack, LootContext entity) {
/* 61 */       if (this.item.isPresent() && !((ItemPredicate)this.item.get()).test(stack))
/* 62 */         return false; 
/* 63 */       return (this.entity.isEmpty() || ((LootContextPredicate)this.entity.get()).test(entity));
/*    */     }
/*    */ 
/*    */     
/*    */     public void validate(LootContextPredicateValidator validator) {
/* 68 */       super.validate(validator);
/* 69 */       validator.validateEntityPredicate(this.entity, "entity");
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
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/PlayerInteractedWithEntityCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/PlayerInteractedWithEntityCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/PlayerInteractedWithEntityCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/PlayerInteractedWithEntityCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/PlayerInteractedWithEntityCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/PlayerInteractedWithEntityCriterion$Conditions;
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


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\PlayerInteractedWithEntityCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */