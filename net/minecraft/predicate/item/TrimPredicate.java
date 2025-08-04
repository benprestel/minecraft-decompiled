/*    */ package net.minecraft.predicate.item;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.item.equipment.trim.ArmorTrim;
/*    */ import net.minecraft.item.equipment.trim.ArmorTrimMaterial;
/*    */ import net.minecraft.item.equipment.trim.ArmorTrimPattern;
/*    */ import net.minecraft.predicate.component.ComponentSubPredicate;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ 
/*    */ public final class TrimPredicate extends Record implements ComponentSubPredicate<ArmorTrim> {
/*    */   static {
/* 19 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)RegistryCodecs.entryList(RegistryKeys.TRIM_MATERIAL).optionalFieldOf("material").forGetter(TrimPredicate::material), (App)RegistryCodecs.entryList(RegistryKeys.TRIM_PATTERN).optionalFieldOf("pattern").forGetter(TrimPredicate::pattern)).apply((Applicative)instance, TrimPredicate::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final Optional<RegistryEntryList<ArmorTrimMaterial>> material;
/*    */   private final Optional<RegistryEntryList<ArmorTrimPattern>> pattern;
/*    */   public static final Codec<TrimPredicate> CODEC;
/*    */   
/*    */   public ComponentType<ArmorTrim> getComponentType() {
/* 28 */     return DataComponentTypes.TRIM;
/*    */   }
/*    */   
/*    */   public boolean test(ArmorTrim armorTrim) {
/* 32 */     if (this.material.isPresent() && !((RegistryEntryList)this.material.get()).contains(armorTrim.material()))
/* 33 */       return false; 
/* 34 */     return !(this.pattern.isPresent() && !((RegistryEntryList)this.pattern.get()).contains(armorTrim.pattern()));
/*    */   }
/*    */   
/*    */   public TrimPredicate(Optional<RegistryEntryList<ArmorTrimMaterial>> optional, Optional<RegistryEntryList<ArmorTrimPattern>> optional2) {
/*    */     this.material = optional;
/*    */     this.pattern = optional2;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/item/TrimPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/TrimPredicate;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/item/TrimPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/TrimPredicate;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/item/TrimPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/item/TrimPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Optional<RegistryEntryList<ArmorTrimMaterial>> material() {
/*    */     return this.material;
/*    */   }
/*    */   
/*    */   public Optional<RegistryEntryList<ArmorTrimPattern>> pattern() {
/*    */     return this.pattern;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\item\TrimPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */