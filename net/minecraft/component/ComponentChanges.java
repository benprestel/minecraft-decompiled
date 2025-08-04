/*     */ package net.minecraft.component;
/*     */ 
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectMaps;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Unit;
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
/*     */ public final class ComponentChanges
/*     */ {
/*     */   public static final ComponentChanges EMPTY = new ComponentChanges(Reference2ObjectMaps.emptyMap());
/*     */   public static final Codec<ComponentChanges> CODEC;
/*     */   
/*     */   public static final PacketCodec<RegistryByteBuf, ComponentChanges> PACKET_CODEC = createPacketCodec(new PacketCodecFunction()
/*     */       {
/*     */         public <T> PacketCodec<RegistryByteBuf, T> apply(ComponentType<T> componentType) {
/*  60 */           return componentType.getPacketCodec().cast();
/*     */         }
/*     */       });
/*     */   
/*     */   public static final PacketCodec<RegistryByteBuf, ComponentChanges> LENGTH_PREPENDED_PACKET_CODEC = createPacketCodec(new PacketCodecFunction()
/*     */       {
/*     */         public <T> PacketCodec<RegistryByteBuf, T> apply(ComponentType<T> componentType) {
/*  67 */           PacketCodec<RegistryByteBuf, T> packetCodec = componentType.getPacketCodec().cast();
/*  68 */           return packetCodec.collect(PacketCodecs.lengthPrependedRegistry(2147483647));
/*     */         }
/*     */       });
/*     */   
/*     */   private static final String REMOVE_PREFIX = "!";
/*     */   final Reference2ObjectMap<ComponentType<?>, Optional<?>> changedComponents;
/*     */   
/*     */   private static PacketCodec<RegistryByteBuf, ComponentChanges> createPacketCodec(PacketCodecFunction packetCodecFunction) {
/*  76 */     return new PacketCodec<RegistryByteBuf, ComponentChanges>(packetCodecFunction) {
/*     */         public ComponentChanges decode(RegistryByteBuf registryByteBuf) {
/*  78 */           int i = registryByteBuf.readVarInt();
/*  79 */           int j = registryByteBuf.readVarInt();
/*  80 */           if (i == 0 && j == 0) {
/*  81 */             return ComponentChanges.EMPTY;
/*     */           }
/*  83 */           int k = i + j;
/*  84 */           Reference2ObjectArrayMap reference2ObjectArrayMap = new Reference2ObjectArrayMap(Math.min(k, 65536));
/*     */           int l;
/*  86 */           for (l = 0; l < i; l++) {
/*  87 */             ComponentType<?> componentType = (ComponentType)ComponentType.PACKET_CODEC.decode(registryByteBuf);
/*  88 */             Object object = this.field_58173.<T>apply((ComponentType)componentType).decode(registryByteBuf);
/*  89 */             reference2ObjectArrayMap.put(componentType, Optional.of(object));
/*     */           } 
/*     */           
/*  92 */           for (l = 0; l < j; l++) {
/*  93 */             ComponentType<?> componentType = (ComponentType)ComponentType.PACKET_CODEC.decode(registryByteBuf);
/*  94 */             reference2ObjectArrayMap.put(componentType, Optional.empty());
/*     */           } 
/*     */           
/*  97 */           return new ComponentChanges((Reference2ObjectMap<ComponentType<?>, Optional<?>>)reference2ObjectArrayMap);
/*     */         }
/*     */ 
/*     */         
/*     */         public void encode(RegistryByteBuf registryByteBuf, ComponentChanges componentChanges) {
/* 102 */           if (componentChanges.isEmpty()) {
/* 103 */             registryByteBuf.writeVarInt(0);
/* 104 */             registryByteBuf.writeVarInt(0); return;
/*     */           } 
/* 106 */           int i = 0;
/* 107 */           int j = 0;
/*     */           ObjectIterator<Reference2ObjectMap.Entry<ComponentType<?>, Optional<?>>> objectIterator;
/* 109 */           for (objectIterator = Reference2ObjectMaps.fastIterable(componentChanges.changedComponents).iterator(); objectIterator.hasNext(); ) { Reference2ObjectMap.Entry<ComponentType<?>, Optional<?>> entry = objectIterator.next();
/*     */ 
/*     */             
/* 112 */             if (((Optional)entry.getValue()).isPresent()) {
/* 113 */               i++; continue;
/*     */             } 
/* 115 */             j++; }
/*     */ 
/*     */ 
/*     */           
/* 119 */           registryByteBuf.writeVarInt(i);
/* 120 */           registryByteBuf.writeVarInt(j);
/*     */           
/* 122 */           for (objectIterator = Reference2ObjectMaps.fastIterable(componentChanges.changedComponents).iterator(); objectIterator.hasNext(); ) { Reference2ObjectMap.Entry<ComponentType<?>, Optional<?>> entry = objectIterator.next();
/*     */ 
/*     */             
/* 125 */             Optional<?> optional = (Optional)entry.getValue();
/* 126 */             if (optional.isPresent()) {
/* 127 */               ComponentType<?> componentType = (ComponentType)entry.getKey();
/* 128 */               ComponentType.PACKET_CODEC.encode(registryByteBuf, componentType);
/* 129 */               encode(registryByteBuf, componentType, optional.get());
/*     */             }  }
/*     */ 
/*     */           
/* 133 */           for (objectIterator = Reference2ObjectMaps.fastIterable(componentChanges.changedComponents).iterator(); objectIterator.hasNext(); ) { Reference2ObjectMap.Entry<ComponentType<?>, Optional<?>> entry = objectIterator.next();
/*     */ 
/*     */             
/* 136 */             if (((Optional)entry.getValue()).isEmpty()) {
/* 137 */               ComponentType<?> componentType2 = (ComponentType)entry.getKey();
/* 138 */               ComponentType.PACKET_CODEC.encode(registryByteBuf, componentType2);
/*     */             }  }
/*     */         
/*     */         }
/*     */ 
/*     */         
/*     */         private <T> void encode(RegistryByteBuf buf, ComponentType<T> type, Object value) {
/* 145 */           this.field_58173.<T>apply(type).encode(buf, value);
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   ComponentChanges(Reference2ObjectMap<ComponentType<?>, Optional<?>> changedComponents) {
/* 151 */     this.changedComponents = changedComponents;
/*     */   }
/*     */   
/*     */   public static Builder builder() {
/* 155 */     return new Builder();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public <T> Optional<? extends T> get(ComponentType<? extends T> type) {
/* 160 */     return (Optional<? extends T>)this.changedComponents.get(type);
/*     */   }
/*     */   
/*     */   public Set<Map.Entry<ComponentType<?>, Optional<?>>> entrySet() {
/* 164 */     return (Set<Map.Entry<ComponentType<?>, Optional<?>>>)this.changedComponents.entrySet();
/*     */   }
/*     */   
/*     */   public int size() {
/* 168 */     return this.changedComponents.size();
/*     */   }
/*     */   
/*     */   public ComponentChanges withRemovedIf(Predicate<ComponentType<?>> removedTypePredicate) {
/* 172 */     if (isEmpty()) {
/* 173 */       return EMPTY;
/*     */     }
/* 175 */     Reference2ObjectArrayMap reference2ObjectArrayMap = new Reference2ObjectArrayMap(this.changedComponents);
/* 176 */     reference2ObjectArrayMap.keySet().removeIf(removedTypePredicate);
/* 177 */     return reference2ObjectArrayMap.isEmpty() ? EMPTY : new ComponentChanges((Reference2ObjectMap<ComponentType<?>, Optional<?>>)reference2ObjectArrayMap);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 182 */     return this.changedComponents.isEmpty();
/*     */   }
/*     */   
/*     */   public AddedRemovedPair toAddedRemovedPair() {
/* 186 */     if (isEmpty()) {
/* 187 */       return AddedRemovedPair.EMPTY;
/*     */     }
/* 189 */     ComponentMap.Builder builder = ComponentMap.builder();
/* 190 */     Set<ComponentType<?>> set = Sets.newIdentityHashSet();
/* 191 */     this.changedComponents.forEach((type, value) -> {
/*     */           if (value.isPresent()) {
/*     */             builder.put(type, value.get());
/*     */           } else {
/*     */             set.add(type);
/*     */           } 
/*     */         });
/* 198 */     return new AddedRemovedPair(builder.build(), set);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 203 */     if (this == o) return true;  if (o instanceof ComponentChanges) { ComponentChanges componentChanges = (ComponentChanges)o; if (this.changedComponents.equals(componentChanges.changedComponents)); }  return false;
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 207 */     return this.changedComponents.hashCode();
/*     */   }
/*     */   
/*     */   public String toString() {
/* 211 */     return toString(this.changedComponents);
/*     */   } static { CODEC = Codec.dispatchedMap(Type.CODEC, Type::getValueCodec).xmap(changes -> { if (changes.isEmpty())
/*     */             return (Function)EMPTY;  Reference2ObjectArrayMap reference2ObjectArrayMap = new Reference2ObjectArrayMap(changes.size()); for (Map.Entry<Type, ?> entry : (Iterable<Map.Entry<Type, ?>>)changes.entrySet()) { Type type = entry.getKey(); if (type.removed()) { reference2ObjectArrayMap.put(type.type(), Optional.empty()); continue; }  reference2ObjectArrayMap.put(type.type(), Optional.of(entry.getValue())); }  return (Function)new ComponentChanges((Reference2ObjectMap<ComponentType<?>, Optional<?>>)reference2ObjectArrayMap); }changes -> { Reference2ObjectArrayMap reference2ObjectArrayMap = new Reference2ObjectArrayMap(changes.changedComponents.size()); ObjectIterator<Map.Entry<ComponentType<?>, Optional<?>>> objectIterator = Reference2ObjectMaps.fastIterable(changes.changedComponents).iterator(); while (objectIterator.hasNext()) { Map.Entry<ComponentType<?>, Optional<?>> entry = objectIterator.next(); ComponentType<?> componentType = entry.getKey(); if (componentType.shouldSkipSerialization())
/*     */               continue;  Optional<?> optional = entry.getValue(); if (optional.isPresent()) { reference2ObjectArrayMap.put(new Type(componentType, false), optional.get()); continue; }  reference2ObjectArrayMap.put(new Type(componentType, true), Unit.INSTANCE); }  return (Function)reference2ObjectArrayMap;
/* 215 */         }); } static String toString(Reference2ObjectMap<ComponentType<?>, Optional<?>> changes) { StringBuilder stringBuilder = new StringBuilder();
/* 216 */     stringBuilder.append('{');
/* 217 */     boolean bl = true;
/*     */     
/* 219 */     for (ObjectIterator<Map.Entry<ComponentType<?>, Optional<?>>> objectIterator = Reference2ObjectMaps.fastIterable(changes).iterator(); objectIterator.hasNext(); ) { Map.Entry<ComponentType<?>, Optional<?>> entry = objectIterator.next();
/* 220 */       if (bl) {
/* 221 */         bl = false;
/*     */       } else {
/* 223 */         stringBuilder.append(", ");
/*     */       } 
/*     */       
/* 226 */       Optional<?> optional = entry.getValue();
/* 227 */       if (optional.isPresent()) {
/* 228 */         stringBuilder.append(entry.getKey());
/* 229 */         stringBuilder.append("=>");
/* 230 */         stringBuilder.append(optional.get()); continue;
/*     */       } 
/* 232 */       stringBuilder.append("!");
/* 233 */       stringBuilder.append(entry.getKey()); }
/*     */ 
/*     */ 
/*     */     
/* 237 */     stringBuilder.append('}');
/* 238 */     return stringBuilder.toString(); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Builder
/*     */   {
/* 249 */     private final Reference2ObjectMap<ComponentType<?>, Optional<?>> changes = (Reference2ObjectMap<ComponentType<?>, Optional<?>>)new Reference2ObjectArrayMap();
/*     */     
/*     */     public <T> Builder add(ComponentType<T> type, T value) {
/* 252 */       this.changes.put(type, Optional.of(value));
/* 253 */       return this;
/*     */     }
/*     */     
/*     */     public <T> Builder remove(ComponentType<T> type) {
/* 257 */       this.changes.put(type, Optional.empty());
/* 258 */       return this;
/*     */     }
/*     */     
/*     */     public <T> Builder add(Component<T> component) {
/* 262 */       return add(component.type(), component.value());
/*     */     }
/*     */     
/*     */     public ComponentChanges build() {
/* 266 */       if (this.changes.isEmpty()) return ComponentChanges.EMPTY;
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
/* 304 */       return new ComponentChanges(this.changes); } } private static final class Type extends Record { private final ComponentType<?> type; private final boolean removed; public static final Codec<Type> CODEC; public Codec<?> getValueCodec() { return this.removed ? Codec.EMPTY.codec() : this.type.getCodecOrThrow(); }
/*     */ 
/*     */     
/*     */     Type(ComponentType<?> componentType, boolean bl) {
/*     */       this.type = componentType;
/*     */       this.removed = bl;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/component/ComponentChanges$Type;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/ComponentChanges$Type;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/ComponentChanges$Type;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/ComponentChanges$Type;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/component/ComponentChanges$Type;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/component/ComponentChanges$Type;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public ComponentType<?> type() {
/*     */       return this.type;
/*     */     }
/*     */     
/*     */     public boolean removed() {
/*     */       return this.removed;
/*     */     }
/*     */     
/*     */     static {
/*     */       CODEC = Codec.STRING.flatXmap(id -> {
/*     */             boolean bl = id.startsWith("!");
/*     */             if (bl)
/*     */               id = id.substring("!".length()); 
/*     */             Identifier identifier = Identifier.tryParse(id);
/*     */             ComponentType<?> componentType = (ComponentType)Registries.DATA_COMPONENT_TYPE.get(identifier);
/*     */             return (Function)((componentType == null) ? DataResult.error(()) : (componentType.shouldSkipSerialization() ? DataResult.error(()) : DataResult.success(new Type(componentType, bl))));
/*     */           }type -> {
/*     */             ComponentType<?> componentType = type.type();
/*     */             Identifier identifier = Registries.DATA_COMPONENT_TYPE.getId(componentType);
/*     */             return (Function)((identifier == null) ? DataResult.error(()) : DataResult.success(type.removed() ? ("!" + String.valueOf(identifier)) : identifier.toString()));
/*     */           });
/*     */     } }
/*     */ 
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface PacketCodecFunction {
/*     */     <T> PacketCodec<? super RegistryByteBuf, T> apply(ComponentType<T> param1ComponentType);
/*     */   }
/*     */   
/*     */   public static final class AddedRemovedPair extends Record {
/*     */     private final ComponentMap added;
/*     */     private final Set<ComponentType<?>> removed;
/*     */     public static final AddedRemovedPair EMPTY = new AddedRemovedPair(ComponentMap.EMPTY, Set.of());
/*     */     
/*     */     public AddedRemovedPair(ComponentMap componentMap, Set<ComponentType<?>> set) {
/*     */       this.added = componentMap;
/*     */       this.removed = set;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/component/ComponentChanges$AddedRemovedPair;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/ComponentChanges$AddedRemovedPair;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/ComponentChanges$AddedRemovedPair;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/ComponentChanges$AddedRemovedPair;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/component/ComponentChanges$AddedRemovedPair;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/component/ComponentChanges$AddedRemovedPair;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public ComponentMap added() {
/*     */       return this.added;
/*     */     }
/*     */     
/*     */     public Set<ComponentType<?>> removed() {
/*     */       return this.removed;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\ComponentChanges.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */