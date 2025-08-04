/*    */ package net.minecraft.enchantment;
/*    */ 
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ 
/*    */ public final class EnchantmentLevelEntry
/*    */   extends Record
/*    */ {
/*    */   private final RegistryEntry<Enchantment> enchantment;
/*    */   private final int level;
/*    */   
/*    */   public EnchantmentLevelEntry(RegistryEntry<Enchantment> enchantment, int level) {
/*    */     this.enchantment = enchantment;
/*    */     this.level = level;
/*    */   }
/*    */   
/*    */   public int getWeight() {
/* 18 */     return ((Enchantment)enchantment().value()).getWeight();
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/EnchantmentLevelEntry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/EnchantmentLevelEntry;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/EnchantmentLevelEntry;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/EnchantmentLevelEntry;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/EnchantmentLevelEntry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/EnchantmentLevelEntry;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<Enchantment> enchantment() {
/*    */     return this.enchantment;
/*    */   }
/*    */   
/*    */   public int level() {
/*    */     return this.level;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\EnchantmentLevelEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */