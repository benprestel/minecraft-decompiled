/*    */ package net.minecraft.advancement.criterion;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import com.google.common.collect.Maps;
/*    */ import com.google.common.collect.Sets;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.advancement.PlayerAdvancementTracker;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicateValidator;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ 
/*    */ public abstract class AbstractCriterion<T extends AbstractCriterion.Conditions> implements Criterion<T> {
/*    */   private final Map<PlayerAdvancementTracker, Set<Criterion.ConditionsContainer<T>>> progressions = Maps.newIdentityHashMap();
/*    */   
/*    */   public final void beginTrackingCondition(PlayerAdvancementTracker manager, Criterion.ConditionsContainer<T> conditions) {
/* 23 */     ((Set<Criterion.ConditionsContainer<T>>)this.progressions.computeIfAbsent(manager, managerx -> Sets.newHashSet())).add(conditions);
/*    */   }
/*    */ 
/*    */   
/*    */   public final void endTrackingCondition(PlayerAdvancementTracker manager, Criterion.ConditionsContainer<T> conditions) {
/* 28 */     Set<Criterion.ConditionsContainer<T>> set = this.progressions.get(manager);
/* 29 */     if (set != null) {
/* 30 */       set.remove(conditions);
/* 31 */       if (set.isEmpty()) {
/* 32 */         this.progressions.remove(manager);
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public final void endTracking(PlayerAdvancementTracker tracker) {
/* 39 */     this.progressions.remove(tracker);
/*    */   }
/*    */   
/*    */   protected void trigger(ServerPlayerEntity player, Predicate<T> predicate) {
/* 43 */     PlayerAdvancementTracker playerAdvancementTracker = player.getAdvancementTracker();
/* 44 */     Set<Criterion.ConditionsContainer<T>> set = this.progressions.get(playerAdvancementTracker);
/* 45 */     if (set == null || set.isEmpty())
/* 46 */       return;  LootContext lootContext = EntityPredicate.createAdvancementEntityLootContext(player, (Entity)player);
/* 47 */     List<Criterion.ConditionsContainer<T>> list = null;
/*    */     
/* 49 */     for (Criterion.ConditionsContainer<T> conditionsContainer : set) {
/* 50 */       Conditions conditions = (Conditions)conditionsContainer.conditions();
/* 51 */       if (!predicate.test((T)conditions))
/* 52 */         continue;  Optional<LootContextPredicate> optional = conditions.player();
/* 53 */       if (optional.isEmpty() || ((LootContextPredicate)optional.get()).test(lootContext)) {
/* 54 */         if (list == null) {
/* 55 */           list = Lists.newArrayList();
/*    */         }
/*    */         
/* 58 */         list.add(conditionsContainer);
/*    */       } 
/*    */     } 
/*    */ 
/*    */     
/* 63 */     if (list != null) {
/* 64 */       for (Criterion.ConditionsContainer<T> conditionsContainer : list) {
/* 65 */         conditionsContainer.grant(playerAdvancementTracker);
/*    */       }
/*    */     }
/*    */   }
/*    */   
/*    */   public static interface Conditions
/*    */     extends CriterionConditions
/*    */   {
/*    */     default void validate(LootContextPredicateValidator validator) {
/* 74 */       validator.validateEntityPredicate(player(), "player");
/*    */     }
/*    */     
/*    */     Optional<LootContextPredicate> player();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\AbstractCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */