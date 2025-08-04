/*    */ package net.minecraft.item.equipment.trim;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.TextCodecs;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public final class ArmorTrimPattern extends Record {
/*    */   private final Identifier assetId;
/*    */   private final Text description;
/* 17 */   public static final PacketCodec<RegistryByteBuf, ArmorTrimPattern> PACKET_CODEC = PacketCodec.tuple(Identifier.PACKET_CODEC, ArmorTrimPattern::assetId, TextCodecs.REGISTRY_PACKET_CODEC, ArmorTrimPattern::description, PacketCodecs.BOOLEAN, ArmorTrimPattern::decal, ArmorTrimPattern::new); private final boolean decal; public static final Codec<ArmorTrimPattern> CODEC; public static final Codec<RegistryEntry<ArmorTrimPattern>> ENTRY_CODEC = (Codec<RegistryEntry<ArmorTrimPattern>>)RegistryElementCodec.of(RegistryKeys.TRIM_PATTERN, CODEC); public static final PacketCodec<RegistryByteBuf, RegistryEntry<ArmorTrimPattern>> ENTRY_PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.TRIM_PATTERN, PACKET_CODEC); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Identifier.CODEC.fieldOf("asset_id").forGetter(ArmorTrimPattern::assetId), (App)TextCodecs.CODEC.fieldOf("description").forGetter(ArmorTrimPattern::description), (App)Codec.BOOL.fieldOf("decal").orElse(Boolean.valueOf(false)).forGetter(ArmorTrimPattern::decal)).apply((Applicative)instance, ArmorTrimPattern::new)); }
/*    */   
/*    */   public boolean decal() {
/*    */     return this.decal;
/*    */   }
/*    */   public Text description() {
/*    */     return this.description;
/*    */   }
/*    */   public Identifier assetId() {
/*    */     return this.assetId;
/*    */   }
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/item/equipment/trim/ArmorTrimPattern;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/item/equipment/trim/ArmorTrimPattern;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/equipment/trim/ArmorTrimPattern;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/equipment/trim/ArmorTrimPattern;
/*    */   }
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/item/equipment/trim/ArmorTrimPattern;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/equipment/trim/ArmorTrimPattern;
/*    */   }
/*    */   
/*    */   public Text getDescription(RegistryEntry<ArmorTrimMaterial> material) {
/* 39 */     return (Text)this.description.copy().fillStyle(((ArmorTrimMaterial)material.value()).description().getStyle());
/*    */   }
/*    */   
/*    */   public ArmorTrimPattern(Identifier identifier, Text text, boolean bl) {
/*    */     this.assetId = identifier;
/*    */     this.description = text;
/*    */     this.decal = bl;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\equipment\trim\ArmorTrimPattern.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */