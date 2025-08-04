/*     */ package net.minecraft.component;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.util.Util;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class SimpleDataComponentType<T>
/*     */   implements ComponentType<T>
/*     */ {
/*     */   @Nullable
/*     */   private final Codec<T> codec;
/*     */   private final PacketCodec<? super RegistryByteBuf, T> packetCodec;
/*     */   
/*     */   SimpleDataComponentType(@Nullable Codec<T> codec, PacketCodec<? super RegistryByteBuf, T> packetCodec) {
/*  86 */     this.codec = codec;
/*  87 */     this.packetCodec = packetCodec;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Codec<T> getCodec() {
/*  93 */     return this.codec;
/*     */   }
/*     */ 
/*     */   
/*     */   public PacketCodec<? super RegistryByteBuf, T> getPacketCodec() {
/*  98 */     return this.packetCodec;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 102 */     return Util.registryValueToString(Registries.DATA_COMPONENT_TYPE, this);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\ComponentType$Builder$SimpleDataComponentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */