/*   */ package net.minecraft.entity.ai.control;
/*   */ 
/*   */ import net.minecraft.util.math.MathHelper;
/*   */ 
/*   */ public interface Control {
/*   */   default float changeAngle(float start, float end, float maxChange) {
/* 7 */     float f = MathHelper.subtractAngles(start, end);
/* 8 */     float g = MathHelper.clamp(f, -maxChange, maxChange);
/* 9 */     return start + g;
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\control\Control.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */