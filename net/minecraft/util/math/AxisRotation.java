/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ import com.google.gson.JsonParseException;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import java.util.function.Function;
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
/*    */ public enum AxisRotation
/*    */ {
/*    */   R0(0),
/*    */   R90(1),
/*    */   R180(2),
/*    */   R270(3);
/*    */   public static final Codec<AxisRotation> CODEC;
/*    */   public final int index;
/*    */   
/*    */   AxisRotation(int index) {
/* 32 */     this.index = index;
/*    */   }
/*    */   
/*    */   @Deprecated
/*    */   public static AxisRotation fromDegrees(int degrees) {
/* 37 */     switch (MathHelper.floorMod(degrees, 360)) { case 0: 
/*    */       case 90: 
/*    */       case 180:
/*    */       
/*    */       case 270:
/* 42 */        }  throw new JsonParseException("Invalid rotation " + degrees + " found, only 0/90/180/270 allowed");
/*    */   }
/*    */ 
/*    */   
/*    */   public int rotate(int index) {
/* 47 */     return (index + this.index) % 4;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = Codec.INT.comapFlatMap(degrees -> {
/*    */           switch (MathHelper.floorMod(degrees.intValue(), 360)) {
/*    */             case 0:
/*    */             
/*    */             case 90:
/*    */             
/*    */             case 180:
/*    */             
/*    */             case 270:
/*    */             
/*    */           } 
/*    */           return (Function)DataResult.error(());
/*    */         }rotation -> {
/*    */           switch (rotation.ordinal()) {
/*    */             default:
/*    */               throw new MatchException(null, null);
/*    */             case 0:
/*    */             
/*    */             case 1:
/*    */             
/*    */             case 2:
/*    */             
/*    */             case 3:
/*    */               break;
/*    */           } 
/*    */           return (Function)Integer.valueOf(270);
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\AxisRotation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */