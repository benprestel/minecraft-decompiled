/*     */ package net.minecraft.item;
/*     */ 
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class DustParticlesOffset
/*     */   extends Record
/*     */ {
/*     */   private final double xd;
/*     */   private final double yd;
/*     */   private final double zd;
/*     */   private static final double field_42685 = 1.0D;
/*     */   private static final double field_42686 = 0.1D;
/*     */   
/*     */   private DustParticlesOffset(double d, double e, double f) {
/*     */     this.xd = d;
/*     */     this.yd = e;
/*     */     this.zd = f;
/*     */   }
/*     */   
/*     */   public static DustParticlesOffset fromSide(Vec3d userRotation, Direction side) {
/* 127 */     double d = 0.0D;
/*     */     
/* 129 */     switch (BrushItem.null.field_42684[side.ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: case 4: case 5: case 6: break; }  return 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 134 */       new DustParticlesOffset(0.1D, 0.0D, 1.0D);
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/item/BrushItem$DustParticlesOffset;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/item/BrushItem$DustParticlesOffset;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/BrushItem$DustParticlesOffset;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/item/BrushItem$DustParticlesOffset;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/item/BrushItem$DustParticlesOffset;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/item/BrushItem$DustParticlesOffset;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public double xd() {
/*     */     return this.xd;
/*     */   }
/*     */   
/*     */   public double yd() {
/*     */     return this.yd;
/*     */   }
/*     */   
/*     */   public double zd() {
/*     */     return this.zd;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\BrushItem$DustParticlesOffset.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */