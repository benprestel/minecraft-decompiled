/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.component.ComponentChanges;
/*    */ import net.minecraft.component.ComponentType;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ 
/*    */ public class SetComponentsLootFunction extends ConditionalLootFunction {
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and((App)ComponentChanges.CODEC.fieldOf("components").forGetter(())).apply((Applicative)instance, SetComponentsLootFunction::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<SetComponentsLootFunction> CODEC;
/*    */   private final ComponentChanges changes;
/*    */   
/*    */   private SetComponentsLootFunction(List<LootCondition> conditions, ComponentChanges changes) {
/* 21 */     super(conditions);
/* 22 */     this.changes = changes;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<SetComponentsLootFunction> getType() {
/* 27 */     return LootFunctionTypes.SET_COMPONENTS;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack process(ItemStack stack, LootContext context) {
/* 32 */     stack.applyChanges(this.changes);
/* 33 */     return stack;
/*    */   }
/*    */   
/*    */   public static <T> ConditionalLootFunction.Builder<?> builder(ComponentType<T> componentType, T value) {
/* 37 */     return builder(conditions -> new SetComponentsLootFunction(conditions, ComponentChanges.builder().add(componentType, object).build()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetComponentsLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */