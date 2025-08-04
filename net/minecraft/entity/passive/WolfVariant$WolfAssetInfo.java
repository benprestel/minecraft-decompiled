/*    */ package net.minecraft.entity.passive;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.AssetInfo;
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
/*    */ public final class WolfAssetInfo
/*    */   extends Record
/*    */ {
/*    */   private final AssetInfo wild;
/*    */   private final AssetInfo tame;
/*    */   private final AssetInfo angry;
/*    */   public static final Codec<WolfAssetInfo> CODEC;
/*    */   
/*    */   public WolfAssetInfo(AssetInfo assetInfo, AssetInfo assetInfo2, AssetInfo assetInfo3) {
/*    */     this.wild = assetInfo;
/*    */     this.tame = assetInfo2;
/*    */     this.angry = assetInfo3;
/*    */   }
/*    */   
/*    */   static {
/* 44 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)AssetInfo.CODEC.fieldOf("wild").forGetter(WolfAssetInfo::wild), (App)AssetInfo.CODEC.fieldOf("tame").forGetter(WolfAssetInfo::tame), (App)AssetInfo.CODEC.fieldOf("angry").forGetter(WolfAssetInfo::angry)).apply((Applicative)instance, WolfAssetInfo::new));
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/passive/WolfVariant$WolfAssetInfo;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/passive/WolfVariant$WolfAssetInfo;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/passive/WolfVariant$WolfAssetInfo;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/passive/WolfVariant$WolfAssetInfo;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/passive/WolfVariant$WolfAssetInfo;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/entity/passive/WolfVariant$WolfAssetInfo;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public AssetInfo wild() {
/*    */     return this.wild;
/*    */   }
/*    */   
/*    */   public AssetInfo tame() {
/*    */     return this.tame;
/*    */   }
/*    */   
/*    */   public AssetInfo angry() {
/*    */     return this.angry;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\WolfVariant$WolfAssetInfo.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */