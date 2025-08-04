/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.FireworkExplosionComponent;
/*    */ import net.minecraft.component.type.FireworksComponent;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.util.collection.ListOperation;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public class SetFireworksLootFunction extends ConditionalLootFunction {
/* 18 */   public static final FireworksComponent DEFAULT_FIREWORKS = new FireworksComponent(0, List.of()); public static final MapCodec<SetFireworksLootFunction> CODEC; private final Optional<ListOperation.Values<FireworkExplosionComponent>> explosions; static { CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)ListOperation.Values.createCodec(FireworkExplosionComponent.CODEC, 256).optionalFieldOf("explosions").forGetter(()), (App)Codecs.UNSIGNED_BYTE.optionalFieldOf("flight_duration").forGetter(()))).apply((Applicative)instance, SetFireworksLootFunction::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private final Optional<Integer> flightDuration;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected SetFireworksLootFunction(List<LootCondition> conditions, Optional<ListOperation.Values<FireworkExplosionComponent>> explosions, Optional<Integer> flightDuration) {
/* 34 */     super(conditions);
/* 35 */     this.explosions = explosions;
/* 36 */     this.flightDuration = flightDuration;
/*    */   }
/*    */ 
/*    */   
/*    */   protected ItemStack process(ItemStack stack, LootContext context) {
/* 41 */     stack.apply(DataComponentTypes.FIREWORKS, DEFAULT_FIREWORKS, this::apply);
/* 42 */     return stack;
/*    */   }
/*    */ 
/*    */   
/*    */   private FireworksComponent apply(FireworksComponent fireworksComponent) {
/* 47 */     Objects.requireNonNull(fireworksComponent); return new FireworksComponent(((Integer)this.flightDuration.orElseGet(fireworksComponent::flightDuration)).intValue(), this.explosions
/* 48 */         .<List>map(values -> values.apply(fireworksComponent.explosions())).orElse(fireworksComponent.explosions()));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public LootFunctionType<SetFireworksLootFunction> getType() {
/* 54 */     return LootFunctionTypes.SET_FIREWORKS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetFireworksLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */