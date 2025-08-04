/*    */ package net.minecraft.predicate.item;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.component.ComponentType;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.PotionContentsComponent;
/*    */ import net.minecraft.potion.Potion;
/*    */ import net.minecraft.predicate.component.ComponentPredicate;
/*    */ import net.minecraft.predicate.component.ComponentSubPredicate;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ 
/*    */ public final class PotionContentsPredicate
/*    */   extends Record implements ComponentSubPredicate<PotionContentsComponent> {
/*    */   private final RegistryEntryList<Potion> potions;
/*    */   
/*    */   public ComponentType<PotionContentsComponent> getComponentType() {
/* 22 */     return DataComponentTypes.POTION_CONTENTS;
/*    */   } public static final Codec<PotionContentsPredicate> CODEC = RegistryCodecs.entryList(RegistryKeys.POTION).xmap(PotionContentsPredicate::new, PotionContentsPredicate::potions); public PotionContentsPredicate(RegistryEntryList<Potion> registryEntryList) {
/*    */     this.potions = registryEntryList;
/*    */   } public boolean test(PotionContentsComponent potionContentsComponent) {
/* 26 */     Optional<RegistryEntry<Potion>> optional = potionContentsComponent.potion();
/* 27 */     return !(optional.isEmpty() || !this.potions.contains(optional.get()));
/*    */   }
/*    */   
/*    */   public static ComponentPredicate potionContents(RegistryEntryList<Potion> potions) {
/* 31 */     return (ComponentPredicate)new PotionContentsPredicate(potions);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/item/PotionContentsPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/PotionContentsPredicate;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/item/PotionContentsPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/PotionContentsPredicate;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/item/PotionContentsPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/item/PotionContentsPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntryList<Potion> potions() {
/*    */     return this.potions;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\item\PotionContentsPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */