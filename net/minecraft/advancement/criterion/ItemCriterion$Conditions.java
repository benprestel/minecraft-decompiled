/*     */ package net.minecraft.advancement.criterion;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Arrays;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.advancement.AdvancementCriterion;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.loot.condition.BlockStatePropertyLootCondition;
/*     */ import net.minecraft.loot.condition.LocationCheckLootCondition;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.condition.MatchToolLootCondition;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.context.LootContextTypes;
/*     */ import net.minecraft.predicate.StatePredicate;
/*     */ import net.minecraft.predicate.entity.EntityPredicate;
/*     */ import net.minecraft.predicate.entity.LocationPredicate;
/*     */ import net.minecraft.predicate.entity.LootContextPredicate;
/*     */ import net.minecraft.predicate.entity.LootContextPredicateValidator;
/*     */ import net.minecraft.predicate.item.ItemPredicate;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.StringIdentifiable;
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
/*     */ public final class Conditions
/*     */   extends Record
/*     */   implements AbstractCriterion.Conditions
/*     */ {
/*     */   private final Optional<LootContextPredicate> player;
/*     */   private final Optional<LootContextPredicate> location;
/*     */   public static final Codec<Conditions> CODEC;
/*     */   
/*     */   static {
/*  52 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)LootContextPredicate.CODEC.optionalFieldOf("location").forGetter(Conditions::location)).apply((Applicative)instance, Conditions::new));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static AdvancementCriterion<Conditions> createPlacedBlock(Block block) {
/*  60 */     LootContextPredicate lootContextPredicate = LootContextPredicate.create(new LootCondition[] { BlockStatePropertyLootCondition.builder(block).build() });
/*  61 */     return Criteria.PLACED_BLOCK.create(new Conditions(Optional.empty(), Optional.of(lootContextPredicate)));
/*     */   }
/*     */ 
/*     */   
/*     */   public static AdvancementCriterion<Conditions> createPlacedBlock(LootCondition.Builder... locationConditions) {
/*  66 */     LootContextPredicate lootContextPredicate = LootContextPredicate.create((LootCondition[])Arrays.<LootCondition.Builder>stream(locationConditions).map(LootCondition.Builder::build).toArray(i -> new LootCondition[i]));
/*     */     
/*  68 */     return Criteria.PLACED_BLOCK.create(new Conditions(Optional.empty(), Optional.of(lootContextPredicate)));
/*     */   }
/*     */   
/*     */   public static <T extends Comparable<T>> AdvancementCriterion<Conditions> createPlacedWithState(Block block, Property<T> property, String value) {
/*  72 */     StatePredicate.Builder builder = StatePredicate.Builder.create().exactMatch(property, value);
/*  73 */     LootContextPredicate lootContextPredicate = LootContextPredicate.create(new LootCondition[] { BlockStatePropertyLootCondition.builder(block).properties(builder).build() });
/*  74 */     return Criteria.PLACED_BLOCK.create(new Conditions(Optional.empty(), Optional.of(lootContextPredicate)));
/*     */   }
/*     */   
/*     */   public static AdvancementCriterion<Conditions> createPlacedWithState(Block block, Property<Boolean> property, boolean value) {
/*  78 */     return createPlacedWithState(block, property, String.valueOf(value));
/*     */   }
/*     */   
/*     */   public static AdvancementCriterion<Conditions> createPlacedWithState(Block block, Property<Integer> property, int value) {
/*  82 */     return createPlacedWithState(block, property, String.valueOf(value));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T extends Comparable<T> & StringIdentifiable> AdvancementCriterion<Conditions> createPlacedWithState(Block block, Property<T> property, T value) {
/*  88 */     return createPlacedWithState(block, property, ((StringIdentifiable)value).asString());
/*     */   }
/*     */   
/*     */   private static Conditions create(LocationPredicate.Builder location, ItemPredicate.Builder item) {
/*  92 */     LootContextPredicate lootContextPredicate = LootContextPredicate.create(new LootCondition[] {
/*  93 */           LocationCheckLootCondition.builder(location).build(), MatchToolLootCondition.builder(item).build()
/*     */         });
/*  95 */     return new Conditions(Optional.empty(), Optional.of(lootContextPredicate));
/*     */   }
/*     */   
/*     */   public static AdvancementCriterion<Conditions> createItemUsedOnBlock(LocationPredicate.Builder location, ItemPredicate.Builder item) {
/*  99 */     return Criteria.ITEM_USED_ON_BLOCK.create(create(location, item));
/*     */   }
/*     */   
/*     */   public static AdvancementCriterion<Conditions> createAllayDropItemOnBlock(LocationPredicate.Builder location, ItemPredicate.Builder item) {
/* 103 */     return Criteria.ALLAY_DROP_ITEM_ON_BLOCK.create(create(location, item));
/*     */   }
/*     */   
/*     */   public boolean test(LootContext location) {
/* 107 */     return (this.location.isEmpty() || ((LootContextPredicate)this.location.get()).test(location));
/*     */   }
/*     */ 
/*     */   
/*     */   public void validate(LootContextPredicateValidator validator) {
/* 112 */     super.validate(validator);
/* 113 */     this.location.ifPresent(location -> lootContextPredicateValidator.validate(location, LootContextTypes.ADVANCEMENT_LOCATION, "location"));
/*     */   }
/*     */   
/*     */   public Conditions(Optional<LootContextPredicate> playerPredicate, Optional<LootContextPredicate> location) {
/*     */     this.player = playerPredicate;
/*     */     this.location = location;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/ItemCriterion$Conditions;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/advancement/criterion/ItemCriterion$Conditions;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/ItemCriterion$Conditions;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/advancement/criterion/ItemCriterion$Conditions;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/ItemCriterion$Conditions;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/advancement/criterion/ItemCriterion$Conditions;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public Optional<LootContextPredicate> player() {
/*     */     return this.player;
/*     */   }
/*     */   
/*     */   public Optional<LootContextPredicate> location() {
/*     */     return this.location;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\ItemCriterion$Conditions.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */