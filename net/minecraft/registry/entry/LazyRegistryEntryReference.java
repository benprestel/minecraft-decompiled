/*    */ package net.minecraft.registry.entry;
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ 
/*    */ public final class LazyRegistryEntryReference<T> extends Record {
/*    */   public LazyRegistryEntryReference(RegistryEntry<T> entry) {
/* 17 */     this(Either.left(entry));
/*    */   }
/*    */   private final Either<RegistryEntry<T>, RegistryKey<T>> contents;
/*    */   public LazyRegistryEntryReference(RegistryKey<T> key) {
/* 21 */     this(Either.right(key));
/*    */   }
/*    */   
/*    */   public static <T> Codec<LazyRegistryEntryReference<T>> createCodec(RegistryKey<Registry<T>> registryRef, Codec<RegistryEntry<T>> entryCodec) {
/* 25 */     return Codec.either(entryCodec, 
/*    */         
/* 27 */         RegistryKey.createCodec(registryRef).comapFlatMap(registryKey -> DataResult.error(()), Function.identity()))
/*    */       
/* 29 */       .xmap(LazyRegistryEntryReference::new, LazyRegistryEntryReference::contents);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static <T> PacketCodec<RegistryByteBuf, LazyRegistryEntryReference<T>> createPacketCodec(RegistryKey<Registry<T>> registryRef, PacketCodec<RegistryByteBuf, RegistryEntry<T>> entryPacketCodec) {
/* 35 */     return PacketCodec.tuple(
/* 36 */         PacketCodecs.either(entryPacketCodec, RegistryKey.createPacketCodec(registryRef)), LazyRegistryEntryReference::contents, LazyRegistryEntryReference::new);
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<T> resolveValue(Registry<T> registry) {
/* 41 */     Objects.requireNonNull(registry); return (Optional<T>)this.contents.map(entry -> Optional.of(entry.value()), registry::getOptionalValue);
/*    */   }
/*    */   
/*    */   public Optional<RegistryEntry<T>> resolveEntry(RegistryWrapper.WrapperLookup registries) {
/* 45 */     return (Optional<RegistryEntry<T>>)this.contents.map(Optional::of, key -> wrapperLookup.getOptionalEntry(key).map(()));
/*    */   }
/*    */   
/*    */   public Optional<RegistryKey<T>> getKey() {
/* 49 */     return (Optional<RegistryKey<T>>)this.contents.map(RegistryEntry::getKey, Optional::of);
/*    */   }
/*    */   
/*    */   public LazyRegistryEntryReference(Either<RegistryEntry<T>, RegistryKey<T>> either) {
/*    */     this.contents = either;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/registry/entry/LazyRegistryEntryReference;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/registry/entry/LazyRegistryEntryReference;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/registry/entry/LazyRegistryEntryReference<TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/entry/LazyRegistryEntryReference;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/registry/entry/LazyRegistryEntryReference;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/registry/entry/LazyRegistryEntryReference<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/registry/entry/LazyRegistryEntryReference;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/registry/entry/LazyRegistryEntryReference;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/registry/entry/LazyRegistryEntryReference<TT;>;
/*    */   }
/*    */   
/*    */   public Either<RegistryEntry<T>, RegistryKey<T>> contents() {
/*    */     return this.contents;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\entry\LazyRegistryEntryReference.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */