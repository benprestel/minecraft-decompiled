/*    */ package net.minecraft.registry.tag;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*    */ import it.unimi.dsi.fastutil.ints.IntList;
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.stream.Collectors;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.registry.CombinedDynamicRegistries;
/*    */ import net.minecraft.registry.DynamicRegistryManager;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.SerializableRegistries;
/*    */ import net.minecraft.registry.ServerDynamicRegistryType;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class TagPacketSerializer {
/*    */   public static Map<RegistryKey<? extends Registry<?>>, Serialized> serializeTags(CombinedDynamicRegistries<ServerDynamicRegistryType> dynamicRegistryManager) {
/* 24 */     return (Map<RegistryKey<? extends Registry<?>>, Serialized>)SerializableRegistries.streamRegistryManagerEntries(dynamicRegistryManager)
/* 25 */       .map(registry -> Pair.of(registry.key(), serializeTags(registry.value())))
/* 26 */       .filter(pair -> !((Serialized)pair.getSecond()).isEmpty())
/* 27 */       .collect(Collectors.toMap(Pair::getFirst, Pair::getSecond));
/*    */   }
/*    */   
/*    */   private static <T> Serialized serializeTags(Registry<T> registry) {
/* 31 */     Map<Identifier, IntList> map = new HashMap<>();
/* 32 */     registry.streamTags().forEach(tag -> {
/*    */           IntArrayList intArrayList = new IntArrayList(tag.size());
/*    */           
/*    */           for (RegistryEntry<T> registryEntry : (Iterable<RegistryEntry<T>>)tag) {
/*    */             if (registryEntry.getType() != RegistryEntry.Type.REFERENCE) {
/*    */               throw new IllegalStateException("Can't serialize unregistered value " + String.valueOf(registryEntry));
/*    */             }
/*    */             
/*    */             intArrayList.add(registry.getRawId(registryEntry.value()));
/*    */           } 
/*    */           
/*    */           map.put(tag.getTag().id(), intArrayList);
/*    */         });
/* 45 */     return new Serialized(map);
/*    */   }
/*    */   
/*    */   static <T> TagGroupLoader.RegistryTags<T> toRegistryTags(Registry<T> registry, Serialized tags) {
/* 49 */     RegistryKey<? extends Registry<T>> registryKey = registry.getKey();
/* 50 */     Map<TagKey<T>, List<RegistryEntry<T>>> map = new HashMap<>();
/* 51 */     tags.contents.forEach((tagId, rawIds) -> {
/*    */           TagKey<T> tagKey = TagKey.of(registryKey, tagId);
/*    */ 
/*    */           
/*    */           Objects.requireNonNull(registry);
/*    */           
/*    */           List<RegistryEntry<T>> list = (List<RegistryEntry<T>>)rawIds.intStream().mapToObj(registry::getEntry).flatMap(Optional::stream).collect(Collectors.toUnmodifiableList());
/*    */           
/*    */           map.put(tagKey, list);
/*    */         });
/*    */     
/* 62 */     return new TagGroupLoader.RegistryTags<>(registryKey, map);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static final class Serialized
/*    */   {
/*    */     public static final Serialized NONE = new Serialized(Map.of());
/*    */ 
/*    */     
/*    */     final Map<Identifier, IntList> contents;
/*    */ 
/*    */ 
/*    */     
/*    */     Serialized(Map<Identifier, IntList> contents) {
/* 78 */       this.contents = contents;
/*    */     }
/*    */     
/*    */     public void writeBuf(PacketByteBuf buf) {
/* 82 */       buf.writeMap(this.contents, PacketByteBuf::writeIdentifier, PacketByteBuf::writeIntList);
/*    */     }
/*    */     
/*    */     public static Serialized fromBuf(PacketByteBuf buf) {
/* 86 */       return new Serialized(buf.readMap(PacketByteBuf::readIdentifier, PacketByteBuf::readIntList));
/*    */     }
/*    */     
/*    */     public boolean isEmpty() {
/* 90 */       return this.contents.isEmpty();
/*    */     }
/*    */     
/*    */     public int size() {
/* 94 */       return this.contents.size();
/*    */     }
/*    */     
/*    */     public <T> TagGroupLoader.RegistryTags<T> toRegistryTags(Registry<T> registry) {
/* 98 */       return TagPacketSerializer.toRegistryTags(registry, this);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\tag\TagPacketSerializer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */