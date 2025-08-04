/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.util.math.MathHelper;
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
/*    */ public final class Angle
/*    */ {
/*    */   private final float angle;
/*    */   private final boolean relative;
/*    */   
/*    */   Angle(float angle, boolean relative) {
/* 51 */     this.angle = angle;
/* 52 */     this.relative = relative;
/*    */   }
/*    */   
/*    */   public float getAngle(ServerCommandSource source) {
/* 56 */     return MathHelper.wrapDegrees(this.relative ? (this.angle + (source.getRotation()).y) : this.angle);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\AngleArgumentType$Angle.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */