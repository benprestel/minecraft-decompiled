/*    */ package net.minecraft.component.type;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.equipment.trim.ArmorTrimMaterial;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.entry.LazyRegistryEntryReference;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ProvidesTrimMaterialComponent
/*    */   extends Record
/*    */ {
/*    */   private final LazyRegistryEntryReference<ArmorTrimMaterial> material;
/*    */   public static final Codec<ProvidesTrimMaterialComponent> CODEC = LazyRegistryEntryReference.createCodec(RegistryKeys.TRIM_MATERIAL, ArmorTrimMaterial.ENTRY_CODEC).xmap(ProvidesTrimMaterialComponent::new, ProvidesTrimMaterialComponent::material);
/*    */   public static final PacketCodec<RegistryByteBuf, ProvidesTrimMaterialComponent> PACKET_CODEC = LazyRegistryEntryReference.createPacketCodec(RegistryKeys.TRIM_MATERIAL, ArmorTrimMaterial.ENTRY_PACKET_CODEC).xmap(ProvidesTrimMaterialComponent::new, ProvidesTrimMaterialComponent::material);
/*    */   
/*    */   public ProvidesTrimMaterialComponent(RegistryEntry<ArmorTrimMaterial> material) {
/* 25 */     this(new LazyRegistryEntryReference(material));
/*    */   }
/*    */   
/*    */   @Deprecated
/*    */   public ProvidesTrimMaterialComponent(RegistryKey<ArmorTrimMaterial> material) {
/* 30 */     this(new LazyRegistryEntryReference(material));
/*    */   }
/*    */   
/*    */   public Optional<RegistryEntry<ArmorTrimMaterial>> getMaterial(RegistryWrapper.WrapperLookup registries) {
/* 34 */     return this.material.resolveEntry(registries);
/*    */   }
/*    */   
/*    */   public ProvidesTrimMaterialComponent(LazyRegistryEntryReference<ArmorTrimMaterial> lazyRegistryEntryReference) {
/*    */     this.material = lazyRegistryEntryReference;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/ProvidesTrimMaterialComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/ProvidesTrimMaterialComponent;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/ProvidesTrimMaterialComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/ProvidesTrimMaterialComponent;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/ProvidesTrimMaterialComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/ProvidesTrimMaterialComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public LazyRegistryEntryReference<ArmorTrimMaterial> material() {
/*    */     return this.material;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\ProvidesTrimMaterialComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */