/*    */ package net.minecraft.predicate.item;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ import net.minecraft.predicate.component.ComponentsPredicate;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ 
/*    */ public final class ItemPredicate extends Record implements Predicate<ItemStack> {
/*    */   private final Optional<RegistryEntryList<Item>> items;
/*    */   private final NumberRange.IntRange count;
/*    */   private final ComponentsPredicate components;
/*    */   public static final Codec<ItemPredicate> CODEC;
/*    */   
/* 21 */   static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)RegistryCodecs.entryList(RegistryKeys.ITEM).optionalFieldOf("items").forGetter(ItemPredicate::items), (App)NumberRange.IntRange.CODEC.optionalFieldOf("count", NumberRange.IntRange.ANY).forGetter(ItemPredicate::count), (App)ComponentsPredicate.CODEC.forGetter(ItemPredicate::components)).apply((Applicative)instance, ItemPredicate::new)); }
/*    */   
/*    */   public ComponentsPredicate components() {
/*    */     return this.components;
/*    */   } public NumberRange.IntRange count() {
/*    */     return this.count;
/*    */   } public Optional<RegistryEntryList<Item>> items() {
/*    */     return this.items;
/*    */   }
/* 30 */   public boolean test(ItemStack stack) { if (this.items.isPresent() && !stack.isIn(this.items.get())) {
/* 31 */       return false;
/*    */     }
/* 33 */     return !this.count.test(stack.getCount()) ? false : (!!this.components.test((ComponentsAccess)stack)); } public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/item/ItemPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/item/ItemPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object; } public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/item/ItemPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/ItemPredicate;
/*    */   } public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/item/ItemPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/ItemPredicate;
/*    */   } public ItemPredicate(Optional<RegistryEntryList<Item>> optional, NumberRange.IntRange intRange, ComponentsPredicate componentsPredicate) {
/*    */     this.items = optional;
/*    */     this.count = intRange;
/*    */     this.components = componentsPredicate;
/*    */   } public static class Builder {
/*    */     private Optional<RegistryEntryList<Item>> item = Optional.empty(); private NumberRange.IntRange count = NumberRange.IntRange.ANY; private ComponentsPredicate components = ComponentsPredicate.EMPTY; public static Builder create() {
/* 43 */       return new Builder();
/*    */     }
/*    */     
/*    */     public Builder items(RegistryEntryLookup<Item> itemRegistry, ItemConvertible... items) {
/* 47 */       this.item = Optional.of(RegistryEntryList.of(item -> item.asItem().getRegistryEntry(), (Object[])items));
/* 48 */       return this;
/*    */     }
/*    */     
/*    */     public Builder tag(RegistryEntryLookup<Item> itemRegistry, TagKey<Item> tag) {
/* 52 */       this.item = Optional.of(itemRegistry.getOrThrow(tag));
/* 53 */       return this;
/*    */     }
/*    */     
/*    */     public Builder count(NumberRange.IntRange count) {
/* 57 */       this.count = count;
/* 58 */       return this;
/*    */     }
/*    */     
/*    */     public Builder components(ComponentsPredicate components) {
/* 62 */       this.components = components;
/* 63 */       return this;
/*    */     }
/*    */     
/*    */     public ItemPredicate build() {
/* 67 */       return new ItemPredicate(this.item, this.count, this.components);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\item\ItemPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */