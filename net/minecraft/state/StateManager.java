/*     */ package net.minecraft.state;
/*     */ 
/*     */ import com.google.common.base.MoreObjects;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableSortedMap;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.google.common.collect.UnmodifiableIterator;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.Decoder;
/*     */ import com.mojang.serialization.Encoder;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.regex.Pattern;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.state.property.Property;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class StateManager<O, S extends State<O, S>>
/*     */ {
/*     */   static final Pattern VALID_NAME_PATTERN = Pattern.compile("^[a-z0-9_]+$");
/*     */   private final O owner;
/*     */   private final ImmutableSortedMap<String, Property<?>> properties;
/*     */   private final ImmutableList<S> states;
/*     */   
/*     */   protected StateManager(Function<O, S> defaultStateGetter, O owner, Factory<O, S> factory, Map<String, Property<?>> propertiesMap) {
/*  35 */     this.owner = owner;
/*  36 */     this.properties = ImmutableSortedMap.copyOf(propertiesMap);
/*  37 */     Supplier<S> supplier = () -> (State)function.apply(object);
/*  38 */     MapCodec<S> mapCodec = MapCodec.of(Encoder.empty(), Decoder.unit(supplier));
/*     */     
/*  40 */     for (UnmodifiableIterator<Map.Entry<String, Property<?>>> unmodifiableIterator = this.properties.entrySet().iterator(); unmodifiableIterator.hasNext(); ) { Map.Entry<String, Property<?>> entry = unmodifiableIterator.next();
/*  41 */       mapCodec = addFieldToMapCodec(mapCodec, supplier, entry.getKey(), (Property<Comparable>)entry.getValue()); }
/*     */ 
/*     */     
/*  44 */     MapCodec<S> mapCodec2 = mapCodec;
/*  45 */     Map<Map<Property<?>, Comparable<?>>, S> map = Maps.newLinkedHashMap();
/*  46 */     List<S> list = Lists.newArrayList();
/*  47 */     Stream<List<Pair<Property<?>, Comparable<?>>>> stream = Stream.of(Collections.emptyList());
/*     */     
/*  49 */     for (UnmodifiableIterator<Property> unmodifiableIterator1 = this.properties.values().iterator(); unmodifiableIterator1.hasNext(); ) { Property<?> property = unmodifiableIterator1.next();
/*  50 */       stream = stream.flatMap(entries -> property.getValues().stream().map(())); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  57 */     stream.forEach(entries -> {
/*     */           Reference2ObjectArrayMap<Property<?>, Comparable<?>> reference2ObjectArrayMap = new Reference2ObjectArrayMap(entries.size());
/*     */           
/*     */           for (Pair<Property<?>, Comparable<?>> pair : (Iterable<Pair<Property<?>, Comparable<?>>>)entries) {
/*     */             reference2ObjectArrayMap.put(pair.getFirst(), pair.getSecond());
/*     */           }
/*     */           
/*     */           State state = factory.create(object, reference2ObjectArrayMap, mapCodec);
/*     */           
/*     */           map.put(reference2ObjectArrayMap, state);
/*     */           list.add(state);
/*     */         });
/*  69 */     for (State state : list) {
/*  70 */       state.createWithMap(map);
/*     */     }
/*     */     
/*  73 */     this.states = ImmutableList.copyOf(list);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <S extends State<?, S>, T extends Comparable<T>> MapCodec<S> addFieldToMapCodec(MapCodec<S> mapCodec, Supplier<S> defaultStateGetter, String key, Property<T> property) {
/*  79 */     return Codec.mapPair(mapCodec, property
/*     */         
/*  81 */         .getValueCodec().fieldOf(key).orElseGet(value -> {
/*     */           
/*  83 */           }() -> property.createValue(supplier.get()))).xmap(pair -> (State)((State)pair.getFirst()).with(property, ((Property.Value)pair.getSecond()).value()), state -> Pair.of(state, property.createValue(state)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ImmutableList<S> getStates() {
/*  89 */     return this.states;
/*     */   }
/*     */   
/*     */   public S getDefaultState() {
/*  93 */     return (S)this.states.get(0);
/*     */   }
/*     */   
/*     */   public O getOwner() {
/*  97 */     return this.owner;
/*     */   }
/*     */   
/*     */   public Collection<Property<?>> getProperties() {
/* 101 */     return (Collection<Property<?>>)this.properties.values();
/*     */   }
/*     */   
/*     */   public String toString() {
/* 105 */     return MoreObjects.toStringHelper(this)
/* 106 */       .add("block", this.owner)
/* 107 */       .add("properties", this.properties.values().stream().map(Property::getName).collect(Collectors.toList()))
/* 108 */       .toString();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Property<?> getProperty(String name) {
/* 113 */     return (Property)this.properties.get(name);
/*     */   }
/*     */   public static interface Factory<O, S> {
/*     */     S create(O param1O, Reference2ObjectArrayMap<Property<?>, Comparable<?>> param1Reference2ObjectArrayMap, MapCodec<S> param1MapCodec); }
/*     */   
/*     */   public static class Builder<O, S extends State<O, S>> { private final O owner;
/*     */     
/*     */     public Builder(O owner) {
/* 121 */       this.namedProperties = Maps.newHashMap(); this.owner = owner;
/*     */     }
/*     */     private final Map<String, Property<?>> namedProperties;
/*     */     public Builder<O, S> add(Property<?>... properties) {
/* 125 */       for (Property<?> property : properties) {
/* 126 */         validate(property);
/* 127 */         this.namedProperties.put(property.getName(), property);
/*     */       } 
/*     */       
/* 130 */       return this;
/*     */     }
/*     */     
/*     */     private <T extends Comparable<T>> void validate(Property<T> property) {
/* 134 */       String string = property.getName();
/* 135 */       if (!StateManager.VALID_NAME_PATTERN.matcher(string).matches()) {
/* 136 */         throw new IllegalArgumentException(String.valueOf(this.owner) + " has invalidly named property: " + String.valueOf(this.owner));
/*     */       }
/* 138 */       Collection<T> collection = property.getValues();
/* 139 */       if (collection.size() <= 1) {
/* 140 */         throw new IllegalArgumentException(String.valueOf(this.owner) + " attempted use property " + String.valueOf(this.owner) + " with <= 1 possible values");
/*     */       }
/* 142 */       for (Comparable comparable : collection) {
/* 143 */         String string2 = property.name(comparable);
/* 144 */         if (!StateManager.VALID_NAME_PATTERN.matcher(string2).matches()) {
/* 145 */           throw new IllegalArgumentException(String.valueOf(this.owner) + " has property: " + String.valueOf(this.owner) + " with invalidly named value: " + string);
/*     */         }
/*     */       } 
/*     */       
/* 149 */       if (this.namedProperties.containsKey(string)) {
/* 150 */         throw new IllegalArgumentException(String.valueOf(this.owner) + " has duplicate property: " + String.valueOf(this.owner));
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public StateManager<O, S> build(Function<O, S> defaultStateGetter, StateManager.Factory<O, S> factory) {
/* 157 */       return new StateManager<>(defaultStateGetter, this.owner, factory, this.namedProperties);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\state\StateManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */