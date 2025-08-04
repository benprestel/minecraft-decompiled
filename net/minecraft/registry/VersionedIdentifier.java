/*    */ package net.minecraft.registry;
/*    */ 
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import net.minecraft.SharedConstants;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class VersionedIdentifier
/*    */   extends Record
/*    */ {
/*    */   private final String namespace;
/*    */   private final String id;
/*    */   private final String version;
/*    */   
/*    */   public static VersionedIdentifier createVanilla(String path) {
/* 21 */     return new VersionedIdentifier("minecraft", path, SharedConstants.getGameVersion().id());
/*    */   } public static final PacketCodec<ByteBuf, VersionedIdentifier> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.STRING, VersionedIdentifier::namespace, PacketCodecs.STRING, VersionedIdentifier::id, PacketCodecs.STRING, VersionedIdentifier::version, VersionedIdentifier::new); public static final String DEFAULT_NAMESPACE = "minecraft"; public VersionedIdentifier(String string, String string2, String string3) { this.namespace = string;
/*    */     this.id = string2;
/*    */     this.version = string3; } public boolean isVanilla() {
/* 25 */     return this.namespace.equals("minecraft");
/*    */   }
/*    */   
/*    */   public String toString() {
/* 29 */     return this.namespace + ":" + this.namespace + ":" + this.id;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/VersionedIdentifier;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/registry/VersionedIdentifier;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/registry/VersionedIdentifier;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/registry/VersionedIdentifier;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public String namespace() {
/*    */     return this.namespace;
/*    */   }
/*    */   
/*    */   public String id() {
/*    */     return this.id;
/*    */   }
/*    */   
/*    */   public String version() {
/*    */     return this.version;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\VersionedIdentifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */