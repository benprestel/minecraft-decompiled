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
/*    */   extends LootPoolEntry.Builder<AlternativeEntry.Builder>
/*    */ {
/* 71 */   private final ImmutableList.Builder<LootPoolEntry> children = ImmutableList.builder(); public Builder(LootPoolEntry.Builder<?>... children) { for (LootPoolEntry.Builder<?> builder : children) {
/* 72 */       this.children.add(builder.build());
/*    */     } }
/*    */ 
/*    */   
/*    */   protected Builder getThisBuilder() {
/* 77 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public Builder alternatively(LootPoolEntry.Builder<?> builder) {
/* 82 */     this.children.add(builder.build());
/* 83 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootPoolEntry build() {
/* 88 */     return new AlternativeEntry((List<LootPoolEntry>)this.children.build(), getConditions());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\entry\AlternativeEntry$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */