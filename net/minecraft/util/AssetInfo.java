/*    */ package net.minecraft.util;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ 
/*    */ public final class AssetInfo
/*    */   extends Record {
/*    */   private final Identifier id;
/*    */   private final Identifier texturePath;
/*    */   
/*    */   public AssetInfo(Identifier id) {
/* 15 */     this(id, id.withPath(path -> "textures/" + path + ".png"));
/*    */   }
/*    */   
/*    */   public static final Codec<AssetInfo> CODEC = Identifier.CODEC.xmap(AssetInfo::new, AssetInfo::id);
/*    */   public static final MapCodec<AssetInfo> MAP_CODEC = CODEC.fieldOf("asset_id");
/*    */   public static final PacketCodec<ByteBuf, AssetInfo> PACKET_CODEC = PacketCodec.tuple(Identifier.PACKET_CODEC, AssetInfo::id, AssetInfo::new);
/*    */   
/*    */   public AssetInfo(Identifier identifier, Identifier identifier2) {
/*    */     this.id = identifier;
/*    */     this.texturePath = identifier2;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/AssetInfo;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/AssetInfo;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/AssetInfo;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/AssetInfo;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/AssetInfo;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/AssetInfo;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Identifier id() {
/*    */     return this.id;
/*    */   }
/*    */   
/*    */   public Identifier texturePath() {
/*    */     return this.texturePath;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\AssetInfo.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */