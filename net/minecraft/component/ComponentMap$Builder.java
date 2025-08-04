/*     */ package net.minecraft.component;
/*     */ 
/*     */ import com.google.common.collect.Iterators;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectMaps;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import net.fabricmc.fabric.api.item.v1.FabricComponentMapBuilder;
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
/*     */ public class Builder
/*     */   implements FabricComponentMapBuilder
/*     */ {
/* 127 */   private final Reference2ObjectMap<ComponentType<?>, Object> components = (Reference2ObjectMap<ComponentType<?>, Object>)new Reference2ObjectArrayMap();
/*     */   
/*     */   public <T> Builder add(ComponentType<T> type, @Nullable T value) {
/* 130 */     put(type, value);
/* 131 */     return this;
/*     */   }
/*     */   
/*     */   <T> void put(ComponentType<T> type, @Nullable Object value) {
/* 135 */     if (value != null) {
/* 136 */       this.components.put(type, value);
/*     */     } else {
/* 138 */       this.components.remove(type);
/*     */     } 
/*     */   }
/*     */   
/*     */   public Builder addAll(ComponentMap componentSet) {
/* 143 */     for (Component<?> component : (Iterable<Component<?>>)componentSet) {
/* 144 */       this.components.put(component.type(), component.value());
/*     */     }
/*     */     
/* 147 */     return this;
/*     */   }
/*     */   
/*     */   public ComponentMap build() {
/* 151 */     return build((Map<ComponentType<?>, Object>)this.components);
/*     */   }
/*     */   
/*     */   private static ComponentMap build(Map<ComponentType<?>, Object> components) {
/* 155 */     if (components.isEmpty()) {
/* 156 */       return ComponentMap.EMPTY;
/*     */     }
/* 158 */     if (components.size() < 8)
/* 159 */       return new SimpleComponentMap((Reference2ObjectMap<ComponentType<?>, Object>)new Reference2ObjectArrayMap(components)); 
/* 160 */     return new SimpleComponentMap((Reference2ObjectMap<ComponentType<?>, Object>)new Reference2ObjectOpenHashMap(components));
/*     */   }
/*     */   
/*     */   private static final class SimpleComponentMap extends Record implements ComponentMap {
/*     */     private final Reference2ObjectMap<ComponentType<?>, Object> map;
/*     */     
/*     */     @Nullable
/*     */     public <T> T get(ComponentType<? extends T> type) {
/* 168 */       return (T)this.map.get(type);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean contains(ComponentType<?> type) {
/* 173 */       return this.map.containsKey(type);
/*     */     } SimpleComponentMap(Reference2ObjectMap<ComponentType<?>, Object> reference2ObjectMap) {
/*     */       this.map = reference2ObjectMap;
/*     */     }
/*     */     public Set<ComponentType<?>> getTypes() {
/* 178 */       return (Set<ComponentType<?>>)this.map.keySet();
/*     */     }
/*     */ 
/*     */     
/*     */     public Iterator<Component<?>> iterator() {
/* 183 */       return Iterators.transform((Iterator)Reference2ObjectMaps.fastIterator(this.map), Component::of);
/*     */     }
/*     */ 
/*     */     
/*     */     public int size() {
/* 188 */       return this.map.size();
/*     */     }
/*     */     
/*     */     public String toString() {
/* 192 */       return this.map.toString();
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
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\ComponentMap$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */