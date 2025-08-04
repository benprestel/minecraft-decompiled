/*     */ package net.minecraft.network.state;
/*     */ 
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.handler.SideValidatingDispatchingCodecBuilder;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.PacketCodecModifier;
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
/*     */ final class PacketType<T extends PacketListener, P extends Packet<? super T>, B extends ByteBuf, C>
/*     */   extends Record
/*     */ {
/*     */   final net.minecraft.network.packet.PacketType<P> type;
/*     */   private final PacketCodec<? super B, P> codec;
/*     */   @Nullable
/*     */   private final PacketCodecModifier<B, P, C> modifier;
/*     */   
/*     */   PacketType(net.minecraft.network.packet.PacketType<P> packetType, PacketCodec<? super B, P> packetCodec, @Nullable PacketCodecModifier<B, P, C> packetCodecModifier) {
/*     */     this.type = packetType;
/*     */     this.codec = packetCodec;
/*     */     this.modifier = packetCodecModifier;
/*     */   }
/*     */   
/*     */   public void add(SideValidatingDispatchingCodecBuilder<ByteBuf, T> builder, Function<ByteBuf, B> bufUpgrader, C context) {
/*     */     PacketCodec<? super B, P> packetCodec;
/* 178 */     if (this.modifier != null) {
/* 179 */       packetCodec = this.modifier.apply(this.codec, context);
/*     */     } else {
/* 181 */       packetCodec = this.codec;
/*     */     } 
/*     */     
/* 184 */     PacketCodec<ByteBuf, P> packetCodec2 = packetCodec.mapBuf(bufUpgrader);
/* 185 */     builder.add(this.type, packetCodec2);
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/state/NetworkStateBuilder$PacketType;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/network/state/NetworkStateBuilder$PacketType;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	7	0	this	Lnet/minecraft/network/state/NetworkStateBuilder$PacketType<TT;TP;TB;TC;>;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/state/NetworkStateBuilder$PacketType;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/network/state/NetworkStateBuilder$PacketType;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	7	0	this	Lnet/minecraft/network/state/NetworkStateBuilder$PacketType<TT;TP;TB;TC;>;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/state/NetworkStateBuilder$PacketType;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/network/state/NetworkStateBuilder$PacketType;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	8	0	this	Lnet/minecraft/network/state/NetworkStateBuilder$PacketType<TT;TP;TB;TC;>;
/*     */   }
/*     */   
/*     */   public net.minecraft.network.packet.PacketType<P> type() {
/*     */     return this.type;
/*     */   }
/*     */   
/*     */   public PacketCodec<? super B, P> codec() {
/*     */     return this.codec;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public PacketCodecModifier<B, P, C> modifier() {
/*     */     return this.modifier;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\state\NetworkStateBuilder$PacketType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */