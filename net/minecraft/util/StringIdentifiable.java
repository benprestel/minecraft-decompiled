/*     */ package net.minecraft.util;
/*     */ 
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.Keyable;
/*     */ import java.util.Arrays;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.function.ToIntFunction;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.util.dynamic.Codecs;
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
/*     */ public interface StringIdentifiable
/*     */ {
/*     */   public static final int CACHED_MAP_THRESHOLD = 16;
/*     */   
/*     */   static <E extends Enum<E> & StringIdentifiable> EnumCodec<E> createCodec(Supplier<E[]> enumValues) {
/*  39 */     return createCodec(enumValues, id -> id);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <E extends Enum<E> & StringIdentifiable> EnumCodec<E> createCodec(Supplier<E[]> enumValues, Function<String, String> valueNameTransformer) {
/*  50 */     Enum[] arrayOfEnum = (Enum[])enumValues.get();
/*  51 */     Function<String, E> function = createMapper((E[])arrayOfEnum, valueNameTransformer);
/*  52 */     return new EnumCodec<>((E[])arrayOfEnum, function);
/*     */   }
/*     */   
/*     */   static <T extends StringIdentifiable> Codec<T> createBasicCodec(Supplier<T[]> values) {
/*  56 */     StringIdentifiable[] arrayOfStringIdentifiable = (StringIdentifiable[])values.get();
/*  57 */     Function<String, T> function = createMapper((T[])arrayOfStringIdentifiable, valueName -> valueName);
/*  58 */     ToIntFunction<T> toIntFunction = Util.lastIndexGetter(Arrays.asList((T[])arrayOfStringIdentifiable));
/*  59 */     return new BasicCodec<>((T[])arrayOfStringIdentifiable, function, toIntFunction);
/*     */   }
/*     */   
/*     */   static <T extends StringIdentifiable> Function<String, T> createMapper(T[] values, Function<String, String> valueNameTransformer) {
/*  63 */     if (values.length > 16) {
/*     */       
/*  65 */       Map<String, T> map = (Map<String, T>)Arrays.<T>stream(values).collect(Collectors.toMap(value -> (String)function.apply(value.asString()), value -> value));
/*  66 */       return name -> (name == null) ? null : (StringIdentifiable)map.get(name);
/*     */     } 
/*  68 */     return name -> {
/*     */         for (StringIdentifiable stringIdentifiable : stringIdentifiables) {
/*     */           if (((String)function.apply(stringIdentifiable.asString())).equals(name)) {
/*     */             return stringIdentifiable;
/*     */           }
/*     */         } 
/*     */         return null;
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   static Keyable toKeyable(StringIdentifiable[] values)
/*     */   {
/*  81 */     return new Keyable(values)
/*     */       {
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
/*     */         public <T> Stream<T> keys(DynamicOps<T> ops)
/*     */         {
/* 127 */           Objects.requireNonNull(ops); return Arrays.<StringIdentifiable>stream(this.field_35666).map(StringIdentifiable::asString).map(ops::createString); } }; } String asString(); public static class BasicCodec<S extends StringIdentifiable> implements Codec<S> { private final Codec<S> codec; public BasicCodec(S[] values, Function<String, S> idToIdentifiable, ToIntFunction<S> identifiableToOrdinal) { this.codec = Codecs.orCompressed(Codec.stringResolver(StringIdentifiable::asString, idToIdentifiable), Codecs.rawIdChecked(identifiableToOrdinal, ordinal -> (ordinal >= 0 && ordinal < stringIdentifiables.length) ? stringIdentifiables[ordinal] : null, -1)); } public <T> DataResult<Pair<S, T>> decode(DynamicOps<T> ops, T input) { return this.codec.decode(ops, input); } public <T> DataResult<T> encode(S stringIdentifiable, DynamicOps<T> dynamicOps, T object) { return this.codec.encode(stringIdentifiable, dynamicOps, object); } } public static class EnumCodec<E extends Enum<E> & StringIdentifiable> extends BasicCodec<E> { public E byId(@Nullable String id, Supplier<? extends E> fallbackSupplier) { return (E)Objects.<Enum>requireNonNullElseGet((Enum)byId(id), fallbackSupplier); }
/*     */ 
/*     */     
/*     */     private final Function<String, E> idToIdentifiable;
/*     */     
/*     */     public EnumCodec(E[] values, Function<String, E> idToIdentifiable) {
/*     */       super(values, idToIdentifiable, enum_ -> ((Enum)enum_).ordinal());
/*     */       this.idToIdentifiable = idToIdentifiable;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public E byId(@Nullable String id) {
/*     */       return this.idToIdentifiable.apply(id);
/*     */     }
/*     */     
/*     */     public E byId(@Nullable String id, E fallback) {
/*     */       return (E)Objects.<Enum>requireNonNullElse((Enum)byId(id), (Enum)fallback);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\StringIdentifiable.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */