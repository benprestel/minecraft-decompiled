/*    */ package net.minecraft.loot.condition;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Set;
/*    */ import net.minecraft.enchantment.Enchantment;
/*    */ import net.minecraft.enchantment.EnchantmentHelper;
/*    */ import net.minecraft.enchantment.EnchantmentLevelBasedValue;
/*    */ import net.minecraft.enchantment.Enchantments;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.context.LootContextParameters;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.context.ContextParameter;
/*    */ 
/*    */ public final class RandomChanceWithEnchantedBonusLootCondition extends Record implements LootCondition {
/*    */   static {
/* 24 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.floatRange(0.0F, 1.0F).fieldOf("unenchanted_chance").forGetter(RandomChanceWithEnchantedBonusLootCondition::unenchantedChance), (App)EnchantmentLevelBasedValue.CODEC.fieldOf("enchanted_chance").forGetter(RandomChanceWithEnchantedBonusLootCondition::enchantedChance), (App)Enchantment.ENTRY_CODEC.fieldOf("enchantment").forGetter(RandomChanceWithEnchantedBonusLootCondition::enchantment)).apply((Applicative)instance, RandomChanceWithEnchantedBonusLootCondition::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final float unenchantedChance;
/*    */   private final EnchantmentLevelBasedValue enchantedChance;
/*    */   private final RegistryEntry<Enchantment> enchantment;
/*    */   public static final MapCodec<RandomChanceWithEnchantedBonusLootCondition> CODEC;
/*    */   
/*    */   public LootConditionType getType() {
/* 34 */     return LootConditionTypes.RANDOM_CHANCE_WITH_ENCHANTED_BONUS;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 39 */     return Set.of(LootContextParameters.ATTACKING_ENTITY);
/*    */   }
/*    */   
/*    */   public boolean test(LootContext lootContext) {
/* 43 */     Entity entity = (Entity)lootContext.get(LootContextParameters.ATTACKING_ENTITY);
/* 44 */     LivingEntity livingEntity = (LivingEntity)entity; int i = (entity instanceof LivingEntity) ? EnchantmentHelper.getEquipmentLevel(this.enchantment, livingEntity) : 0;
/* 45 */     float f = (i > 0) ? this.enchantedChance.getValue(i) : this.unenchantedChance;
/* 46 */     return (lootContext.getRandom().nextFloat() < f);
/*    */   }
/*    */   
/*    */   public static LootCondition.Builder builder(RegistryWrapper.WrapperLookup registries, float base, float perLevelAboveFirst) {
/* 50 */     RegistryWrapper.Impl<Enchantment> impl = registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/*    */     
/* 52 */     return () -> new RandomChanceWithEnchantedBonusLootCondition(f, (EnchantmentLevelBasedValue)new EnchantmentLevelBasedValue.Linear(f + g, g), (RegistryEntry<Enchantment>)impl.getOrThrow(Enchantments.LOOTING));
/*    */   }
/*    */   
/*    */   public RandomChanceWithEnchantedBonusLootCondition(float f, EnchantmentLevelBasedValue enchantmentLevelBasedValue, RegistryEntry<Enchantment> registryEntry) {
/*    */     this.unenchantedChance = f;
/*    */     this.enchantedChance = enchantmentLevelBasedValue;
/*    */     this.enchantment = registryEntry;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/condition/RandomChanceWithEnchantedBonusLootCondition;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/RandomChanceWithEnchantedBonusLootCondition;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/condition/RandomChanceWithEnchantedBonusLootCondition;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/RandomChanceWithEnchantedBonusLootCondition;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/condition/RandomChanceWithEnchantedBonusLootCondition;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/condition/RandomChanceWithEnchantedBonusLootCondition;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public float unenchantedChance() {
/*    */     return this.unenchantedChance;
/*    */   }
/*    */   
/*    */   public EnchantmentLevelBasedValue enchantedChance() {
/*    */     return this.enchantedChance;
/*    */   }
/*    */   
/*    */   public RegistryEntry<Enchantment> enchantment() {
/*    */     return this.enchantment;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\RandomChanceWithEnchantedBonusLootCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */