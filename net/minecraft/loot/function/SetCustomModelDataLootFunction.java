/*    */ package net.minecraft.loot.function;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.Collectors;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.CustomModelDataComponent;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*    */ import net.minecraft.loot.provider.number.LootNumberProviderTypes;
/*    */ import net.minecraft.util.collection.ListOperation;
/*    */ import net.minecraft.util.context.ContextParameter;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public class SetCustomModelDataLootFunction extends ConditionalLootFunction {
/* 27 */   private static final Codec<LootNumberProvider> COLOR_CODEC = Codec.withAlternative(LootNumberProviderTypes.CODEC, Codecs.RGB, net.minecraft.loot.provider.number.ConstantLootNumberProvider::new); static { CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)ListOperation.Values.createCodec(LootNumberProviderTypes.CODEC, 2147483647).optionalFieldOf("floats").forGetter(()), (App)ListOperation.Values.createCodec((Codec)Codec.BOOL, 2147483647).optionalFieldOf("flags").forGetter(()), (App)ListOperation.Values.createCodec((Codec)Codec.STRING, 2147483647).optionalFieldOf("strings").forGetter(()), (App)ListOperation.Values.createCodec(COLOR_CODEC, 2147483647).optionalFieldOf("colors").forGetter(()))).apply((Applicative)instance, SetCustomModelDataLootFunction::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<SetCustomModelDataLootFunction> CODEC;
/*    */ 
/*    */ 
/*    */   
/*    */   private final Optional<ListOperation.Values<LootNumberProvider>> floats;
/*    */ 
/*    */ 
/*    */   
/*    */   private final Optional<ListOperation.Values<Boolean>> flags;
/*    */ 
/*    */   
/*    */   private final Optional<ListOperation.Values<String>> strings;
/*    */ 
/*    */   
/*    */   private final Optional<ListOperation.Values<LootNumberProvider>> colors;
/*    */ 
/*    */ 
/*    */   
/*    */   public SetCustomModelDataLootFunction(List<LootCondition> conditions, Optional<ListOperation.Values<LootNumberProvider>> floats, Optional<ListOperation.Values<Boolean>> flags, Optional<ListOperation.Values<String>> strings, Optional<ListOperation.Values<LootNumberProvider>> colors) {
/* 52 */     super(conditions);
/* 53 */     this.floats = floats;
/* 54 */     this.flags = flags;
/* 55 */     this.strings = strings;
/* 56 */     this.colors = colors;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 61 */     return (Set<ContextParameter<?>>)Stream.concat(this.floats.stream(), this.colors.stream())
/* 62 */       .flatMap(operation -> operation.value().stream())
/* 63 */       .flatMap(value -> value.getAllowedParameters().stream())
/* 64 */       .collect(Collectors.toSet());
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<SetCustomModelDataLootFunction> getType() {
/* 69 */     return LootFunctionTypes.SET_CUSTOM_MODEL_DATA;
/*    */   }
/*    */   
/*    */   private static <T> List<T> apply(Optional<ListOperation.Values<T>> values, List<T> current) {
/* 73 */     return values.<List<T>>map(operation -> operation.apply(list)).orElse(current);
/*    */   }
/*    */   
/*    */   private static <T, E> List<E> apply(Optional<ListOperation.Values<T>> values, List<E> current, Function<T, E> operationValueToAppliedValue) {
/* 77 */     return values.<List<E>>map(operation -> {
/*    */           List<E> list2 = operation.value().stream().map(function).toList();
/*    */           return operation.operation().apply(list, list2);
/* 80 */         }).orElse(current);
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack process(ItemStack stack, LootContext context) {
/* 85 */     CustomModelDataComponent customModelDataComponent = (CustomModelDataComponent)stack.getOrDefault(DataComponentTypes.CUSTOM_MODEL_DATA, CustomModelDataComponent.DEFAULT);
/* 86 */     stack.set(DataComponentTypes.CUSTOM_MODEL_DATA, new CustomModelDataComponent(
/*    */ 
/*    */           
/* 89 */           apply(this.floats, customModelDataComponent.floats(), provider -> Float.valueOf(provider.nextFloat(lootContext))), 
/* 90 */           apply(this.flags, customModelDataComponent.flags()), 
/* 91 */           apply(this.strings, customModelDataComponent.strings()), 
/* 92 */           apply(this.colors, customModelDataComponent.colors(), provider -> Integer.valueOf(provider.nextInt(lootContext)))));
/*    */ 
/*    */     
/* 95 */     return stack;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetCustomModelDataLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */