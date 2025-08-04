package net.minecraft.entity;

import net.minecraft.sound.SoundEvent;

public final class FallSounds extends Record {
  private final SoundEvent small;
  
  private final SoundEvent big;
  
  public FallSounds(SoundEvent soundEvent, SoundEvent soundEvent2) {
    this.small = soundEvent;
    this.big = soundEvent2;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/entity/LivingEntity$FallSounds;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/entity/LivingEntity$FallSounds;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/LivingEntity$FallSounds;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/entity/LivingEntity$FallSounds;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/entity/LivingEntity$FallSounds;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/entity/LivingEntity$FallSounds;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public SoundEvent small() {
    return this.small;
  }
  
  public SoundEvent big() {
    return this.big;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\LivingEntity$FallSounds.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */