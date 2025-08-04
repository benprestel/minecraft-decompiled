/*    */ package net.minecraft.resource.metadata;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.dynamic.Range;
/*    */ 
/*    */ public final class PackResourceMetadata extends Record {
/*    */   private final Text description;
/*    */   private final int packFormat;
/*    */   
/* 12 */   static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)TextCodecs.CODEC.fieldOf("description").forGetter(PackResourceMetadata::description), (App)Codec.INT.fieldOf("pack_format").forGetter(PackResourceMetadata::packFormat), (App)Range.createCodec((Codec)Codec.INT).lenientOptionalFieldOf("supported_formats").forGetter(PackResourceMetadata::supportedFormats)).apply((Applicative)instance, PackResourceMetadata::new)); }
/*    */   private final Optional<Range<Integer>> supportedFormats;
/*    */   public static final Codec<PackResourceMetadata> CODEC;
/*    */   public PackResourceMetadata(Text description, int format, Optional<Range<Integer>> optional) { this.description = description; this.packFormat = format;
/*    */     this.supportedFormats = optional; }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/resource/metadata/PackResourceMetadata;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/resource/metadata/PackResourceMetadata; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/resource/metadata/PackResourceMetadata;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/resource/metadata/PackResourceMetadata; } public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/resource/metadata/PackResourceMetadata;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/resource/metadata/PackResourceMetadata;
/* 17 */     //   0	8	1	object	Ljava/lang/Object; } public static final ResourceMetadataSerializer<PackResourceMetadata> SERIALIZER = new ResourceMetadataSerializer<>("pack", CODEC);
/*    */   
/*    */   public Text description() {
/*    */     return this.description;
/*    */   }
/*    */   
/*    */   public int packFormat() {
/*    */     return this.packFormat;
/*    */   }
/*    */   
/*    */   public Optional<Range<Integer>> supportedFormats() {
/*    */     return this.supportedFormats;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\metadata\PackResourceMetadata.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */