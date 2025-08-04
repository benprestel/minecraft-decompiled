/*    */ package net.minecraft.network.handler;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */ class null
/*    */   implements PacketBundleHandler.Bundler
/*    */ {
/*    */   private final List<Packet<? super T>> packets = new ArrayList<>();
/*    */   
/*    */   @Nullable
/*    */   public Packet<?> add(Packet<?> packet) {
/* 42 */     if (packet == this.field_41883.field_48611) {
/* 43 */       return this.field_41883.field_48612.apply(this.packets);
/*    */     }
/*    */ 
/*    */     
/* 47 */     Packet<T> packet2 = (Packet)packet; if (this.packets.size() >= 4096) throw new IllegalStateException("Too many packets in a bundle");  this.packets.add(packet2);
/* 48 */     return null;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\PacketBundleHandler$1$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */