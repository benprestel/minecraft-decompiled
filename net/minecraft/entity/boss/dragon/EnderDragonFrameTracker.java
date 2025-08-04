/*    */ package net.minecraft.entity.boss.dragon;
/*    */ 
/*    */ import java.util.Arrays;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ public class EnderDragonFrameTracker {
/*    */   public static final int field_52489 = 64;
/*    */   private static final int field_52490 = 63;
/*    */   private final Frame[] frames;
/*    */   private int currentIndex;
/*    */   
/*    */   public EnderDragonFrameTracker() {
/* 13 */     this.frames = new Frame[64]; this.currentIndex = -1; Arrays.fill((Object[])this.frames, new Frame(0.0D, 0.0F));
/*    */   }
/*    */   
/*    */   public void copyFrom(EnderDragonFrameTracker other) {
/* 17 */     System.arraycopy(other.frames, 0, this.frames, 0, 64);
/* 18 */     this.currentIndex = other.currentIndex;
/*    */   }
/*    */   
/*    */   public void tick(double y, float yaw) {
/* 22 */     Frame frame = new Frame(y, yaw);
/* 23 */     if (this.currentIndex < 0) {
/* 24 */       Arrays.fill((Object[])this.frames, frame);
/*    */     }
/*    */     
/* 27 */     if (++this.currentIndex == 64) {
/* 28 */       this.currentIndex = 0;
/*    */     }
/*    */     
/* 31 */     this.frames[this.currentIndex] = frame;
/*    */   }
/*    */   
/*    */   public Frame getFrame(int age) {
/* 35 */     return this.frames[this.currentIndex - age & 0x3F];
/*    */   }
/*    */   
/*    */   public Frame getLerpedFrame(int age, float tickProgress) {
/* 39 */     Frame frame = getFrame(age);
/* 40 */     Frame frame2 = getFrame(age + 1);
/* 41 */     return new Frame(
/* 42 */         MathHelper.lerp(tickProgress, frame2.y, frame.y), MathHelper.lerpAngleDegrees(tickProgress, frame2.yRot, frame.yRot)); } public static final class Frame extends Record { final double y; final float yRot; public Frame(double d, float f) { this.y = d; this.yRot = f; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/boss/dragon/EnderDragonFrameTracker$Frame;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #42	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/* 42 */       //   0	7	0	this	Lnet/minecraft/entity/boss/dragon/EnderDragonFrameTracker$Frame; } public double y() { return this.y; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/boss/dragon/EnderDragonFrameTracker$Frame;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #42	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/entity/boss/dragon/EnderDragonFrameTracker$Frame; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/boss/dragon/EnderDragonFrameTracker$Frame;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #42	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/entity/boss/dragon/EnderDragonFrameTracker$Frame;
/* 42 */       //   0	8	1	object	Ljava/lang/Object; } public float yRot() { return this.yRot; }
/*    */      }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\EnderDragonFrameTracker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */