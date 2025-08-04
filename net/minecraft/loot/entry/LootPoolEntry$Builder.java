/*    */ package net.minecraft.loot.entry;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import java.util.List;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.condition.LootConditionConsumingBuilder;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class Builder<T extends LootPoolEntry.Builder<T>>
/*    */   implements LootConditionConsumingBuilder<T>
/*    */ {
/*    */   private final ImmutableList.Builder<LootCondition> conditions = ImmutableList.builder();
/*    */   
/*    */   protected abstract T getThisBuilder();
/*    */   
/*    */   public T conditionally(LootCondition.Builder builder) {
/* 47 */     this.conditions.add(builder.build());
/* 48 */     return getThisBuilder();
/*    */   }
/*    */   
/*    */   public final T getThisConditionConsumingBuilder() {
/* 52 */     return getThisBuilder();
/*    */   }
/*    */   
/*    */   protected List<LootCondition> getConditions() {
/* 56 */     return (List<LootCondition>)this.conditions.build();
/*    */   }
/*    */   
/*    */   public AlternativeEntry.Builder alternatively(Builder<?> builder) {
/* 60 */     return new AlternativeEntry.Builder((Builder<?>[])new Builder[] { this, builder });
/*    */   }
/*    */   
/*    */   public GroupEntry.Builder groupEntry(Builder<?> entry) {
/* 64 */     return new GroupEntry.Builder((Builder<?>[])new Builder[] { this, entry });
/*    */   }
/*    */   
/*    */   public SequenceEntry.Builder sequenceEntry(Builder<?> entry) {
/* 68 */     return new SequenceEntry.Builder((Builder<?>[])new Builder[] { this, entry });
/*    */   }
/*    */   
/*    */   public abstract LootPoolEntry build();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\entry\LootPoolEntry$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */