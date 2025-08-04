/*     */ package net.minecraft.network.packet.s2c.play;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.ints.IntSet;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class CommandNodeData
/*     */   extends Record
/*     */ {
/*     */   @Nullable
/*     */   final CommandTreeS2CPacket.SuggestableNode suggestableNode;
/*     */   final int flags;
/*     */   final int redirectNodeIndex;
/*     */   final int[] childNodeIndices;
/*     */   
/*     */   CommandNodeData(@Nullable CommandTreeS2CPacket.SuggestableNode suggestableNode, int flags, int redirectNodeIndex, int[] childNodeIndices) {
/*     */     this.suggestableNode = suggestableNode;
/*     */     this.flags = flags;
/*     */     this.redirectNodeIndex = redirectNodeIndex;
/*     */     this.childNodeIndices = childNodeIndices;
/*     */   }
/*     */   
/*     */   public void write(PacketByteBuf buf) {
/* 236 */     buf.writeByte(this.flags);
/* 237 */     buf.writeIntArray(this.childNodeIndices);
/* 238 */     if ((this.flags & 0x8) != 0) {
/* 239 */       buf.writeVarInt(this.redirectNodeIndex);
/*     */     }
/*     */     
/* 242 */     if (this.suggestableNode != null) {
/* 243 */       this.suggestableNode.write(buf);
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean validateRedirectNodeIndex(IntSet indices) {
/* 248 */     return ((this.flags & 0x8) != 0) ? (!indices.contains(this.redirectNodeIndex)) : true;
/*     */   }
/*     */   
/*     */   public boolean validateChildNodeIndices(IntSet indices) {
/* 252 */     for (int i : this.childNodeIndices) {
/* 253 */       if (indices.contains(i)) {
/* 254 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 258 */     return true;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$CommandNodeData;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$CommandNodeData;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$CommandNodeData;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$CommandNodeData;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$CommandNodeData;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$CommandNodeData;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public CommandTreeS2CPacket.SuggestableNode suggestableNode() {
/*     */     return this.suggestableNode;
/*     */   }
/*     */   
/*     */   public int flags() {
/*     */     return this.flags;
/*     */   }
/*     */   
/*     */   public int redirectNodeIndex() {
/*     */     return this.redirectNodeIndex;
/*     */   }
/*     */   
/*     */   public int[] childNodeIndices() {
/*     */     return this.childNodeIndices;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\CommandTreeS2CPacket$CommandNodeData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */