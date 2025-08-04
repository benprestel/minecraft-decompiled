/*     */ package net.minecraft.registry;
/*     */ 
/*     */ import com.google.common.collect.MapMaker;
/*     */ import com.mojang.serialization.Codec;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.ConcurrentMap;
/*     */ import net.minecraft.network.codec.PacketCodec;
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
/*     */ public class RegistryKey<T>
/*     */ {
/*     */   private static final ConcurrentMap<RegistryIdPair, RegistryKey<?>> INSTANCES = (new MapMaker()).weakValues().makeMap();
/*     */   private final Identifier registry;
/*     */   private final Identifier value;
/*     */   
/*     */   public static <T> Codec<RegistryKey<T>> createCodec(RegistryKey<? extends Registry<T>> registry) {
/*  33 */     return Identifier.CODEC.xmap(id -> of(registryKey, id), RegistryKey::getValue);
/*     */   }
/*     */   
/*     */   public static <T> PacketCodec<ByteBuf, RegistryKey<T>> createPacketCodec(RegistryKey<? extends Registry<T>> registry) {
/*  37 */     return Identifier.PACKET_CODEC.xmap(id -> of(registryKey, id), RegistryKey::getValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> RegistryKey<T> of(RegistryKey<? extends Registry<T>> registry, Identifier value) {
/*  54 */     return of(registry.value, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> RegistryKey<Registry<T>> ofRegistry(Identifier registry) {
/*  69 */     return of(RegistryKeys.ROOT, registry);
/*     */   }
/*     */   
/*     */   private static <T> RegistryKey<T> of(Identifier registry, Identifier value) {
/*  73 */     return (RegistryKey<T>)INSTANCES.computeIfAbsent(new RegistryIdPair(registry, value), pair -> new RegistryKey(pair.registry, pair.id));
/*     */   }
/*     */   
/*     */   private RegistryKey(Identifier registry, Identifier value) {
/*  77 */     this.registry = registry;
/*  78 */     this.value = value;
/*     */   }
/*     */   
/*     */   public String toString() {
/*  82 */     return "ResourceKey[" + String.valueOf(this.registry) + " / " + String.valueOf(this.value) + "]";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isOf(RegistryKey<? extends Registry<?>> registry) {
/*  91 */     return this.registry.equals(registry.getValue());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public <E> Optional<RegistryKey<E>> tryCast(RegistryKey<? extends Registry<E>> registryRef) {
/* 102 */     return isOf(registryRef) ? Optional.<RegistryKey<E>>of(this) : Optional.<RegistryKey<E>>empty();
/*     */   }
/*     */   
/*     */   public Identifier getValue() {
/* 106 */     return this.value;
/*     */   }
/*     */   
/*     */   public Identifier getRegistry() {
/* 110 */     return this.registry;
/*     */   }
/*     */   
/*     */   public RegistryKey<Registry<T>> getRegistryRef() {
/* 114 */     return ofRegistry(this.registry);
/*     */   }
/*     */   
/*     */   private static final class RegistryIdPair extends Record {
/*     */     final Identifier registry;
/*     */     final Identifier id;
/*     */     
/*     */     RegistryIdPair(Identifier identifier, Identifier identifier2) {
/*     */       this.registry = identifier;
/*     */       this.id = identifier2;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/registry/RegistryKey$RegistryIdPair;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryKey$RegistryIdPair;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/RegistryKey$RegistryIdPair;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryKey$RegistryIdPair;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/registry/RegistryKey$RegistryIdPair;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/registry/RegistryKey$RegistryIdPair;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Identifier registry() {
/*     */       return this.registry;
/*     */     }
/*     */     
/*     */     public Identifier id() {
/*     */       return this.id;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryKey.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */