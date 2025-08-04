/*     */ package net.minecraft.component;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.util.Util;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public interface ComponentType<T>
/*     */ {
/*  17 */   public static final Codec<ComponentType<?>> CODEC = Codec.lazyInitialized(() -> Registries.DATA_COMPONENT_TYPE.getCodec());
/*     */   
/*  19 */   public static final PacketCodec<RegistryByteBuf, ComponentType<?>> PACKET_CODEC = PacketCodec.recursive(packetCodec -> PacketCodecs.registryValue(RegistryKeys.DATA_COMPONENT_TYPE));
/*     */   
/*     */   public static final Codec<ComponentType<?>> PERSISTENT_CODEC;
/*     */   
/*  23 */   public static final Codec<Map<ComponentType<?>, Object>> TYPE_TO_VALUE_MAP_CODEC = Codec.dispatchedMap(PERSISTENT_CODEC, ComponentType::getCodecOrThrow); static { PERSISTENT_CODEC = CODEC.validate(componentType -> componentType.shouldSkipSerialization() ? DataResult.error(()) : DataResult.success(componentType)); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <T> Builder<T> builder() {
/*  29 */     return new Builder<>();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default Codec<T> getCodecOrThrow() {
/*  36 */     Codec<T> codec = getCodec();
/*  37 */     if (codec == null) {
/*  38 */       throw new IllegalStateException(String.valueOf(this) + " is not a persistent component");
/*     */     }
/*  40 */     return codec;
/*     */   }
/*     */ 
/*     */   
/*     */   default boolean shouldSkipSerialization() {
/*  45 */     return (getCodec() == null);
/*     */   }
/*     */   @Nullable
/*     */   Codec<T> getCodec();
/*     */   PacketCodec<? super RegistryByteBuf, T> getPacketCodec();
/*     */   
/*     */   public static class Builder<T> { @Nullable
/*     */     private Codec<T> codec;
/*     */     @Nullable
/*     */     private PacketCodec<? super RegistryByteBuf, T> packetCodec;
/*     */     private boolean cache;
/*     */     
/*     */     public Builder<T> codec(Codec<T> codec) {
/*  58 */       this.codec = codec;
/*  59 */       return this;
/*     */     }
/*     */     
/*     */     public Builder<T> packetCodec(PacketCodec<? super RegistryByteBuf, T> packetCodec) {
/*  63 */       this.packetCodec = packetCodec;
/*  64 */       return this;
/*     */     }
/*     */     
/*     */     public Builder<T> cache() {
/*  68 */       this.cache = true;
/*  69 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public ComponentType<T> build() {
/*  74 */       PacketCodec<? super RegistryByteBuf, T> packetCodec = Objects.<PacketCodec<? super RegistryByteBuf, T>>requireNonNullElseGet(this.packetCodec, () -> PacketCodecs.registryCodec(Objects.<Codec>requireNonNull(this.codec, "Missing Codec for component")));
/*     */       
/*  76 */       Codec<T> codec = (this.cache && this.codec != null) ? DataComponentTypes.CACHE.wrap(this.codec) : this.codec;
/*  77 */       return new SimpleDataComponentType<>(codec, packetCodec);
/*     */     }
/*     */     
/*     */     private static class SimpleDataComponentType<T> implements ComponentType<T> {
/*     */       @Nullable
/*     */       private final Codec<T> codec;
/*     */       private final PacketCodec<? super RegistryByteBuf, T> packetCodec;
/*     */       
/*     */       SimpleDataComponentType(@Nullable Codec<T> codec, PacketCodec<? super RegistryByteBuf, T> packetCodec) {
/*  86 */         this.codec = codec;
/*  87 */         this.packetCodec = packetCodec;
/*     */       }
/*     */ 
/*     */       
/*     */       @Nullable
/*     */       public Codec<T> getCodec() {
/*  93 */         return this.codec;
/*     */       }
/*     */ 
/*     */       
/*     */       public PacketCodec<? super RegistryByteBuf, T> getPacketCodec() {
/*  98 */         return this.packetCodec;
/*     */       }
/*     */       
/*     */       public String toString() {
/* 102 */         return Util.registryValueToString(Registries.DATA_COMPONENT_TYPE, this); } } } private static class SimpleDataComponentType<T> implements ComponentType<T> { public String toString() { return Util.registryValueToString(Registries.DATA_COMPONENT_TYPE, this); }
/*     */ 
/*     */     
/*     */     @Nullable
/*     */     private final Codec<T> codec;
/*     */     private final PacketCodec<? super RegistryByteBuf, T> packetCodec;
/*     */     
/*     */     SimpleDataComponentType(@Nullable Codec<T> codec, PacketCodec<? super RegistryByteBuf, T> packetCodec) {
/*     */       this.codec = codec;
/*     */       this.packetCodec = packetCodec;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public Codec<T> getCodec() {
/*     */       return this.codec;
/*     */     }
/*     */     
/*     */     public PacketCodec<? super RegistryByteBuf, T> getPacketCodec() {
/*     */       return this.packetCodec;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\ComponentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */