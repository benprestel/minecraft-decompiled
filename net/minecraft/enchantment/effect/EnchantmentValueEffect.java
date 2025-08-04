/*    */ package net.minecraft.enchantment.effect;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.enchantment.effect.value.AddEnchantmentEffect;
/*    */ import net.minecraft.enchantment.effect.value.MultiplyEnchantmentEffect;
/*    */ import net.minecraft.enchantment.effect.value.RemoveBinomialEnchantmentEffect;
/*    */ import net.minecraft.enchantment.effect.value.SetEnchantmentEffect;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ 
/*    */ public interface EnchantmentValueEffect
/*    */ {
/*    */   static MapCodec<? extends EnchantmentValueEffect> registerAndGetDefault(Registry<MapCodec<? extends EnchantmentValueEffect>> registry) {
/* 18 */     Registry.register(registry, "add", AddEnchantmentEffect.CODEC);
/* 19 */     Registry.register(registry, "all_of", AllOfEnchantmentEffects.ValueEffects.CODEC);
/* 20 */     Registry.register(registry, "multiply", MultiplyEnchantmentEffect.CODEC);
/* 21 */     Registry.register(registry, "remove_binomial", RemoveBinomialEnchantmentEffect.CODEC);
/* 22 */     return (MapCodec<? extends EnchantmentValueEffect>)Registry.register(registry, "set", SetEnchantmentEffect.CODEC); } public static final Codec<EnchantmentValueEffect> CODEC = Registries.ENCHANTMENT_VALUE_EFFECT_TYPE.getCodec().dispatch(EnchantmentValueEffect::getCodec, Function.identity());
/*    */   
/*    */   float apply(int paramInt, Random paramRandom, float paramFloat);
/*    */   
/*    */   MapCodec<? extends EnchantmentValueEffect> getCodec();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\EnchantmentValueEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */