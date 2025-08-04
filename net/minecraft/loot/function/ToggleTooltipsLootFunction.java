/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.component.ComponentType;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.TooltipDisplayComponent;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ 
/*    */ public class ToggleTooltipsLootFunction extends ConditionalLootFunction {
/*    */   static {
/* 18 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and((App)Codec.unboundedMap(ComponentType.CODEC, (Codec)Codec.BOOL).fieldOf("toggles").forGetter(())).apply((Applicative)instance, ToggleTooltipsLootFunction::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<ToggleTooltipsLootFunction> CODEC;
/*    */   private final Map<ComponentType<?>, Boolean> toggles;
/*    */   
/*    */   private ToggleTooltipsLootFunction(List<LootCondition> conditions, Map<ComponentType<?>, Boolean> toggles) {
/* 25 */     super(conditions);
/* 26 */     this.toggles = toggles;
/*    */   }
/*    */ 
/*    */   
/*    */   protected ItemStack process(ItemStack stack, LootContext context) {
/* 31 */     stack.apply(DataComponentTypes.TOOLTIP_DISPLAY, TooltipDisplayComponent.DEFAULT, tooltipDisplayComponent -> {
/*    */           for (Map.Entry<ComponentType<?>, Boolean> entry : this.toggles.entrySet()) {
/*    */             boolean bl = ((Boolean)entry.getValue()).booleanValue();
/*    */             
/*    */             tooltipDisplayComponent = tooltipDisplayComponent.with(entry.getKey(), !bl);
/*    */           } 
/*    */           return tooltipDisplayComponent;
/*    */         });
/* 39 */     return stack;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<ToggleTooltipsLootFunction> getType() {
/* 44 */     return LootFunctionTypes.TOGGLE_TOOLTIPS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\ToggleTooltipsLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */