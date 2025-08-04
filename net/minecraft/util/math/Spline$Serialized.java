package net.minecraft.util.math;

import net.minecraft.util.function.ToFloatFunction;

final class Serialized<C, I extends ToFloatFunction<C>> extends Record {
  private final float location;
  
  private final Spline<C, I> value;
  
  private final float derivative;
  
  Serialized(float f, Spline<C, I> spline, float g) {
    this.location = f;
    this.value = spline;
    this.derivative = g;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/util/math/Spline$Serialized;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/util/math/Spline$Serialized;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/util/math/Spline$Serialized<TC;TI;>;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/math/Spline$Serialized;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/util/math/Spline$Serialized;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/util/math/Spline$Serialized<TC;TI;>;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/util/math/Spline$Serialized;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/util/math/Spline$Serialized;
    //   0	8	1	object	Ljava/lang/Object;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	8	0	this	Lnet/minecraft/util/math/Spline$Serialized<TC;TI;>;
  }
  
  public float location() {
    return this.location;
  }
  
  public Spline<C, I> value() {
    return this.value;
  }
  
  public float derivative() {
    return this.derivative;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\Spline$Serialized.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */