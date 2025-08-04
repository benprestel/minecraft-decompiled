/*    */ package net.minecraft.enchantment.effect;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.util.context.ContextType;
/*    */ 
/*    */ public final class TargetedEnchantmentEffect<T> extends Record {
/*    */   public static <S> Codec<TargetedEnchantmentEffect<S>> createPostAttackCodec(Codec<S> effectCodec, ContextType lootContextType) {
/* 14 */     return RecordCodecBuilder.create(instance -> instance.group((App)EnchantmentEffectTarget.CODEC.fieldOf("enchanted").forGetter(TargetedEnchantmentEffect::enchanted), (App)EnchantmentEffectTarget.CODEC.fieldOf("affected").forGetter(TargetedEnchantmentEffect::affected), (App)codec.fieldOf("effect").forGetter(TargetedEnchantmentEffect::effect), (App)EnchantmentEffectEntry.createRequirementsCodec(contextType).optionalFieldOf("requirements").forGetter(TargetedEnchantmentEffect::requirements)).apply((Applicative)instance, TargetedEnchantmentEffect::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final EnchantmentEffectTarget enchanted;
/*    */   
/*    */   private final EnchantmentEffectTarget affected;
/*    */   
/*    */   private final T effect;
/*    */   private final Optional<LootCondition> requirements;
/*    */   
/*    */   public static <S> Codec<TargetedEnchantmentEffect<S>> createEquipmentDropsCodec(Codec<S> effectCodec, ContextType lootContextType) {
/* 26 */     return RecordCodecBuilder.create(instance -> instance.group((App)EnchantmentEffectTarget.CODEC.validate(()).fieldOf("enchanted").forGetter(TargetedEnchantmentEffect::enchanted), (App)codec.fieldOf("effect").forGetter(TargetedEnchantmentEffect::effect), (App)EnchantmentEffectEntry.createRequirementsCodec(contextType).optionalFieldOf("requirements").forGetter(TargetedEnchantmentEffect::requirements)).apply((Applicative)instance, ()));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean test(LootContext lootContext) {
/* 43 */     return this.requirements.isEmpty() ? true : ((LootCondition)this.requirements.get()).test(lootContext);
/*    */   }
/*    */   
/*    */   public TargetedEnchantmentEffect(EnchantmentEffectTarget enchantmentEffectTarget, EnchantmentEffectTarget enchantmentEffectTarget2, T object, Optional<LootCondition> optional) {
/*    */     this.enchanted = enchantmentEffectTarget;
/*    */     this.affected = enchantmentEffectTarget2;
/*    */     this.effect = object;
/*    */     this.requirements = optional;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/TargetedEnchantmentEffect;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/TargetedEnchantmentEffect;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/TargetedEnchantmentEffect<TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/TargetedEnchantmentEffect;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/TargetedEnchantmentEffect;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/TargetedEnchantmentEffect<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/TargetedEnchantmentEffect;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/effect/TargetedEnchantmentEffect;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/effect/TargetedEnchantmentEffect<TT;>;
/*    */   }
/*    */   
/*    */   public EnchantmentEffectTarget enchanted() {
/*    */     return this.enchanted;
/*    */   }
/*    */   
/*    */   public EnchantmentEffectTarget affected() {
/*    */     return this.affected;
/*    */   }
/*    */   
/*    */   public T effect() {
/*    */     return this.effect;
/*    */   }
/*    */   
/*    */   public Optional<LootCondition> requirements() {
/*    */     return this.requirements;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\TargetedEnchantmentEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */