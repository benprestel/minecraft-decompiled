/*    */ package net.minecraft.loot.entry;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import com.mojang.datafixers.Products;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.loot.LootTableReporter;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.condition.LootConditionConsumingBuilder;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public abstract class LootPoolEntry implements EntryCombiner {
/*    */   protected final List<LootCondition> conditions;
/*    */   private final Predicate<LootContext> conditionPredicate;
/*    */   
/*    */   protected LootPoolEntry(List<LootCondition> conditions) {
/* 21 */     this.conditions = conditions;
/* 22 */     this.conditionPredicate = Util.allOf(conditions);
/*    */   }
/*    */   
/*    */   protected static <T extends LootPoolEntry> Products.P1<RecordCodecBuilder.Mu<T>, List<LootCondition>> addConditionsField(RecordCodecBuilder.Instance<T> instance) {
/* 26 */     return instance.group((App)LootCondition.CODEC.listOf().optionalFieldOf("conditions", List.of()).forGetter(entry -> entry.conditions));
/*    */   }
/*    */   
/*    */   public void validate(LootTableReporter reporter) {
/* 30 */     for (int i = 0; i < this.conditions.size(); i++) {
/* 31 */       ((LootCondition)this.conditions.get(i)).validate(reporter.makeChild((ErrorReporter.Context)new ErrorReporter.NamedListElementContext("conditions", i)));
/*    */     }
/*    */   }
/*    */   
/*    */   protected final boolean test(LootContext context) {
/* 36 */     return this.conditionPredicate.test(context);
/*    */   }
/*    */   
/*    */   public abstract LootPoolEntryType getType();
/*    */   
/*    */   public static abstract class Builder<T extends Builder<T>> implements LootConditionConsumingBuilder<T> {
/*    */     private final ImmutableList.Builder<LootCondition> conditions = ImmutableList.builder();
/*    */     
/*    */     protected abstract T getThisBuilder();
/*    */     
/*    */     public T conditionally(LootCondition.Builder builder) {
/* 47 */       this.conditions.add(builder.build());
/* 48 */       return getThisBuilder();
/*    */     }
/*    */     
/*    */     public final T getThisConditionConsumingBuilder() {
/* 52 */       return getThisBuilder();
/*    */     }
/*    */     
/*    */     protected List<LootCondition> getConditions() {
/* 56 */       return (List<LootCondition>)this.conditions.build();
/*    */     }
/*    */     
/*    */     public AlternativeEntry.Builder alternatively(Builder<?> builder) {
/* 60 */       return new AlternativeEntry.Builder((Builder<?>[])new Builder[] { this, builder });
/*    */     }
/*    */     
/*    */     public GroupEntry.Builder groupEntry(Builder<?> entry) {
/* 64 */       return new GroupEntry.Builder((Builder<?>[])new Builder[] { this, entry });
/*    */     }
/*    */     
/*    */     public SequenceEntry.Builder sequenceEntry(Builder<?> entry) {
/* 68 */       return new SequenceEntry.Builder((Builder<?>[])new Builder[] { this, entry });
/*    */     }
/*    */     
/*    */     public abstract LootPoolEntry build();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\entry\LootPoolEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */