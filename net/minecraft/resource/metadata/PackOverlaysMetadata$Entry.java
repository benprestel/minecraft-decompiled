/*    */ package net.minecraft.resource.metadata;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.util.dynamic.Range;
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
/*    */ public final class Entry
/*    */   extends Record
/*    */ {
/*    */   private final Range<Integer> format;
/*    */   private final String overlay;
/*    */   static final Codec<Entry> CODEC;
/*    */   
/*    */   static {
/* 30 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Range.createCodec((Codec)Codec.INT).fieldOf("formats").forGetter(Entry::format), (App)Codec.STRING.validate(PackOverlaysMetadata::validate).fieldOf("directory").forGetter(Entry::overlay)).apply((Applicative)instance, Entry::new));
/*    */   }
/*    */   
/*    */   public String overlay() {
/*    */     return this.overlay;
/*    */   }
/*    */   
/*    */   public boolean isValid(int packFormat) {
/* 38 */     return this.format.contains(Integer.valueOf(packFormat));
/*    */   }
/*    */   
/*    */   public Range<Integer> format() {
/*    */     return this.format;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/resource/metadata/PackOverlaysMetadata$Entry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/resource/metadata/PackOverlaysMetadata$Entry;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/resource/metadata/PackOverlaysMetadata$Entry;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/resource/metadata/PackOverlaysMetadata$Entry;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/resource/metadata/PackOverlaysMetadata$Entry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/resource/metadata/PackOverlaysMetadata$Entry;
/*    */   }
/*    */   
/*    */   public Entry(Range<Integer> range, String string) {
/*    */     this.format = range;
/*    */     this.overlay = string;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\metadata\PackOverlaysMetadata$Entry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */