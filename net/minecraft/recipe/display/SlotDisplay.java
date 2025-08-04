/*     */ package net.minecraft.recipe.display;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.item.FuelRegistry;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimPattern;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.context.ContextParameterMap;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ 
/*     */ public interface SlotDisplay {
/*     */   public static final Codec<SlotDisplay> CODEC = Registries.SLOT_DISPLAY.getCodec().dispatch(SlotDisplay::serializer, Serializer::codec);
/*     */   public static final PacketCodec<RegistryByteBuf, SlotDisplay> PACKET_CODEC = PacketCodecs.registryValue(RegistryKeys.SLOT_DISPLAY).dispatch(SlotDisplay::serializer, Serializer::streamCodec);
/*     */   
/*     */   <T> Stream<T> appendStacks(ContextParameterMap paramContextParameterMap, DisplayedItemFactory<T> paramDisplayedItemFactory);
/*     */   
/*     */   Serializer<? extends SlotDisplay> serializer();
/*     */   
/*     */   default boolean isEnabled(FeatureSet features) {
/*  36 */     return true;
/*     */   }
/*     */   
/*     */   default List<ItemStack> getStacks(ContextParameterMap parameters) {
/*  40 */     return appendStacks(parameters, NoopDisplayedItemFactory.INSTANCE).toList();
/*     */   }
/*     */   
/*     */   default ItemStack getFirst(ContextParameterMap context) {
/*  44 */     return appendStacks(context, NoopDisplayedItemFactory.INSTANCE).findFirst().orElse(ItemStack.EMPTY);
/*     */   }
/*     */ 
/*     */   
/*     */   public static class AnyFuelSlotDisplay
/*     */     implements SlotDisplay
/*     */   {
/*     */     public static final AnyFuelSlotDisplay INSTANCE = new AnyFuelSlotDisplay();
/*     */     
/*     */     public static final MapCodec<AnyFuelSlotDisplay> CODEC = MapCodec.unit(INSTANCE);
/*     */     public static final PacketCodec<RegistryByteBuf, AnyFuelSlotDisplay> PACKET_CODEC = PacketCodec.unit(INSTANCE);
/*     */     public static final SlotDisplay.Serializer<AnyFuelSlotDisplay> SERIALIZER = new SlotDisplay.Serializer<>(CODEC, PACKET_CODEC);
/*     */     
/*     */     public SlotDisplay.Serializer<AnyFuelSlotDisplay> serializer() {
/*  58 */       return SERIALIZER;
/*     */     }
/*     */     
/*     */     public String toString() {
/*  62 */       return "<any fuel>";
/*     */     }
/*     */ 
/*     */     
/*     */     public <T> Stream<T> appendStacks(ContextParameterMap parameters, DisplayedItemFactory<T> factory) {
/*  67 */       if (factory instanceof DisplayedItemFactory.FromStack) { DisplayedItemFactory.FromStack<T> fromStack = (DisplayedItemFactory.FromStack<T>)factory;
/*  68 */         FuelRegistry fuelRegistry = (FuelRegistry)parameters.getNullable(SlotDisplayContexts.FUEL_REGISTRY);
/*  69 */         if (fuelRegistry != null) {
/*  70 */           Objects.requireNonNull(fromStack); return fuelRegistry.getFuelItems().stream().map(fromStack::toDisplayed);
/*     */         }  }
/*     */ 
/*     */       
/*  74 */       return Stream.empty();
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class CompositeSlotDisplay extends Record implements SlotDisplay { private final List<SlotDisplay> contents;
/*     */     public static final MapCodec<CompositeSlotDisplay> CODEC;
/*  80 */     public static final PacketCodec<RegistryByteBuf, CompositeSlotDisplay> PACKET_CODEC = PacketCodec.tuple(SlotDisplay.PACKET_CODEC.collect(PacketCodecs.toList()), CompositeSlotDisplay::contents, CompositeSlotDisplay::new); public static final SlotDisplay.Serializer<CompositeSlotDisplay> SERIALIZER = new SlotDisplay.Serializer<>(CODEC, PACKET_CODEC); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)SlotDisplay.CODEC.listOf().fieldOf("contents").forGetter(CompositeSlotDisplay::contents)).apply((Applicative)instance, CompositeSlotDisplay::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public SlotDisplay.Serializer<CompositeSlotDisplay> serializer() {
/*  90 */       return SERIALIZER;
/*     */     }
/*     */ 
/*     */     
/*     */     public <T> Stream<T> appendStacks(ContextParameterMap parameters, DisplayedItemFactory<T> factory) {
/*  95 */       return this.contents.stream().flatMap(display -> display.appendStacks(contextParameterMap, displayedItemFactory));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isEnabled(FeatureSet features) {
/* 100 */       return this.contents.stream().allMatch(child -> child.isEnabled(featureSet));
/*     */     } public CompositeSlotDisplay(List<SlotDisplay> list) {
/*     */       this.contents = list;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/SlotDisplay$CompositeSlotDisplay;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$CompositeSlotDisplay;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/SlotDisplay$CompositeSlotDisplay;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$CompositeSlotDisplay;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/display/SlotDisplay$CompositeSlotDisplay;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/recipe/display/SlotDisplay$CompositeSlotDisplay;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     public List<SlotDisplay> contents() {
/*     */       return this.contents;
/*     */     } }
/*     */   public static class EmptySlotDisplay implements SlotDisplay { public static final EmptySlotDisplay INSTANCE = new EmptySlotDisplay(); public static final MapCodec<EmptySlotDisplay> CODEC = MapCodec.unit(INSTANCE); public static final PacketCodec<RegistryByteBuf, EmptySlotDisplay> PACKET_CODEC = PacketCodec.unit(INSTANCE); public static final SlotDisplay.Serializer<EmptySlotDisplay> SERIALIZER = new SlotDisplay.Serializer<>(CODEC, PACKET_CODEC);
/*     */     public SlotDisplay.Serializer<EmptySlotDisplay> serializer() {
/* 115 */       return SERIALIZER;
/*     */     }
/*     */     
/*     */     public String toString() {
/* 119 */       return "<empty>";
/*     */     }
/*     */ 
/*     */     
/*     */     public <T> Stream<T> appendStacks(ContextParameterMap parameters, DisplayedItemFactory<T> factory) {
/* 124 */       return Stream.empty();
/*     */     } }
/*     */ 
/*     */   
/*     */   public static final class ItemSlotDisplay extends Record implements SlotDisplay { private final RegistryEntry<Item> item;
/*     */     public static final MapCodec<ItemSlotDisplay> CODEC;
/* 130 */     public static final PacketCodec<RegistryByteBuf, ItemSlotDisplay> PACKET_CODEC = PacketCodec.tuple(Item.ENTRY_PACKET_CODEC, ItemSlotDisplay::item, ItemSlotDisplay::new); public static final SlotDisplay.Serializer<ItemSlotDisplay> SERIALIZER = new SlotDisplay.Serializer<>(CODEC, PACKET_CODEC); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Item.ENTRY_CODEC.fieldOf("item").forGetter(ItemSlotDisplay::item)).apply((Applicative)instance, ItemSlotDisplay::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public ItemSlotDisplay(Item item) {
/* 138 */       this((RegistryEntry<Item>)item.getRegistryEntry());
/*     */     }
/*     */ 
/*     */     
/*     */     public SlotDisplay.Serializer<ItemSlotDisplay> serializer() {
/* 143 */       return SERIALIZER;
/*     */     }
/*     */ 
/*     */     
/*     */     public <T> Stream<T> appendStacks(ContextParameterMap parameters, DisplayedItemFactory<T> factory) {
/* 148 */       if (factory instanceof DisplayedItemFactory.FromStack) { DisplayedItemFactory.FromStack<T> fromStack = (DisplayedItemFactory.FromStack<T>)factory; return Stream.of(fromStack.toDisplayed(this.item)); }  return Stream.empty(); }
/*     */     public ItemSlotDisplay(RegistryEntry<Item> registryEntry) { this.item = registryEntry; }
/*     */     public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/SlotDisplay$ItemSlotDisplay;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$ItemSlotDisplay; } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/SlotDisplay$ItemSlotDisplay;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$ItemSlotDisplay;
/*     */     } public boolean isEnabled(FeatureSet features) {
/* 153 */       return ((Item)this.item.value()).isEnabled(features);
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/display/SlotDisplay$ItemSlotDisplay;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/recipe/display/SlotDisplay$ItemSlotDisplay;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public RegistryEntry<Item> item() {
/*     */       return this.item;
/*     */     } }
/*     */   public static class NoopDisplayedItemFactory implements DisplayedItemFactory.FromStack<ItemStack> { public static final NoopDisplayedItemFactory INSTANCE = new NoopDisplayedItemFactory();
/*     */     public ItemStack toDisplayed(ItemStack itemStack) {
/* 161 */       return itemStack;
/*     */     } }
/*     */ 
/*     */   
/*     */   public static final class SmithingTrimSlotDisplay extends Record implements SlotDisplay {
/*     */     private final SlotDisplay base;
/*     */     private final SlotDisplay material;
/*     */     private final RegistryEntry<ArmorTrimPattern> pattern;
/*     */     public static final MapCodec<SmithingTrimSlotDisplay> CODEC;
/* 170 */     public static final PacketCodec<RegistryByteBuf, SmithingTrimSlotDisplay> PACKET_CODEC = PacketCodec.tuple(SlotDisplay.PACKET_CODEC, SmithingTrimSlotDisplay::base, SlotDisplay.PACKET_CODEC, SmithingTrimSlotDisplay::material, ArmorTrimPattern.ENTRY_PACKET_CODEC, SmithingTrimSlotDisplay::pattern, SmithingTrimSlotDisplay::new); public static final SlotDisplay.Serializer<SmithingTrimSlotDisplay> SERIALIZER = new SlotDisplay.Serializer<>(CODEC, PACKET_CODEC); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)SlotDisplay.CODEC.fieldOf("base").forGetter(SmithingTrimSlotDisplay::base), (App)SlotDisplay.CODEC.fieldOf("material").forGetter(SmithingTrimSlotDisplay::material), (App)ArmorTrimPattern.ENTRY_CODEC.fieldOf("pattern").forGetter(SmithingTrimSlotDisplay::pattern)).apply((Applicative)instance, SmithingTrimSlotDisplay::new)); }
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
/*     */     public SlotDisplay.Serializer<SmithingTrimSlotDisplay> serializer() {
/* 190 */       return SERIALIZER;
/*     */     } public SmithingTrimSlotDisplay(SlotDisplay slotDisplay, SlotDisplay slotDisplay2, RegistryEntry<ArmorTrimPattern> registryEntry) { this.base = slotDisplay; this.material = slotDisplay2;
/*     */       this.pattern = registryEntry; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/SlotDisplay$SmithingTrimSlotDisplay;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$SmithingTrimSlotDisplay; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/SlotDisplay$SmithingTrimSlotDisplay;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$SmithingTrimSlotDisplay; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/display/SlotDisplay$SmithingTrimSlotDisplay;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/recipe/display/SlotDisplay$SmithingTrimSlotDisplay;
/*     */       //   0	8	1	object	Ljava/lang/Object; }
/* 195 */     public <T> Stream<T> appendStacks(ContextParameterMap parameters, DisplayedItemFactory<T> factory) { if (factory instanceof DisplayedItemFactory.FromStack) { DisplayedItemFactory.FromStack<T> fromStack = (DisplayedItemFactory.FromStack<T>)factory;
/* 196 */         RegistryWrapper.WrapperLookup wrapperLookup = (RegistryWrapper.WrapperLookup)parameters.getNullable(SlotDisplayContexts.REGISTRIES);
/* 197 */         if (wrapperLookup != null) {
/* 198 */           Random random = Random.create(System.identityHashCode(this));
/* 199 */           List<ItemStack> list = this.base.getStacks(parameters);
/* 200 */           if (list.isEmpty()) {
/* 201 */             return Stream.empty();
/*     */           }
/*     */           
/* 204 */           List<ItemStack> list2 = this.material.getStacks(parameters);
/* 205 */           if (list2.isEmpty()) {
/* 206 */             return Stream.empty();
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 213 */           Objects.requireNonNull(fromStack); return Stream.generate(() -> { ItemStack itemStack = (ItemStack)Util.getRandom(list, random); ItemStack itemStack2 = (ItemStack)Util.getRandom(list2, random); return SmithingTrimRecipe.craft(wrapperLookup, itemStack, itemStack2, this.pattern); }).limit(256L).filter(stack -> !stack.isEmpty()).limit(16L).map(fromStack::toDisplayed);
/*     */         }  }
/*     */ 
/*     */       
/* 217 */       return Stream.empty(); } public SlotDisplay base() {
/*     */       return this.base;
/*     */     } public SlotDisplay material() {
/*     */       return this.material;
/*     */     } public RegistryEntry<ArmorTrimPattern> pattern() {
/*     */       return this.pattern;
/* 223 */     } } public static final class StackSlotDisplay extends Record implements SlotDisplay { private final ItemStack stack; public static final PacketCodec<RegistryByteBuf, StackSlotDisplay> PACKET_CODEC = PacketCodec.tuple(ItemStack.PACKET_CODEC, StackSlotDisplay::stack, StackSlotDisplay::new); public static final MapCodec<StackSlotDisplay> CODEC; public static final SlotDisplay.Serializer<StackSlotDisplay> SERIALIZER = new SlotDisplay.Serializer<>(CODEC, PACKET_CODEC); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)ItemStack.VALIDATED_CODEC.fieldOf("item").forGetter(StackSlotDisplay::stack)).apply((Applicative)instance, StackSlotDisplay::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public SlotDisplay.Serializer<StackSlotDisplay> serializer() {
/* 233 */       return SERIALIZER;
/*     */     }
/*     */ 
/*     */     
/*     */     public <T> Stream<T> appendStacks(ContextParameterMap parameters, DisplayedItemFactory<T> factory) {
/* 238 */       if (factory instanceof DisplayedItemFactory.FromStack) { DisplayedItemFactory.FromStack<T> fromStack = (DisplayedItemFactory.FromStack<T>)factory; return Stream.of(fromStack.toDisplayed(this.stack)); }  return Stream.empty();
/*     */     }
/*     */     
/*     */     public boolean equals(Object o) {
/* 242 */       if (this != o) { if (o instanceof StackSlotDisplay) { StackSlotDisplay stackSlotDisplay = (StackSlotDisplay)o; if (ItemStack.areEqual(this.stack, stackSlotDisplay.stack)); }  return false; }
/*     */     
/*     */     }
/*     */     
/*     */     public boolean isEnabled(FeatureSet features) {
/* 247 */       return this.stack.getItem().isEnabled(features);
/*     */     } public StackSlotDisplay(ItemStack itemStack) { this.stack = itemStack; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/SlotDisplay$StackSlotDisplay;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$StackSlotDisplay; } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/SlotDisplay$StackSlotDisplay;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$StackSlotDisplay;
/*     */     } public ItemStack stack() {
/*     */       return this.stack;
/*     */     } }
/* 253 */   public static final class TagSlotDisplay extends Record implements SlotDisplay { private final TagKey<Item> tag; public static final MapCodec<TagSlotDisplay> CODEC; public static final PacketCodec<RegistryByteBuf, TagSlotDisplay> PACKET_CODEC = PacketCodec.tuple(TagKey.packetCodec(RegistryKeys.ITEM), TagSlotDisplay::tag, TagSlotDisplay::new); public static final SlotDisplay.Serializer<TagSlotDisplay> SERIALIZER = new SlotDisplay.Serializer<>(CODEC, PACKET_CODEC); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)TagKey.unprefixedCodec(RegistryKeys.ITEM).fieldOf("tag").forGetter(TagSlotDisplay::tag)).apply((Applicative)instance, TagSlotDisplay::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public SlotDisplay.Serializer<TagSlotDisplay> serializer() {
/* 263 */       return SERIALIZER;
/*     */     } public TagSlotDisplay(TagKey<Item> tagKey) { this.tag = tagKey; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/SlotDisplay$TagSlotDisplay;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$TagSlotDisplay; } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/SlotDisplay$TagSlotDisplay;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$TagSlotDisplay;
/*     */     }
/*     */     public <T> Stream<T> appendStacks(ContextParameterMap parameters, DisplayedItemFactory<T> factory) {
/* 268 */       if (factory instanceof DisplayedItemFactory.FromStack) { DisplayedItemFactory.FromStack<T> fromStack = (DisplayedItemFactory.FromStack<T>)factory;
/* 269 */         RegistryWrapper.WrapperLookup wrapperLookup = (RegistryWrapper.WrapperLookup)parameters.getNullable(SlotDisplayContexts.REGISTRIES);
/* 270 */         if (wrapperLookup != null) {
/* 271 */           return wrapperLookup.getOrThrow(RegistryKeys.ITEM)
/* 272 */             .getOptional(this.tag)
/* 273 */             .map(tag -> {
/*     */                 Objects.requireNonNull(fromStack); return tag.stream().map(fromStack::toDisplayed);
/* 275 */               }).stream().flatMap(values -> values);
/*     */         } }
/*     */ 
/*     */       
/* 279 */       return Stream.empty();
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/display/SlotDisplay$TagSlotDisplay;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/recipe/display/SlotDisplay$TagSlotDisplay;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public TagKey<Item> tag() {
/*     */       return this.tag;
/*     */     } }
/* 285 */   public static final class WithRemainderSlotDisplay extends Record implements SlotDisplay { private final SlotDisplay input; private final SlotDisplay remainder; public static final MapCodec<WithRemainderSlotDisplay> CODEC; public static final PacketCodec<RegistryByteBuf, WithRemainderSlotDisplay> PACKET_CODEC = PacketCodec.tuple(SlotDisplay.PACKET_CODEC, WithRemainderSlotDisplay::input, SlotDisplay.PACKET_CODEC, WithRemainderSlotDisplay::remainder, WithRemainderSlotDisplay::new); public static final SlotDisplay.Serializer<WithRemainderSlotDisplay> SERIALIZER = new SlotDisplay.Serializer<>(CODEC, PACKET_CODEC); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)SlotDisplay.CODEC.fieldOf("input").forGetter(WithRemainderSlotDisplay::input), (App)SlotDisplay.CODEC.fieldOf("remainder").forGetter(WithRemainderSlotDisplay::remainder)).apply((Applicative)instance, WithRemainderSlotDisplay::new)); }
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
/*     */     public SlotDisplay.Serializer<WithRemainderSlotDisplay> serializer() {
/* 302 */       return SERIALIZER;
/*     */     }
/*     */ 
/*     */     
/*     */     public <T> Stream<T> appendStacks(ContextParameterMap parameters, DisplayedItemFactory<T> factory) {
/* 307 */       if (factory instanceof DisplayedItemFactory.FromRemainder) { DisplayedItemFactory.FromRemainder<T> fromRemainder = (DisplayedItemFactory.FromRemainder<T>)factory;
/* 308 */         List<T> list = this.remainder.<T>appendStacks(parameters, factory).toList();
/* 309 */         return this.input.<T>appendStacks(parameters, factory).map(input -> fromRemainder.toDisplayed(input, list)); }
/*     */       
/* 311 */       return this.input.appendStacks(parameters, factory);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean isEnabled(FeatureSet features) {
/* 317 */       return (this.input.isEnabled(features) && this.remainder.isEnabled(features));
/*     */     }
/*     */     
/*     */     public WithRemainderSlotDisplay(SlotDisplay slotDisplay, SlotDisplay slotDisplay2) {
/*     */       this.input = slotDisplay;
/*     */       this.remainder = slotDisplay2;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/SlotDisplay$WithRemainderSlotDisplay;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$WithRemainderSlotDisplay;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/SlotDisplay$WithRemainderSlotDisplay;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$WithRemainderSlotDisplay;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/display/SlotDisplay$WithRemainderSlotDisplay;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/recipe/display/SlotDisplay$WithRemainderSlotDisplay;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public SlotDisplay input() {
/*     */       return this.input;
/*     */     }
/*     */     
/*     */     public SlotDisplay remainder() {
/*     */       return this.remainder;
/*     */     } }
/*     */ 
/*     */   
/*     */   public static final class Serializer<T extends SlotDisplay> extends Record {
/*     */     private final MapCodec<T> codec;
/*     */     private final PacketCodec<RegistryByteBuf, T> streamCodec;
/*     */     
/*     */     public Serializer(MapCodec<T> mapCodec, PacketCodec<RegistryByteBuf, T> packetCodec) {
/*     */       this.codec = mapCodec;
/*     */       this.streamCodec = packetCodec;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/SlotDisplay$Serializer;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$Serializer;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$Serializer<TT;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/SlotDisplay$Serializer;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$Serializer;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$Serializer<TT;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/display/SlotDisplay$Serializer;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/recipe/display/SlotDisplay$Serializer;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/recipe/display/SlotDisplay$Serializer<TT;>;
/*     */     }
/*     */     
/*     */     public MapCodec<T> codec() {
/*     */       return this.codec;
/*     */     }
/*     */     
/*     */     public PacketCodec<RegistryByteBuf, T> streamCodec() {
/*     */       return this.streamCodec;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\display\SlotDisplay.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */