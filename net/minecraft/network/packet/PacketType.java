/*   */ package net.minecraft.network.packet;
/*   */ 
/*   */ import net.minecraft.network.NetworkSide;
/*   */ import net.minecraft.util.Identifier;
/*   */ 
/*   */ public final class PacketType<T extends Packet<?>> extends Record {
/*   */   public String toString() {
/* 8 */     return this.side.getName() + "/" + this.side.getName();
/*   */   }
/*   */   
/*   */   private final NetworkSide side;
/*   */   private final Identifier id;
/*   */   
/*   */   public PacketType(NetworkSide networkSide, Identifier identifier) {
/*   */     this.side = networkSide;
/*   */     this.id = identifier;
/*   */   }
/*   */   
/*   */   public final int hashCode() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/PacketType;)I
/*   */     //   6: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/network/packet/PacketType;
/*   */     // Local variable type table:
/*   */     //   start	length	slot	name	signature
/*   */     //   0	7	0	this	Lnet/minecraft/network/packet/PacketType<TT;>;
/*   */   }
/*   */   
/*   */   public final boolean equals(Object object) {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: aload_1
/*   */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/PacketType;Ljava/lang/Object;)Z
/*   */     //   7: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	8	0	this	Lnet/minecraft/network/packet/PacketType;
/*   */     //   0	8	1	object	Ljava/lang/Object;
/*   */     // Local variable type table:
/*   */     //   start	length	slot	name	signature
/*   */     //   0	8	0	this	Lnet/minecraft/network/packet/PacketType<TT;>;
/*   */   }
/*   */   
/*   */   public NetworkSide side() {
/*   */     return this.side;
/*   */   }
/*   */   
/*   */   public Identifier id() {
/*   */     return this.id;
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\PacketType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */