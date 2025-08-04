/*     */ package net.minecraft.advancement.criterion;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Collection;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.advancement.AdvancementCriterion;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.predicate.NumberRange;
/*     */ import net.minecraft.predicate.entity.EntityPredicate;
/*     */ import net.minecraft.predicate.entity.LootContextPredicate;
/*     */ import net.minecraft.predicate.entity.LootContextPredicateValidator;
/*     */ import net.minecraft.predicate.item.ItemPredicate;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class KilledByArrowCriterion extends AbstractCriterion<KilledByArrowCriterion.Conditions> {
/*     */   public Codec<Conditions> getConditionsCodec() {
/*  31 */     return Conditions.CODEC;
/*     */   }
/*     */   
/*     */   public void trigger(ServerPlayerEntity player, Collection<Entity> piercingKilledEntities, @Nullable ItemStack weapon) {
/*  35 */     List<LootContext> list = Lists.newArrayList();
/*  36 */     Set<EntityType<?>> set = Sets.newHashSet();
/*     */     
/*  38 */     for (Entity entity : piercingKilledEntities) {
/*  39 */       set.add(entity.getType());
/*  40 */       list.add(EntityPredicate.createAdvancementEntityLootContext(player, entity));
/*     */     } 
/*     */     
/*  43 */     trigger(player, conditions -> conditions.matches(list, set.size(), itemStack));
/*     */   }
/*     */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player; private final List<LootContextPredicate> victims; private final NumberRange.IntRange uniqueEntityTypes;
/*     */     private final Optional<ItemPredicate> firedFromWeapon;
/*     */     public static final Codec<Conditions> CODEC;
/*     */     
/*     */     static {
/*  50 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.listOf().optionalFieldOf("victims", List.of()).forGetter(Conditions::victims), (App)NumberRange.IntRange.CODEC.optionalFieldOf("unique_entity_types", NumberRange.IntRange.ANY).forGetter(Conditions::uniqueEntityTypes), (App)ItemPredicate.CODEC.optionalFieldOf("fired_from_weapon").forGetter(Conditions::firedFromWeapon)).apply((Applicative)instance, Conditions::new));
/*     */     }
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
/*     */     public static AdvancementCriterion<Conditions> createCrossbow(RegistryEntryLookup<Item> itemRegistry, EntityPredicate.Builder... victims) {
/*  65 */       return Criteria.KILLED_BY_ARROW.create(new Conditions(
/*     */             
/*  67 */             Optional.empty(), 
/*  68 */             EntityPredicate.contextPredicateFromEntityPredicates(victims), NumberRange.IntRange.ANY, 
/*     */             
/*  70 */             Optional.of(ItemPredicate.Builder.create().items(itemRegistry, new ItemConvertible[] { (ItemConvertible)Items.CROSSBOW }).build())));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static AdvancementCriterion<Conditions> createCrossbow(RegistryEntryLookup<Item> itemRegistry, NumberRange.IntRange uniqueEntityTypeCount) {
/*  79 */       return Criteria.KILLED_BY_ARROW.create(new Conditions(
/*     */             
/*  81 */             Optional.empty(), List.of(), uniqueEntityTypeCount, Optional.of(ItemPredicate.Builder.create().items(itemRegistry, new ItemConvertible[] { (ItemConvertible)Items.CROSSBOW }).build())));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean matches(Collection<LootContext> victimContexts, int uniqueEntityTypeCount, @Nullable ItemStack weapon) {
/*  87 */       if (this.firedFromWeapon.isPresent() && (weapon == null || !((ItemPredicate)this.firedFromWeapon.get()).test(weapon)))
/*     */       {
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 112 */         return false; }  if (!this.victims.isEmpty()) { List<LootContext> list = Lists.newArrayList(victimContexts); for (LootContextPredicate lootContextPredicate : this.victims) { boolean bl = false; for (Iterator<LootContext> iterator = list.iterator(); iterator.hasNext(); ) { LootContext lootContext = iterator.next(); if (lootContextPredicate.test(lootContext)) {
/*     */               iterator.remove(); bl = true; break;
/*     */             }  }
/*     */            if (!bl)
/*     */             return false;  }
/*     */          }
/* 118 */        return this.uniqueEntityTypes.test(uniqueEntityTypeCount); } public void validate(LootContextPredicateValidator validator) { super.validate(validator);
/* 119 */       validator.validateEntityPredicates(this.victims, "victims"); }
/*     */ 
/*     */     
/*     */     public Conditions(Optional<LootContextPredicate> playerPredicate, List<LootContextPredicate> victims, NumberRange.IntRange uniqueEntityTypes, Optional<ItemPredicate> optional) {
/*     */       this.player = playerPredicate;
/*     */       this.victims = victims;
/*     */       this.uniqueEntityTypes = uniqueEntityTypes;
/*     */       this.firedFromWeapon = optional;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/KilledByArrowCriterion$Conditions;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/KilledByArrowCriterion$Conditions;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/KilledByArrowCriterion$Conditions;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/KilledByArrowCriterion$Conditions;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/KilledByArrowCriterion$Conditions;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/KilledByArrowCriterion$Conditions;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Optional<LootContextPredicate> player() {
/*     */       return this.player;
/*     */     }
/*     */     
/*     */     public List<LootContextPredicate> victims() {
/*     */       return this.victims;
/*     */     }
/*     */     
/*     */     public NumberRange.IntRange uniqueEntityTypes() {
/*     */       return this.uniqueEntityTypes;
/*     */     }
/*     */     
/*     */     public Optional<ItemPredicate> firedFromWeapon() {
/*     */       return this.firedFromWeapon;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\KilledByArrowCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */