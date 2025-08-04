/*   */ package net.minecraft.world.storage;
/*   */ 
/*   */ import net.minecraft.registry.RegistryKey;
/*   */ import net.minecraft.world.World;
/*   */ 
/*   */ public final class StorageKey extends Record {
/*   */   public StorageKey withSuffix(String suffix) {
/* 8 */     return new StorageKey(this.level, this.dimension, this.type + this.type);
/*   */   }
/*   */   
/*   */   private final String level;
/*   */   private final RegistryKey<World> dimension;
/*   */   private final String type;
/*   */   
/*   */   public StorageKey(String string, RegistryKey<World> registryKey, String string2) {
/*   */     this.level = string;
/*   */     this.dimension = registryKey;
/*   */     this.type = string2;
/*   */   }
/*   */   
/*   */   public final String toString() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/storage/StorageKey;)Ljava/lang/String;
/*   */     //   6: areturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/world/storage/StorageKey;
/*   */   }
/*   */   
/*   */   public final int hashCode() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/storage/StorageKey;)I
/*   */     //   6: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/world/storage/StorageKey;
/*   */   }
/*   */   
/*   */   public final boolean equals(Object object) {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: aload_1
/*   */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/storage/StorageKey;Ljava/lang/Object;)Z
/*   */     //   7: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	8	0	this	Lnet/minecraft/world/storage/StorageKey;
/*   */     //   0	8	1	object	Ljava/lang/Object;
/*   */   }
/*   */   
/*   */   public String level() {
/*   */     return this.level;
/*   */   }
/*   */   
/*   */   public RegistryKey<World> dimension() {
/*   */     return this.dimension;
/*   */   }
/*   */   
/*   */   public String type() {
/*   */     return this.type;
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\storage\StorageKey.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */