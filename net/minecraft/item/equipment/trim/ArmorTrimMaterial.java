/*    */ package net.minecraft.item.equipment.trim;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ 
/*    */ public final class ArmorTrimMaterial extends Record {
/*    */   private final ArmorTrimAssets assets;
/*    */   private final Text description;
/*    */   public static final Codec<ArmorTrimMaterial> CODEC;
/*    */   
/*    */   public ArmorTrimMaterial(ArmorTrimAssets armorTrimAssets, Text text) {
/*    */     this.assets = armorTrimAssets;
/*    */     this.description = text;
/*    */   }
/*    */   
/* 16 */   static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)ArmorTrimAssets.CODEC.forGetter(ArmorTrimMaterial::assets), (App)TextCodecs.CODEC.fieldOf("description").forGetter(ArmorTrimMaterial::description)).apply((Applicative)instance, ArmorTrimMaterial::new)); }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/item/equipment/trim/ArmorTrimMaterial;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/equipment/trim/ArmorTrimMaterial; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/equipment/trim/ArmorTrimMaterial;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/equipment/trim/ArmorTrimMaterial; }
/*    */   public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/item/equipment/trim/ArmorTrimMaterial;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/item/equipment/trim/ArmorTrimMaterial;
/* 19 */     //   0	8	1	object	Ljava/lang/Object; } public ArmorTrimAssets assets() { return this.assets; } public Text description() { return this.description; } public static final PacketCodec<RegistryByteBuf, ArmorTrimMaterial> PACKET_CODEC = PacketCodec.tuple(ArmorTrimAssets.PACKET_CODEC, ArmorTrimMaterial::assets, TextCodecs.REGISTRY_PACKET_CODEC, ArmorTrimMaterial::description, ArmorTrimMaterial::new); public static final Codec<RegistryEntry<ArmorTrimMaterial>> ENTRY_CODEC = (Codec<RegistryEntry<ArmorTrimMaterial>>)RegistryElementCodec.of(RegistryKeys.TRIM_MATERIAL, CODEC); public static final PacketCodec<RegistryByteBuf, RegistryEntry<ArmorTrimMaterial>> ENTRY_PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.TRIM_MATERIAL, PACKET_CODEC);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\equipment\trim\ArmorTrimMaterial.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */