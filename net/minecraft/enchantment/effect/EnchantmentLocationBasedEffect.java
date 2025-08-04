/*    */ package net.minecraft.enchantment.effect;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.enchantment.EnchantmentEffectContext;
/*    */ import net.minecraft.enchantment.effect.entity.ApplyMobEffectEnchantmentEffect;
/*    */ import net.minecraft.enchantment.effect.entity.ChangeItemDamageEnchantmentEffect;
/*    */ import net.minecraft.enchantment.effect.entity.DamageEntityEnchantmentEffect;
/*    */ import net.minecraft.enchantment.effect.entity.ExplodeEnchantmentEffect;
/*    */ import net.minecraft.enchantment.effect.entity.IgniteEnchantmentEffect;
/*    */ import net.minecraft.enchantment.effect.entity.PlaySoundEnchantmentEffect;
/*    */ import net.minecraft.enchantment.effect.entity.ReplaceBlockEnchantmentEffect;
/*    */ import net.minecraft.enchantment.effect.entity.ReplaceDiskEnchantmentEffect;
/*    */ import net.minecraft.enchantment.effect.entity.RunFunctionEnchantmentEffect;
/*    */ import net.minecraft.enchantment.effect.entity.SetBlockPropertiesEnchantmentEffect;
/*    */ import net.minecraft.enchantment.effect.entity.SpawnParticlesEnchantmentEffect;
/*    */ import net.minecraft.enchantment.effect.entity.SummonEntityEnchantmentEffect;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ 
/*    */ public interface EnchantmentLocationBasedEffect
/*    */ {
/*    */   public static final Codec<EnchantmentLocationBasedEffect> CODEC = Registries.ENCHANTMENT_LOCATION_BASED_EFFECT_TYPE.getCodec().dispatch(EnchantmentLocationBasedEffect::getCodec, Function.identity());
/*    */   
/*    */   static MapCodec<? extends EnchantmentLocationBasedEffect> registerAndGetDefault(Registry<MapCodec<? extends EnchantmentLocationBasedEffect>> registry) {
/* 31 */     Registry.register(registry, "all_of", AllOfEnchantmentEffects.LocationBasedEffects.CODEC);
/* 32 */     Registry.register(registry, "apply_mob_effect", ApplyMobEffectEnchantmentEffect.CODEC);
/* 33 */     Registry.register(registry, "attribute", AttributeEnchantmentEffect.CODEC);
/* 34 */     Registry.register(registry, "change_item_damage", ChangeItemDamageEnchantmentEffect.CODEC);
/* 35 */     Registry.register(registry, "damage_entity", DamageEntityEnchantmentEffect.CODEC);
/* 36 */     Registry.register(registry, "explode", ExplodeEnchantmentEffect.CODEC);
/* 37 */     Registry.register(registry, "ignite", IgniteEnchantmentEffect.CODEC);
/* 38 */     Registry.register(registry, "play_sound", PlaySoundEnchantmentEffect.CODEC);
/* 39 */     Registry.register(registry, "replace_block", ReplaceBlockEnchantmentEffect.CODEC);
/* 40 */     Registry.register(registry, "replace_disk", ReplaceDiskEnchantmentEffect.CODEC);
/* 41 */     Registry.register(registry, "run_function", RunFunctionEnchantmentEffect.CODEC);
/* 42 */     Registry.register(registry, "set_block_properties", SetBlockPropertiesEnchantmentEffect.CODEC);
/* 43 */     Registry.register(registry, "spawn_particles", SpawnParticlesEnchantmentEffect.CODEC);
/* 44 */     return (MapCodec<? extends EnchantmentLocationBasedEffect>)Registry.register(registry, "summon_entity", SummonEntityEnchantmentEffect.CODEC);
/*    */   }
/*    */   
/*    */   void apply(ServerWorld paramServerWorld, int paramInt, EnchantmentEffectContext paramEnchantmentEffectContext, Entity paramEntity, Vec3d paramVec3d, boolean paramBoolean);
/*    */   
/*    */   default void remove(EnchantmentEffectContext context, Entity user, Vec3d pos, int level) {}
/*    */   
/*    */   MapCodec<? extends EnchantmentLocationBasedEffect> getCodec();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\EnchantmentLocationBasedEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */