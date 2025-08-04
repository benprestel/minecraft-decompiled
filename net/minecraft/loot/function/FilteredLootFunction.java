/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.LootTableReporter;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.predicate.item.ItemPredicate;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ 
/*    */ public class FilteredLootFunction extends ConditionalLootFunction {
/*    */   static {
/* 15 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)ItemPredicate.CODEC.fieldOf("item_filter").forGetter(()), (App)LootFunctionTypes.CODEC.fieldOf("modifier").forGetter(()))).apply((Applicative)instance, FilteredLootFunction::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<FilteredLootFunction> CODEC;
/*    */   
/*    */   private final ItemPredicate itemFilter;
/*    */   
/*    */   private final LootFunction modifier;
/*    */ 
/*    */   
/*    */   private FilteredLootFunction(List<LootCondition> conditions, ItemPredicate itemFilter, LootFunction modifier) {
/* 28 */     super(conditions);
/* 29 */     this.itemFilter = itemFilter;
/* 30 */     this.modifier = modifier;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<FilteredLootFunction> getType() {
/* 35 */     return LootFunctionTypes.FILTERED;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack process(ItemStack stack, LootContext context) {
/* 40 */     return this.itemFilter.test(stack) ? this.modifier.apply(stack, context) : stack;
/*    */   }
/*    */ 
/*    */   
/*    */   public void validate(LootTableReporter reporter) {
/* 45 */     super.validate(reporter);
/* 46 */     this.modifier.validate(reporter.makeChild((ErrorReporter.Context)new ErrorReporter.MapElementContext("modifier")));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\FilteredLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */