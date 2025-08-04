/*    */ package net.minecraft.advancement.criterion;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.advancement.AdvancementCriterion;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LocationPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.predicate.item.ItemPredicate;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ 
/*    */ public class TickCriterion extends AbstractCriterion<TickCriterion.Conditions> {
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 21 */     return Conditions.CODEC;
/*    */   }
/*    */   
/*    */   public void trigger(ServerPlayerEntity player) {
/* 25 */     trigger(player, conditions -> true);
/*    */   }
/*    */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player; public static final Codec<Conditions> CODEC;
/*    */     
/*    */     static {
/* 30 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player)).apply((Applicative)instance, Conditions::new));
/*    */     }
/*    */ 
/*    */     
/*    */     public static AdvancementCriterion<Conditions> createLocation(LocationPredicate.Builder location) {
/* 35 */       return Criteria.LOCATION.create(new Conditions(Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(EntityPredicate.Builder.create().location(location)))));
/*    */     }
/*    */ 
/*    */     
/*    */     public static AdvancementCriterion<Conditions> createLocation(EntityPredicate.Builder entity) {
/* 40 */       return Criteria.LOCATION.create(new Conditions(Optional.of(EntityPredicate.asLootContextPredicate(entity.build()))));
/*    */     }
/*    */     
/*    */     public static AdvancementCriterion<Conditions> createLocation(Optional<EntityPredicate> entity) {
/* 44 */       return Criteria.LOCATION.create(new Conditions(EntityPredicate.contextPredicateFromEntityPredicate(entity)));
/*    */     }
/*    */     
/*    */     public static AdvancementCriterion<Conditions> createSleptInBed() {
/* 48 */       return Criteria.SLEPT_IN_BED.create(new Conditions(Optional.empty()));
/*    */     }
/*    */     
/*    */     public static AdvancementCriterion<Conditions> createHeroOfTheVillage() {
/* 52 */       return Criteria.HERO_OF_THE_VILLAGE.create(new Conditions(Optional.empty()));
/*    */     }
/*    */     
/*    */     public static AdvancementCriterion<Conditions> createAvoidVibration() {
/* 56 */       return Criteria.AVOID_VIBRATION.create(new Conditions(Optional.empty()));
/*    */     }
/*    */     
/*    */     public static AdvancementCriterion<Conditions> createTick() {
/* 60 */       return Criteria.TICK.create(new Conditions(Optional.empty()));
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     public static AdvancementCriterion<Conditions> createLocation(RegistryEntryLookup<Block> blockRegistry, RegistryEntryLookup<Item> itemRegistry, Block steppingOn, Item boots) {
/* 66 */       return createLocation(EntityPredicate.Builder.create()
/*    */           
/* 68 */           .equipment(EntityEquipmentPredicate.Builder.create().feet(ItemPredicate.Builder.create().items(itemRegistry, new ItemConvertible[] { (ItemConvertible)boots
/* 69 */                 }))).steppingOn(LocationPredicate.Builder.create().block(BlockPredicate.Builder.create().blocks(blockRegistry, new Block[] { steppingOn }))));
/*    */     }
/*    */     
/*    */     public Conditions(Optional<LootContextPredicate> optional) {
/*    */       this.player = optional;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/TickCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/TickCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/TickCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/TickCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/TickCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/TickCriterion$Conditions;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> player() {
/*    */       return this.player;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\TickCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */