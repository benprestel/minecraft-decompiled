package net.minecraft.entity.vehicle;

final class InterpolatedStep extends Record {
  final float partialTicksInStep;
  
  final ExperimentalMinecartController.Step currentStep;
  
  final ExperimentalMinecartController.Step previousStep;
  
  InterpolatedStep(float f, ExperimentalMinecartController.Step step, ExperimentalMinecartController.Step step2) {
    this.partialTicksInStep = f;
    this.currentStep = step;
    this.previousStep = step2;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$InterpolatedStep;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$InterpolatedStep;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$InterpolatedStep;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$InterpolatedStep;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$InterpolatedStep;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$InterpolatedStep;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public float partialTicksInStep() {
    return this.partialTicksInStep;
  }
  
  public ExperimentalMinecartController.Step currentStep() {
    return this.currentStep;
  }
  
  public ExperimentalMinecartController.Step previousStep() {
    return this.previousStep;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\ExperimentalMinecartController$InterpolatedStep.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */