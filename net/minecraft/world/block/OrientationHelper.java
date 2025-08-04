/*    */ package net.minecraft.world.block;
/*    */ 
/*    */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class OrientationHelper {
/*    */   @Nullable
/*    */   public static WireOrientation getEmissionOrientation(World world, @Nullable Direction up, @Nullable Direction front) {
/* 11 */     if (world.getEnabledFeatures().contains(FeatureFlags.REDSTONE_EXPERIMENTS)) {
/* 12 */       WireOrientation wireOrientation = WireOrientation.random(world.random).withSideBias(WireOrientation.SideBias.LEFT);
/* 13 */       if (front != null) {
/* 14 */         wireOrientation = wireOrientation.withUp(front);
/*    */       }
/*    */       
/* 17 */       if (up != null) {
/* 18 */         wireOrientation = wireOrientation.withFront(up);
/*    */       }
/*    */       
/* 21 */       return wireOrientation;
/*    */     } 
/* 23 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static WireOrientation withFrontNullable(@Nullable WireOrientation orientation, Direction direction) {
/* 29 */     return (orientation == null) ? null : orientation.withFront(direction);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\block\OrientationHelper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */