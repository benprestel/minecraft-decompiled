/*    */ package net.minecraft.enchantment;
/*    */ 
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.entity.EquipmentSlot;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class EnchantmentEffectContext extends Record {
/*    */   public EnchantmentEffectContext(ItemStack stack, EquipmentSlot slot, LivingEntity owner) {
/* 12 */     this(stack, slot, owner, item -> livingEntity.sendEquipmentBreakStatus(item, equipmentSlot));
/*    */   }
/*    */   
/*    */   private final ItemStack stack;
/*    */   @Nullable
/*    */   private final EquipmentSlot slot;
/*    */   @Nullable
/*    */   private final LivingEntity owner;
/*    */   private final Consumer<Item> breakCallback;
/*    */   
/*    */   public EnchantmentEffectContext(ItemStack itemStack, @Nullable EquipmentSlot equipmentSlot, @Nullable LivingEntity livingEntity, Consumer<Item> consumer) {
/*    */     this.stack = itemStack;
/*    */     this.slot = equipmentSlot;
/*    */     this.owner = livingEntity;
/*    */     this.breakCallback = consumer;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/EnchantmentEffectContext;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/EnchantmentEffectContext;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/EnchantmentEffectContext;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/EnchantmentEffectContext;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/EnchantmentEffectContext;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/EnchantmentEffectContext;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public ItemStack stack() {
/*    */     return this.stack;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public EquipmentSlot slot() {
/*    */     return this.slot;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public LivingEntity owner() {
/*    */     return this.owner;
/*    */   }
/*    */   
/*    */   public Consumer<Item> breakCallback() {
/*    */     return this.breakCallback;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\EnchantmentEffectContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */