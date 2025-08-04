/*    */ package net.minecraft.enchantment.effect.entity;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.enchantment.EnchantmentEffectContext;
/*    */ import net.minecraft.enchantment.EnchantmentLevelBasedValue;
/*    */ import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.effect.StatusEffect;
/*    */ import net.minecraft.entity.effect.StatusEffectInstance;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public final class ApplyMobEffectEnchantmentEffect
/*    */   extends Record implements EnchantmentEntityEffect {
/*    */   private final RegistryEntryList<StatusEffect> toApply;
/*    */   
/*    */   static {
/* 30 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryCodecs.entryList(RegistryKeys.STATUS_EFFECT).fieldOf("to_apply").forGetter(ApplyMobEffectEnchantmentEffect::toApply), (App)EnchantmentLevelBasedValue.CODEC.fieldOf("min_duration").forGetter(ApplyMobEffectEnchantmentEffect::minDuration), (App)EnchantmentLevelBasedValue.CODEC.fieldOf("max_duration").forGetter(ApplyMobEffectEnchantmentEffect::maxDuration), (App)EnchantmentLevelBasedValue.CODEC.fieldOf("min_amplifier").forGetter(ApplyMobEffectEnchantmentEffect::minAmplifier), (App)EnchantmentLevelBasedValue.CODEC.fieldOf("max_amplifier").forGetter(ApplyMobEffectEnchantmentEffect::maxAmplifier)).apply((Applicative)instance, ApplyMobEffectEnchantmentEffect::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final EnchantmentLevelBasedValue minDuration;
/*    */   
/*    */   private final EnchantmentLevelBasedValue maxDuration;
/*    */   private final EnchantmentLevelBasedValue minAmplifier;
/*    */   private final EnchantmentLevelBasedValue maxAmplifier;
/*    */   public static final MapCodec<ApplyMobEffectEnchantmentEffect> CODEC;
/*    */   
/*    */   public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
/* 42 */     if (user instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)user;
/* 43 */       Random random = livingEntity.getRandom();
/* 44 */       Optional<RegistryEntry<StatusEffect>> optional = this.toApply.getRandom(random);
/* 45 */       if (optional.isPresent()) {
/* 46 */         int i = Math.round(MathHelper.nextBetween(random, this.minDuration.getValue(level), this.maxDuration.getValue(level)) * 20.0F);
/* 47 */         int j = Math.max(0, Math.round(MathHelper.nextBetween(random, this.minAmplifier.getValue(level), this.maxAmplifier.getValue(level))));
/* 48 */         livingEntity.addStatusEffect(new StatusEffectInstance(optional.get(), i, j));
/*    */       }  }
/*    */   
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<ApplyMobEffectEnchantmentEffect> getCodec() {
/* 55 */     return CODEC;
/*    */   }
/*    */   
/*    */   public ApplyMobEffectEnchantmentEffect(RegistryEntryList<StatusEffect> registryEntryList, EnchantmentLevelBasedValue enchantmentLevelBasedValue, EnchantmentLevelBasedValue enchantmentLevelBasedValue2, EnchantmentLevelBasedValue enchantmentLevelBasedValue3, EnchantmentLevelBasedValue enchantmentLevelBasedValue4) {
/*    */     this.toApply = registryEntryList;
/*    */     this.minDuration = enchantmentLevelBasedValue;
/*    */     this.maxDuration = enchantmentLevelBasedValue2;
/*    */     this.minAmplifier = enchantmentLevelBasedValue3;
/*    */     this.maxAmplifier = enchantmentLevelBasedValue4;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/entity/ApplyMobEffectEnchantmentEffect;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/ApplyMobEffectEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/entity/ApplyMobEffectEnchantmentEffect;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/ApplyMobEffectEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/entity/ApplyMobEffectEnchantmentEffect;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/effect/entity/ApplyMobEffectEnchantmentEffect;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntryList<StatusEffect> toApply() {
/*    */     return this.toApply;
/*    */   }
/*    */   
/*    */   public EnchantmentLevelBasedValue minDuration() {
/*    */     return this.minDuration;
/*    */   }
/*    */   
/*    */   public EnchantmentLevelBasedValue maxDuration() {
/*    */     return this.maxDuration;
/*    */   }
/*    */   
/*    */   public EnchantmentLevelBasedValue minAmplifier() {
/*    */     return this.minAmplifier;
/*    */   }
/*    */   
/*    */   public EnchantmentLevelBasedValue maxAmplifier() {
/*    */     return this.maxAmplifier;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\entity\ApplyMobEffectEnchantmentEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */