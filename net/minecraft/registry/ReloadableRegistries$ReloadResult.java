package net.minecraft.registry;

public final class ReloadResult extends Record {
  private final CombinedDynamicRegistries<ServerDynamicRegistryType> layers;
  
  private final RegistryWrapper.WrapperLookup lookupWithUpdatedTags;
  
  public ReloadResult(CombinedDynamicRegistries<ServerDynamicRegistryType> combinedDynamicRegistries, RegistryWrapper.WrapperLookup wrapperLookup) {
    this.layers = combinedDynamicRegistries;
    this.lookupWithUpdatedTags = wrapperLookup;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/registry/ReloadableRegistries$ReloadResult;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/registry/ReloadableRegistries$ReloadResult;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/ReloadableRegistries$ReloadResult;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/registry/ReloadableRegistries$ReloadResult;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/registry/ReloadableRegistries$ReloadResult;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/registry/ReloadableRegistries$ReloadResult;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public CombinedDynamicRegistries<ServerDynamicRegistryType> layers() {
    return this.layers;
  }
  
  public RegistryWrapper.WrapperLookup lookupWithUpdatedTags() {
    return this.lookupWithUpdatedTags;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\ReloadableRegistries$ReloadResult.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */