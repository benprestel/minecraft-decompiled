/*    */ package net.minecraft.item.equipment.trim;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.equipment.EquipmentAsset;
/*    */ import net.minecraft.item.tooltip.TooltipAppender;
/*    */ import net.minecraft.item.tooltip.TooltipType;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.screen.ScreenTexts;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Formatting;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public final class ArmorTrim extends Record implements TooltipAppender {
/*    */   private final RegistryEntry<ArmorTrimMaterial> material;
/* 24 */   public static final PacketCodec<RegistryByteBuf, ArmorTrim> PACKET_CODEC = PacketCodec.tuple(ArmorTrimMaterial.ENTRY_PACKET_CODEC, ArmorTrim::material, ArmorTrimPattern.ENTRY_PACKET_CODEC, ArmorTrim::pattern, ArmorTrim::new); private final RegistryEntry<ArmorTrimPattern> pattern; public static final Codec<ArmorTrim> CODEC; private static final Text UPGRADE_TEXT = (Text)Text.translatable(Util.createTranslationKey("item", Identifier.ofVanilla("smithing_template.upgrade"))).formatted(Formatting.GRAY); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)ArmorTrimMaterial.ENTRY_CODEC.fieldOf("material").forGetter(ArmorTrim::material), (App)ArmorTrimPattern.ENTRY_CODEC.fieldOf("pattern").forGetter(ArmorTrim::pattern)).apply((Applicative)instance, ArmorTrim::new)); }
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
/*    */   public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/* 38 */     textConsumer.accept(UPGRADE_TEXT);
/* 39 */     textConsumer.accept(ScreenTexts.space().append(((ArmorTrimPattern)this.pattern.value()).getDescription(this.material)));
/* 40 */     textConsumer.accept(ScreenTexts.space().append(((ArmorTrimMaterial)this.material.value()).description()));
/*    */   }
/*    */   
/*    */   public Identifier getTextureId(String trimsDirectory, RegistryKey<EquipmentAsset> equipmentAsset) {
/* 44 */     ArmorTrimAssets.AssetId assetId = ((ArmorTrimMaterial)material().value()).assets().getAssetId(equipmentAsset);
/* 45 */     return ((ArmorTrimPattern)pattern().value()).assetId().withPath(patternId -> string + "/" + string + "_" + patternId);
/*    */   }
/*    */   
/*    */   public ArmorTrim(RegistryEntry<ArmorTrimMaterial> material, RegistryEntry<ArmorTrimPattern> pattern) {
/*    */     this.material = material;
/*    */     this.pattern = pattern;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/item/equipment/trim/ArmorTrim;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/equipment/trim/ArmorTrim;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/equipment/trim/ArmorTrim;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/equipment/trim/ArmorTrim;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/item/equipment/trim/ArmorTrim;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/item/equipment/trim/ArmorTrim;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<ArmorTrimMaterial> material() {
/*    */     return this.material;
/*    */   }
/*    */   
/*    */   public RegistryEntry<ArmorTrimPattern> pattern() {
/*    */     return this.pattern;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\equipment\trim\ArmorTrim.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */