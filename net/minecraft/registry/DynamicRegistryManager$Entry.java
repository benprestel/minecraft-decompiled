/*    */ package net.minecraft.registry;
/*    */ 
/*    */ import java.util.Map;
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
/*    */ public final class Entry<T>
/*    */   extends Record
/*    */ {
/*    */   final RegistryKey<? extends Registry<T>> key;
/*    */   private final Registry<T> value;
/*    */   
/*    */   public Entry(RegistryKey<? extends Registry<T>> registryKey, Registry<T> registry) {
/*    */     this.key = registryKey;
/*    */     this.value = registry;
/*    */   }
/*    */   
/*    */   private static <T, R extends Registry<? extends T>> Entry<T> of(Map.Entry<? extends RegistryKey<? extends Registry<?>>, R> entry) {
/* 73 */     return of(entry.getKey(), (Registry)entry.getValue());
/*    */   }
/*    */   
/*    */   private static <T> Entry<T> of(RegistryKey<? extends Registry<?>> key, Registry<?> value) {
/* 77 */     return new Entry<>((RegistryKey)key, (Registry)value);
/*    */   }
/*    */   
/*    */   private Entry<T> freeze() {
/* 81 */     return new Entry(this.key, this.value.freeze());
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/registry/DynamicRegistryManager$Entry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/registry/DynamicRegistryManager$Entry;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/registry/DynamicRegistryManager$Entry<TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/DynamicRegistryManager$Entry;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/registry/DynamicRegistryManager$Entry;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/registry/DynamicRegistryManager$Entry<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/registry/DynamicRegistryManager$Entry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/registry/DynamicRegistryManager$Entry;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/registry/DynamicRegistryManager$Entry<TT;>;
/*    */   }
/*    */   
/*    */   public RegistryKey<? extends Registry<T>> key() {
/*    */     return this.key;
/*    */   }
/*    */   
/*    */   public Registry<T> value() {
/*    */     return this.value;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\DynamicRegistryManager$Entry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */