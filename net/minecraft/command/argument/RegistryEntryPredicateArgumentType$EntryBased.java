/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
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
/*     */ final class EntryBased<T>
/*     */   extends Record
/*     */   implements RegistryEntryPredicateArgumentType.EntryPredicate<T>
/*     */ {
/*     */   private final RegistryEntry.Reference<T> value;
/*     */   
/*     */   EntryBased(RegistryEntry.Reference<T> reference) {
/*     */     this.value = reference;
/*     */   }
/*     */   
/*     */   public Either<RegistryEntry.Reference<T>, RegistryEntryList.Named<T>> getEntry() {
/* 107 */     return Either.left(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public <E> Optional<RegistryEntryPredicateArgumentType.EntryPredicate<E>> tryCast(RegistryKey<? extends Registry<E>> registryRef) {
/* 112 */     return this.value.registryKey().isOf(registryRef) ? Optional.<RegistryEntryPredicateArgumentType.EntryPredicate<E>>of(this) : Optional.<RegistryEntryPredicateArgumentType.EntryPredicate<E>>empty();
/*     */   }
/*     */   
/*     */   public boolean test(RegistryEntry<T> registryEntry) {
/* 116 */     return registryEntry.equals(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 121 */     return this.value.registryKey().getValue().toString();
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$EntryBased;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$EntryBased;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$EntryBased<TT;>;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$EntryBased;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$EntryBased;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$EntryBased<TT;>;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$EntryBased;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$EntryBased;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	8	0	this	Lnet/minecraft/command/argument/RegistryEntryPredicateArgumentType$EntryBased<TT;>;
/*     */   }
/*     */   
/*     */   public RegistryEntry.Reference<T> value() {
/*     */     return this.value;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\RegistryEntryPredicateArgumentType$EntryBased.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */