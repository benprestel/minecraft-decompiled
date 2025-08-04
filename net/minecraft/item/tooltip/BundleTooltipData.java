package net.minecraft.item.tooltip;

import net.minecraft.component.type.BundleContentsComponent;

public final class BundleTooltipData extends Record implements TooltipData {
  private final BundleContentsComponent contents;
  
  public BundleTooltipData(BundleContentsComponent bundleContentsComponent) {
    this.contents = bundleContentsComponent;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/item/tooltip/BundleTooltipData;)Ljava/lang/String;
    //   6: areturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/item/tooltip/BundleTooltipData;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/tooltip/BundleTooltipData;)I
    //   6: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/item/tooltip/BundleTooltipData;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/item/tooltip/BundleTooltipData;Ljava/lang/Object;)Z
    //   7: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/item/tooltip/BundleTooltipData;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public BundleContentsComponent contents() {
    return this.contents;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\tooltip\BundleTooltipData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */