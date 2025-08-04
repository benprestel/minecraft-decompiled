/*    */ package net.minecraft.registry.tag;
/*    */ 
/*    */ import com.google.common.collect.Interner;
/*    */ import com.google.common.collect.Interners;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.Optional;
/*    */ import net.fabricmc.fabric.api.tag.FabricTagKey;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public final class TagKey<T> extends Record implements FabricTagKey {
/*    */   private final RegistryKey<? extends Registry<T>> registryRef;
/*    */   
/*    */   @Deprecated
/*    */   public TagKey(RegistryKey<? extends Registry<T>> registryRef, Identifier id) {
/* 20 */     this.registryRef = registryRef; this.id = id;
/*    */   }
/*    */   private final Identifier id; private static final Interner<TagKey<?>> INTERNER = Interners.newWeakInterner();
/*    */   
/*    */   public static <T> Codec<TagKey<T>> unprefixedCodec(RegistryKey<? extends Registry<T>> registryRef) {
/* 25 */     return Identifier.CODEC.xmap(id -> of(registryKey, id), TagKey::id);
/*    */   }
/*    */   
/*    */   public static <T> Codec<TagKey<T>> codec(RegistryKey<? extends Registry<T>> registryRef) {
/* 29 */     return Codec.STRING.comapFlatMap(string -> string.startsWith("#") ? Identifier.validate(string.substring(1)).map(()) : DataResult.error(()), string -> "#" + String.valueOf(string.id));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static <T> PacketCodec<ByteBuf, TagKey<T>> packetCodec(RegistryKey<? extends Registry<T>> registryRef) {
/* 37 */     return Identifier.PACKET_CODEC.xmap(id -> of(registryKey, id), TagKey::id);
/*    */   }
/*    */   
/*    */   public static <T> TagKey<T> of(RegistryKey<? extends Registry<T>> registryRef, Identifier id) {
/* 41 */     return (TagKey<T>)INTERNER.intern(new TagKey<>(registryRef, id));
/*    */   }
/*    */   
/*    */   public boolean isOf(RegistryKey<? extends Registry<?>> registryRef) {
/* 45 */     return (this.registryRef == registryRef);
/*    */   }
/*    */   
/*    */   public <E> Optional<TagKey<E>> tryCast(RegistryKey<? extends Registry<E>> registryRef) {
/* 49 */     return isOf(registryRef) ? Optional.<TagKey<E>>of(this) : Optional.<TagKey<E>>empty();
/*    */   }
/*    */   
/*    */   public String toString() {
/* 53 */     return "TagKey[" + String.valueOf(this.registryRef.getValue()) + " / " + String.valueOf(this.id) + "]";
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/tag/TagKey;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/registry/tag/TagKey;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/registry/tag/TagKey<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/registry/tag/TagKey;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/registry/tag/TagKey;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/registry/tag/TagKey<TT;>;
/*    */   }
/*    */   
/*    */   public RegistryKey<? extends Registry<T>> registryRef() {
/*    */     return this.registryRef;
/*    */   }
/*    */   
/*    */   public Identifier id() {
/*    */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\tag\TagKey.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */