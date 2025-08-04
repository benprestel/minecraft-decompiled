/*    */ package net.minecraft.loot.function;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import java.util.List;
/*    */ import net.minecraft.loot.ContainerComponentModifier;
/*    */ import net.minecraft.loot.entry.LootPoolEntry;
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
/*    */   extends ConditionalLootFunction.Builder<SetContentsLootFunction.Builder>
/*    */ {
/*    */   private final ImmutableList.Builder<LootPoolEntry> entries;
/*    */   private final ContainerComponentModifier<?> componentModifier;
/*    */   
/*    */   public Builder(ContainerComponentModifier<?> componentModifier) {
/* 74 */     this.entries = ImmutableList.builder(); this.componentModifier = componentModifier;
/*    */   }
/*    */   
/*    */   protected Builder getThisBuilder() {
/* 78 */     return this;
/*    */   }
/*    */   
/*    */   public Builder withEntry(LootPoolEntry.Builder<?> entryBuilder) {
/* 82 */     this.entries.add(entryBuilder.build());
/* 83 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunction build() {
/* 88 */     return new SetContentsLootFunction(getConditions(), this.componentModifier, (List<LootPoolEntry>)this.entries.build());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetContentsLootFunction$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */