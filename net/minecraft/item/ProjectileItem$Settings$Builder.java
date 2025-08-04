/*    */ package net.minecraft.item;
/*    */ 
/*    */ import java.util.OptionalInt;
/*    */ import net.minecraft.block.DispenserBlock;
/*    */ import net.minecraft.util.math.BlockPointer;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Position;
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
/*    */ 
/*    */ 
/*    */ public class Builder
/*    */ {
/*    */   private ProjectileItem.PositionFunction positionFunction;
/*    */   private float uncertainty;
/*    */   private float power;
/*    */   private OptionalInt overrideDispenserEvent;
/*    */   
/*    */   public Builder() {
/* 36 */     this.positionFunction = ((pointer, direction) -> DispenserBlock.getOutputLocation(pointer, 0.7D, new Vec3d(0.0D, 0.1D, 0.0D))); this.uncertainty = 6.0F; this.power = 1.1F; this.overrideDispenserEvent = OptionalInt.empty();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Builder positionFunction(ProjectileItem.PositionFunction positionFunction) {
/* 42 */     this.positionFunction = positionFunction;
/* 43 */     return this;
/*    */   }
/*    */   
/*    */   public Builder uncertainty(float uncertainty) {
/* 47 */     this.uncertainty = uncertainty;
/* 48 */     return this;
/*    */   }
/*    */   
/*    */   public Builder power(float power) {
/* 52 */     this.power = power;
/* 53 */     return this;
/*    */   }
/*    */   
/*    */   public Builder overrideDispenseEvent(int overrideDispenseEvent) {
/* 57 */     this.overrideDispenserEvent = OptionalInt.of(overrideDispenseEvent);
/* 58 */     return this;
/*    */   }
/*    */   
/*    */   public ProjectileItem.Settings build() {
/* 62 */     return new ProjectileItem.Settings(this.positionFunction, this.uncertainty, this.power, this.overrideDispenserEvent);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ProjectileItem$Settings$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */