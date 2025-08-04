/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.operator.BoundedIntUnaryOperator;
/*    */ 
/*    */ public class LimitCountLootFunction extends ConditionalLootFunction {
/*    */   static {
/* 15 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and((App)BoundedIntUnaryOperator.CODEC.fieldOf("limit").forGetter(())).apply((Applicative)instance, LimitCountLootFunction::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<LimitCountLootFunction> CODEC;
/*    */   private final BoundedIntUnaryOperator limit;
/*    */   
/*    */   private LimitCountLootFunction(List<LootCondition> conditions, BoundedIntUnaryOperator limit) {
/* 22 */     super(conditions);
/* 23 */     this.limit = limit;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<LimitCountLootFunction> getType() {
/* 28 */     return LootFunctionTypes.LIMIT_COUNT;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 33 */     return this.limit.getRequiredParameters();
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack process(ItemStack stack, LootContext context) {
/* 38 */     int i = this.limit.apply(context, stack.getCount());
/* 39 */     stack.setCount(i);
/* 40 */     return stack;
/*    */   }
/*    */   
/*    */   public static ConditionalLootFunction.Builder<?> builder(BoundedIntUnaryOperator limit) {
/* 44 */     return builder(conditions -> new LimitCountLootFunction(conditions, boundedIntUnaryOperator));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\LimitCountLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */