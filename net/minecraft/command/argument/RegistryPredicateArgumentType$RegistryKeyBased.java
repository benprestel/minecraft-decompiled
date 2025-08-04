/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.tag.TagKey;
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
/*    */ final class RegistryKeyBased<T>
/*    */   extends Record
/*    */   implements RegistryPredicateArgumentType.RegistryPredicate<T>
/*    */ {
/*    */   private final RegistryKey<T> key;
/*    */   
/*    */   RegistryKeyBased(RegistryKey<T> registryKey) {
/*    */     this.key = registryKey;
/*    */   }
/*    */   
/*    */   public Either<RegistryKey<T>, TagKey<T>> getKey() {
/* 79 */     return Either.left(this.key);
/*    */   }
/*    */ 
/*    */   
/*    */   public <E> Optional<RegistryPredicateArgumentType.RegistryPredicate<E>> tryCast(RegistryKey<? extends Registry<E>> registryRef) {
/* 84 */     return this.key.tryCast(registryRef).map(RegistryKeyBased::new);
/*    */   }
/*    */   
/*    */   public boolean test(RegistryEntry<T> registryEntry) {
/* 88 */     return registryEntry.matchesKey(this.key);
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 93 */     return this.key.getValue().toString();
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/RegistryPredicateArgumentType$RegistryKeyBased;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/command/argument/RegistryPredicateArgumentType$RegistryKeyBased;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/command/argument/RegistryPredicateArgumentType$RegistryKeyBased<TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/RegistryPredicateArgumentType$RegistryKeyBased;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/command/argument/RegistryPredicateArgumentType$RegistryKeyBased;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/command/argument/RegistryPredicateArgumentType$RegistryKeyBased<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/RegistryPredicateArgumentType$RegistryKeyBased;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/command/argument/RegistryPredicateArgumentType$RegistryKeyBased;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/command/argument/RegistryPredicateArgumentType$RegistryKeyBased<TT;>;
/*    */   }
/*    */   
/*    */   public RegistryKey<T> key() {
/*    */     return this.key;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\RegistryPredicateArgumentType$RegistryKeyBased.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */