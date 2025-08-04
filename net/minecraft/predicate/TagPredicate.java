/*    */ package net.minecraft.predicate;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ 
/*    */ public final class TagPredicate<T> extends Record {
/*    */   public static <T> Codec<TagPredicate<T>> createCodec(RegistryKey<? extends Registry<T>> registryRef) {
/* 13 */     return RecordCodecBuilder.create(instance -> instance.group((App)TagKey.unprefixedCodec(registryKey).fieldOf("id").forGetter(TagPredicate::tag), (App)Codec.BOOL.fieldOf("expected").forGetter(TagPredicate::expected)).apply((Applicative)instance, TagPredicate::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final TagKey<T> tag;
/*    */   private final boolean expected;
/*    */   
/*    */   public static <T> TagPredicate<T> expected(TagKey<T> tag) {
/* 21 */     return new TagPredicate<>(tag, true);
/*    */   }
/*    */   
/*    */   public static <T> TagPredicate<T> unexpected(TagKey<T> tag) {
/* 25 */     return new TagPredicate<>(tag, false);
/*    */   }
/*    */   
/*    */   public boolean test(RegistryEntry<T> registryEntry) {
/* 29 */     return (registryEntry.isIn(this.tag) == this.expected);
/*    */   }
/*    */   
/*    */   public TagPredicate(TagKey<T> tag, boolean expected) {
/*    */     this.tag = tag;
/*    */     this.expected = expected;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/TagPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/TagPredicate;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/TagPredicate<TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/TagPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/TagPredicate;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/TagPredicate<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/TagPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/TagPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/TagPredicate<TT;>;
/*    */   }
/*    */   
/*    */   public TagKey<T> tag() {
/*    */     return this.tag;
/*    */   }
/*    */   
/*    */   public boolean expected() {
/*    */     return this.expected;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\TagPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */