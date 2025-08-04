/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*    */ import net.minecraft.loot.provider.number.LootNumberProviderTypes;
/*    */ import net.minecraft.util.context.ContextParameter;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ public class SetOminousBottleAmplifierLootFunction extends ConditionalLootFunction {
/*    */   static {
/* 19 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and((App)LootNumberProviderTypes.CODEC.fieldOf("amplifier").forGetter(())).apply((Applicative)instance, SetOminousBottleAmplifierLootFunction::new));
/*    */   }
/*    */   
/*    */   static final MapCodec<SetOminousBottleAmplifierLootFunction> CODEC;
/*    */   private final LootNumberProvider amplifier;
/*    */   
/*    */   private SetOminousBottleAmplifierLootFunction(List<LootCondition> conditions, LootNumberProvider amplifier) {
/* 26 */     super(conditions);
/* 27 */     this.amplifier = amplifier;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 32 */     return this.amplifier.getAllowedParameters();
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<SetOminousBottleAmplifierLootFunction> getType() {
/* 37 */     return LootFunctionTypes.SET_OMINOUS_BOTTLE_AMPLIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack process(ItemStack stack, LootContext context) {
/* 42 */     int i = MathHelper.clamp(this.amplifier.nextInt(context), 0, 4);
/* 43 */     stack.set(DataComponentTypes.OMINOUS_BOTTLE_AMPLIFIER, new OminousBottleAmplifierComponent(i));
/* 44 */     return stack;
/*    */   }
/*    */   
/*    */   public LootNumberProvider getAmplifier() {
/* 48 */     return this.amplifier;
/*    */   }
/*    */   
/*    */   public static ConditionalLootFunction.Builder<?> builder(LootNumberProvider amplifier) {
/* 52 */     return builder(conditions -> new SetOminousBottleAmplifierLootFunction(conditions, lootNumberProvider));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetOminousBottleAmplifierLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */