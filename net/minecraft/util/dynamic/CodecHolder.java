/*   */ package net.minecraft.util.dynamic;
/*   */ 
/*   */ import com.mojang.serialization.MapCodec;
/*   */ 
/*   */ public final class CodecHolder<A> extends Record {
/*   */   public static <A> CodecHolder<A> of(MapCodec<A> mapCodec) {
/* 7 */     return new CodecHolder<>(mapCodec);
/*   */   }
/*   */   
/*   */   private final MapCodec<A> codec;
/*   */   
/*   */   public CodecHolder(MapCodec<A> mapCodec) {
/*   */     this.codec = mapCodec;
/*   */   }
/*   */   
/*   */   public final String toString() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/dynamic/CodecHolder;)Ljava/lang/String;
/*   */     //   6: areturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/util/dynamic/CodecHolder;
/*   */     // Local variable type table:
/*   */     //   start	length	slot	name	signature
/*   */     //   0	7	0	this	Lnet/minecraft/util/dynamic/CodecHolder<TA;>;
/*   */   }
/*   */   
/*   */   public final int hashCode() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/dynamic/CodecHolder;)I
/*   */     //   6: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/util/dynamic/CodecHolder;
/*   */     // Local variable type table:
/*   */     //   start	length	slot	name	signature
/*   */     //   0	7	0	this	Lnet/minecraft/util/dynamic/CodecHolder<TA;>;
/*   */   }
/*   */   
/*   */   public final boolean equals(Object object) {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: aload_1
/*   */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/dynamic/CodecHolder;Ljava/lang/Object;)Z
/*   */     //   7: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	8	0	this	Lnet/minecraft/util/dynamic/CodecHolder;
/*   */     //   0	8	1	object	Ljava/lang/Object;
/*   */     // Local variable type table:
/*   */     //   start	length	slot	name	signature
/*   */     //   0	8	0	this	Lnet/minecraft/util/dynamic/CodecHolder<TA;>;
/*   */   }
/*   */   
/*   */   public MapCodec<A> codec() {
/*   */     return this.codec;
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\dynamic\CodecHolder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */