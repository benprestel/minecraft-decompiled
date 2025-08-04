/*    */ package net.minecraft.loot.entry;
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import java.util.List;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.loot.LootChoice;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ 
/*    */ public class GroupEntry extends CombinedEntry {
/*    */   public static final MapCodec<GroupEntry> CODEC = createCodec(GroupEntry::new);
/*    */   
/*    */   GroupEntry(List<LootPoolEntry> list, List<LootCondition> list2) {
/* 12 */     super(list, list2);
/*    */   }
/*    */ 
/*    */   
/*    */   public LootPoolEntryType getType() {
/* 17 */     return LootPoolEntryTypes.GROUP;
/*    */   }
/*    */   protected EntryCombiner combine(List<? extends EntryCombiner> terms) {
/*    */     EntryCombiner entryCombiner;
/*    */     EntryCombiner entryCombiner2;
/* 22 */     switch (terms.size()) { case 0: 
/*    */       case 1:
/*    */       
/*    */       case 2:
/* 26 */         entryCombiner = terms.get(0);
/* 27 */         entryCombiner2 = terms.get(1); }
/*    */     
/*    */     return (context, lootChoiceExpander) -> {
/*    */         for (EntryCombiner entryCombiner : list) {
/*    */           entryCombiner.expand(context, lootChoiceExpander);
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
/*    */   
/*    */   public static class Builder
/*    */     extends LootPoolEntry.Builder<Builder>
/*    */   {
/* 52 */     private final ImmutableList.Builder<LootPoolEntry> entries = ImmutableList.builder(); public Builder(LootPoolEntry.Builder<?>... entries) { for (LootPoolEntry.Builder<?> builder : entries) {
/* 53 */         this.entries.add(builder.build());
/*    */       } }
/*    */ 
/*    */     
/*    */     protected Builder getThisBuilder() {
/* 58 */       return this;
/*    */     }
/*    */ 
/*    */     
/*    */     public Builder groupEntry(LootPoolEntry.Builder<?> entry) {
/* 63 */       this.entries.add(entry.build());
/* 64 */       return this;
/*    */     }
/*    */ 
/*    */     
/*    */     public LootPoolEntry build() {
/* 69 */       return new GroupEntry((List<LootPoolEntry>)this.entries.build(), getConditions()); } } public static Builder create(LootPoolEntry.Builder<?>... entries) { return new Builder(entries); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\entry\GroupEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */