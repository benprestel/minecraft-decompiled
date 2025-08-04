/*    */ package net.minecraft.item;
/*    */ 
/*    */ import java.util.OptionalInt;
/*    */ import net.minecraft.block.DispenserBlock;
/*    */ import net.minecraft.entity.projectile.ProjectileEntity;
/*    */ import net.minecraft.util.math.BlockPointer;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public interface ProjectileItem {
/*    */   ProjectileEntity createEntity(World paramWorld, Position paramPosition, ItemStack paramItemStack, Direction paramDirection);
/*    */   
/*    */   default Settings getProjectileSettings() {
/* 16 */     return Settings.DEFAULT;
/*    */   }
/*    */   
/*    */   default void initializeProjectile(ProjectileEntity entity, double x, double y, double z, float power, float uncertainty) {
/* 20 */     entity.setVelocity(x, y, z, power, uncertainty);
/*    */   }
/*    */   public static final class Settings extends Record { private final ProjectileItem.PositionFunction positionFunction; private final float uncertainty; private final float power; private final OptionalInt overrideDispenseEvent;
/*    */     public static final Settings DEFAULT = builder().build();
/*    */     
/*    */     public Settings(ProjectileItem.PositionFunction positionFunction, float f, float g, OptionalInt optionalInt) {
/*    */       this.positionFunction = positionFunction;
/*    */       this.uncertainty = f;
/*    */       this.power = g;
/*    */       this.overrideDispenseEvent = optionalInt;
/*    */     }
/*    */     
/* 32 */     public static Builder builder() { return new Builder(); }
/*    */     public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/item/ProjectileItem$Settings;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/item/ProjectileItem$Settings; }
/*    */     public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/ProjectileItem$Settings;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/item/ProjectileItem$Settings; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/item/ProjectileItem$Settings;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/item/ProjectileItem$Settings;
/*    */       //   0	8	1	object	Ljava/lang/Object; } public ProjectileItem.PositionFunction positionFunction() { return this.positionFunction; } public float uncertainty() { return this.uncertainty; } public float power() { return this.power; } public OptionalInt overrideDispenseEvent() { return this.overrideDispenseEvent; } public static class Builder
/*    */     {
/* 36 */       private ProjectileItem.PositionFunction positionFunction; public Builder() { this.positionFunction = ((pointer, direction) -> DispenserBlock.getOutputLocation(pointer, 0.7D, new Vec3d(0.0D, 0.1D, 0.0D))); this.uncertainty = 6.0F; this.power = 1.1F; this.overrideDispenserEvent = OptionalInt.empty(); }
/*    */       
/*    */       private float uncertainty; private float power;
/*    */       private OptionalInt overrideDispenserEvent;
/*    */       
/*    */       public Builder positionFunction(ProjectileItem.PositionFunction positionFunction) {
/* 42 */         this.positionFunction = positionFunction;
/* 43 */         return this;
/*    */       }
/*    */       
/*    */       public Builder uncertainty(float uncertainty) {
/* 47 */         this.uncertainty = uncertainty;
/* 48 */         return this;
/*    */       }
/*    */       
/*    */       public Builder power(float power) {
/* 52 */         this.power = power;
/* 53 */         return this;
/*    */       }
/*    */       
/*    */       public Builder overrideDispenseEvent(int overrideDispenseEvent) {
/* 57 */         this.overrideDispenserEvent = OptionalInt.of(overrideDispenseEvent);
/* 58 */         return this;
/*    */       }
/*    */       
/*    */       public ProjectileItem.Settings build() {
/* 62 */         return new ProjectileItem.Settings(this.positionFunction, this.uncertainty, this.power, this.overrideDispenserEvent); } } } @FunctionalInterface public static interface PositionFunction { Position getDispensePosition(BlockPointer param1BlockPointer, Direction param1Direction); } public static class Builder { private ProjectileItem.PositionFunction positionFunction; private float uncertainty; private float power; private OptionalInt overrideDispenserEvent; public ProjectileItem.Settings build() { return new ProjectileItem.Settings(this.positionFunction, this.uncertainty, this.power, this.overrideDispenserEvent); }
/*    */ 
/*    */     
/*    */     public Builder() {
/*    */       this.positionFunction = ((pointer, direction) -> DispenserBlock.getOutputLocation(pointer, 0.7D, new Vec3d(0.0D, 0.1D, 0.0D)));
/*    */       this.uncertainty = 6.0F;
/*    */       this.power = 1.1F;
/*    */       this.overrideDispenserEvent = OptionalInt.empty();
/*    */     }
/*    */     
/*    */     public Builder positionFunction(ProjectileItem.PositionFunction positionFunction) {
/*    */       this.positionFunction = positionFunction;
/*    */       return this;
/*    */     }
/*    */     
/*    */     public Builder uncertainty(float uncertainty) {
/*    */       this.uncertainty = uncertainty;
/*    */       return this;
/*    */     }
/*    */     
/*    */     public Builder power(float power) {
/*    */       this.power = power;
/*    */       return this;
/*    */     }
/*    */     
/*    */     public Builder overrideDispenseEvent(int overrideDispenseEvent) {
/*    */       this.overrideDispenserEvent = OptionalInt.of(overrideDispenseEvent);
/*    */       return this;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ProjectileItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */