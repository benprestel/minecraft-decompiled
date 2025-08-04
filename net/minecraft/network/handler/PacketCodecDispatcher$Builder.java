/*    */ package net.minecraft.network.handler;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.network.codec.PacketCodec;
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
/*    */ public class Builder<B extends ByteBuf, V, T>
/*    */ {
/*    */   private final List<PacketCodecDispatcher.PacketType<B, V, T>> packetTypes;
/*    */   private final Function<V, ? extends T> packetIdGetter;
/*    */   
/*    */   Builder(Function<V, ? extends T> packetIdGetter) {
/* 76 */     this.packetTypes = new ArrayList<>(); this.packetIdGetter = packetIdGetter;
/*    */   }
/*    */   
/*    */   public Builder<B, V, T> add(T id, PacketCodec<? super B, ? extends V> codec) {
/* 80 */     this.packetTypes.add(new PacketCodecDispatcher.PacketType<>(codec, id));
/* 81 */     return this;
/*    */   }
/*    */   
/*    */   public PacketCodecDispatcher<B, V, T> build() {
/* 85 */     Object2IntOpenHashMap<T> object2IntOpenHashMap = new Object2IntOpenHashMap();
/* 86 */     object2IntOpenHashMap.defaultReturnValue(-2);
/*    */     
/* 88 */     for (PacketCodecDispatcher.PacketType<B, V, T> packetType : this.packetTypes) {
/* 89 */       int i = object2IntOpenHashMap.size();
/* 90 */       int j = object2IntOpenHashMap.putIfAbsent(packetType.id, i);
/* 91 */       if (j != -2) {
/* 92 */         throw new IllegalStateException("Duplicate registration for type " + String.valueOf(packetType.id));
/*    */       }
/*    */     } 
/*    */     
/* 96 */     return new PacketCodecDispatcher<>(this.packetIdGetter, List.copyOf(this.packetTypes), (Object2IntMap<T>)object2IntOpenHashMap);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\PacketCodecDispatcher$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */