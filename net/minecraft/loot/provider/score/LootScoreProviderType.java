package net.minecraft.loot.provider.score;

import com.mojang.serialization.MapCodec;

public final class LootScoreProviderType extends Record {
  private final MapCodec<? extends LootScoreProvider> codec;
  
  public LootScoreProviderType(MapCodec<? extends LootScoreProvider> mapCodec) {
    this.codec = mapCodec;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/loot/provider/score/LootScoreProviderType;)Ljava/lang/String;
    //   6: areturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/loot/provider/score/LootScoreProviderType;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/provider/score/LootScoreProviderType;)I
    //   6: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/loot/provider/score/LootScoreProviderType;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/loot/provider/score/LootScoreProviderType;Ljava/lang/Object;)Z
    //   7: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/loot/provider/score/LootScoreProviderType;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public MapCodec<? extends LootScoreProvider> codec() {
    return this.codec;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\provider\score\LootScoreProviderType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */