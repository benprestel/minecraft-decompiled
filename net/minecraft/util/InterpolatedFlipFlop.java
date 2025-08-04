/*    */ package net.minecraft.util;
/*    */ 
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InterpolatedFlipFlop
/*    */ {
/*    */   private final int frames;
/*    */   private final SmoothingFunction smoothingFunction;
/*    */   private int current;
/*    */   private int previous;
/*    */   
/*    */   public InterpolatedFlipFlop(int frames, SmoothingFunction smoothingFunction) {
/* 15 */     this.frames = frames;
/* 16 */     this.smoothingFunction = smoothingFunction;
/*    */   }
/*    */   
/*    */   public InterpolatedFlipFlop(int frames) {
/* 20 */     this(frames, tickProgress -> tickProgress);
/*    */   }
/*    */   
/*    */   public void tick(boolean active) {
/* 24 */     this.previous = this.current;
/* 25 */     if (active) {
/* 26 */       if (this.current < this.frames) {
/* 27 */         this.current++;
/*    */       }
/* 29 */     } else if (this.current > 0) {
/* 30 */       this.current--;
/*    */     } 
/*    */   }
/*    */   
/*    */   public float getValue(float tickProgress) {
/* 35 */     float f = MathHelper.lerp(tickProgress, this.previous, this.current) / this.frames;
/* 36 */     return this.smoothingFunction.apply(f);
/*    */   }
/*    */   
/*    */   public static interface SmoothingFunction {
/*    */     float apply(float param1Float);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\InterpolatedFlipFlop.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */