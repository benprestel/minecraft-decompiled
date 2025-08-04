/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public final class BannerPattern extends Record {
/*    */   private final Identifier assetId;
/*    */   private final String translationKey;
/*    */   public static final Codec<BannerPattern> CODEC;
/*    */   
/*    */   public BannerPattern(Identifier identifier, String string) {
/*    */     this.assetId = identifier;
/*    */     this.translationKey = string;
/*    */   }
/*    */   
/* 15 */   static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Identifier.CODEC.fieldOf("asset_id").forGetter(BannerPattern::assetId), (App)Codec.STRING.fieldOf("translation_key").forGetter(BannerPattern::translationKey)).apply((Applicative)instance, BannerPattern::new)); }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/block/entity/BannerPattern;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/block/entity/BannerPattern; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/entity/BannerPattern;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/block/entity/BannerPattern; }
/*    */   public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/block/entity/BannerPattern;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/block/entity/BannerPattern;
/* 18 */     //   0	8	1	object	Ljava/lang/Object; } public Identifier assetId() { return this.assetId; } public String translationKey() { return this.translationKey; } public static final PacketCodec<RegistryByteBuf, BannerPattern> PACKET_CODEC = PacketCodec.tuple(Identifier.PACKET_CODEC, BannerPattern::assetId, PacketCodecs.STRING, BannerPattern::translationKey, BannerPattern::new); public static final Codec<RegistryEntry<BannerPattern>> ENTRY_CODEC = (Codec<RegistryEntry<BannerPattern>>)RegistryElementCodec.of(RegistryKeys.BANNER_PATTERN, CODEC); public static final PacketCodec<RegistryByteBuf, RegistryEntry<BannerPattern>> ENTRY_PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.BANNER_PATTERN, PACKET_CODEC);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\BannerPattern.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */