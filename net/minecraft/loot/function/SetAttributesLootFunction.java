/*     */ package net.minecraft.loot.function;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.datafixers.util.Function5;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.AttributeModifierSlot;
/*     */ import net.minecraft.component.type.AttributeModifiersComponent;
/*     */ import net.minecraft.entity.attribute.EntityAttribute;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.LootNumberProviderTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ 
/*     */ public class SetAttributesLootFunction extends ConditionalLootFunction {
/*     */   public static final MapCodec<SetAttributesLootFunction> CODEC;
/*     */   private final List<Attribute> attributes;
/*     */   private final boolean replace;
/*     */   
/*     */   static {
/*  30 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)Attribute.CODEC.listOf().fieldOf("modifiers").forGetter(()), (App)Codec.BOOL.optionalFieldOf("replace", Boolean.valueOf(true)).forGetter(()))).apply((Applicative)instance, SetAttributesLootFunction::new));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   SetAttributesLootFunction(List<LootCondition> conditions, List<Attribute> attributes, boolean replace) {
/*  43 */     super(conditions);
/*  44 */     this.attributes = List.copyOf(attributes);
/*  45 */     this.replace = replace;
/*     */   }
/*     */ 
/*     */   
/*     */   public LootFunctionType<SetAttributesLootFunction> getType() {
/*  50 */     return LootFunctionTypes.SET_ATTRIBUTES;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Set<ContextParameter<?>> getAllowedParameters() {
/*  57 */     return (Set<ContextParameter<?>>)this.attributes.stream().flatMap(attribute -> attribute.amount.getAllowedParameters().stream()).collect(ImmutableSet.toImmutableSet());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack process(ItemStack stack, LootContext context) {
/*  63 */     if (this.replace) {
/*  64 */       stack.set(DataComponentTypes.ATTRIBUTE_MODIFIERS, applyTo(context, AttributeModifiersComponent.DEFAULT));
/*     */     
/*     */     }
/*     */     else {
/*     */       
/*  69 */       stack.apply(DataComponentTypes.ATTRIBUTE_MODIFIERS, AttributeModifiersComponent.DEFAULT, attributeModifiersComponent -> applyTo(lootContext, attributeModifiersComponent));
/*     */     } 
/*     */ 
/*     */     
/*  73 */     return stack;
/*     */   }
/*     */   
/*     */   private AttributeModifiersComponent applyTo(LootContext context, AttributeModifiersComponent attributeModifiersComponent) {
/*  77 */     Random random = context.getRandom();
/*     */     
/*  79 */     for (Attribute attribute : this.attributes) {
/*  80 */       AttributeModifierSlot attributeModifierSlot = (AttributeModifierSlot)Util.getRandom(attribute.slots, random);
/*  81 */       attributeModifiersComponent = attributeModifiersComponent.with(attribute.attribute, new EntityAttributeModifier(attribute.id, attribute.amount
/*  82 */             .nextFloat(context), attribute.operation), attributeModifierSlot);
/*     */     } 
/*     */ 
/*     */     
/*  86 */     return attributeModifiersComponent;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static AttributeBuilder attributeBuilder(Identifier id, RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier.Operation operation, LootNumberProvider amountRange) {
/*  92 */     return new AttributeBuilder(id, attribute, operation, amountRange);
/*     */   }
/*     */   
/*     */   public static Builder builder() {
/*  96 */     return new Builder();
/*     */   }
/*     */ 
/*     */   
/*     */   private static final class Attribute
/*     */     extends Record
/*     */   {
/*     */     final Identifier id;
/*     */     
/*     */     final RegistryEntry<EntityAttribute> attribute;
/*     */     final EntityAttributeModifier.Operation operation;
/*     */     final LootNumberProvider amount;
/* 108 */     private static final Codec<List<AttributeModifierSlot>> EQUIPMENT_SLOT_LIST_CODEC = Codecs.nonEmptyList(Codecs.listOrSingle(AttributeModifierSlot.CODEC)); final List<AttributeModifierSlot> slots; public static final Codec<Attribute> CODEC; Attribute(Identifier identifier, RegistryEntry<EntityAttribute> registryEntry, EntityAttributeModifier.Operation operation, LootNumberProvider amount, List<AttributeModifierSlot> list) { this.id = identifier; this.attribute = registryEntry; this.operation = operation; this.amount = amount; this.slots = list; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/loot/function/SetAttributesLootFunction$Attribute;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/function/SetAttributesLootFunction$Attribute; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/function/SetAttributesLootFunction$Attribute;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/function/SetAttributesLootFunction$Attribute; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/loot/function/SetAttributesLootFunction$Attribute;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/loot/function/SetAttributesLootFunction$Attribute;
/* 108 */       //   0	8	1	object	Ljava/lang/Object; } static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Identifier.CODEC.fieldOf("id").forGetter(Attribute::id), (App)EntityAttribute.CODEC.fieldOf("attribute").forGetter(Attribute::attribute), (App)EntityAttributeModifier.Operation.CODEC.fieldOf("operation").forGetter(Attribute::operation), (App)LootNumberProviderTypes.CODEC.fieldOf("amount").forGetter(Attribute::amount), (App)EQUIPMENT_SLOT_LIST_CODEC.fieldOf("slot").forGetter(Attribute::slots)).apply((Applicative)instance, Attribute::new)); }
/*     */     
/*     */     public Identifier id() {
/*     */       return this.id;
/*     */     }
/*     */     public RegistryEntry<EntityAttribute> attribute() {
/*     */       return this.attribute;
/*     */     }
/*     */     public EntityAttributeModifier.Operation operation() {
/*     */       return this.operation;
/*     */     }
/*     */     public LootNumberProvider amount() {
/*     */       return this.amount;
/*     */     }
/*     */     public List<AttributeModifierSlot> slots() {
/*     */       return this.slots;
/*     */     } }
/*     */   public static class AttributeBuilder { private final Identifier id; private final RegistryEntry<EntityAttribute> attribute; private final EntityAttributeModifier.Operation operation;
/*     */     private final LootNumberProvider amount;
/* 127 */     private final Set<AttributeModifierSlot> slots = EnumSet.noneOf(AttributeModifierSlot.class); public AttributeBuilder(Identifier id, RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier.Operation operation, LootNumberProvider amount) { this.id = id;
/* 128 */       this.attribute = attribute;
/* 129 */       this.operation = operation;
/* 130 */       this.amount = amount; }
/*     */ 
/*     */     
/*     */     public AttributeBuilder slot(AttributeModifierSlot slot) {
/* 134 */       this.slots.add(slot);
/* 135 */       return this;
/*     */     }
/*     */     
/*     */     public SetAttributesLootFunction.Attribute build() {
/* 139 */       return new SetAttributesLootFunction.Attribute(this.id, this.attribute, this.operation, this.amount, List.copyOf(this.slots));
/*     */     } }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Builder
/*     */     extends ConditionalLootFunction.Builder<Builder>
/*     */   {
/*     */     private final boolean replace;
/* 148 */     private final List<SetAttributesLootFunction.Attribute> attributes = Lists.newArrayList(); public Builder(boolean replace) { this.replace = replace; }
/*     */ 
/*     */     
/*     */     public Builder() {
/* 152 */       this(false);
/*     */     }
/*     */     
/*     */     protected Builder getThisBuilder() {
/* 156 */       return this;
/*     */     }
/*     */     
/*     */     public Builder attribute(SetAttributesLootFunction.AttributeBuilder attribute) {
/* 160 */       this.attributes.add(attribute.build());
/* 161 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public LootFunction build() {
/* 166 */       return new SetAttributesLootFunction(getConditions(), this.attributes, this.replace);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetAttributesLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */