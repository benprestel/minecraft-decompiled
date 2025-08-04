/*     */ package net.minecraft.registry.entry;
/*     */ 
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.util.Identifier;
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
/*     */ public final class Direct<T>
/*     */   extends Record
/*     */   implements RegistryEntry<T>
/*     */ {
/*     */   private final T value;
/*     */   
/*     */   public Direct(T object) {
/*     */     this.value = object;
/*     */   }
/*     */   
/*     */   public boolean hasKeyAndValue() {
/* 121 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean matchesId(Identifier id) {
/* 126 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean matchesKey(RegistryKey<T> key) {
/* 131 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isIn(TagKey<T> tag) {
/* 136 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean matches(RegistryEntry<T> entry) {
/* 141 */     return this.value.equals(entry.value());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean matches(Predicate<RegistryKey<T>> predicate) {
/* 146 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public Either<RegistryKey<T>, T> getKeyOrValue() {
/* 151 */     return Either.right(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<RegistryKey<T>> getKey() {
/* 156 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public RegistryEntry.Type getType() {
/* 161 */     return RegistryEntry.Type.DIRECT;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 165 */     return "Direct{" + String.valueOf(this.value) + "}";
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean ownerEquals(RegistryEntryOwner<T> owner) {
/* 170 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public Stream<TagKey<T>> streamTags() {
/* 175 */     return Stream.of((TagKey<T>[])new TagKey[0]);
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/entry/RegistryEntry$Direct;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/registry/entry/RegistryEntry$Direct;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	7	0	this	Lnet/minecraft/registry/entry/RegistryEntry$Direct<TT;>;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/registry/entry/RegistryEntry$Direct;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/registry/entry/RegistryEntry$Direct;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	8	0	this	Lnet/minecraft/registry/entry/RegistryEntry$Direct<TT;>;
/*     */   }
/*     */   
/*     */   public T value() {
/*     */     return this.value;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\entry\RegistryEntry$Direct.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */