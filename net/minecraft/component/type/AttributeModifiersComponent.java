/*     */ package net.minecraft.component.type;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.text.DecimalFormat;
/*     */ import java.text.DecimalFormatSymbols;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.attribute.EntityAttribute;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ import org.apache.commons.lang3.function.TriConsumer;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class AttributeModifiersComponent
/*     */   extends Record {
/*     */   private final List<Entry> modifiers;
/*     */   public static final AttributeModifiersComponent DEFAULT = new AttributeModifiersComponent(List.of());
/*     */   public static final Codec<AttributeModifiersComponent> CODEC = Entry.CODEC.listOf().xmap(AttributeModifiersComponent::new, AttributeModifiersComponent::modifiers);
/*     */   public static final PacketCodec<RegistryByteBuf, AttributeModifiersComponent> PACKET_CODEC = PacketCodec.tuple(Entry.PACKET_CODEC.collect(PacketCodecs.toList()), AttributeModifiersComponent::modifiers, AttributeModifiersComponent::new);
/*     */   public static final DecimalFormat DECIMAL_FORMAT;
/*     */   
/*     */   public static Builder builder() {
/*  49 */     return new Builder();
/*     */   }
/*     */   
/*     */   public AttributeModifiersComponent with(RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier, AttributeModifierSlot slot) {
/*  53 */     ImmutableList.Builder<Entry> builder = ImmutableList.builderWithExpectedSize(this.modifiers.size() + 1);
/*     */     
/*  55 */     for (Entry entry : this.modifiers) {
/*  56 */       if (!entry.matches(attribute, modifier.id())) {
/*  57 */         builder.add(entry);
/*     */       }
/*     */     } 
/*     */     
/*  61 */     builder.add(new Entry(attribute, modifier, slot));
/*  62 */     return new AttributeModifiersComponent((List<Entry>)builder.build());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void applyModifiers(AttributeModifierSlot slot, TriConsumer<RegistryEntry<EntityAttribute>, EntityAttributeModifier, Display> attributeConsumer) {
/*  68 */     for (Entry entry : this.modifiers) {
/*  69 */       if (entry.slot.equals(slot)) {
/*  70 */         attributeConsumer.accept(entry.attribute, entry.modifier, entry.display);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void applyModifiers(AttributeModifierSlot slot, BiConsumer<RegistryEntry<EntityAttribute>, EntityAttributeModifier> attributeConsumer) {
/*  76 */     for (Entry entry : this.modifiers) {
/*  77 */       if (entry.slot.equals(slot)) {
/*  78 */         attributeConsumer.accept(entry.attribute, entry.modifier);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void applyModifiers(EquipmentSlot slot, BiConsumer<RegistryEntry<EntityAttribute>, EntityAttributeModifier> attributeConsumer) {
/*  84 */     for (Entry entry : this.modifiers) {
/*  85 */       if (entry.slot.matches(slot)) {
/*  86 */         attributeConsumer.accept(entry.attribute, entry.modifier);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public double applyOperations(double base, EquipmentSlot slot) {
/*  92 */     double d = base;
/*     */     
/*  94 */     for (Entry entry : this.modifiers) {
/*  95 */       if (!entry.slot.matches(slot))
/*  96 */         continue;  double e = entry.modifier.value();
/*     */       
/*  98 */       switch (null.field_49330[entry.modifier.operation().ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: break; }  d += 
/*     */ 
/*     */         
/* 101 */         e * d;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 106 */     return d; } public AttributeModifiersComponent(List<Entry> list) { this.modifiers = list; } public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/AttributeModifiersComponent;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent; }
/*     */   public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/AttributeModifiersComponent;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent; }
/*     */   public final boolean equals(Object object) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/AttributeModifiersComponent;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent;
/*     */     //   0	8	1	object	Ljava/lang/Object; }
/*     */   public List<Entry> modifiers() { return this.modifiers; }
/*     */   static {
/*     */     DECIMAL_FORMAT = (DecimalFormat)Util.make(new DecimalFormat("#.##"), format -> format.setDecimalFormatSymbols(DecimalFormatSymbols.getInstance(Locale.ROOT)));
/*     */   }
/* 113 */   public static class Builder { private final ImmutableList.Builder<AttributeModifiersComponent.Entry> entries = ImmutableList.builder();
/*     */     
/*     */     public Builder add(RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier, AttributeModifierSlot slot) {
/* 116 */       this.entries.add(new AttributeModifiersComponent.Entry(attribute, modifier, slot));
/* 117 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder add(RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier, AttributeModifierSlot slot, AttributeModifiersComponent.Display display) {
/* 123 */       this.entries.add(new AttributeModifiersComponent.Entry(attribute, modifier, slot, display));
/* 124 */       return this;
/*     */     }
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
/*     */     
/*     */     public AttributeModifiersComponent build()
/*     */     {
/* 339 */       return new AttributeModifiersComponent((List<AttributeModifiersComponent.Entry>)this.entries.build()); } } public static interface Display { public static final Codec<Display> CODEC; public static final PacketCodec<RegistryByteBuf, Display> PACKET_CODEC = Type.PACKET_CODEC.cast().dispatch(Display::getType, Type::getPacketCodec); static { CODEC = Type.CODEC.dispatch("type", Display::getType, type -> type.codec); } static Display getDefault() { return Default.INSTANCE; } static Display getHidden() { return Hidden.INSTANCE; } static Display createOverride(Text text) { return new Override(text); } Type getType(); void addTooltip(Consumer<Text> param1Consumer, @Nullable PlayerEntity param1PlayerEntity, RegistryEntry<EntityAttribute> param1RegistryEntry, EntityAttributeModifier param1EntityAttributeModifier); public static final class Default extends Record implements Display { static final Default INSTANCE = new Default(); static final MapCodec<Default> CODEC = MapCodec.unit(INSTANCE); static final PacketCodec<RegistryByteBuf, Default> PACKET_CODEC = PacketCodec.unit(INSTANCE); public AttributeModifiersComponent.Display.Type getType() { return AttributeModifiersComponent.Display.Type.DEFAULT; } public void addTooltip(Consumer<Text> textConsumer, @Nullable PlayerEntity player, RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier) { double e, d = modifier.value(); boolean bl = false; if (player != null) if (modifier.idMatches(Item.BASE_ATTACK_DAMAGE_MODIFIER_ID)) { d += player.getAttributeBaseValue(EntityAttributes.ATTACK_DAMAGE); bl = true; } else if (modifier.idMatches(Item.BASE_ATTACK_SPEED_MODIFIER_ID)) { d += player.getAttributeBaseValue(EntityAttributes.ATTACK_SPEED); bl = true; }   if (modifier.operation() == EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE || modifier.operation() == EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL) { e = d * 100.0D; } else if (attribute.matches(EntityAttributes.KNOCKBACK_RESISTANCE)) { e = d * 10.0D; } else { e = d; }  if (bl) { textConsumer.accept(ScreenTexts.space().append((Text)Text.translatable("attribute.modifier.equals." + modifier.operation().getId(), new Object[] { AttributeModifiersComponent.DECIMAL_FORMAT.format(e), Text.translatable(((EntityAttribute)attribute.value()).getTranslationKey()) })).formatted(Formatting.DARK_GREEN)); } else if (d > 0.0D) { textConsumer.accept(Text.translatable("attribute.modifier.plus." + modifier.operation().getId(), new Object[] { AttributeModifiersComponent.DECIMAL_FORMAT.format(e), Text.translatable(((EntityAttribute)attribute.value()).getTranslationKey()) }).formatted(((EntityAttribute)attribute.value()).getFormatting(true))); } else if (d < 0.0D) { textConsumer.accept(Text.translatable("attribute.modifier.take." + modifier.operation().getId(), new Object[] { AttributeModifiersComponent.DECIMAL_FORMAT.format(-e), Text.translatable(((EntityAttribute)attribute.value()).getTranslationKey()) }).formatted(((EntityAttribute)attribute.value()).getFormatting(false))); }  } public final String toString() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default;)Ljava/lang/String;
/*     */         //   6: areturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default; } public final int hashCode() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default;)I
/*     */         //   6: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default; } public final boolean equals(Object object) { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: aload_1
/*     */         //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default;Ljava/lang/Object;)Z
/*     */         //   7: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	8	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default;
/*     */         //   0	8	1	object	Ljava/lang/Object; } } public static final class Hidden extends Record implements Display { static final Hidden INSTANCE = new Hidden(); static final MapCodec<Hidden> CODEC = MapCodec.unit(INSTANCE); static final PacketCodec<RegistryByteBuf, Hidden> PACKET_CODEC = PacketCodec.unit(INSTANCE); public AttributeModifiersComponent.Display.Type getType() { return AttributeModifiersComponent.Display.Type.HIDDEN; } public void addTooltip(Consumer<Text> textConsumer, @Nullable PlayerEntity player, RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier) {} public final String toString() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Hidden;)Ljava/lang/String;
/*     */         //   6: areturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Hidden; } public final int hashCode() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Hidden;)I
/*     */         //   6: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Hidden; } public final boolean equals(Object object) { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: aload_1
/*     */         //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Hidden;Ljava/lang/Object;)Z
/*     */         //   7: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	8	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Hidden;
/*     */         //   0	8	1	object	Ljava/lang/Object; } } public static final class Override extends Record implements Display { private final Text value; static final MapCodec<Override> CODEC; static final PacketCodec<RegistryByteBuf, Override> PACKET_CODEC = PacketCodec.tuple(TextCodecs.REGISTRY_PACKET_CODEC, Override::value, Override::new); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)TextCodecs.CODEC.fieldOf("value").forGetter(Override::value)).apply((Applicative)instance, Override::new)); } public AttributeModifiersComponent.Display.Type getType() { return AttributeModifiersComponent.Display.Type.OVERRIDE; } public void addTooltip(Consumer<Text> textConsumer, @Nullable PlayerEntity player, RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier) { textConsumer.accept(this.value); } public Override(Text text) { this.value = text; } public final String toString() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Override;)Ljava/lang/String;
/*     */         //   6: areturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Override; } public final int hashCode() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Override;)I
/*     */         //   6: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Override; } public final boolean equals(Object object) { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: aload_1
/*     */         //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Override;Ljava/lang/Object;)Z
/*     */         //   7: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	8	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Override;
/*     */         //   0	8	1	object	Ljava/lang/Object; } public Text value() { return this.value; } } public enum Type implements StringIdentifiable { DEFAULT("default", 0, (String)AttributeModifiersComponent.Display.Default.CODEC, AttributeModifiersComponent.Display.Default.PACKET_CODEC), HIDDEN("hidden", 1, (String)AttributeModifiersComponent.Display.Hidden.CODEC, AttributeModifiersComponent.Display.Hidden.PACKET_CODEC), OVERRIDE("override", 2, (String)AttributeModifiersComponent.Display.Override.CODEC, AttributeModifiersComponent.Display.Override.PACKET_CODEC); static final Codec<Type> CODEC = (Codec<Type>)StringIdentifiable.createCodec(Type::values); private static final IntFunction<Type> INDEX_MAPPER = ValueLists.createIndexToValueFunction(Type::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO); static final PacketCodec<ByteBuf, Type> PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, Type::getIndex); private final String id; private final int index; final MapCodec<? extends AttributeModifiersComponent.Display> codec; private final PacketCodec<RegistryByteBuf, ? extends AttributeModifiersComponent.Display> packetCodec; Type(String id, int index, MapCodec<? extends AttributeModifiersComponent.Display> codec, PacketCodec<RegistryByteBuf, ? extends AttributeModifiersComponent.Display> packetCodec) { this.id = id; this.index = index; this.codec = codec; this.packetCodec = packetCodec; } public String asString() { return this.id; } private int getIndex() { return this.index; } private PacketCodec<RegistryByteBuf, ? extends AttributeModifiersComponent.Display> getPacketCodec() { return this.packetCodec; } static {  } } } public static final class Default extends Record implements Display { static final Default INSTANCE = new Default(); static final MapCodec<Default> CODEC = MapCodec.unit(INSTANCE); static final PacketCodec<RegistryByteBuf, Default> PACKET_CODEC = PacketCodec.unit(INSTANCE); public AttributeModifiersComponent.Display.Type getType() { return AttributeModifiersComponent.Display.Type.DEFAULT; } public void addTooltip(Consumer<Text> textConsumer, @Nullable PlayerEntity player, RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier) { double e, d = modifier.value(); boolean bl = false; if (player != null) if (modifier.idMatches(Item.BASE_ATTACK_DAMAGE_MODIFIER_ID)) { d += player.getAttributeBaseValue(EntityAttributes.ATTACK_DAMAGE); bl = true; } else if (modifier.idMatches(Item.BASE_ATTACK_SPEED_MODIFIER_ID)) { d += player.getAttributeBaseValue(EntityAttributes.ATTACK_SPEED); bl = true; }   if (modifier.operation() == EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE || modifier.operation() == EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL) { e = d * 100.0D; } else if (attribute.matches(EntityAttributes.KNOCKBACK_RESISTANCE)) { e = d * 10.0D; } else { e = d; }  if (bl) { textConsumer.accept(ScreenTexts.space().append((Text)Text.translatable("attribute.modifier.equals." + modifier.operation().getId(), new Object[] { AttributeModifiersComponent.DECIMAL_FORMAT.format(e), Text.translatable(((EntityAttribute)attribute.value()).getTranslationKey()) })).formatted(Formatting.DARK_GREEN)); } else if (d > 0.0D) { textConsumer.accept(Text.translatable("attribute.modifier.plus." + modifier.operation().getId(), new Object[] { AttributeModifiersComponent.DECIMAL_FORMAT.format(e), Text.translatable(((EntityAttribute)attribute.value()).getTranslationKey()) }).formatted(((EntityAttribute)attribute.value()).getFormatting(true))); } else if (d < 0.0D) { textConsumer.accept(Text.translatable("attribute.modifier.take." + modifier.operation().getId(), new Object[] { AttributeModifiersComponent.DECIMAL_FORMAT.format(-e), Text.translatable(((EntityAttribute)attribute.value()).getTranslationKey()) }).formatted(((EntityAttribute)attribute.value()).getFormatting(false))); }  } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Default;
/*     */       //   0	8	1	object	Ljava/lang/Object; } } public static final class Hidden extends Record implements Display { static final Hidden INSTANCE = new Hidden(); static final MapCodec<Hidden> CODEC = MapCodec.unit(INSTANCE); static final PacketCodec<RegistryByteBuf, Hidden> PACKET_CODEC = PacketCodec.unit(INSTANCE); public AttributeModifiersComponent.Display.Type getType() { return AttributeModifiersComponent.Display.Type.HIDDEN; } public void addTooltip(Consumer<Text> textConsumer, @Nullable PlayerEntity player, RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier) {} public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Hidden;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Hidden; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Hidden;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Hidden; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Hidden;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Hidden;
/*     */       //   0	8	1	object	Ljava/lang/Object; } } public static final class Override extends Record implements Display { private final Text value; static final MapCodec<Override> CODEC; static final PacketCodec<RegistryByteBuf, Override> PACKET_CODEC = PacketCodec.tuple(TextCodecs.REGISTRY_PACKET_CODEC, Override::value, Override::new); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)TextCodecs.CODEC.fieldOf("value").forGetter(Override::value)).apply((Applicative)instance, Override::new)); } public AttributeModifiersComponent.Display.Type getType() { return AttributeModifiersComponent.Display.Type.OVERRIDE; } public void addTooltip(Consumer<Text> textConsumer, @Nullable PlayerEntity player, RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier) { textConsumer.accept(this.value); } public Override(Text text) { this.value = text; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Override;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Override; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Override;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Override; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Override;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Display$Override;
/* 339 */       //   0	8	1	object	Ljava/lang/Object; } public Text value() { return this.value; } } public enum Type implements StringIdentifiable { DEFAULT("default", 0, (String)AttributeModifiersComponent.Display.Default.CODEC, AttributeModifiersComponent.Display.Default.PACKET_CODEC), HIDDEN("hidden", 1, (String)AttributeModifiersComponent.Display.Hidden.CODEC, AttributeModifiersComponent.Display.Hidden.PACKET_CODEC), OVERRIDE("override", 2, (String)AttributeModifiersComponent.Display.Override.CODEC, AttributeModifiersComponent.Display.Override.PACKET_CODEC); static final Codec<Type> CODEC = (Codec<Type>)StringIdentifiable.createCodec(Type::values); private static final IntFunction<Type> INDEX_MAPPER = ValueLists.createIndexToValueFunction(Type::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO); static final PacketCodec<ByteBuf, Type> PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, Type::getIndex); private final String id; private final int index; final MapCodec<? extends AttributeModifiersComponent.Display> codec; private final PacketCodec<RegistryByteBuf, ? extends AttributeModifiersComponent.Display> packetCodec; Type(String id, int index, MapCodec<? extends AttributeModifiersComponent.Display> codec, PacketCodec<RegistryByteBuf, ? extends AttributeModifiersComponent.Display> packetCodec) { this.id = id; this.index = index; this.codec = codec; this.packetCodec = packetCodec; } public String asString() { return this.id; } private int getIndex() { return this.index; } private PacketCodec<RegistryByteBuf, ? extends AttributeModifiersComponent.Display> getPacketCodec() { return this.packetCodec; } static {  } } public static final class Entry extends Record { public boolean matches(RegistryEntry<EntityAttribute> attribute, Identifier modifierId) { return (attribute.equals(this.attribute) && this.modifier.idMatches(modifierId)); }
/*     */ 
/*     */     
/*     */     final RegistryEntry<EntityAttribute> attribute;
/*     */     final EntityAttributeModifier modifier;
/*     */     final AttributeModifierSlot slot;
/*     */     final AttributeModifiersComponent.Display display;
/*     */     public static final Codec<Entry> CODEC;
/*     */     public static final PacketCodec<RegistryByteBuf, Entry> PACKET_CODEC = PacketCodec.tuple(EntityAttribute.PACKET_CODEC, Entry::attribute, EntityAttributeModifier.PACKET_CODEC, Entry::modifier, AttributeModifierSlot.PACKET_CODEC, Entry::slot, AttributeModifiersComponent.Display.PACKET_CODEC, Entry::display, Entry::new);
/*     */     
/*     */     static {
/*     */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityAttribute.CODEC.fieldOf("type").forGetter(Entry::attribute), (App)EntityAttributeModifier.MAP_CODEC.forGetter(Entry::modifier), (App)AttributeModifierSlot.CODEC.optionalFieldOf("slot", AttributeModifierSlot.ANY).forGetter(Entry::slot), (App)AttributeModifiersComponent.Display.CODEC.optionalFieldOf("display", AttributeModifiersComponent.Display.Default.INSTANCE).forGetter(Entry::display)).apply((Applicative)instance, Entry::new));
/*     */     }
/*     */     
/*     */     public Entry(RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier modifier, AttributeModifierSlot slot) {
/*     */       this(attribute, modifier, slot, AttributeModifiersComponent.Display.getDefault());
/*     */     }
/*     */     
/*     */     public Entry(RegistryEntry<EntityAttribute> registryEntry, EntityAttributeModifier entityAttributeModifier, AttributeModifierSlot attributeModifierSlot, AttributeModifiersComponent.Display display) {
/*     */       this.attribute = registryEntry;
/*     */       this.modifier = entityAttributeModifier;
/*     */       this.slot = attributeModifierSlot;
/*     */       this.display = display;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/AttributeModifiersComponent$Entry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Entry;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/AttributeModifiersComponent$Entry;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Entry;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/AttributeModifiersComponent$Entry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/component/type/AttributeModifiersComponent$Entry;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public RegistryEntry<EntityAttribute> attribute() {
/*     */       return this.attribute;
/*     */     }
/*     */     
/*     */     public EntityAttributeModifier modifier() {
/*     */       return this.modifier;
/*     */     }
/*     */     
/*     */     public AttributeModifierSlot slot() {
/*     */       return this.slot;
/*     */     }
/*     */     
/*     */     public AttributeModifiersComponent.Display display() {
/*     */       return this.display;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\AttributeModifiersComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */