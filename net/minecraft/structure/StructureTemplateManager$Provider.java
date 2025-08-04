package net.minecraft.structure;

import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.minecraft.util.Identifier;

final class Provider extends Record {
  private final Function<Identifier, Optional<StructureTemplate>> loader;
  
  private final Supplier<Stream<Identifier>> lister;
  
  Provider(Function<Identifier, Optional<StructureTemplate>> function, Supplier<Stream<Identifier>> supplier) {
    this.loader = function;
    this.lister = supplier;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/structure/StructureTemplateManager$Provider;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/structure/StructureTemplateManager$Provider;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/structure/StructureTemplateManager$Provider;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/structure/StructureTemplateManager$Provider;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/structure/StructureTemplateManager$Provider;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/structure/StructureTemplateManager$Provider;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public Function<Identifier, Optional<StructureTemplate>> loader() {
    return this.loader;
  }
  
  public Supplier<Stream<Identifier>> lister() {
    return this.lister;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StructureTemplateManager$Provider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */