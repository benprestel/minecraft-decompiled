/*    */ package net.minecraft.component.type;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.Consumer;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.entity.BannerPattern;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.DyeColor;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public final class BannerPatternsComponent extends Record implements TooltipAppender {
/*    */   final List<Layer> layers;
/*    */   static final Logger LOGGER = LogUtils.getLogger();
/*    */   public static final BannerPatternsComponent DEFAULT = new BannerPatternsComponent(List.of());
/*    */   public static final Codec<BannerPatternsComponent> CODEC = Layer.CODEC.listOf().xmap(BannerPatternsComponent::new, BannerPatternsComponent::layers);
/*    */   public static final PacketCodec<RegistryByteBuf, BannerPatternsComponent> PACKET_CODEC = Layer.PACKET_CODEC.collect(PacketCodecs.toList()).xmap(BannerPatternsComponent::new, BannerPatternsComponent::layers);
/*    */   
/*    */   public BannerPatternsComponent(List<Layer> list) {
/*    */     this.layers = list;
/*    */   }
/*    */   
/* 38 */   public BannerPatternsComponent withoutTopLayer() { return new BannerPatternsComponent(List.copyOf(this.layers.subList(0, this.layers.size() - 1))); }
/*    */    public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/BannerPatternsComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/BannerPatternsComponent;
/*    */   }
/*    */   public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/* 43 */     for (int i = 0; i < Math.min(layers().size(), 6); i++)
/* 44 */       textConsumer.accept(((Layer)layers().get(i)).getTooltipText().formatted(Formatting.GRAY)); 
/*    */   } public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/BannerPatternsComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/BannerPatternsComponent;
/*    */   } public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/BannerPatternsComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/BannerPatternsComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   } public List<Layer> layers() {
/*    */     return this.layers;
/*    */   } public static class Builder { @Deprecated
/*    */     public Builder add(RegistryEntryLookup<BannerPattern> patternLookup, RegistryKey<BannerPattern> pattern, DyeColor color) {
/* 53 */       Optional<RegistryEntry.Reference<BannerPattern>> optional = patternLookup.getOptional(pattern);
/* 54 */       if (optional.isEmpty()) {
/* 55 */         BannerPatternsComponent.LOGGER.warn("Unable to find banner pattern with id: '{}'", pattern.getValue());
/* 56 */         return this;
/*    */       } 
/* 58 */       return add((RegistryEntry<BannerPattern>)optional.get(), color);
/*    */     }
/*    */     private final ImmutableList.Builder<BannerPatternsComponent.Layer> entries = ImmutableList.builder();
/*    */     
/*    */     public Builder add(RegistryEntry<BannerPattern> pattern, DyeColor color) {
/* 63 */       return add(new BannerPatternsComponent.Layer(pattern, color));
/*    */     }
/*    */     
/*    */     public Builder add(BannerPatternsComponent.Layer layer) {
/* 67 */       this.entries.add(layer);
/* 68 */       return this;
/*    */     }
/*    */     
/*    */     public Builder addAll(BannerPatternsComponent patterns) {
/* 72 */       this.entries.addAll(patterns.layers);
/* 73 */       return this;
/*    */     }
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     public BannerPatternsComponent build()
/*    */     {
/* 99 */       return new BannerPatternsComponent((List<BannerPatternsComponent.Layer>)this.entries.build()); } } public static final class Layer extends Record { public MutableText getTooltipText() { String string = ((BannerPattern)this.pattern.value()).translationKey(); return Text.translatable(string + "." + string); }
/*    */ 
/*    */     
/*    */     private final RegistryEntry<BannerPattern> pattern;
/*    */     private final DyeColor color;
/*    */     public static final Codec<Layer> CODEC;
/*    */     public static final PacketCodec<RegistryByteBuf, Layer> PACKET_CODEC = PacketCodec.tuple(BannerPattern.ENTRY_PACKET_CODEC, Layer::pattern, DyeColor.PACKET_CODEC, Layer::color, Layer::new);
/*    */     
/*    */     static {
/*    */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BannerPattern.ENTRY_CODEC.fieldOf("pattern").forGetter(Layer::pattern), (App)DyeColor.CODEC.fieldOf("color").forGetter(Layer::color)).apply((Applicative)instance, Layer::new));
/*    */     }
/*    */     
/*    */     public DyeColor color() {
/*    */       return this.color;
/*    */     }
/*    */     
/*    */     public RegistryEntry<BannerPattern> pattern() {
/*    */       return this.pattern;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/BannerPatternsComponent$Layer;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/component/type/BannerPatternsComponent$Layer;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/BannerPatternsComponent$Layer;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/component/type/BannerPatternsComponent$Layer;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/BannerPatternsComponent$Layer;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/component/type/BannerPatternsComponent$Layer;
/*    */     }
/*    */     
/*    */     public Layer(RegistryEntry<BannerPattern> registryEntry, DyeColor dyeColor) {
/*    */       this.pattern = registryEntry;
/*    */       this.color = dyeColor;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\BannerPatternsComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */