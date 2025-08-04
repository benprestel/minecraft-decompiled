/*   */ package net.minecraft.util.packrat;public final class Symbol<T> extends Record {
/*   */   private final String name;
/*   */   
/*   */   public String toString() {
/* 5 */     return "<" + this.name + ">";
/*   */   } public Symbol(String string) {
/*   */     this.name = string;
/*   */   } public static <T> Symbol<T> of(String name) {
/* 9 */     return new Symbol<>(name);
/*   */   }
/*   */   
/*   */   public final int hashCode() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/packrat/Symbol;)I
/*   */     //   6: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/util/packrat/Symbol;
/*   */     // Local variable type table:
/*   */     //   start	length	slot	name	signature
/*   */     //   0	7	0	this	Lnet/minecraft/util/packrat/Symbol<TT;>;
/*   */   }
/*   */   
/*   */   public final boolean equals(Object object) {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: aload_1
/*   */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/packrat/Symbol;Ljava/lang/Object;)Z
/*   */     //   7: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	8	0	this	Lnet/minecraft/util/packrat/Symbol;
/*   */     //   0	8	1	object	Ljava/lang/Object;
/*   */     // Local variable type table:
/*   */     //   start	length	slot	name	signature
/*   */     //   0	8	0	this	Lnet/minecraft/util/packrat/Symbol<TT;>;
/*   */   }
/*   */   
/*   */   public String name() {
/*   */     return this.name;
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\Symbol.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */