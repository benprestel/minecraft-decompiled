/*     */ package net.minecraft.recipe.display;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimPattern;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.recipe.SmithingTrimRecipe;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.context.ContextParameterMap;
/*     */ import net.minecraft.util.math.random.Random;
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
/*     */ public final class SmithingTrimSlotDisplay
/*     */   extends Record
/*     */   implements SlotDisplay
/*     */ {
/*     */   private final SlotDisplay base;
/*     */   private final SlotDisplay material;
/*     */   private final RegistryEntry<ArmorTrimPattern> pattern;
/*     */   public static final MapCodec<SmithingTrimSlotDisplay> CODEC;
/* 170 */   public static final PacketCodec<RegistryByteBuf, SmithingTrimSlotDisplay> PACKET_CODEC = PacketCodec.tuple(SlotDisplay.PACKET_CODEC, SmithingTrimSlotDisplay::base, SlotDisplay.PACKET_CODEC, SmithingTrimSlotDisplay::material, ArmorTrimPattern.ENTRY_PACKET_CODEC, SmithingTrimSlotDisplay::pattern, SmithingTrimSlotDisplay::new); public static final SlotDisplay.Serializer<SmithingTrimSlotDisplay> SERIALIZER = new SlotDisplay.Serializer<>(CODEC, PACKET_CODEC); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)SlotDisplay.CODEC.fieldOf("base").forGetter(SmithingTrimSlotDisplay::base), (App)SlotDisplay.CODEC.fieldOf("material").forGetter(SmithingTrimSlotDisplay::material), (App)ArmorTrimPattern.ENTRY_CODEC.fieldOf("pattern").forGetter(SmithingTrimSlotDisplay::pattern)).apply((Applicative)instance, SmithingTrimSlotDisplay::new)); }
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
/*     */   public SlotDisplay.Serializer<SmithingTrimSlotDisplay> serializer() {
/* 190 */     return SERIALIZER;
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> Stream<T> appendStacks(ContextParameterMap parameters, DisplayedItemFactory<T> factory) {
/* 195 */     if (factory instanceof DisplayedItemFactory.FromStack) { DisplayedItemFactory.FromStack<T> fromStack = (DisplayedItemFactory.FromStack<T>)factory;
/* 196 */       RegistryWrapper.WrapperLookup wrapperLookup = (RegistryWrapper.WrapperLookup)parameters.getNullable(SlotDisplayContexts.REGISTRIES);
/* 197 */       if (wrapperLookup != null) {
/* 198 */         Random random = Random.create(System.identityHashCode(this));
/* 199 */         List<ItemStack> list = this.base.getStacks(parameters);
/* 200 */         if (list.isEmpty()) {
/* 201 */           return Stream.empty();
/*     */         }
/*     */         
/* 204 */         List<ItemStack> list2 = this.material.getStacks(parameters);
/* 205 */         if (list2.isEmpty()) {
/* 206 */           return Stream.empty();
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 213 */         Objects.requireNonNull(fromStack); return Stream.generate(() -> { ItemStack itemStack = (ItemStack)Util.getRandom(list, random); ItemStack itemStack2 = (ItemStack)Util.getRandom(list2, random); return SmithingTrimRecipe.craft(wrapperLookup, itemStack, itemStack2, this.pattern); }).limit(256L).filter(stack -> !stack.isEmpty()).limit(16L).map(fromStack::toDisplayed);
/*     */       }  }
/*     */ 
/*     */     
/* 217 */     return Stream.empty();
/*     */   }
/*     */   
/*     */   public SmithingTrimSlotDisplay(SlotDisplay slotDisplay, SlotDisplay slotDisplay2, RegistryEntry<ArmorTrimPattern> registryEntry) {
/*     */     this.base = slotDisplay;
/*     */     this.material = slotDisplay2;
/*     */     this.pattern = registryEntry;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/SlotDisplay$SmithingTrimSlotDisplay;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$SmithingTrimSlotDisplay;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/SlotDisplay$SmithingTrimSlotDisplay;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$SmithingTrimSlotDisplay;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/display/SlotDisplay$SmithingTrimSlotDisplay;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/recipe/display/SlotDisplay$SmithingTrimSlotDisplay;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public SlotDisplay base() {
/*     */     return this.base;
/*     */   }
/*     */   
/*     */   public SlotDisplay material() {
/*     */     return this.material;
/*     */   }
/*     */   
/*     */   public RegistryEntry<ArmorTrimPattern> pattern() {
/*     */     return this.pattern;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\display\SlotDisplay$SmithingTrimSlotDisplay.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */