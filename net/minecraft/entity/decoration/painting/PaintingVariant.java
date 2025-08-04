/*    */ package net.minecraft.entity.decoration.painting;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.TextCodecs;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public final class PaintingVariant extends Record {
/*    */   private final int width;
/*    */   private final int height;
/*    */   private final Identifier assetId;
/* 19 */   public static final PacketCodec<RegistryByteBuf, PaintingVariant> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, PaintingVariant::width, PacketCodecs.VAR_INT, PaintingVariant::height, Identifier.PACKET_CODEC, PaintingVariant::assetId, TextCodecs.OPTIONAL_UNLIMITED_REGISTRY_PACKET_CODEC, PaintingVariant::title, TextCodecs.OPTIONAL_UNLIMITED_REGISTRY_PACKET_CODEC, PaintingVariant::author, PaintingVariant::new); private final Optional<Text> title; private final Optional<Text> author; public static final Codec<PaintingVariant> CODEC; public static final Codec<RegistryEntry<PaintingVariant>> ENTRY_CODEC = (Codec<RegistryEntry<PaintingVariant>>)RegistryFixedCodec.of(RegistryKeys.PAINTING_VARIANT); public static final PacketCodec<RegistryByteBuf, RegistryEntry<PaintingVariant>> ENTRY_PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.PAINTING_VARIANT, PACKET_CODEC); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.rangedInt(1, 16).fieldOf("width").forGetter(PaintingVariant::width), (App)Codecs.rangedInt(1, 16).fieldOf("height").forGetter(PaintingVariant::height), (App)Identifier.CODEC.fieldOf("asset_id").forGetter(PaintingVariant::assetId), (App)TextCodecs.CODEC.optionalFieldOf("title").forGetter(PaintingVariant::title), (App)TextCodecs.CODEC.optionalFieldOf("author").forGetter(PaintingVariant::author)).apply((Applicative)instance, PaintingVariant::new)); }
/*    */   
/*    */   public Optional<Text> author() {
/*    */     return this.author;
/*    */   }
/*    */   public Optional<Text> title() {
/*    */     return this.title;
/*    */   }
/*    */   public Identifier assetId() {
/*    */     return this.assetId;
/*    */   }
/*    */   public int height() {
/*    */     return this.height;
/*    */   }
/*    */   public int width() {
/*    */     return this.width;
/*    */   }
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/painting/PaintingVariant;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/entity/decoration/painting/PaintingVariant;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/painting/PaintingVariant;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/decoration/painting/PaintingVariant;
/*    */   }
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/painting/PaintingVariant;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/decoration/painting/PaintingVariant;
/*    */   }
/*    */   
/*    */   public int getArea() {
/* 47 */     return width() * height();
/*    */   }
/*    */   
/*    */   public PaintingVariant(int width, int height, Identifier identifier, Optional<Text> optional, Optional<Text> optional2) {
/*    */     this.width = width;
/*    */     this.height = height;
/*    */     this.assetId = identifier;
/*    */     this.title = optional;
/*    */     this.author = optional2;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\decoration\painting\PaintingVariant.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */