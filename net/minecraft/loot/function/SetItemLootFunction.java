/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public class SetItemLootFunction extends ConditionalLootFunction {
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and((App)Item.ENTRY_CODEC.fieldOf("item").forGetter(())).apply((Applicative)instance, SetItemLootFunction::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<SetItemLootFunction> CODEC;
/*    */   private final RegistryEntry<Item> item;
/*    */   
/*    */   private SetItemLootFunction(List<LootCondition> conditions, RegistryEntry<Item> item) {
/* 21 */     super(conditions);
/* 22 */     this.item = item;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<SetItemLootFunction> getType() {
/* 27 */     return LootFunctionTypes.SET_ITEM;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack process(ItemStack stack, LootContext context) {
/* 32 */     return stack.withItem((ItemConvertible)this.item.value());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetItemLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */