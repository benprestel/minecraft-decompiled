/*    */ package net.minecraft.registry;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class WrapperInfoPair<T>
/*    */   extends Record
/*    */ {
/*    */   private final RegistryWrapper.Impl<T> lookup;
/*    */   private final RegistryOps.RegistryInfo<T> opsInfo;
/*    */   
/*    */   WrapperInfoPair(RegistryWrapper.Impl<T> impl, RegistryOps.RegistryInfo<T> registryInfo) {
/*    */     this.lookup = impl;
/*    */     this.opsInfo = registryInfo;
/*    */   }
/*    */   
/*    */   public static <T> WrapperInfoPair<T> of(RegistryWrapper.Impl<T> wrapper) {
/* 89 */     return new WrapperInfoPair<>(new RegistryBuilder.UntaggedDelegatingLookup<>(wrapper, wrapper), RegistryOps.RegistryInfo.fromWrapper(wrapper));
/*    */   }
/*    */   
/*    */   public static <T> WrapperInfoPair<T> of(RegistryBuilder.AnyOwner owner, RegistryWrapper.Impl<T> wrapper) {
/* 93 */     return new WrapperInfoPair<>(new RegistryBuilder.UntaggedDelegatingLookup<>(owner.downcast(), wrapper), new RegistryOps.RegistryInfo<>(owner.downcast(), wrapper, wrapper.getLifecycle()));
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/registry/RegistryBuilder$WrapperInfoPair;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$WrapperInfoPair;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$WrapperInfoPair<TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/RegistryBuilder$WrapperInfoPair;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$WrapperInfoPair;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$WrapperInfoPair<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/registry/RegistryBuilder$WrapperInfoPair;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/registry/RegistryBuilder$WrapperInfoPair;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/registry/RegistryBuilder$WrapperInfoPair<TT;>;
/*    */   }
/*    */   
/*    */   public RegistryWrapper.Impl<T> lookup() {
/*    */     return this.lookup;
/*    */   }
/*    */   
/*    */   public RegistryOps.RegistryInfo<T> opsInfo() {
/*    */     return this.opsInfo;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryBuilder$WrapperInfoPair.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */