/*     */ package net.minecraft.registry;
/*     */ 
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import net.minecraft.registry.entry.RegistryEntryOwner;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class RegistryInfo<T>
/*     */   extends Record
/*     */ {
/*     */   private final RegistryEntryOwner<T> owner;
/*     */   private final RegistryEntryLookup<T> entryLookup;
/*     */   private final Lifecycle elementsLifecycle;
/*     */   
/*     */   public RegistryInfo(RegistryEntryOwner<T> registryEntryOwner, RegistryEntryLookup<T> registryEntryLookup, Lifecycle lifecycle) {
/*     */     this.owner = registryEntryOwner;
/*     */     this.entryLookup = registryEntryLookup;
/*     */     this.elementsLifecycle = lifecycle;
/*     */   }
/*     */   
/*     */   public static <T> RegistryInfo<T> fromWrapper(RegistryWrapper.Impl<T> wrapper) {
/* 119 */     return new RegistryInfo<>(wrapper, wrapper, wrapper.getLifecycle());
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/registry/RegistryOps$RegistryInfo;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/registry/RegistryOps$RegistryInfo;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	7	0	this	Lnet/minecraft/registry/RegistryOps$RegistryInfo<TT;>;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/RegistryOps$RegistryInfo;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/registry/RegistryOps$RegistryInfo;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	7	0	this	Lnet/minecraft/registry/RegistryOps$RegistryInfo<TT;>;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/registry/RegistryOps$RegistryInfo;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/registry/RegistryOps$RegistryInfo;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	8	0	this	Lnet/minecraft/registry/RegistryOps$RegistryInfo<TT;>;
/*     */   }
/*     */   
/*     */   public RegistryEntryOwner<T> owner() {
/*     */     return this.owner;
/*     */   }
/*     */   
/*     */   public RegistryEntryLookup<T> entryLookup() {
/*     */     return this.entryLookup;
/*     */   }
/*     */   
/*     */   public Lifecycle elementsLifecycle() {
/*     */     return this.elementsLifecycle;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryOps$RegistryInfo.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */