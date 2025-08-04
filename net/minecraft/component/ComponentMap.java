/*     */ package net.minecraft.component;
/*     */ 
/*     */ import com.google.common.collect.Iterators;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectMaps;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
/*     */ import java.util.Collections;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.Spliterators;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Stream;
/*     */ import java.util.stream.StreamSupport;
/*     */ import net.fabricmc.fabric.api.item.v1.FabricComponentMapBuilder;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public interface ComponentMap
/*     */   extends Iterable<Component<?>>, ComponentsAccess {
/*     */   public static final ComponentMap EMPTY = new ComponentMap() {
/*     */       @Nullable
/*     */       public <T> T get(ComponentType<? extends T> type) {
/*  28 */         return null;
/*     */       }
/*     */ 
/*     */       
/*     */       public Set<ComponentType<?>> getTypes() {
/*  33 */         return Set.of();
/*     */       }
/*     */ 
/*     */       
/*     */       public Iterator<Component<?>> iterator() {
/*  38 */         return Collections.emptyIterator();
/*     */       }
/*     */     };
/*     */   public static final Codec<ComponentMap> CODEC = createCodecFromValueMap(ComponentType.TYPE_TO_VALUE_MAP_CODEC);
/*     */   
/*     */   static Codec<ComponentMap> createCodec(Codec<ComponentType<?>> componentTypeCodec) {
/*  44 */     return createCodecFromValueMap(Codec.dispatchedMap(componentTypeCodec, ComponentType::getCodecOrThrow));
/*     */   }
/*     */   
/*     */   static Codec<ComponentMap> createCodecFromValueMap(Codec<Map<ComponentType<?>, Object>> typeToValueMapCodec) {
/*  48 */     return typeToValueMapCodec.flatComapMap(Builder::build, componentMap -> {
/*     */           int i = componentMap.size();
/*     */           if (i == 0) {
/*     */             return DataResult.success(Reference2ObjectMaps.emptyMap());
/*     */           }
/*     */           Reference2ObjectArrayMap reference2ObjectArrayMap = new Reference2ObjectArrayMap(i);
/*     */           for (Component<?> component : (Iterable<Component<?>>)componentMap) {
/*     */             if (!component.type().shouldSkipSerialization()) {
/*     */               reference2ObjectArrayMap.put(component.type(), component.value());
/*     */             }
/*     */           } 
/*     */           return DataResult.success(reference2ObjectArrayMap);
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static ComponentMap of(ComponentMap base, ComponentMap overrides) {
/*  67 */     return new ComponentMap(overrides, base)
/*     */       {
/*     */         @Nullable
/*     */         public <T> T get(ComponentType<? extends T> type) {
/*  71 */           T object = this.field_51459.get(type);
/*  72 */           return (object != null) ? object : this.field_51460.get(type);
/*     */         }
/*     */ 
/*     */         
/*     */         public Set<ComponentType<?>> getTypes() {
/*  77 */           return (Set<ComponentType<?>>)Sets.union(this.field_51460.getTypes(), this.field_51459.getTypes());
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   static Builder builder() {
/*  83 */     return new Builder();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   default boolean contains(ComponentType<?> type) {
/*  89 */     return (get(type) != null);
/*     */   }
/*     */   
/*     */   default Iterator<Component<?>> iterator() {
/*  93 */     return Iterators.transform(getTypes().iterator(), type -> (Component)Objects.<Component>requireNonNull(getTyped(type)));
/*     */   }
/*     */   
/*     */   default Stream<Component<?>> stream() {
/*  97 */     return StreamSupport.stream(Spliterators.spliterator(iterator(), size(), 1345), false);
/*     */   }
/*     */   
/*     */   default int size() {
/* 101 */     return getTypes().size();
/*     */   }
/*     */   
/*     */   default boolean isEmpty() {
/* 105 */     return (size() == 0);
/*     */   }
/*     */   
/*     */   default ComponentMap filtered(Predicate<ComponentType<?>> predicate) {
/* 109 */     return new ComponentMap(this, predicate)
/*     */       {
/*     */         @Nullable
/*     */         public <T> T get(ComponentType<? extends T> type) {
/* 113 */           return this.field_51461.test(type) ? this.field_51462.<T>get(type) : null;
/*     */         }
/*     */ 
/*     */         
/*     */         public Set<ComponentType<?>> getTypes() {
/* 118 */           Objects.requireNonNull(this.field_51461); return Sets.filter(this.field_51462.getTypes(), this.field_51461::test);
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   Set<ComponentType<?>> getTypes();
/*     */   
/*     */   public static class Builder
/*     */     implements FabricComponentMapBuilder {
/* 127 */     private final Reference2ObjectMap<ComponentType<?>, Object> components = (Reference2ObjectMap<ComponentType<?>, Object>)new Reference2ObjectArrayMap();
/*     */     
/*     */     public <T> Builder add(ComponentType<T> type, @Nullable T value) {
/* 130 */       put(type, value);
/* 131 */       return this;
/*     */     }
/*     */     
/*     */     <T> void put(ComponentType<T> type, @Nullable Object value) {
/* 135 */       if (value != null) {
/* 136 */         this.components.put(type, value);
/*     */       } else {
/* 138 */         this.components.remove(type);
/*     */       } 
/*     */     }
/*     */     
/*     */     public Builder addAll(ComponentMap componentSet) {
/* 143 */       for (Component<?> component : (Iterable<Component<?>>)componentSet) {
/* 144 */         this.components.put(component.type(), component.value());
/*     */       }
/*     */       
/* 147 */       return this;
/*     */     }
/*     */     
/*     */     public ComponentMap build() {
/* 151 */       return build((Map<ComponentType<?>, Object>)this.components);
/*     */     }
/*     */     
/*     */     private static ComponentMap build(Map<ComponentType<?>, Object> components) {
/* 155 */       if (components.isEmpty()) {
/* 156 */         return ComponentMap.EMPTY;
/*     */       }
/* 158 */       if (components.size() < 8)
/* 159 */         return new SimpleComponentMap((Reference2ObjectMap<ComponentType<?>, Object>)new Reference2ObjectArrayMap(components)); 
/* 160 */       return new SimpleComponentMap((Reference2ObjectMap<ComponentType<?>, Object>)new Reference2ObjectOpenHashMap(components));
/*     */     }
/*     */     private static final class SimpleComponentMap extends Record implements ComponentMap { private final Reference2ObjectMap<ComponentType<?>, Object> map;
/*     */       SimpleComponentMap(Reference2ObjectMap<ComponentType<?>, Object> reference2ObjectMap) {
/*     */         this.map = reference2ObjectMap;
/*     */       }
/*     */       @Nullable
/*     */       public <T> T get(ComponentType<? extends T> type) {
/* 168 */         return (T)this.map.get(type);
/*     */       }
/*     */ 
/*     */       
/*     */       public boolean contains(ComponentType<?> type) {
/* 173 */         return this.map.containsKey(type);
/*     */       }
/*     */ 
/*     */       
/*     */       public Set<ComponentType<?>> getTypes() {
/* 178 */         return (Set<ComponentType<?>>)this.map.keySet();
/*     */       }
/*     */ 
/*     */       
/*     */       public Iterator<Component<?>> iterator() {
/* 183 */         return Iterators.transform((Iterator)Reference2ObjectMaps.fastIterator(this.map), Component::of);
/*     */       }
/*     */ 
/*     */       
/*     */       public int size() {
/* 188 */         return this.map.size(); }
/*     */       public final int hashCode() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/ComponentMap$Builder$SimpleComponentMap;)I
/*     */         //   6: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/component/ComponentMap$Builder$SimpleComponentMap; }
/*     */       public final boolean equals(Object object) {
/*     */         // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: aload_1
/*     */         //   2: <illegal opcode> equals : (Lnet/minecraft/component/ComponentMap$Builder$SimpleComponentMap;Ljava/lang/Object;)Z
/*     */         //   7: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	8	0	this	Lnet/minecraft/component/ComponentMap$Builder$SimpleComponentMap;
/*     */         //   0	8	1	object	Ljava/lang/Object;
/* 192 */       } public String toString() { return this.map.toString(); } public Reference2ObjectMap<ComponentType<?>, Object> map() { return this.map; } } } private static final class SimpleComponentMap extends Record implements ComponentMap { public String toString() { return this.map.toString(); }
/*     */ 
/*     */     
/*     */     private final Reference2ObjectMap<ComponentType<?>, Object> map;
/*     */     
/*     */     SimpleComponentMap(Reference2ObjectMap<ComponentType<?>, Object> reference2ObjectMap) {
/*     */       this.map = reference2ObjectMap;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public <T> T get(ComponentType<? extends T> type) {
/*     */       return (T)this.map.get(type);
/*     */     }
/*     */     
/*     */     public boolean contains(ComponentType<?> type) {
/*     */       return this.map.containsKey(type);
/*     */     }
/*     */     
/*     */     public Set<ComponentType<?>> getTypes() {
/*     */       return (Set<ComponentType<?>>)this.map.keySet();
/*     */     }
/*     */     
/*     */     public Iterator<Component<?>> iterator() {
/*     */       return Iterators.transform((Iterator)Reference2ObjectMaps.fastIterator(this.map), Component::of);
/*     */     }
/*     */     
/*     */     public int size() {
/*     */       return this.map.size();
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/ComponentMap$Builder$SimpleComponentMap;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/ComponentMap$Builder$SimpleComponentMap;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/component/ComponentMap$Builder$SimpleComponentMap;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/component/ComponentMap$Builder$SimpleComponentMap;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Reference2ObjectMap<ComponentType<?>, Object> map() {
/*     */       return this.map;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\ComponentMap.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */