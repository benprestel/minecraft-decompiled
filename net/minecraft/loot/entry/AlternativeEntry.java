/*    */ package net.minecraft.loot.entry;
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ import java.util.function.Consumer;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.loot.LootChoice;
/*    */ import net.minecraft.loot.LootTableReporter;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ 
/*    */ public class AlternativeEntry extends CombinedEntry {
/*    */   public static final MapCodec<AlternativeEntry> CODEC = createCodec(AlternativeEntry::new);
/*    */   
/*    */   public static final ErrorReporter.Error UNREACHABLE_ENTRY_ERROR = new ErrorReporter.Error() {
/*    */       public String getMessage() {
/* 17 */         return "Unreachable entry!";
/*    */       }
/*    */     };
/*    */   
/*    */   AlternativeEntry(List<LootPoolEntry> list, List<LootCondition> list2) {
/* 22 */     super(list, list2);
/*    */   }
/*    */ 
/*    */   
/*    */   public LootPoolEntryType getType() {
/* 27 */     return LootPoolEntryTypes.ALTERNATIVES;
/*    */   }
/*    */ 
/*    */   
/*    */   protected EntryCombiner combine(List<? extends EntryCombiner> terms) {
/* 32 */     switch (terms.size()) { case 0: case 1: case 2:  }  return (context, lootChoiceExpander) -> {
/*    */         for (EntryCombiner entryCombiner : list) {
/*    */           if (entryCombiner.expand(context, lootChoiceExpander)) {
/*    */             return true;
/*    */           }
/*    */         } 
/*    */         return false;
/*    */       };
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void validate(LootTableReporter reporter) {
/* 50 */     super.validate(reporter);
/*    */     
/* 52 */     for (int i = 0; i < this.children.size() - 1; i++) {
/* 53 */       if (((LootPoolEntry)this.children.get(i)).conditions.isEmpty()) {
/* 54 */         reporter.report(UNREACHABLE_ENTRY_ERROR);
/*    */       }
/*    */     } 
/*    */   }
/*    */   
/*    */   public static Builder builder(LootPoolEntry.Builder<?>... children) {
/* 60 */     return new Builder(children);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static class Builder
/*    */     extends LootPoolEntry.Builder<Builder>
/*    */   {
/* 71 */     private final ImmutableList.Builder<LootPoolEntry> children = ImmutableList.builder(); public Builder(LootPoolEntry.Builder<?>... children) { for (LootPoolEntry.Builder<?> builder : children) {
/* 72 */         this.children.add(builder.build());
/*    */       } }
/*    */ 
/*    */     
/*    */     protected Builder getThisBuilder() {
/* 77 */       return this;
/*    */     }
/*    */ 
/*    */     
/*    */     public Builder alternatively(LootPoolEntry.Builder<?> builder) {
/* 82 */       this.children.add(builder.build());
/* 83 */       return this;
/*    */     }
/*    */ 
/*    */     
/*    */     public LootPoolEntry build() {
/* 88 */       return new AlternativeEntry((List<LootPoolEntry>)this.children.build(), getConditions()); } } public static <E> Builder builder(Collection<E> children, Function<E, LootPoolEntry.Builder<?>> toBuilderFunction) { Objects.requireNonNull(toBuilderFunction); return new Builder((LootPoolEntry.Builder<?>[])children.stream().map(toBuilderFunction::apply).toArray(i -> new LootPoolEntry.Builder[i])); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\entry\AlternativeEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */