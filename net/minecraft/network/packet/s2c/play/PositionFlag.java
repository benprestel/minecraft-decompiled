/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.EnumSet;
/*    */ import java.util.HashSet;
/*    */ import java.util.Set;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ 
/*    */ public enum PositionFlag
/*    */ {
/*    */   X(0),
/*    */   Y(1),
/*    */   Z(2),
/*    */   Y_ROT(3),
/*    */   X_ROT(4),
/*    */   DELTA_X(5),
/*    */   DELTA_Y(6),
/*    */   DELTA_Z(7),
/*    */   ROTATE_DELTA(8);
/*    */   public static final Set<PositionFlag> VALUES;
/*    */   public static final Set<PositionFlag> ROT;
/*    */   public static final Set<PositionFlag> DELTA;
/*    */   public static final PacketCodec<ByteBuf, Set<PositionFlag>> PACKET_CODEC;
/*    */   private final int shift;
/*    */   
/*    */   @SafeVarargs
/*    */   public static Set<PositionFlag> combine(Set<PositionFlag>... sets) {
/* 29 */     HashSet<PositionFlag> hashSet = new HashSet<>();
/*    */     
/* 31 */     for (Set<PositionFlag> set : sets) {
/* 32 */       hashSet.addAll(set);
/*    */     }
/*    */     
/* 35 */     return hashSet;
/*    */   }
/*    */   
/*    */   PositionFlag(int shift) {
/* 39 */     this.shift = shift;
/*    */   }
/*    */   
/*    */   private int getMask() {
/* 43 */     return 1 << this.shift;
/*    */   }
/*    */   
/*    */   private boolean isSet(int mask) {
/* 47 */     return ((mask & getMask()) == getMask());
/*    */   }
/*    */   
/*    */   public static Set<PositionFlag> getFlags(int mask) {
/* 51 */     Set<PositionFlag> set = EnumSet.noneOf(PositionFlag.class);
/*    */     
/* 53 */     for (PositionFlag positionFlag : values()) {
/* 54 */       if (positionFlag.isSet(mask)) {
/* 55 */         set.add(positionFlag);
/*    */       }
/*    */     } 
/*    */     
/* 59 */     return set;
/*    */   }
/*    */   
/*    */   public static int getBitfield(Set<PositionFlag> flags) {
/* 63 */     int i = 0;
/*    */     
/* 65 */     for (PositionFlag positionFlag : flags) {
/* 66 */       i |= positionFlag.getMask();
/*    */     }
/*    */     
/* 69 */     return i;
/*    */   }
/*    */   
/*    */   static {
/*    */     VALUES = Set.of(values());
/*    */     ROT = Set.of(X_ROT, Y_ROT);
/*    */     DELTA = Set.of(DELTA_X, DELTA_Y, DELTA_Z, ROTATE_DELTA);
/*    */     PACKET_CODEC = PacketCodecs.INTEGER.xmap(PositionFlag::getFlags, PositionFlag::getBitfield);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\PositionFlag.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */