/*    */ package net.minecraft.network.handler;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import io.netty.handler.codec.DecoderException;
/*    */ import io.netty.handler.codec.EncoderException;
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.encoding.VarInts;
/*    */ 
/*    */ public class PacketCodecDispatcher<B extends ByteBuf, V, T> implements PacketCodec<B, V> {
/*    */   private static final int UNKNOWN_PACKET_INDEX = -1;
/*    */   private final Function<V, ? extends T> packetIdGetter;
/*    */   private final List<PacketType<B, V, T>> packetTypes;
/*    */   private final Object2IntMap<T> typeToIndex;
/*    */   
/*    */   PacketCodecDispatcher(Function<V, ? extends T> packetIdGetter, List<PacketType<B, V, T>> packetTypes, Object2IntMap<T> typeToIndex) {
/* 21 */     this.packetIdGetter = packetIdGetter;
/* 22 */     this.packetTypes = packetTypes;
/* 23 */     this.typeToIndex = typeToIndex;
/*    */   }
/*    */   
/*    */   public V decode(B byteBuf) {
/* 27 */     int i = VarInts.read((ByteBuf)byteBuf);
/* 28 */     if (i < 0 || i >= this.packetTypes.size())
/*    */     {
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
/* 41 */       throw new DecoderException("Received unknown packet id " + i); }  PacketType<B, V, T> packetType = this.packetTypes.get(i); try {
/*    */       return (V)packetType.codec.decode(byteBuf);
/*    */     } catch (Exception exception) {
/*    */       if (exception instanceof UndecoratedException)
/*    */         throw exception;  throw new DecoderException("Failed to decode packet '" + String.valueOf(packetType.id) + "'", exception);
/* 46 */     }  } public void encode(B byteBuf, V object) { T object2 = this.packetIdGetter.apply(object);
/* 47 */     int i = this.typeToIndex.getOrDefault(object2, -1);
/* 48 */     if (i == -1) {
/* 49 */       throw new EncoderException("Sending unknown packet '" + String.valueOf(object2) + "'");
/*    */     }
/* 51 */     VarInts.write((ByteBuf)byteBuf, i);
/* 52 */     PacketType<B, V, T> packetType = this.packetTypes.get(i);
/*    */     
/*    */     try {
/* 55 */       PacketCodec<? super B, ? extends V> packetCodec = packetType.codec;
/* 56 */       packetCodec.encode(byteBuf, object);
/* 57 */     } catch (Exception exception) {
/* 58 */       if (exception instanceof UndecoratedException) {
/* 59 */         throw exception;
/*    */       }
/* 61 */       throw new EncoderException("Failed to encode packet '" + String.valueOf(object2) + "'", exception);
/*    */     }  }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static <B extends ByteBuf, V, T> Builder<B, V, T> builder(Function<V, ? extends T> packetIdGetter) {
/* 68 */     return new Builder<>(packetIdGetter);
/*    */   }
/*    */   
/*    */   public static class Builder<B extends ByteBuf, V, T> {
/*    */     private final List<PacketCodecDispatcher.PacketType<B, V, T>> packetTypes;
/*    */     private final Function<V, ? extends T> packetIdGetter;
/*    */     
/*    */     Builder(Function<V, ? extends T> packetIdGetter) {
/* 76 */       this.packetTypes = new ArrayList<>(); this.packetIdGetter = packetIdGetter;
/*    */     }
/*    */     
/*    */     public Builder<B, V, T> add(T id, PacketCodec<? super B, ? extends V> codec) {
/* 80 */       this.packetTypes.add(new PacketCodecDispatcher.PacketType<>(codec, id));
/* 81 */       return this;
/*    */     }
/*    */     
/*    */     public PacketCodecDispatcher<B, V, T> build() {
/* 85 */       Object2IntOpenHashMap<T> object2IntOpenHashMap = new Object2IntOpenHashMap();
/* 86 */       object2IntOpenHashMap.defaultReturnValue(-2);
/*    */       
/* 88 */       for (PacketCodecDispatcher.PacketType<B, V, T> packetType : this.packetTypes) {
/* 89 */         int i = object2IntOpenHashMap.size();
/* 90 */         int j = object2IntOpenHashMap.putIfAbsent(packetType.id, i);
/* 91 */         if (j != -2) {
/* 92 */           throw new IllegalStateException("Duplicate registration for type " + String.valueOf(packetType.id));
/*    */         }
/*    */       } 
/*    */       
/* 96 */       return new PacketCodecDispatcher<>(this.packetIdGetter, List.copyOf(this.packetTypes), (Object2IntMap<T>)object2IntOpenHashMap); } } public static interface UndecoratedException {} private static final class PacketType<B, V, T> extends Record { final PacketCodec<? super B, ? extends V> codec; final T id; PacketType(PacketCodec<? super B, ? extends V> packetCodec, T object) { this.codec = packetCodec; this.id = object; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/handler/PacketCodecDispatcher$PacketType;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #96	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/handler/PacketCodecDispatcher$PacketType;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/* 96 */       //   0	7	0	this	Lnet/minecraft/network/handler/PacketCodecDispatcher$PacketType<TB;TV;TT;>; } public PacketCodec<? super B, ? extends V> codec() { return this.codec; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/handler/PacketCodecDispatcher$PacketType;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #96	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/handler/PacketCodecDispatcher$PacketType;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/network/handler/PacketCodecDispatcher$PacketType<TB;TV;TT;>; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/handler/PacketCodecDispatcher$PacketType;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #96	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/network/handler/PacketCodecDispatcher$PacketType;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/* 96 */       //   0	8	0	this	Lnet/minecraft/network/handler/PacketCodecDispatcher$PacketType<TB;TV;TT;>; } public T id() { return this.id; }
/*    */      }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\PacketCodecDispatcher.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */