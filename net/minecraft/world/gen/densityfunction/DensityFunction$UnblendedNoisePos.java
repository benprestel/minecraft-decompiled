package net.minecraft.world.gen.densityfunction;

public final class UnblendedNoisePos extends Record implements DensityFunction.NoisePos {
  private final int blockX;
  
  private final int blockY;
  
  private final int blockZ;
  
  public UnblendedNoisePos(int i, int j, int k) {
    this.blockX = i;
    this.blockY = j;
    this.blockZ = k;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunction$UnblendedNoisePos;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunction$UnblendedNoisePos;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunction$UnblendedNoisePos;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunction$UnblendedNoisePos;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunction$UnblendedNoisePos;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunction$UnblendedNoisePos;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public int blockX() {
    return this.blockX;
  }
  
  public int blockY() {
    return this.blockY;
  }
  
  public int blockZ() {
    return this.blockZ;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\densityfunction\DensityFunction$UnblendedNoisePos.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */