/*    */ package net.minecraft.registry;
/*    */ 
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import java.util.function.BiConsumer;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.stream.Collectors;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryInfo;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SerializableRegistries
/*    */ {
/*    */   private static final Set<RegistryKey<? extends Registry<?>>> SYNCED_REGISTRIES = (Set<RegistryKey<? extends Registry<?>>>)RegistryLoader.SYNCED_REGISTRIES.stream().map(RegistryLoader.Entry::key).collect(Collectors.toUnmodifiableSet());
/*    */   
/*    */   public static void forEachSyncedRegistry(DynamicOps<NbtElement> nbtOps, DynamicRegistryManager registryManager, Set<VersionedIdentifier> knownPacks, BiConsumer<RegistryKey<? extends Registry<?>>, List<SerializedRegistryEntry>> callback) {
/* 30 */     RegistryLoader.SYNCED_REGISTRIES.forEach(registry -> serialize(dynamicOps, registry, dynamicRegistryManager, set, biConsumer));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static <T> void serialize(DynamicOps<NbtElement> nbtOps, RegistryLoader.Entry<T> entry, DynamicRegistryManager registryManager, Set<VersionedIdentifier> knownPacks, BiConsumer<RegistryKey<? extends Registry<?>>, List<SerializedRegistryEntry>> callback) {
/* 40 */     registryManager.getOptional(entry.key()).ifPresent(registry -> {
/*    */           List<SerializedRegistryEntry> list = new ArrayList<>(registry.size());
/*    */           registry.streamEntries().forEach(());
/*    */           biConsumer.accept(registry.getKey(), list);
/*    */         });
/*    */   }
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
/*    */   private static Stream<DynamicRegistryManager.Entry<?>> stream(DynamicRegistryManager dynamicRegistryManager) {
/* 67 */     return dynamicRegistryManager.streamAllRegistries().filter(registry -> isSynced(registry.key()));
/*    */   }
/*    */   
/*    */   public static Stream<DynamicRegistryManager.Entry<?>> streamDynamicEntries(CombinedDynamicRegistries<ServerDynamicRegistryType> combinedRegistries) {
/* 71 */     return stream(combinedRegistries.getSucceedingRegistryManagers(ServerDynamicRegistryType.WORLDGEN));
/*    */   }
/*    */   
/*    */   public static Stream<DynamicRegistryManager.Entry<?>> streamRegistryManagerEntries(CombinedDynamicRegistries<ServerDynamicRegistryType> combinedRegistries) {
/* 75 */     Stream<DynamicRegistryManager.Entry<?>> stream = combinedRegistries.get(ServerDynamicRegistryType.STATIC).streamAllRegistries();
/* 76 */     Stream<DynamicRegistryManager.Entry<?>> stream2 = streamDynamicEntries(combinedRegistries);
/* 77 */     return Stream.concat(stream2, stream);
/*    */   }
/*    */   
/*    */   public static boolean isSynced(RegistryKey<? extends Registry<?>> key) {
/* 81 */     return SYNCED_REGISTRIES.contains(key);
/*    */   }
/*    */   
/*    */   public static final class SerializedRegistryEntry extends Record {
/*    */     private final Identifier id;
/*    */     private final Optional<NbtElement> data;
/*    */     public static final PacketCodec<ByteBuf, SerializedRegistryEntry> PACKET_CODEC = PacketCodec.tuple(Identifier.PACKET_CODEC, SerializedRegistryEntry::id, PacketCodecs.NBT_ELEMENT.collect(PacketCodecs::optional), SerializedRegistryEntry::data, SerializedRegistryEntry::new);
/*    */     
/*    */     public SerializedRegistryEntry(Identifier identifier, Optional<NbtElement> optional) {
/*    */       this.id = identifier;
/*    */       this.data = optional;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/registry/SerializableRegistries$SerializedRegistryEntry;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/registry/SerializableRegistries$SerializedRegistryEntry;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/SerializableRegistries$SerializedRegistryEntry;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/registry/SerializableRegistries$SerializedRegistryEntry;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/registry/SerializableRegistries$SerializedRegistryEntry;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/registry/SerializableRegistries$SerializedRegistryEntry;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Identifier id() {
/*    */       return this.id;
/*    */     }
/*    */     
/*    */     public Optional<NbtElement> data() {
/*    */       return this.data;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\SerializableRegistries.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */