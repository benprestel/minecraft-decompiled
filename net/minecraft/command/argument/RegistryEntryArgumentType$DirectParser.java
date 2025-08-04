/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.mojang.brigadier.ImmutableStringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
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
/*     */ public final class DirectParser<T, O>
/*     */   extends Record
/*     */   implements RegistryEntryArgumentType.EntryParser<T, O>
/*     */ {
/*     */   private final O value;
/*     */   
/*     */   public DirectParser(O object) {
/*     */     this.value = object;
/*     */   }
/*     */   
/*     */   public RegistryEntry<T> parse(ImmutableStringReader reader, RegistryWrapper.WrapperLookup registries, DynamicOps<O> ops, Codec<T> codec, RegistryWrapper.Impl<T> registryAccess) throws CommandSyntaxException {
/* 157 */     return RegistryEntry.of(codec.parse((DynamicOps)registries.getOps(ops), this.value)
/* 158 */         .getOrThrow(error -> RegistryEntryArgumentType.FAILED_TO_PARSE_EXCEPTION.createWithContext(immutableStringReader, error)));
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/RegistryEntryArgumentType$DirectParser;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryArgumentType$DirectParser;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryArgumentType$DirectParser<TT;TO;>;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/RegistryEntryArgumentType$DirectParser;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryArgumentType$DirectParser;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	7	0	this	Lnet/minecraft/command/argument/RegistryEntryArgumentType$DirectParser<TT;TO;>;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/RegistryEntryArgumentType$DirectParser;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/command/argument/RegistryEntryArgumentType$DirectParser;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	8	0	this	Lnet/minecraft/command/argument/RegistryEntryArgumentType$DirectParser<TT;TO;>;
/*     */   }
/*     */   
/*     */   public O value() {
/*     */     return this.value;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\RegistryEntryArgumentType$DirectParser.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */