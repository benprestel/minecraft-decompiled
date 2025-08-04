/*    */ package net.minecraft.enchantment.effect;
/*    */ import com.google.common.collect.HashMultimap;
/*    */ import com.google.common.collect.Multimap;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.enchantment.EnchantmentEffectContext;
/*    */ import net.minecraft.enchantment.EnchantmentLevelBasedValue;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EquipmentSlot;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.attribute.EntityAttribute;
/*    */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public final class AttributeEnchantmentEffect extends Record implements EnchantmentLocationBasedEffect {
/*    */   static {
/* 23 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Identifier.CODEC.fieldOf("id").forGetter(AttributeEnchantmentEffect::id), (App)EntityAttribute.CODEC.fieldOf("attribute").forGetter(AttributeEnchantmentEffect::attribute), (App)EnchantmentLevelBasedValue.CODEC.fieldOf("amount").forGetter(AttributeEnchantmentEffect::amount), (App)EntityAttributeModifier.Operation.CODEC.fieldOf("operation").forGetter(AttributeEnchantmentEffect::operation)).apply((Applicative)instance, AttributeEnchantmentEffect::new));
/*    */   }
/*    */   
/*    */   private final Identifier id;
/*    */   private final RegistryEntry<EntityAttribute> attribute;
/*    */   private final EnchantmentLevelBasedValue amount;
/*    */   private final EntityAttributeModifier.Operation operation;
/*    */   public static final MapCodec<AttributeEnchantmentEffect> CODEC;
/*    */   
/*    */   private Identifier getModifierId(StringIdentifiable suffix) {
/* 33 */     return this.id.withSuffixedPath("/" + suffix.asString());
/*    */   }
/*    */   
/*    */   public EntityAttributeModifier createAttributeModifier(int value, StringIdentifiable suffix) {
/* 37 */     return new EntityAttributeModifier(getModifierId(suffix), amount().getValue(value), operation());
/*    */   }
/*    */ 
/*    */   
/*    */   public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos, boolean newlyApplied) {
/* 42 */     if (newlyApplied && user instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)user;
/* 43 */       livingEntity.getAttributes().addTemporaryModifiers((Multimap)getModifiers(level, context.slot())); }
/*    */   
/*    */   }
/*    */ 
/*    */   
/*    */   public void remove(EnchantmentEffectContext context, Entity user, Vec3d pos, int level) {
/* 49 */     if (user instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)user;
/* 50 */       livingEntity.getAttributes().removeModifiers((Multimap)getModifiers(level, context.slot())); }
/*    */   
/*    */   }
/*    */   
/*    */   private HashMultimap<RegistryEntry<EntityAttribute>, EntityAttributeModifier> getModifiers(int level, EquipmentSlot slot) {
/* 55 */     HashMultimap<RegistryEntry<EntityAttribute>, EntityAttributeModifier> hashMultimap = HashMultimap.create();
/* 56 */     hashMultimap.put(this.attribute, createAttributeModifier(level, (StringIdentifiable)slot));
/* 57 */     return hashMultimap;
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<AttributeEnchantmentEffect> getCodec() {
/* 62 */     return CODEC;
/*    */   }
/*    */   
/*    */   public AttributeEnchantmentEffect(Identifier identifier, RegistryEntry<EntityAttribute> registryEntry, EnchantmentLevelBasedValue enchantmentLevelBasedValue, EntityAttributeModifier.Operation operation) {
/*    */     this.id = identifier;
/*    */     this.attribute = registryEntry;
/*    */     this.amount = enchantmentLevelBasedValue;
/*    */     this.operation = operation;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/AttributeEnchantmentEffect;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/AttributeEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/AttributeEnchantmentEffect;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/AttributeEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/AttributeEnchantmentEffect;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/effect/AttributeEnchantmentEffect;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Identifier id() {
/*    */     return this.id;
/*    */   }
/*    */   
/*    */   public RegistryEntry<EntityAttribute> attribute() {
/*    */     return this.attribute;
/*    */   }
/*    */   
/*    */   public EnchantmentLevelBasedValue amount() {
/*    */     return this.amount;
/*    */   }
/*    */   
/*    */   public EntityAttributeModifier.Operation operation() {
/*    */     return this.operation;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\AttributeEnchantmentEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */