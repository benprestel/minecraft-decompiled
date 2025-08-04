/*    */ package net.minecraft.predicate.item;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ import net.minecraft.predicate.component.ComponentsPredicate;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.registry.tag.TagKey;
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
/*    */ {
/*    */   private Optional<RegistryEntryList<Item>> item = Optional.empty();
/*    */   private NumberRange.IntRange count = NumberRange.IntRange.ANY;
/*    */   private ComponentsPredicate components = ComponentsPredicate.EMPTY;
/*    */   
/*    */   public static Builder create() {
/* 43 */     return new Builder();
/*    */   }
/*    */   
/*    */   public Builder items(RegistryEntryLookup<Item> itemRegistry, ItemConvertible... items) {
/* 47 */     this.item = Optional.of(RegistryEntryList.of(item -> item.asItem().getRegistryEntry(), (Object[])items));
/* 48 */     return this;
/*    */   }
/*    */   
/*    */   public Builder tag(RegistryEntryLookup<Item> itemRegistry, TagKey<Item> tag) {
/* 52 */     this.item = Optional.of(itemRegistry.getOrThrow(tag));
/* 53 */     return this;
/*    */   }
/*    */   
/*    */   public Builder count(NumberRange.IntRange count) {
/* 57 */     this.count = count;
/* 58 */     return this;
/*    */   }
/*    */   
/*    */   public Builder components(ComponentsPredicate components) {
/* 62 */     this.components = components;
/* 63 */     return this;
/*    */   }
/*    */   
/*    */   public ItemPredicate build() {
/* 67 */     return new ItemPredicate(this.item, this.count, this.components);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\item\ItemPredicate$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */