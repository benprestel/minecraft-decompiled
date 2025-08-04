/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ public class Boxes {
/*    */   public static Box stretch(Box box, Direction direction, double length) {
/*  5 */     double d = length * direction.getDirection().offset();
/*  6 */     double e = Math.min(d, 0.0D);
/*  7 */     double f = Math.max(d, 0.0D);
/*  8 */     switch (null.field_21215[direction.ordinal()])
/*    */     { case 1:
/* 10 */         return new Box(box.minX + e, box.minY, box.minZ, box.minX + f, box.maxY, box.maxZ);
/*    */       case 2:
/* 12 */         return new Box(box.maxX + e, box.minY, box.minZ, box.maxX + f, box.maxY, box.maxZ);
/*    */       case 3:
/* 14 */         return new Box(box.minX, box.minY + e, box.minZ, box.maxX, box.minY + f, box.maxZ);
/*    */       
/*    */       default:
/* 17 */         return new Box(box.minX, box.maxY + e, box.minZ, box.maxX, box.maxY + f, box.maxZ);
/*    */       case 5:
/* 19 */         return new Box(box.minX, box.minY, box.minZ + e, box.maxX, box.maxY, box.minZ + f);
/*    */       case 6:
/* 21 */         break; }  return new Box(box.minX, box.minY, box.maxZ + e, box.maxX, box.maxY, box.maxZ + f);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\Boxes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */