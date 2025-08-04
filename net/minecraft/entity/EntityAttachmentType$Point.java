/*    */ package net.minecraft.entity;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.util.math.Vec3d;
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
/*    */ public interface Point
/*    */ {
/* 24 */   public static final List<Vec3d> NONE = List.of(Vec3d.ZERO); static {
/* 25 */     AT_HEIGHT = ((width, height) -> List.of(new Vec3d(0.0D, height, 0.0D)));
/* 26 */     WARDEN_CHEST = ((width, height) -> List.of(new Vec3d(0.0D, height / 2.0D, 0.0D)));
/*    */   }
/*    */   
/*    */   public static final Point ZERO = (width, height) -> NONE;
/*    */   public static final Point AT_HEIGHT;
/*    */   public static final Point WARDEN_CHEST;
/*    */   
/*    */   List<Vec3d> create(float paramFloat1, float paramFloat2);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\EntityAttachmentType$Point.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */