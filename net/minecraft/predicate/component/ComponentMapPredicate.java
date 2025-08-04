/*     */ package net.minecraft.predicate.component;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.component.Component;
/*     */ import net.minecraft.component.ComponentChanges;
/*     */ import net.minecraft.component.ComponentMap;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ComponentMapPredicate
/*     */   implements Predicate<ComponentsAccess>
/*     */ {
/*     */   public static final Codec<ComponentMapPredicate> CODEC;
/*     */   public static final PacketCodec<RegistryByteBuf, ComponentMapPredicate> PACKET_CODEC;
/*  31 */   public static final ComponentMapPredicate EMPTY = new ComponentMapPredicate(List.of()); static { CODEC = ComponentType.TYPE_TO_VALUE_MAP_CODEC.xmap(map -> new ComponentMapPredicate((List<Component<?>>)map.entrySet().stream().map(Component::of).collect(Collectors.toList())), predicate -> (Map)predicate.components.stream().filter(()).collect(Collectors.toMap(Component::type, Component::value))); PACKET_CODEC = Component.PACKET_CODEC.collect(PacketCodecs.toList()).xmap(ComponentMapPredicate::new, predicate -> predicate.components); }
/*     */   
/*     */   private final List<Component<?>> components;
/*     */   
/*     */   ComponentMapPredicate(List<Component<?>> components) {
/*  36 */     this.components = components;
/*     */   }
/*     */   
/*     */   public static Builder builder() {
/*  40 */     return new Builder();
/*     */   }
/*     */   
/*     */   public static <T> ComponentMapPredicate of(ComponentType<T> type, T value) {
/*  44 */     return new ComponentMapPredicate(List.of(new Component(type, value)));
/*     */   }
/*     */   
/*     */   public static ComponentMapPredicate of(ComponentMap components) {
/*  48 */     return new ComponentMapPredicate((List<Component<?>>)ImmutableList.copyOf((Iterable)components));
/*     */   }
/*     */   
/*     */   public static ComponentMapPredicate ofFiltered(ComponentMap components, ComponentType<?>... types) {
/*  52 */     Builder builder = new Builder();
/*     */     
/*  54 */     for (ComponentType<?> componentType : types) {
/*  55 */       Component<?> component = components.getTyped(componentType);
/*  56 */       if (component != null) {
/*  57 */         builder.add(component);
/*     */       }
/*     */     } 
/*     */     
/*  61 */     return builder.build();
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/*  65 */     return this.components.isEmpty();
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/*  69 */     if (o instanceof ComponentMapPredicate) { ComponentMapPredicate componentMapPredicate = (ComponentMapPredicate)o; if (this.components.equals(componentMapPredicate.components)); }  return false;
/*     */   }
/*     */   
/*     */   public int hashCode() {
/*  73 */     return this.components.hashCode();
/*     */   }
/*     */   
/*     */   public String toString() {
/*  77 */     return this.components.toString();
/*     */   }
/*     */   
/*     */   public boolean test(ComponentsAccess componentsAccess) {
/*  81 */     for (Component<?> component : this.components) {
/*  82 */       Object object = componentsAccess.get(component.type());
/*  83 */       if (!Objects.equals(component.value(), object)) {
/*  84 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  88 */     return true;
/*     */   }
/*     */   
/*     */   public boolean method_57867() {
/*  92 */     return this.components.isEmpty();
/*     */   }
/*     */   
/*     */   public ComponentChanges toChanges() {
/*  96 */     ComponentChanges.Builder builder = ComponentChanges.builder();
/*     */     
/*  98 */     for (Component<?> component : this.components) {
/*  99 */       builder.add(component);
/*     */     }
/*     */     
/* 102 */     return builder.build();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Builder
/*     */   {
/* 109 */     private final List<Component<?>> components = new ArrayList<>();
/*     */     
/*     */     public <T> Builder add(Component<T> component) {
/* 112 */       return add(component.type(), component.value());
/*     */     }
/*     */     
/*     */     public <T> Builder add(ComponentType<? super T> type, T value) {
/* 116 */       for (Component<?> component : this.components) {
/* 117 */         if (component.type() == type) {
/* 118 */           throw new IllegalArgumentException("Predicate already has component of type: '" + String.valueOf(type) + "'");
/*     */         }
/*     */       } 
/*     */       
/* 122 */       this.components.add(new Component(type, value));
/* 123 */       return this;
/*     */     }
/*     */     
/*     */     public ComponentMapPredicate build() {
/* 127 */       return new ComponentMapPredicate(List.copyOf(this.components));
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\component\ComponentMapPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */