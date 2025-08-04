/*    */ package net.minecraft.loot.entry;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function6;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.LootChoice;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.function.LootFunction;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ 
/*    */ public class TagEntry extends LeafEntry {
/*    */   static {
/* 21 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)TagKey.unprefixedCodec(RegistryKeys.ITEM).fieldOf("name").forGetter(()), (App)Codec.BOOL.fieldOf("expand").forGetter(())).and(addLeafFields(instance)).apply((Applicative)instance, TagEntry::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<TagEntry> CODEC;
/*    */   
/*    */   private final TagKey<Item> name;
/*    */   private final boolean expand;
/*    */   
/*    */   private TagEntry(TagKey<Item> name, boolean expand, int weight, int quality, List<LootCondition> conditions, List<LootFunction> functions) {
/* 31 */     super(weight, quality, conditions, functions);
/* 32 */     this.name = name;
/* 33 */     this.expand = expand;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootPoolEntryType getType() {
/* 38 */     return LootPoolEntryTypes.TAG;
/*    */   }
/*    */ 
/*    */   
/*    */   public void generateLoot(Consumer<ItemStack> lootConsumer, LootContext context) {
/* 43 */     Registries.ITEM.iterateEntries(this.name).forEach(entry -> consumer.accept(new ItemStack(entry)));
/*    */   }
/*    */   
/*    */   private boolean grow(LootContext context, Consumer<LootChoice> lootChoiceExpander) {
/* 47 */     if (test(context)) {
/*    */ 
/*    */       
/* 50 */       for (RegistryEntry<Item> registryEntry : (Iterable<RegistryEntry<Item>>)Registries.ITEM.iterateEntries(this.name)) {
/* 51 */         lootChoiceExpander.accept(new LeafEntry.Choice(this, registryEntry)
/*    */             {
/*    */               public void generateLoot(Consumer<ItemStack> lootConsumer, LootContext context) {
/* 54 */                 lootConsumer.accept(new ItemStack(this.field_1007));
/*    */               }
/*    */             });
/*    */       } 
/*    */       
/* 59 */       return true;
/*    */     } 
/*    */     return false;
/*    */   }
/*    */   
/*    */   public boolean expand(LootContext lootContext, Consumer<LootChoice> consumer) {
/* 65 */     return this.expand ? grow(lootContext, consumer) : super.expand(lootContext, consumer);
/*    */   }
/*    */   
/*    */   public static LeafEntry.Builder<?> builder(TagKey<Item> name) {
/* 69 */     return builder((weight, quality, conditions, functions) -> new TagEntry(tagKey, false, weight, quality, conditions, functions));
/*    */   }
/*    */   
/*    */   public static LeafEntry.Builder<?> expandBuilder(TagKey<Item> name) {
/* 73 */     return builder((weight, quality, conditions, functions) -> new TagEntry(tagKey, true, weight, quality, conditions, functions));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\entry\TagEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */