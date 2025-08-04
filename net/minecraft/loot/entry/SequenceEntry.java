/*    */ package net.minecraft.loot.entry;
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import java.util.List;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.loot.LootChoice;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ 
/*    */ public class SequenceEntry extends CombinedEntry {
/*    */   public static final MapCodec<SequenceEntry> CODEC = createCodec(SequenceEntry::new);
/*    */   
/*    */   SequenceEntry(List<LootPoolEntry> list, List<LootCondition> list2) {
/* 12 */     super(list, list2);
/*    */   }
/*    */ 
/*    */   
/*    */   public LootPoolEntryType getType() {
/* 17 */     return LootPoolEntryTypes.SEQUENCE;
/*    */   }
/*    */ 
/*    */   
/*    */   protected EntryCombiner combine(List<? extends EntryCombiner> terms) {
/* 22 */     switch (terms.size()) { case 0: case 1: case 2:  }  return (context, lootChoiceExpander) -> {
/*    */         for (EntryCombiner entryCombiner : list) {
/*    */           if (!entryCombiner.expand(context, lootChoiceExpander)) {
/*    */             return false;
/*    */           }
/*    */         } 
/*    */         return true;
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
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static class Builder
/*    */     extends LootPoolEntry.Builder<Builder>
/*    */   {
/* 46 */     private final ImmutableList.Builder<LootPoolEntry> entries = ImmutableList.builder(); public Builder(LootPoolEntry.Builder<?>... entries) { for (LootPoolEntry.Builder<?> builder : entries) {
/* 47 */         this.entries.add(builder.build());
/*    */       } }
/*    */ 
/*    */     
/*    */     protected Builder getThisBuilder() {
/* 52 */       return this;
/*    */     }
/*    */ 
/*    */     
/*    */     public Builder sequenceEntry(LootPoolEntry.Builder<?> entry) {
/* 57 */       this.entries.add(entry.build());
/* 58 */       return this;
/*    */     }
/*    */ 
/*    */     
/*    */     public LootPoolEntry build() {
/* 63 */       return new SequenceEntry((List<LootPoolEntry>)this.entries.build(), getConditions()); } } public static Builder create(LootPoolEntry.Builder<?>... entries) { return new Builder(entries); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\entry\SequenceEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */