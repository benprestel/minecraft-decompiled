/*    */ package net.minecraft.resource.metadata;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.regex.Pattern;
/*    */ import net.minecraft.util.dynamic.Range;
/*    */ 
/*    */ public final class PackOverlaysMetadata extends Record {
/*    */   private final List<Entry> overlays;
/* 13 */   private static final Pattern DIRECTORY_NAME_PATTERN = Pattern.compile("[-_a-zA-Z0-9.]+"); private static final Codec<PackOverlaysMetadata> CODEC; public static final ResourceMetadataSerializer<PackOverlaysMetadata> SERIALIZER = new ResourceMetadataSerializer<>("overlays", CODEC); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Entry.CODEC.listOf().fieldOf("entries").forGetter(PackOverlaysMetadata::overlays)).apply((Applicative)instance, PackOverlaysMetadata::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static DataResult<String> validate(String directoryName) {
/* 19 */     if (!DIRECTORY_NAME_PATTERN.matcher(directoryName).matches())
/* 20 */       return DataResult.error(() -> string + " is not accepted directory name"); 
/* 21 */     return DataResult.success(directoryName);
/*    */   }
/*    */   public PackOverlaysMetadata(List<Entry> list) {
/*    */     this.overlays = list;
/*    */   }
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/resource/metadata/PackOverlaysMetadata;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/resource/metadata/PackOverlaysMetadata;
/*    */   }
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/resource/metadata/PackOverlaysMetadata;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/resource/metadata/PackOverlaysMetadata;
/*    */   }
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/resource/metadata/PackOverlaysMetadata;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/resource/metadata/PackOverlaysMetadata;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   public List<Entry> overlays() {
/*    */     return this.overlays;
/*    */   }
/* 38 */   public List<String> getAppliedOverlays(int packFormat) { return this.overlays.stream().filter(overlay -> overlay.isValid(i)).map(Entry::overlay).toList(); } public static final class Entry extends Record { public boolean isValid(int packFormat) { return this.format.contains(Integer.valueOf(packFormat)); }
/*    */ 
/*    */     
/*    */     private final Range<Integer> format;
/*    */     private final String overlay;
/*    */     static final Codec<Entry> CODEC;
/*    */     
/*    */     static {
/*    */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Range.createCodec((Codec)Codec.INT).fieldOf("formats").forGetter(Entry::format), (App)Codec.STRING.validate(PackOverlaysMetadata::validate).fieldOf("directory").forGetter(Entry::overlay)).apply((Applicative)instance, Entry::new));
/*    */     }
/*    */     
/*    */     public String overlay() {
/*    */       return this.overlay;
/*    */     }
/*    */     
/*    */     public Range<Integer> format() {
/*    */       return this.format;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/resource/metadata/PackOverlaysMetadata$Entry;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/resource/metadata/PackOverlaysMetadata$Entry;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/resource/metadata/PackOverlaysMetadata$Entry;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/resource/metadata/PackOverlaysMetadata$Entry;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/resource/metadata/PackOverlaysMetadata$Entry;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/resource/metadata/PackOverlaysMetadata$Entry;
/*    */     }
/*    */     
/*    */     public Entry(Range<Integer> range, String string) {
/*    */       this.format = range;
/*    */       this.overlay = string;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\metadata\PackOverlaysMetadata.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */