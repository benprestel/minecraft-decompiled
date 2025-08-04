/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*    */ import net.minecraft.loot.provider.number.LootNumberProviderTypes;
/*    */ import net.minecraft.util.context.ContextParameter;
/*    */ 
/*    */ public class SetCountLootFunction extends ConditionalLootFunction {
/*    */   static {
/* 17 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)LootNumberProviderTypes.CODEC.fieldOf("count").forGetter(()), (App)Codec.BOOL.fieldOf("add").orElse(Boolean.valueOf(false)).forGetter(()))).apply((Applicative)instance, SetCountLootFunction::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<SetCountLootFunction> CODEC;
/*    */   
/*    */   private final LootNumberProvider countRange;
/*    */   
/*    */   private final boolean add;
/*    */ 
/*    */   
/*    */   private SetCountLootFunction(List<LootCondition> conditions, LootNumberProvider countRange, boolean add) {
/* 30 */     super(conditions);
/* 31 */     this.countRange = countRange;
/* 32 */     this.add = add;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<SetCountLootFunction> getType() {
/* 37 */     return LootFunctionTypes.SET_COUNT;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 42 */     return this.countRange.getAllowedParameters();
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack process(ItemStack stack, LootContext context) {
/* 47 */     int i = this.add ? stack.getCount() : 0;
/* 48 */     stack.setCount(i + this.countRange.nextInt(context));
/* 49 */     return stack;
/*    */   }
/*    */   
/*    */   public static ConditionalLootFunction.Builder<?> builder(LootNumberProvider countRange) {
/* 53 */     return builder(list -> new SetCountLootFunction(list, lootNumberProvider, false));
/*    */   }
/*    */   
/*    */   public static ConditionalLootFunction.Builder<?> builder(LootNumberProvider countRange, boolean add) {
/* 57 */     return builder(list -> new SetCountLootFunction(list, lootNumberProvider, bl));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetCountLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */