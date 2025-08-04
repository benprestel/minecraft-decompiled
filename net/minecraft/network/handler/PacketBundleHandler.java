/*    */ package net.minecraft.network.handler;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.function.Consumer;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.network.packet.BundlePacket;
/*    */ import net.minecraft.network.packet.BundleSplitterPacket;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface PacketBundleHandler
/*    */ {
/*    */   public static final int MAX_PACKETS = 4096;
/*    */   
/*    */   static <T extends net.minecraft.network.listener.PacketListener, P extends BundlePacket<? super T>> PacketBundleHandler create(PacketType<P> id, Function<Iterable<Packet<? super T>>, P> bundleFunction, BundleSplitterPacket<? super T> splitter) {
/* 20 */     return new PacketBundleHandler(id, splitter, bundleFunction)
/*    */       {
/*    */         public void forEachPacket(Packet<?> packet, Consumer<Packet<?>> consumer) {
/* 23 */           if (packet.getPacketType() == this.field_48610) {
/* 24 */             BundlePacket bundlePacket = (BundlePacket)packet;
/* 25 */             consumer.accept(this.field_48611);
/* 26 */             bundlePacket.getPackets().forEach(consumer);
/* 27 */             consumer.accept(this.field_48611);
/*    */           } else {
/* 29 */             consumer.accept(packet);
/*    */           } 
/*    */         }
/*    */ 
/*    */         
/*    */         @Nullable
/*    */         public PacketBundleHandler.Bundler createBundler(Packet<?> splitter) {
/* 36 */           if (splitter == this.field_48611) return new PacketBundleHandler.Bundler(this)
/*    */               {
/*    */                 private final List<Packet<? super T>> packets = new ArrayList<>();
/*    */                 
/*    */                 @Nullable
/*    */                 public Packet<?> add(Packet<?> packet) {
/* 42 */                   if (packet == this.field_41883.field_48611) {
/* 43 */                     return this.field_41883.field_48612.apply(this.packets);
/*    */                   }
/*    */ 
/*    */                   
/* 47 */                   Packet<T> packet2 = (Packet)packet; if (this.packets.size() >= 4096) throw new IllegalStateException("Too many packets in a bundle");  this.packets.add(packet2);
/* 48 */                   return null;
/*    */                 }
/*    */               }; 
/* 51 */           return null;
/*    */         }
/*    */       };
/*    */   }
/*    */   
/*    */   void forEachPacket(Packet<?> paramPacket, Consumer<Packet<?>> paramConsumer);
/*    */   
/*    */   @Nullable
/*    */   Bundler createBundler(Packet<?> paramPacket);
/*    */   
/*    */   public static interface Bundler {
/*    */     @Nullable
/*    */     Packet<?> add(Packet<?> param1Packet);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\PacketBundleHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */