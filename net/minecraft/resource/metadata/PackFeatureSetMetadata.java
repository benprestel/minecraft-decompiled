/*    */ package net.minecraft.resource.metadata;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*    */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*    */ 
/*    */ public final class PackFeatureSetMetadata extends Record {
/*    */   private final FeatureSet flags;
/* 10 */   public static final ResourceMetadataSerializer<PackFeatureSetMetadata> SERIALIZER = new ResourceMetadataSerializer<>("features", CODEC); private static final Codec<PackFeatureSetMetadata> CODEC; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)FeatureFlags.CODEC.fieldOf("enabled").forGetter(PackFeatureSetMetadata::flags)).apply((Applicative)instance, PackFeatureSetMetadata::new)); }
/*    */ 
/*    */   
/*    */   public PackFeatureSetMetadata(FeatureSet featureSet) {
/*    */     this.flags = featureSet;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/resource/metadata/PackFeatureSetMetadata;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/resource/metadata/PackFeatureSetMetadata;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/resource/metadata/PackFeatureSetMetadata;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/resource/metadata/PackFeatureSetMetadata;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/resource/metadata/PackFeatureSetMetadata;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/resource/metadata/PackFeatureSetMetadata;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public FeatureSet flags() {
/*    */     return this.flags;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\metadata\PackFeatureSetMetadata.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */