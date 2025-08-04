/*     */ package net.minecraft.recipe.display;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.util.context.ContextParameterMap;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class CompositeSlotDisplay
/*     */   extends Record
/*     */   implements SlotDisplay
/*     */ {
/*     */   private final List<SlotDisplay> contents;
/*     */   public static final MapCodec<CompositeSlotDisplay> CODEC;
/*  80 */   public static final PacketCodec<RegistryByteBuf, CompositeSlotDisplay> PACKET_CODEC = PacketCodec.tuple(SlotDisplay.PACKET_CODEC.collect(PacketCodecs.toList()), CompositeSlotDisplay::contents, CompositeSlotDisplay::new); public static final SlotDisplay.Serializer<CompositeSlotDisplay> SERIALIZER = new SlotDisplay.Serializer<>(CODEC, PACKET_CODEC); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)SlotDisplay.CODEC.listOf().fieldOf("contents").forGetter(CompositeSlotDisplay::contents)).apply((Applicative)instance, CompositeSlotDisplay::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SlotDisplay.Serializer<CompositeSlotDisplay> serializer() {
/*  90 */     return SERIALIZER;
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> Stream<T> appendStacks(ContextParameterMap parameters, DisplayedItemFactory<T> factory) {
/*  95 */     return this.contents.stream().flatMap(display -> display.appendStacks(contextParameterMap, displayedItemFactory));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEnabled(FeatureSet features) {
/* 100 */     return this.contents.stream().allMatch(child -> child.isEnabled(featureSet));
/*     */   }
/*     */   
/*     */   public CompositeSlotDisplay(List<SlotDisplay> list) {
/*     */     this.contents = list;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/SlotDisplay$CompositeSlotDisplay;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$CompositeSlotDisplay;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/SlotDisplay$CompositeSlotDisplay;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$CompositeSlotDisplay;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/display/SlotDisplay$CompositeSlotDisplay;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/recipe/display/SlotDisplay$CompositeSlotDisplay;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public List<SlotDisplay> contents() {
/*     */     return this.contents;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\display\SlotDisplay$CompositeSlotDisplay.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */