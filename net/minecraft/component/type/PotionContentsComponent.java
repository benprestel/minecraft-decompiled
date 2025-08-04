/*     */ package net.minecraft.component.type;
/*     */ import com.google.common.base.Function;
/*     */ import com.google.common.collect.Iterables;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.OptionalInt;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.attribute.EntityAttribute;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.entity.effect.StatusEffect;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffectUtil;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.tooltip.TooltipAppender;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.potion.Potion;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.ColorHelper;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public final class PotionContentsComponent extends Record implements Consumable, TooltipAppender {
/*     */   private final Optional<RegistryEntry<Potion>> potion;
/*     */   private final Optional<Integer> customColor;
/*     */   private final List<StatusEffectInstance> customEffects;
/*     */   private final Optional<String> customName;
/*  46 */   public static final PotionContentsComponent DEFAULT = new PotionContentsComponent(Optional.empty(), Optional.empty(), List.of(), Optional.empty()); private static final Text NONE_TEXT = (Text)Text.translatable("effect.none").formatted(Formatting.GRAY); public static final int EFFECTLESS_COLOR = -13083194; private static final Codec<PotionContentsComponent> BASE_CODEC; public static final Codec<PotionContentsComponent> CODEC = Codec.withAlternative(BASE_CODEC, Potion.CODEC, PotionContentsComponent::new); public static final PacketCodec<RegistryByteBuf, PotionContentsComponent> PACKET_CODEC = PacketCodec.tuple(Potion.PACKET_CODEC.collect(PacketCodecs::optional), PotionContentsComponent::potion, PacketCodecs.INTEGER.collect(PacketCodecs::optional), PotionContentsComponent::customColor, StatusEffectInstance.PACKET_CODEC.collect(PacketCodecs.toList()), PotionContentsComponent::customEffects, PacketCodecs.STRING.collect(PacketCodecs::optional), PotionContentsComponent::customName, PotionContentsComponent::new); static { BASE_CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Potion.CODEC.optionalFieldOf("potion").forGetter(PotionContentsComponent::potion), (App)Codec.INT.optionalFieldOf("custom_color").forGetter(PotionContentsComponent::customColor), (App)StatusEffectInstance.CODEC.listOf().optionalFieldOf("custom_effects", List.of()).forGetter(PotionContentsComponent::customEffects), (App)Codec.STRING.optionalFieldOf("custom_name").forGetter(PotionContentsComponent::customName)).apply((Applicative)instance, PotionContentsComponent::new)); }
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
/*     */   public PotionContentsComponent(RegistryEntry<Potion> potion) {
/*  68 */     this(Optional.of(potion), Optional.empty(), List.of(), Optional.empty());
/*     */   }
/*     */   
/*     */   public static ItemStack createStack(Item item, RegistryEntry<Potion> potion) {
/*  72 */     ItemStack itemStack = new ItemStack((ItemConvertible)item);
/*  73 */     itemStack.set(DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(potion));
/*  74 */     return itemStack;
/*     */   }
/*     */   
/*     */   public boolean matches(RegistryEntry<Potion> potion) {
/*  78 */     return (this.potion.isPresent() && ((RegistryEntry)this.potion.get()).matches(potion) && this.customEffects.isEmpty());
/*     */   }
/*     */   
/*     */   public Iterable<StatusEffectInstance> getEffects() {
/*  82 */     if (this.potion.isEmpty()) {
/*  83 */       return this.customEffects;
/*     */     }
/*  85 */     if (this.customEffects.isEmpty())
/*  86 */       return ((Potion)((RegistryEntry)this.potion.get()).value()).getEffects(); 
/*  87 */     return Iterables.concat(((Potion)((RegistryEntry)this.potion.get()).value()).getEffects(), this.customEffects);
/*     */   }
/*     */ 
/*     */   
/*     */   public void forEachEffect(Consumer<StatusEffectInstance> effectConsumer, float durationMultiplier) {
/*  92 */     if (this.potion.isPresent()) {
/*  93 */       for (StatusEffectInstance statusEffectInstance : ((Potion)((RegistryEntry)this.potion.get()).value()).getEffects()) {
/*  94 */         effectConsumer.accept(statusEffectInstance.withScaledDuration(durationMultiplier));
/*     */       }
/*     */     }
/*     */     
/*  98 */     for (StatusEffectInstance statusEffectInstance : this.customEffects) {
/*  99 */       effectConsumer.accept(statusEffectInstance.withScaledDuration(durationMultiplier));
/*     */     }
/*     */   }
/*     */   
/*     */   public PotionContentsComponent with(RegistryEntry<Potion> potion) {
/* 104 */     return new PotionContentsComponent(Optional.of(potion), this.customColor, this.customEffects, this.customName);
/*     */   }
/*     */   
/*     */   public PotionContentsComponent with(StatusEffectInstance customEffect) {
/* 108 */     return new PotionContentsComponent(this.potion, this.customColor, Util.withAppended(this.customEffects, customEffect), this.customName);
/*     */   }
/*     */   
/*     */   public int getColor() {
/* 112 */     return getColor(-13083194);
/*     */   }
/*     */   
/*     */   public int getColor(int defaultColor) {
/* 116 */     return this.customColor.isPresent() ? ((Integer)this.customColor.get()).intValue() : mixColors(getEffects()).orElse(defaultColor);
/*     */   }
/*     */   
/*     */   public Text getName(String prefix) {
/* 120 */     String string = this.customName.or(() -> this.potion.map(())).orElse("empty");
/* 121 */     return (Text)Text.translatable(prefix + prefix);
/*     */   }
/*     */   
/*     */   public static OptionalInt mixColors(Iterable<StatusEffectInstance> effects) {
/* 125 */     int i = 0;
/* 126 */     int j = 0;
/* 127 */     int k = 0;
/* 128 */     int l = 0;
/*     */     
/* 130 */     for (StatusEffectInstance statusEffectInstance : effects) {
/* 131 */       if (!statusEffectInstance.shouldShowParticles())
/* 132 */         continue;  int m = ((StatusEffect)statusEffectInstance.getEffectType().value()).getColor();
/* 133 */       int n = statusEffectInstance.getAmplifier() + 1;
/* 134 */       i += n * ColorHelper.getRed(m);
/* 135 */       j += n * ColorHelper.getGreen(m);
/* 136 */       k += n * ColorHelper.getBlue(m);
/* 137 */       l += n;
/*     */     } 
/*     */ 
/*     */     
/* 141 */     return (l == 0) ? OptionalInt.empty() : OptionalInt.of(ColorHelper.getArgb(i / l, j / l, k / l));
/*     */   }
/*     */   
/*     */   public boolean hasEffects() {
/* 145 */     return !this.customEffects.isEmpty() ? true : ((this.potion.isPresent() && !((Potion)((RegistryEntry)this.potion.get()).value()).getEffects().isEmpty()));
/*     */   }
/*     */   
/*     */   public List<StatusEffectInstance> customEffects() {
/* 149 */     return Lists.transform(this.customEffects, StatusEffectInstance::new);
/*     */   }
/*     */   public void apply(LivingEntity user, float durationMultiplier) {
/*     */     ServerWorld serverWorld;
/* 153 */     World world = user.getWorld(); if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; } else { return; }
/* 154 */      PlayerEntity playerEntity = (PlayerEntity)user, playerEntity2 = (user instanceof PlayerEntity) ? playerEntity : null;
/* 155 */     forEachEffect(effect -> { if (((StatusEffect)effect.getEffectType().value()).isInstant()) { ((StatusEffect)effect.getEffectType().value()).applyInstantEffect(serverWorld, (Entity)playerEntity, (Entity)playerEntity, livingEntity, effect.getAmplifier(), 1.0D); } else { livingEntity.addStatusEffect(effect); }  }durationMultiplier);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void buildTooltip(Iterable<StatusEffectInstance> effects, Consumer<Text> textConsumer, float durationMultiplier, float tickRate) {
/* 166 */     List<Pair<RegistryEntry<EntityAttribute>, EntityAttributeModifier>> list = Lists.newArrayList();
/* 167 */     boolean bl = true;
/*     */     
/* 169 */     for (StatusEffectInstance statusEffectInstance : effects) {
/* 170 */       bl = false;
/* 171 */       RegistryEntry<StatusEffect> registryEntry = statusEffectInstance.getEffectType();
/* 172 */       int i = statusEffectInstance.getAmplifier();
/* 173 */       ((StatusEffect)registryEntry.value()).forEachAttributeModifier(i, (attribute, modifier) -> list.add(new Pair(attribute, modifier)));
/* 174 */       MutableText mutableText = getEffectText(registryEntry, i);
/* 175 */       if (!statusEffectInstance.isDurationBelow(20)) {
/* 176 */         mutableText = Text.translatable("potion.withDuration", new Object[] { mutableText, StatusEffectUtil.getDurationText(statusEffectInstance, durationMultiplier, tickRate) });
/*     */       }
/*     */       
/* 179 */       textConsumer.accept(mutableText.formatted(((StatusEffect)registryEntry.value()).getCategory().getFormatting()));
/*     */     } 
/*     */     
/* 182 */     if (bl) {
/* 183 */       textConsumer.accept(NONE_TEXT);
/*     */     }
/*     */     
/* 186 */     if (!list.isEmpty()) {
/* 187 */       textConsumer.accept(ScreenTexts.EMPTY);
/* 188 */       textConsumer.accept(Text.translatable("potion.whenDrank").formatted(Formatting.DARK_PURPLE));
/*     */       
/* 190 */       for (Pair<RegistryEntry<EntityAttribute>, EntityAttributeModifier> pair : list) {
/* 191 */         double e; EntityAttributeModifier entityAttributeModifier = (EntityAttributeModifier)pair.getSecond();
/* 192 */         double d = entityAttributeModifier.value();
/*     */         
/* 194 */         if (entityAttributeModifier.operation() == EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE || entityAttributeModifier.operation() == EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL) {
/*     */ 
/*     */ 
/*     */           
/* 198 */           e = entityAttributeModifier.value() * 100.0D;
/*     */         } else {
/*     */           e = entityAttributeModifier.value();
/* 201 */         }  if (d > 0.0D) {
/* 202 */           textConsumer.accept(
/* 203 */               Text.translatable("attribute.modifier.plus." + entityAttributeModifier.operation().getId(), new Object[] { AttributeModifiersComponent.DECIMAL_FORMAT
/*     */                   
/* 205 */                   .format(e), 
/* 206 */                   Text.translatable(((EntityAttribute)((RegistryEntry)pair.getFirst()).value()).getTranslationKey())
/*     */                 
/* 208 */                 }).formatted(Formatting.BLUE)); continue;
/*     */         } 
/* 210 */         if (d < 0.0D) {
/* 211 */           e *= -1.0D;
/* 212 */           textConsumer.accept(
/* 213 */               Text.translatable("attribute.modifier.take." + entityAttributeModifier.operation().getId(), new Object[] { AttributeModifiersComponent.DECIMAL_FORMAT
/*     */                   
/* 215 */                   .format(e), 
/* 216 */                   Text.translatable(((EntityAttribute)((RegistryEntry)pair.getFirst()).value()).getTranslationKey())
/*     */                 
/* 218 */                 }).formatted(Formatting.RED));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static MutableText getEffectText(RegistryEntry<StatusEffect> effect, int amplifier) {
/* 226 */     MutableText mutableText = Text.translatable(((StatusEffect)effect.value()).getTranslationKey());
/* 227 */     return (amplifier > 0) ? Text.translatable("potion.withAmplifier", new Object[] { mutableText, Text.translatable("potion.potency." + amplifier) }) : mutableText;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onConsume(World world, LivingEntity user, ItemStack stack, ConsumableComponent consumable) {
/* 232 */     apply(user, ((Float)stack.getOrDefault(DataComponentTypes.POTION_DURATION_SCALE, Float.valueOf(1.0F))).floatValue());
/*     */   }
/*     */ 
/*     */   
/*     */   public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/* 237 */     buildTooltip(getEffects(), textConsumer, ((Float)components.getOrDefault(DataComponentTypes.POTION_DURATION_SCALE, Float.valueOf(1.0F))).floatValue(), context.getUpdateTickRate());
/*     */   }
/*     */   
/*     */   public PotionContentsComponent(Optional<RegistryEntry<Potion>> optional, Optional<Integer> optional2, List<StatusEffectInstance> list, Optional<String> optional3) {
/*     */     this.potion = optional;
/*     */     this.customColor = optional2;
/*     */     this.customEffects = list;
/*     */     this.customName = optional3;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/PotionContentsComponent;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/component/type/PotionContentsComponent;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/PotionContentsComponent;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/component/type/PotionContentsComponent;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/PotionContentsComponent;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/component/type/PotionContentsComponent;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public Optional<RegistryEntry<Potion>> potion() {
/*     */     return this.potion;
/*     */   }
/*     */   
/*     */   public Optional<Integer> customColor() {
/*     */     return this.customColor;
/*     */   }
/*     */   
/*     */   public Optional<String> customName() {
/*     */     return this.customName;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\PotionContentsComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */