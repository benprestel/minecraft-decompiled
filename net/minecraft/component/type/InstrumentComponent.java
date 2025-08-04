/*    */ package net.minecraft.component.type;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Consumer;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ import net.minecraft.item.Instrument;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.tooltip.TooltipAppender;
/*    */ import net.minecraft.item.tooltip.TooltipType;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.entry.LazyRegistryEntryReference;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.text.MutableText;
/*    */ import net.minecraft.text.Style;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.Texts;
/*    */ import net.minecraft.util.Formatting;
/*    */ 
/*    */ public final class InstrumentComponent
/*    */   extends Record
/*    */   implements TooltipAppender {
/*    */   private final LazyRegistryEntryReference<Instrument> instrument;
/*    */   public static final Codec<InstrumentComponent> CODEC = LazyRegistryEntryReference.createCodec(RegistryKeys.INSTRUMENT, Instrument.ENTRY_CODEC).xmap(InstrumentComponent::new, InstrumentComponent::instrument);
/*    */   public static final PacketCodec<RegistryByteBuf, InstrumentComponent> PACKET_CODEC = LazyRegistryEntryReference.createPacketCodec(RegistryKeys.INSTRUMENT, Instrument.ENTRY_PACKET_CODEC).xmap(InstrumentComponent::new, InstrumentComponent::instrument);
/*    */   
/*    */   public InstrumentComponent(RegistryEntry<Instrument> instrument) {
/* 33 */     this(new LazyRegistryEntryReference(instrument));
/*    */   }
/*    */   
/*    */   @Deprecated
/*    */   public InstrumentComponent(RegistryKey<Instrument> instrument) {
/* 38 */     this(new LazyRegistryEntryReference(instrument));
/*    */   }
/*    */ 
/*    */   
/*    */   public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/* 43 */     RegistryWrapper.WrapperLookup wrapperLookup = context.getRegistryLookup();
/* 44 */     if (wrapperLookup == null)
/* 45 */       return;  Optional<RegistryEntry<Instrument>> optional = getInstrument(wrapperLookup);
/* 46 */     if (optional.isPresent()) {
/* 47 */       MutableText mutableText = ((Instrument)((RegistryEntry)optional.get()).value()).description().copy();
/* 48 */       Texts.setStyleIfAbsent(mutableText, Style.EMPTY.withColor(Formatting.GRAY));
/* 49 */       textConsumer.accept(mutableText);
/*    */     } 
/*    */   } public InstrumentComponent(LazyRegistryEntryReference<Instrument> lazyRegistryEntryReference) {
/*    */     this.instrument = lazyRegistryEntryReference;
/*    */   }
/*    */   public Optional<RegistryEntry<Instrument>> getInstrument(RegistryWrapper.WrapperLookup registries) {
/* 55 */     return this.instrument.resolveEntry(registries);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/InstrumentComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/InstrumentComponent;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/InstrumentComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/InstrumentComponent;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/InstrumentComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/InstrumentComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public LazyRegistryEntryReference<Instrument> instrument() {
/*    */     return this.instrument;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\InstrumentComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */