/*    */ package net.minecraft.util;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ 
/*    */ public final class ModelAndTexture<T> extends Record {
/*    */   private final T model;
/*    */   
/*    */   public ModelAndTexture(T model, Identifier assetId) {
/* 11 */     this(model, new AssetInfo(assetId));
/*    */   }
/*    */   private final AssetInfo asset;
/*    */   
/*    */   public static <T> MapCodec<ModelAndTexture<T>> createMapCodec(Codec<T> modelCodec, T model) {
/* 16 */     return RecordCodecBuilder.mapCodec(instance -> instance.group((App)codec.optionalFieldOf("model", object).forGetter(ModelAndTexture::model), (App)AssetInfo.MAP_CODEC.forGetter(ModelAndTexture::asset)).apply((Applicative)instance, ModelAndTexture::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static <T> PacketCodec<RegistryByteBuf, ModelAndTexture<T>> createPacketCodec(PacketCodec<? super RegistryByteBuf, T> modelPacketCodec) {
/* 24 */     return PacketCodec.tuple(modelPacketCodec, ModelAndTexture::model, AssetInfo.PACKET_CODEC, ModelAndTexture::asset, ModelAndTexture::new);
/*    */   }
/*    */   
/*    */   public ModelAndTexture(T object, AssetInfo assetInfo) {
/*    */     this.model = object;
/*    */     this.asset = assetInfo;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/ModelAndTexture;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/ModelAndTexture;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/util/ModelAndTexture<TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/ModelAndTexture;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/ModelAndTexture;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/util/ModelAndTexture<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/ModelAndTexture;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/ModelAndTexture;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/util/ModelAndTexture<TT;>;
/*    */   }
/*    */   
/*    */   public T model() {
/*    */     return this.model;
/*    */   }
/*    */   
/*    */   public AssetInfo asset() {
/*    */     return this.asset;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\ModelAndTexture.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */