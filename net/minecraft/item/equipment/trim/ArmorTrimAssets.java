/*    */ package net.minecraft.item.equipment.trim;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.Map;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.equipment.EquipmentAsset;
/*    */ import net.minecraft.item.equipment.EquipmentAssetKeys;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ 
/*    */ public final class ArmorTrimAssets extends Record {
/*    */   private final AssetId base;
/*    */   private final Map<RegistryKey<EquipmentAsset>, AssetId> overrides;
/*    */   public static final String field_56322 = "_";
/*    */   public static final MapCodec<ArmorTrimAssets> CODEC;
/* 21 */   public static final PacketCodec<ByteBuf, ArmorTrimAssets> PACKET_CODEC = PacketCodec.tuple(AssetId.PACKET_CODEC, ArmorTrimAssets::base, PacketCodecs.map(it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap::new, RegistryKey.createPacketCodec(EquipmentAssetKeys.REGISTRY_KEY), AssetId.PACKET_CODEC), ArmorTrimAssets::overrides, ArmorTrimAssets::new); public static final ArmorTrimAssets QUARTZ = of("quartz"), IRON = of("iron", Map.of(EquipmentAssetKeys.IRON, "iron_darker")), NETHERITE = of("netherite", Map.of(EquipmentAssetKeys.NETHERITE, "netherite_darker")), REDSTONE = of("redstone"), COPPER = of("copper"), GOLD = of("gold", Map.of(EquipmentAssetKeys.GOLD, "gold_darker")), EMERALD = of("emerald"), DIAMOND = of("diamond", Map.of(EquipmentAssetKeys.DIAMOND, "diamond_darker")), LAPIS = of("lapis"), AMETHYST = of("amethyst"), RESIN = of("resin"); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)AssetId.CODEC.fieldOf("asset_name").forGetter(ArmorTrimAssets::base), (App)Codec.unboundedMap(RegistryKey.createCodec(EquipmentAssetKeys.REGISTRY_KEY), AssetId.CODEC).optionalFieldOf("override_armor_assets", Map.of()).forGetter(ArmorTrimAssets::overrides)).apply((Applicative)instance, ArmorTrimAssets::new)); }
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
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static ArmorTrimAssets of(String suffix) {
/* 49 */     return new ArmorTrimAssets(new AssetId(suffix), Map.of());
/*    */   }
/*    */   public ArmorTrimAssets(AssetId assetId, Map<RegistryKey<EquipmentAsset>, AssetId> map) { this.base = assetId;
/*    */     this.overrides = map; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/item/equipment/trim/ArmorTrimAssets;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/equipment/trim/ArmorTrimAssets; } public static ArmorTrimAssets of(String suffix, Map<RegistryKey<EquipmentAsset>, String> overrides) {
/* 53 */     return new ArmorTrimAssets(new AssetId(suffix), Map.copyOf(Maps.transformValues(overrides, AssetId::new)));
/*    */   } public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/equipment/trim/ArmorTrimAssets;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/equipment/trim/ArmorTrimAssets;
/*    */   } public AssetId getAssetId(RegistryKey<EquipmentAsset> equipmentAsset) {
/* 57 */     return this.overrides.getOrDefault(equipmentAsset, this.base);
/*    */   } public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/item/equipment/trim/ArmorTrimAssets;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/item/equipment/trim/ArmorTrimAssets;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   } public AssetId base() {
/*    */     return this.base;
/*    */   } public Map<RegistryKey<EquipmentAsset>, AssetId> overrides() {
/*    */     return this.overrides;
/*    */   }
/*    */   public static final class AssetId extends Record { public AssetId(String string) {
/* 66 */       if (!Identifier.isPathValid(string)) {
/* 67 */         throw new IllegalArgumentException("Invalid string to use as a resource path element: " + string);
/*    */       }
/* 69 */       this.suffix = string;
/*    */     }
/*    */     
/*    */     private final String suffix;
/*    */     public static final Codec<AssetId> CODEC = Codecs.IDENTIFIER_PATH.xmap(AssetId::new, AssetId::suffix);
/*    */     public static final PacketCodec<ByteBuf, AssetId> PACKET_CODEC = PacketCodecs.STRING.xmap(AssetId::new, AssetId::suffix);
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/item/equipment/trim/ArmorTrimAssets$AssetId;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/item/equipment/trim/ArmorTrimAssets$AssetId;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/equipment/trim/ArmorTrimAssets$AssetId;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/item/equipment/trim/ArmorTrimAssets$AssetId;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/item/equipment/trim/ArmorTrimAssets$AssetId;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/item/equipment/trim/ArmorTrimAssets$AssetId;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public String suffix() {
/*    */       return this.suffix;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\equipment\trim\ArmorTrimAssets.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */