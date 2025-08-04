/*    */ package net.minecraft.registry;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.registry.entry.RegistryElementCodec;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.registry.entry.RegistryEntryListCodec;
/*    */ import net.minecraft.registry.entry.RegistryFixedCodec;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RegistryCodecs
/*    */ {
/*    */   public static <E> Codec<RegistryEntryList<E>> entryList(RegistryKey<? extends Registry<E>> registryRef, Codec<E> elementCodec) {
/* 14 */     return entryList(registryRef, elementCodec, false);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static <E> Codec<RegistryEntryList<E>> entryList(RegistryKey<? extends Registry<E>> registryRef, Codec<E> elementCodec, boolean alwaysSerializeAsList) {
/* 22 */     return RegistryEntryListCodec.create(registryRef, (Codec)RegistryElementCodec.of(registryRef, elementCodec), alwaysSerializeAsList);
/*    */   }
/*    */   
/*    */   public static <E> Codec<RegistryEntryList<E>> entryList(RegistryKey<? extends Registry<E>> registryRef) {
/* 26 */     return entryList(registryRef, false);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static <E> Codec<RegistryEntryList<E>> entryList(RegistryKey<? extends Registry<E>> registryRef, boolean alwaysSerializeAsList) {
/* 34 */     return RegistryEntryListCodec.create(registryRef, (Codec)RegistryFixedCodec.of(registryRef), alwaysSerializeAsList);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryCodecs.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */