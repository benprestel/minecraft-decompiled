package net.minecraft.world.gen.chunk;

public final class BlendResult extends Record {
  private final double alpha;
  
  private final double blendingOffset;
  
  public BlendResult(double d, double e) {
    this.alpha = d;
    this.blendingOffset = e;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/chunk/Blender$BlendResult;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/gen/chunk/Blender$BlendResult;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/chunk/Blender$BlendResult;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/gen/chunk/Blender$BlendResult;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/chunk/Blender$BlendResult;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/world/gen/chunk/Blender$BlendResult;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public double alpha() {
    return this.alpha;
  }
  
  public double blendingOffset() {
    return this.blendingOffset;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\Blender$BlendResult.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */