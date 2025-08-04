/*    */ package net.minecraft.loot.entry;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import java.util.List;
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
/*    */ public class Builder
/*    */   extends LootPoolEntry.Builder<GroupEntry.Builder>
/*    */ {
/* 52 */   private final ImmutableList.Builder<LootPoolEntry> entries = ImmutableList.builder(); public Builder(LootPoolEntry.Builder<?>... entries) { for (LootPoolEntry.Builder<?> builder : entries) {
/* 53 */       this.entries.add(builder.build());
/*    */     } }
/*    */ 
/*    */   
/*    */   protected Builder getThisBuilder() {
/* 58 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public Builder groupEntry(LootPoolEntry.Builder<?> entry) {
/* 63 */     this.entries.add(entry.build());
/* 64 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootPoolEntry build() {
/* 69 */     return new GroupEntry((List<LootPoolEntry>)this.entries.build(), getConditions());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\entry\GroupEntry$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */