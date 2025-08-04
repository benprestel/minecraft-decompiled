/*    */ package net.minecraft.component.type;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet;
/*    */ import it.unimi.dsi.fastutil.objects.ReferenceSortedSets;
/*    */ import java.util.Collection;
/*    */ import java.util.SequencedSet;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.component.ComponentType;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ 
/*    */ public final class TooltipDisplayComponent extends Record {
/*    */   private final boolean hideTooltip;
/* 19 */   private static final Codec<SequencedSet<ComponentType<?>>> HIDDEN_COMPONENTS_CODEC = ComponentType.CODEC.listOf().xmap(ReferenceLinkedOpenHashSet::new, List::copyOf); private final SequencedSet<ComponentType<?>> hiddenComponents; public static final Codec<TooltipDisplayComponent> CODEC; public static final PacketCodec<RegistryByteBuf, TooltipDisplayComponent> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.BOOLEAN, TooltipDisplayComponent::hideTooltip, ComponentType.PACKET_CODEC.collect(PacketCodecs.toCollection(ReferenceLinkedOpenHashSet::new)), TooltipDisplayComponent::hiddenComponents, TooltipDisplayComponent::new); public static final TooltipDisplayComponent DEFAULT = new TooltipDisplayComponent(false, (SequencedSet<ComponentType<?>>)ReferenceSortedSets.emptySet()); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.BOOL.optionalFieldOf("hide_tooltip", Boolean.valueOf(false)).forGetter(TooltipDisplayComponent::hideTooltip), (App)HIDDEN_COMPONENTS_CODEC.optionalFieldOf("hidden_components", ReferenceSortedSets.emptySet()).forGetter(TooltipDisplayComponent::hiddenComponents)).apply((Applicative)instance, TooltipDisplayComponent::new)); }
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
/*    */   public TooltipDisplayComponent with(ComponentType<?> component, boolean hidden) {
/* 36 */     if (this.hiddenComponents.contains(component) == hidden) {
/* 37 */       return this;
/*    */     }
/* 39 */     ReferenceLinkedOpenHashSet referenceLinkedOpenHashSet = new ReferenceLinkedOpenHashSet((Collection)this.hiddenComponents);
/* 40 */     if (hidden) {
/* 41 */       referenceLinkedOpenHashSet.add(component);
/*    */     } else {
/* 43 */       referenceLinkedOpenHashSet.remove(component);
/*    */     } 
/*    */     
/* 46 */     return new TooltipDisplayComponent(this.hideTooltip, (SequencedSet<ComponentType<?>>)referenceLinkedOpenHashSet);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldDisplay(ComponentType<?> component) {
/* 51 */     return (!this.hideTooltip && !this.hiddenComponents.contains(component));
/*    */   }
/*    */   
/*    */   public TooltipDisplayComponent(boolean bl, SequencedSet<ComponentType<?>> sequencedSet) {
/*    */     this.hideTooltip = bl;
/*    */     this.hiddenComponents = sequencedSet;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/TooltipDisplayComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/TooltipDisplayComponent;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/TooltipDisplayComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/TooltipDisplayComponent;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/TooltipDisplayComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/TooltipDisplayComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public boolean hideTooltip() {
/*    */     return this.hideTooltip;
/*    */   }
/*    */   
/*    */   public SequencedSet<ComponentType<?>> hiddenComponents() {
/*    */     return this.hiddenComponents;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\TooltipDisplayComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */