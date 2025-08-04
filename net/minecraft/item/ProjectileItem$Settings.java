/*    */ package net.minecraft.item;
/*    */ public final class Settings extends Record {
/*    */   private final ProjectileItem.PositionFunction positionFunction;
/*    */   private final float uncertainty;
/*    */   private final float power;
/*    */   private final OptionalInt overrideDispenseEvent;
/*    */   public static final Settings DEFAULT = builder().build();
/*    */   
/*    */   public Settings(ProjectileItem.PositionFunction positionFunction, float f, float g, OptionalInt optionalInt) {
/*    */     this.positionFunction = positionFunction;
/*    */     this.uncertainty = f;
/*    */     this.power = g;
/*    */     this.overrideDispenseEvent = optionalInt;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/item/ProjectileItem$Settings;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/ProjectileItem$Settings;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/ProjectileItem$Settings;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/ProjectileItem$Settings;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/item/ProjectileItem$Settings;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/item/ProjectileItem$Settings;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public ProjectileItem.PositionFunction positionFunction() {
/*    */     return this.positionFunction;
/*    */   }
/*    */   
/* 32 */   public static Builder builder() { return new Builder(); }
/*    */   public float uncertainty() { return this.uncertainty; } public float power() { return this.power; } public OptionalInt overrideDispenseEvent() { return this.overrideDispenseEvent; } public static class Builder
/*    */   {
/*    */     private ProjectileItem.PositionFunction positionFunction; public Builder() {
/* 36 */       this.positionFunction = ((pointer, direction) -> DispenserBlock.getOutputLocation(pointer, 0.7D, new Vec3d(0.0D, 0.1D, 0.0D))); this.uncertainty = 6.0F; this.power = 1.1F; this.overrideDispenserEvent = OptionalInt.empty();
/*    */     }
/*    */     private float uncertainty; private float power;
/*    */     private OptionalInt overrideDispenserEvent;
/*    */     
/*    */     public Builder positionFunction(ProjectileItem.PositionFunction positionFunction) {
/* 42 */       this.positionFunction = positionFunction;
/* 43 */       return this;
/*    */     }
/*    */     
/*    */     public Builder uncertainty(float uncertainty) {
/* 47 */       this.uncertainty = uncertainty;
/* 48 */       return this;
/*    */     }
/*    */     
/*    */     public Builder power(float power) {
/* 52 */       this.power = power;
/* 53 */       return this;
/*    */     }
/*    */     
/*    */     public Builder overrideDispenseEvent(int overrideDispenseEvent) {
/* 57 */       this.overrideDispenserEvent = OptionalInt.of(overrideDispenseEvent);
/* 58 */       return this;
/*    */     }
/*    */     
/*    */     public ProjectileItem.Settings build() {
/* 62 */       return new ProjectileItem.Settings(this.positionFunction, this.uncertainty, this.power, this.overrideDispenserEvent);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ProjectileItem$Settings.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */