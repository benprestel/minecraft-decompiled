package net.minecraft.entity.decoration;

import net.minecraft.util.math.AffineTransformation;

public final class RenderState extends Record {
  final DisplayEntity.AbstractInterpolator<AffineTransformation> transformation;
  
  private final DisplayEntity.BillboardMode billboardConstraints;
  
  private final int brightnessOverride;
  
  final DisplayEntity.FloatLerper shadowRadius;
  
  final DisplayEntity.FloatLerper shadowStrength;
  
  private final int glowColorOverride;
  
  public RenderState(DisplayEntity.AbstractInterpolator<AffineTransformation> abstractInterpolator, DisplayEntity.BillboardMode billboardMode, int i, DisplayEntity.FloatLerper floatLerper, DisplayEntity.FloatLerper floatLerper2, int j) {
    this.transformation = abstractInterpolator;
    this.billboardConstraints = billboardMode;
    this.brightnessOverride = i;
    this.shadowRadius = floatLerper;
    this.shadowStrength = floatLerper2;
    this.glowColorOverride = j;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/DisplayEntity$RenderState;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$RenderState;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/DisplayEntity$RenderState;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$RenderState;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/DisplayEntity$RenderState;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$RenderState;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public DisplayEntity.AbstractInterpolator<AffineTransformation> transformation() {
    return this.transformation;
  }
  
  public DisplayEntity.BillboardMode billboardConstraints() {
    return this.billboardConstraints;
  }
  
  public int brightnessOverride() {
    return this.brightnessOverride;
  }
  
  public DisplayEntity.FloatLerper shadowRadius() {
    return this.shadowRadius;
  }
  
  public DisplayEntity.FloatLerper shadowStrength() {
    return this.shadowStrength;
  }
  
  public int glowColorOverride() {
    return this.glowColorOverride;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\decoration\DisplayEntity$RenderState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */