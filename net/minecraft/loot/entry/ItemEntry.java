/*    */ package net.minecraft.loot.entry;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.function.LootFunction;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public class ItemEntry extends LeafEntry {
/*    */   static {
/* 17 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Item.ENTRY_CODEC.fieldOf("name").forGetter(())).and(addLeafFields(instance)).apply((Applicative)instance, ItemEntry::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<ItemEntry> CODEC;
/*    */   private final RegistryEntry<Item> item;
/*    */   
/*    */   private ItemEntry(RegistryEntry<Item> item, int weight, int quality, List<LootCondition> conditions, List<LootFunction> functions) {
/* 24 */     super(weight, quality, conditions, functions);
/* 25 */     this.item = item;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootPoolEntryType getType() {
/* 30 */     return LootPoolEntryTypes.ITEM;
/*    */   }
/*    */ 
/*    */   
/*    */   public void generateLoot(Consumer<ItemStack> lootConsumer, LootContext context) {
/* 35 */     lootConsumer.accept(new ItemStack(this.item));
/*    */   }
/*    */   
/*    */   public static LeafEntry.Builder<?> builder(ItemConvertible drop) {
/* 39 */     return builder((weight, quality, conditions, functions) -> new ItemEntry((RegistryEntry<Item>)itemConvertible.asItem().getRegistryEntry(), weight, quality, conditions, functions));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\entry\ItemEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */