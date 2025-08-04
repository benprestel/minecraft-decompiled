/*    */ package net.minecraft.loot.function;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import com.mojang.datafixers.Products;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.LootTableReporter;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.condition.LootConditionConsumingBuilder;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public abstract class ConditionalLootFunction implements LootFunction {
/*    */   protected final List<LootCondition> conditions;
/*    */   private final Predicate<LootContext> predicate;
/*    */   
/*    */   protected ConditionalLootFunction(List<LootCondition> conditions) {
/* 23 */     this.conditions = conditions;
/* 24 */     this.predicate = Util.allOf(conditions);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected static <T extends ConditionalLootFunction> Products.P1<RecordCodecBuilder.Mu<T>, List<LootCondition>> addConditionsField(RecordCodecBuilder.Instance<T> instance) {
/* 31 */     return instance.group((App)LootCondition.CODEC.listOf().optionalFieldOf("conditions", List.of()).forGetter(function -> function.conditions));
/*    */   }
/*    */   
/*    */   public final ItemStack apply(ItemStack itemStack, LootContext lootContext) {
/* 35 */     return this.predicate.test(lootContext) ? process(itemStack, lootContext) : itemStack;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void validate(LootTableReporter reporter) {
/* 42 */     super.validate(reporter);
/*    */     
/* 44 */     for (int i = 0; i < this.conditions.size(); i++) {
/* 45 */       ((LootCondition)this.conditions.get(i)).validate(reporter.makeChild((ErrorReporter.Context)new ErrorReporter.NamedListElementContext("conditions", i)));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public static abstract class Builder<T extends Builder<T>>
/*    */     implements LootFunction.Builder, LootConditionConsumingBuilder<T>
/*    */   {
/*    */     private final ImmutableList.Builder<LootCondition> conditionList = ImmutableList.builder();
/*    */ 
/*    */     
/*    */     public T conditionally(LootCondition.Builder builder) {
/* 57 */       this.conditionList.add(builder.build());
/* 58 */       return getThisBuilder();
/*    */     }
/*    */     
/*    */     public final T getThisConditionConsumingBuilder() {
/* 62 */       return getThisBuilder();
/*    */     }
/*    */     
/*    */     protected abstract T getThisBuilder();
/*    */     
/*    */     protected List<LootCondition> getConditions() {
/* 68 */       return (List<LootCondition>)this.conditionList.build();
/*    */     }
/*    */   }
/*    */   
/*    */   private static final class Joiner extends Builder<Joiner> {
/*    */     private final Function<List<LootCondition>, LootFunction> joiner;
/*    */     
/*    */     public Joiner(Function<List<LootCondition>, LootFunction> joiner) {
/* 76 */       this.joiner = joiner;
/*    */     }
/*    */     
/*    */     protected Joiner getThisBuilder() {
/* 80 */       return this;
/*    */     }
/*    */ 
/*    */     
/*    */     public LootFunction build() {
/* 85 */       return this.joiner.apply(getConditions()); } } protected static Builder<?> builder(Function<List<LootCondition>, LootFunction> joiner) { return new Joiner(joiner); }
/*    */ 
/*    */   
/*    */   public abstract LootFunctionType<? extends ConditionalLootFunction> getType();
/*    */   
/*    */   protected abstract ItemStack process(ItemStack paramItemStack, LootContext paramLootContext);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\ConditionalLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */