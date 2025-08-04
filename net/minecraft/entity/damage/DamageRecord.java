package net.minecraft.entity.damage;

import org.jetbrains.annotations.Nullable;

public final class DamageRecord extends Record {
  private final DamageSource damageSource;
  
  private final float damage;
  
  @Nullable
  private final FallLocation fallLocation;
  
  private final float fallDistance;
  
  public DamageRecord(DamageSource damageSource, float f, @Nullable FallLocation fallLocation, float g) {
    this.damageSource = damageSource;
    this.damage = f;
    this.fallLocation = fallLocation;
    this.fallDistance = g;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/entity/damage/DamageRecord;)Ljava/lang/String;
    //   6: areturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/entity/damage/DamageRecord;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/damage/DamageRecord;)I
    //   6: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/entity/damage/DamageRecord;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/entity/damage/DamageRecord;Ljava/lang/Object;)Z
    //   7: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/entity/damage/DamageRecord;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public DamageSource damageSource() {
    return this.damageSource;
  }
  
  public float damage() {
    return this.damage;
  }
  
  @Nullable
  public FallLocation fallLocation() {
    return this.fallLocation;
  }
  
  public float fallDistance() {
    return this.fallDistance;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\damage\DamageRecord.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */