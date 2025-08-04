package net.minecraft.entity;

import java.util.Comparator;

public final class UnwrappedSelector<C, T> extends Record {
  private final T entry;
  
  final int priority;
  
  final VariantSelectorProvider.SelectorCondition<C> condition;
  
  public static final Comparator<UnwrappedSelector<?, ?>> PRIORITY_COMPARATOR = Comparator.<UnwrappedSelector<?, ?>>comparingInt(UnwrappedSelector::priority).reversed();
  
  public UnwrappedSelector(T object, int i, VariantSelectorProvider.SelectorCondition<C> selectorCondition) {
    this.entry = object;
    this.priority = i;
    this.condition = selectorCondition;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/entity/VariantSelectorProvider$UnwrappedSelector;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/entity/VariantSelectorProvider$UnwrappedSelector;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/entity/VariantSelectorProvider$UnwrappedSelector<TC;TT;>;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/VariantSelectorProvider$UnwrappedSelector;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/entity/VariantSelectorProvider$UnwrappedSelector;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/entity/VariantSelectorProvider$UnwrappedSelector<TC;TT;>;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/entity/VariantSelectorProvider$UnwrappedSelector;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/entity/VariantSelectorProvider$UnwrappedSelector;
    //   0	8	1	object	Ljava/lang/Object;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	8	0	this	Lnet/minecraft/entity/VariantSelectorProvider$UnwrappedSelector<TC;TT;>;
  }
  
  public T entry() {
    return this.entry;
  }
  
  public int priority() {
    return this.priority;
  }
  
  public VariantSelectorProvider.SelectorCondition<C> condition() {
    return this.condition;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\VariantSelectorProvider$UnwrappedSelector.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */