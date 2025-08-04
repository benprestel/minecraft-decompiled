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
/*    */ public class VillagerTradeCriterion extends AbstractCriterion<VillagerTradeCriterion.Conditions> {
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 19 */     return Conditions.CODEC;
/*    */   }
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, MerchantEntity merchant, ItemStack stack) {
/* 23 */     LootContext lootContext = EntityPredicate.createAdvancementEntityLootContext(player, (Entity)merchant);
/* 24 */     trigger(player, conditions -> conditions.matches(lootContext, itemStack));
/*    */   }
/*    */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player;
/*    */     private final Optional<LootContextPredicate> villager;
/*    */     
/*    */     static {
/* 30 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("villager").forGetter(Conditions::villager), (App)ItemPredicate.CODEC.optionalFieldOf("item").forGetter(Conditions::item)).apply((Applicative)instance, Conditions::new));
/*    */     }
/*    */ 
/*    */     
/*    */     private final Optional<ItemPredicate> item;
/*    */     
/*    */     public static final Codec<Conditions> CODEC;
/*    */     
/*    */     public static AdvancementCriterion<Conditions> any() {
/* 39 */       return Criteria.VILLAGER_TRADE.create(new Conditions(Optional.empty(), Optional.empty(), Optional.empty()));
/*    */     }
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(EntityPredicate.Builder playerPredicate) {
/* 43 */       return Criteria.VILLAGER_TRADE.create(new Conditions(Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(playerPredicate)), Optional.empty(), Optional.empty()));
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     public boolean matches(LootContext villager, ItemStack stack) {
/* 52 */       if (this.villager.isPresent() && !((LootContextPredicate)this.villager.get()).test(villager))
/* 53 */         return false; 
/* 54 */       return !(this.item.isPresent() && !((ItemPredicate)this.item.get()).test(stack));
/*    */     }
/*    */ 
/*    */     
/*    */     public void validate(LootContextPredicateValidator validator) {
/* 59 */       super.validate(validator);
/* 60 */       validator.validateEntityPredicate(this.villager, "villager");
/*    */     }
/*    */     
/*    */     public Conditions(Optional<LootContextPredicate> playerPredicate, Optional<LootContextPredicate> villager, Optional<ItemPredicate> item) {
/*    */       this.player = playerPredicate;
/*    */       this.villager = villager;
/*    */       this.item = item;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/VillagerTradeCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/VillagerTradeCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/VillagerTradeCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/VillagerTradeCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/VillagerTradeCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/VillagerTradeCriterion$Conditions;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> player() {
/*    */       return this.player;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> villager() {
/*    */       return this.villager;
/*    */     }
/*    */     
/*    */     public Optional<ItemPredicate> item() {
/*    */       return this.item;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\VillagerTradeCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */