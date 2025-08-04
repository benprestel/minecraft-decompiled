/*    */ package net.minecraft.predicate.item;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.component.type.ItemEnchantmentsComponent;
/*    */ import net.minecraft.enchantment.Enchantment;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ 
/*    */ public final class EnchantmentPredicate extends Record {
/*    */   static {
/* 17 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)RegistryCodecs.entryList(RegistryKeys.ENCHANTMENT).optionalFieldOf("enchantments").forGetter(EnchantmentPredicate::enchantments), (App)NumberRange.IntRange.CODEC.optionalFieldOf("levels", NumberRange.IntRange.ANY).forGetter(EnchantmentPredicate::levels)).apply((Applicative)instance, EnchantmentPredicate::new));
/*    */   }
/*    */   
/*    */   private final Optional<RegistryEntryList<Enchantment>> enchantments;
/*    */   private final NumberRange.IntRange levels;
/*    */   public static final Codec<EnchantmentPredicate> CODEC;
/*    */   
/*    */   public EnchantmentPredicate(RegistryEntry<Enchantment> enchantment, NumberRange.IntRange levels) {
/* 25 */     this((Optional)Optional.of(RegistryEntryList.of(new RegistryEntry[] { enchantment }, )), levels);
/*    */   }
/*    */   
/*    */   public EnchantmentPredicate(RegistryEntryList<Enchantment> enchantments, NumberRange.IntRange levels) {
/* 29 */     this(Optional.of(enchantments), levels);
/*    */   }
/*    */   
/*    */   public boolean test(ItemEnchantmentsComponent enchantmentsComponent) {
/* 33 */     if (this.enchantments.isPresent()) {
/* 34 */       for (RegistryEntry<Enchantment> registryEntry : this.enchantments.get()) {
/* 35 */         if (testLevel(enchantmentsComponent, registryEntry)) {
/* 36 */           return true;
/*    */         }
/*    */       } 
/*    */       
/* 40 */       return false;
/* 41 */     }  if (this.levels != NumberRange.IntRange.ANY) {
/* 42 */       for (Object2IntMap.Entry<RegistryEntry<Enchantment>> entry : (Iterable<Object2IntMap.Entry<RegistryEntry<Enchantment>>>)enchantmentsComponent.getEnchantmentEntries()) {
/* 43 */         if (this.levels.test(entry.getIntValue())) {
/* 44 */           return true;
/*    */         }
/*    */       } 
/*    */       
/* 48 */       return false;
/*    */     } 
/* 50 */     return !enchantmentsComponent.isEmpty();
/*    */   }
/*    */ 
/*    */   
/*    */   private boolean testLevel(ItemEnchantmentsComponent enchantmentsComponent, RegistryEntry<Enchantment> enchantment) {
/* 55 */     int i = enchantmentsComponent.getLevel(enchantment);
/* 56 */     if (i == 0) {
/* 57 */       return false;
/*    */     }
/* 59 */     return (this.levels == NumberRange.IntRange.ANY) ? true : this.levels.test(i);
/*    */   }
/*    */   
/*    */   public EnchantmentPredicate(Optional<RegistryEntryList<Enchantment>> optional, NumberRange.IntRange intRange) {
/*    */     this.enchantments = optional;
/*    */     this.levels = intRange;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/item/EnchantmentPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/EnchantmentPredicate;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/item/EnchantmentPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/EnchantmentPredicate;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/item/EnchantmentPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/item/EnchantmentPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Optional<RegistryEntryList<Enchantment>> enchantments() {
/*    */     return this.enchantments;
/*    */   }
/*    */   
/*    */   public NumberRange.IntRange levels() {
/*    */     return this.levels;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\item\EnchantmentPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */