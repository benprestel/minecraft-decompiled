/*     */ package net.minecraft.state;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.state.property.Property;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class State<O, S> {
/*     */   public static final String NAME = "Name";
/*     */   public static final String PROPERTIES = "Properties";
/*     */   
/*     */   private static final Function<Map.Entry<Property<?>, Comparable<?>>, String> PROPERTY_MAP_PRINTER = new Function<Map.Entry<Property<?>, Comparable<?>>, String>() {
/*     */       public String apply(@Nullable Map.Entry<Property<?>, Comparable<?>> entry) {
/*  23 */         if (entry == null) {
/*  24 */           return "<NULL>";
/*     */         }
/*  26 */         Property<?> property = entry.getKey();
/*  27 */         return property.getName() + "=" + property.getName();
/*     */       }
/*     */ 
/*     */       
/*     */       private <T extends Comparable<T>> String nameValue(Property<T> property, Comparable<?> value) {
/*  32 */         return property.name(value);
/*     */       }
/*     */     };
/*     */   protected final O owner;
/*     */   private final Reference2ObjectArrayMap<Property<?>, Comparable<?>> propertyMap;
/*     */   private Map<Property<?>, S[]> withMap;
/*     */   protected final MapCodec<S> codec;
/*     */   
/*     */   protected State(O owner, Reference2ObjectArrayMap<Property<?>, Comparable<?>> propertyMap, MapCodec<S> codec) {
/*  41 */     this.owner = owner;
/*  42 */     this.propertyMap = propertyMap;
/*  43 */     this.codec = codec;
/*     */   }
/*     */   
/*     */   public <T extends Comparable<T>> S cycle(Property<T> property) {
/*  47 */     return with(property, getNext(property.getValues(), get(property)));
/*     */   }
/*     */   
/*     */   protected static <T> T getNext(List<T> values, T value) {
/*  51 */     int i = values.indexOf(value) + 1;
/*  52 */     return (i == values.size()) ? (T)values.getFirst() : values.get(i);
/*     */   }
/*     */   
/*     */   public String toString() {
/*  56 */     StringBuilder stringBuilder = new StringBuilder();
/*  57 */     stringBuilder.append(this.owner);
/*  58 */     if (!getEntries().isEmpty()) {
/*  59 */       stringBuilder.append('[');
/*  60 */       stringBuilder.append(getEntries().entrySet().stream().<CharSequence>map((Function)PROPERTY_MAP_PRINTER).collect(Collectors.joining(",")));
/*  61 */       stringBuilder.append(']');
/*     */     } 
/*     */     
/*  64 */     return stringBuilder.toString();
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*  68 */     return super.equals(object);
/*     */   }
/*     */   
/*     */   public int hashCode() {
/*  72 */     return super.hashCode();
/*     */   }
/*     */   
/*     */   public Collection<Property<?>> getProperties() {
/*  76 */     return Collections.unmodifiableCollection((Collection<? extends Property<?>>)this.propertyMap.keySet());
/*     */   }
/*     */   
/*     */   public boolean contains(Property<?> property) {
/*  80 */     return this.propertyMap.containsKey(property);
/*     */   }
/*     */   
/*     */   public <T extends Comparable<T>> T get(Property<T> property) {
/*  84 */     Comparable<?> comparable = (Comparable)this.propertyMap.get(property);
/*  85 */     if (comparable == null) {
/*  86 */       throw new IllegalArgumentException("Cannot get property " + String.valueOf(property) + " as it does not exist in " + String.valueOf(this.owner));
/*     */     }
/*  88 */     return (T)property.getType().cast(comparable);
/*     */   }
/*     */ 
/*     */   
/*     */   public <T extends Comparable<T>> Optional<T> getOrEmpty(Property<T> property) {
/*  93 */     return Optional.ofNullable(getNullable(property));
/*     */   }
/*     */   
/*     */   public <T extends Comparable<T>> T get(Property<T> property, T fallback) {
/*  97 */     return (T)Objects.<Comparable>requireNonNullElse(getNullable(property), (Comparable)fallback);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private <T extends Comparable<T>> T getNullable(Property<T> property) {
/* 102 */     Comparable<?> comparable = (Comparable)this.propertyMap.get(property);
/* 103 */     return (T)((comparable == null) ? null : property.getType().cast(comparable));
/*     */   }
/*     */   
/*     */   public <T extends Comparable<T>, V extends T> S with(Property<T> property, V value) {
/* 107 */     Comparable<?> comparable = (Comparable)this.propertyMap.get(property);
/* 108 */     if (comparable == null) {
/* 109 */       throw new IllegalArgumentException("Cannot set property " + String.valueOf(property) + " as it does not exist in " + String.valueOf(this.owner));
/*     */     }
/* 111 */     return with(property, value, comparable);
/*     */   }
/*     */ 
/*     */   
/*     */   public <T extends Comparable<T>, V extends T> S withIfExists(Property<T> property, V value) {
/* 116 */     Comparable<?> comparable = (Comparable)this.propertyMap.get(property);
/* 117 */     return (S)((comparable == null) ? this : (Object)with(property, value, comparable));
/*     */   }
/*     */   
/*     */   private <T extends Comparable<T>, V extends T> S with(Property<T> property, V newValue, Comparable<?> oldValue) {
/* 121 */     if (oldValue.equals(newValue)) {
/* 122 */       return (S)this;
/*     */     }
/* 124 */     int i = property.ordinal((Comparable)newValue);
/* 125 */     if (i < 0) {
/* 126 */       throw new IllegalArgumentException("Cannot set property " + String.valueOf(property) + " to " + String.valueOf(newValue) + " on " + String.valueOf(this.owner) + ", it is not an allowed value");
/*     */     }
/* 128 */     return (S)((Object[])this.withMap.get(property))[i];
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void createWithMap(Map<Map<Property<?>, Comparable<?>>, S> states) {
/* 134 */     if (this.withMap != null) {
/* 135 */       throw new IllegalStateException();
/*     */     }
/* 137 */     Reference2ObjectArrayMap<Property<?>, Object[]> reference2ObjectArrayMap = new Reference2ObjectArrayMap(this.propertyMap.size());
/*     */     
/* 139 */     for (ObjectIterator<Map.Entry<Property<?>, Comparable<?>>> objectIterator = this.propertyMap.entrySet().iterator(); objectIterator.hasNext(); ) { Map.Entry<Property<?>, Comparable<?>> entry = objectIterator.next();
/* 140 */       Property<?> property = entry.getKey();
/* 141 */       reference2ObjectArrayMap.put(property, property.getValues().stream().map(value -> map.get(toMapWith(property, value))).toArray()); }
/*     */ 
/*     */     
/* 144 */     this.withMap = (Map)reference2ObjectArrayMap;
/*     */   }
/*     */ 
/*     */   
/*     */   private Map<Property<?>, Comparable<?>> toMapWith(Property<?> property, Comparable<?> value) {
/* 149 */     Reference2ObjectArrayMap<Property<?>, Comparable<?>> reference2ObjectArrayMap = new Reference2ObjectArrayMap((Reference2ObjectMap)this.propertyMap);
/* 150 */     reference2ObjectArrayMap.put(property, value);
/* 151 */     return (Map<Property<?>, Comparable<?>>)reference2ObjectArrayMap;
/*     */   }
/*     */   
/*     */   public Map<Property<?>, Comparable<?>> getEntries() {
/* 155 */     return (Map<Property<?>, Comparable<?>>)this.propertyMap;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected static <O, S extends State<O, S>> Codec<S> createCodec(Codec<O> codec, Function<O, S> ownerToStateFunction) {
/* 161 */     return codec.dispatch("Name", state -> state.owner, owner -> {
/*     */           State state = function.apply(owner);
/*     */           return state.getEntries().isEmpty() ? MapCodec.unit(state) : state.codec.codec().lenientOptionalFieldOf("Properties").xmap((), Optional::of);
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\state\State.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */