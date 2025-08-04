/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.List;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public final class EulerAngle extends Record {
/*    */   final float pitch;
/*    */   final float yaw;
/*    */   final float roll;
/*    */   public static final Codec<EulerAngle> CODEC;
/*    */   
/*    */   public static final PacketCodec<ByteBuf, EulerAngle> PACKET_CODEC = new PacketCodec<ByteBuf, EulerAngle>() {
/*    */       public EulerAngle decode(ByteBuf byteBuf) {
/* 18 */         return new EulerAngle(byteBuf.readFloat(), byteBuf.readFloat(), byteBuf.readFloat());
/*    */       }
/*    */       
/*    */       public void encode(ByteBuf byteBuf, EulerAngle eulerAngle) {
/* 22 */         byteBuf.writeFloat(eulerAngle.pitch);
/* 23 */         byteBuf.writeFloat(eulerAngle.yaw);
/* 24 */         byteBuf.writeFloat(eulerAngle.roll);
/*    */       }
/*    */     };
/*    */   
/*    */   public EulerAngle(float f, float g, float h) {
/* 29 */     f = (Float.isInfinite(f) || Float.isNaN(f)) ? 0.0F : (f % 360.0F);
/* 30 */     g = (Float.isInfinite(g) || Float.isNaN(g)) ? 0.0F : (g % 360.0F);
/* 31 */     h = (Float.isInfinite(h) || Float.isNaN(h)) ? 0.0F : (h % 360.0F);
/* 32 */     this.pitch = f; this.yaw = g; this.roll = h;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = Codec.FLOAT.listOf().comapFlatMap(list -> Util.decodeFixedLengthList(list, 3).map(()), angle -> List.of(Float.valueOf(angle.pitch()), Float.valueOf(angle.yaw()), Float.valueOf(angle.roll())));
/*    */   }
/*    */   
/*    */   public float roll() {
/*    */     return this.roll;
/*    */   }
/*    */   
/*    */   public float yaw() {
/*    */     return this.yaw;
/*    */   }
/*    */   
/*    */   public float pitch() {
/*    */     return this.pitch;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/math/EulerAngle;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/math/EulerAngle;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/math/EulerAngle;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/math/EulerAngle;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/math/EulerAngle;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/math/EulerAngle;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\EulerAngle.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */