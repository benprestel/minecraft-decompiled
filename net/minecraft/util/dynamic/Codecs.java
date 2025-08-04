/*     */ package net.minecraft.util.dynamic;
/*     */ 
/*     */ import com.google.common.collect.BiMap;
/*     */ import com.google.common.collect.HashBiMap;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.primitives.UnsignedBytes;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.authlib.properties.Property;
/*     */ import com.mojang.authlib.properties.PropertyMap;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.Decoder;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.Encoder;
/*     */ import com.mojang.serialization.JavaOps;
/*     */ import com.mojang.serialization.JsonOps;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.MapLike;
/*     */ import com.mojang.serialization.RecordBuilder;
/*     */ import com.mojang.serialization.codecs.BaseMapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.floats.FloatArrayList;
/*     */ import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
/*     */ import java.net.URI;
/*     */ import java.net.URISyntaxException;
/*     */ import java.time.Instant;
/*     */ import java.time.format.DateTimeFormatter;
/*     */ import java.time.temporal.TemporalAccessor;
/*     */ import java.util.Arrays;
/*     */ import java.util.Base64;
/*     */ import java.util.BitSet;
/*     */ import java.util.Collection;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.OptionalLong;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.IntFunction;
/*     */ import java.util.function.ToIntFunction;
/*     */ import java.util.regex.Pattern;
/*     */ import java.util.regex.PatternSyntaxException;
/*     */ import java.util.stream.LongStream;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtOps;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.StringHelper;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.util.math.ColorHelper;
/*     */ import org.apache.commons.lang3.StringEscapeUtils;
/*     */ import org.apache.commons.lang3.mutable.MutableObject;
/*     */ import org.joml.AxisAngle4f;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Matrix4fc;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Vector2f;
/*     */ import org.joml.Vector3f;
/*     */ import org.joml.Vector3i;
/*     */ import org.joml.Vector4f;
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
/*     */ public class Codecs
/*     */ {
/* 124 */   public static final Codec<JsonElement> JSON_ELEMENT = fromOps((DynamicOps<JsonElement>)JsonOps.INSTANCE); public static final Codec<Object> BASIC_OBJECT = fromOps((DynamicOps)JavaOps.INSTANCE); public static final Codec<NbtElement> NBT_ELEMENT = fromOps((DynamicOps<NbtElement>)NbtOps.INSTANCE); public static final Codec<Vector2f> VECTOR_2F; public static final Codec<Vector3f> VECTOR_3F; public static final Codec<Vector3i> VECTOR_3I; public static final Codec<Vector4f> VECTOR_4F; public static final Codec<Quaternionf> QUATERNION_F; public static final Codec<AxisAngle4f> AXIS_ANGLE_4F; public static final Codec<Quaternionf> ROTATION = Codec.withAlternative(QUATERNION_F, AXIS_ANGLE_4F.xmap(Quaternionf::new, AxisAngle4f::new)); public static final Codec<Matrix4fc> MATRIX_4F; public static final Codec<Integer> RGB; public static final Codec<Integer> ARGB; public static final Codec<Integer> UNSIGNED_BYTE; public static final Codec<Integer> NON_NEGATIVE_INT; public static final Codec<Integer> POSITIVE_INT; public static final Codec<Float> NON_NEGATIVE_FLOAT; public static final Codec<Float> POSITIVE_FLOAT; public static final Codec<Pattern> REGULAR_EXPRESSION; static { VECTOR_2F = Codec.FLOAT.listOf().comapFlatMap(list -> Util.decodeFixedLengthList(list, 2).map(()), vec2f -> List.of(Float.valueOf(vec2f.x()), Float.valueOf(vec2f.y()))); VECTOR_3F = Codec.FLOAT.listOf().comapFlatMap(list -> Util.decodeFixedLengthList(list, 3).map(()), vec3f -> List.of(Float.valueOf(vec3f.x()), Float.valueOf(vec3f.y()), Float.valueOf(vec3f.z()))); VECTOR_3I = Codec.INT.listOf().comapFlatMap(list -> Util.decodeFixedLengthList(list, 3).map(()), vec3i -> List.of(Integer.valueOf(vec3i.x()), Integer.valueOf(vec3i.y()), Integer.valueOf(vec3i.z()))); VECTOR_4F = Codec.FLOAT.listOf().comapFlatMap(list -> Util.decodeFixedLengthList(list, 4).map(()), vec4f -> List.of(Float.valueOf(vec4f.x()), Float.valueOf(vec4f.y()), Float.valueOf(vec4f.z()), Float.valueOf(vec4f.w()))); QUATERNION_F = Codec.FLOAT.listOf().comapFlatMap(list -> Util.decodeFixedLengthList(list, 4).map(()), quaternion -> List.of(Float.valueOf(quaternion.x), Float.valueOf(quaternion.y), Float.valueOf(quaternion.z), Float.valueOf(quaternion.w))); AXIS_ANGLE_4F = RecordCodecBuilder.create(instance -> instance.group((App)Codec.FLOAT.fieldOf("angle").forGetter(()), (App)VECTOR_3F.fieldOf("axis").forGetter(())).apply((Applicative)instance, AxisAngle4f::new)); } static { MATRIX_4F = Codec.FLOAT.listOf().comapFlatMap(list -> Util.decodeFixedLengthList(list, 16).map(()), matrix -> { FloatArrayList floatArrayList = new FloatArrayList(16); for (int i = 0; i < 16; i++) floatArrayList.add(matrix.getRowColumn(i >> 2, i & 0x3));  return (List)floatArrayList; }); RGB = Codec.withAlternative((Codec)Codec.INT, VECTOR_3F, vec3f -> Integer.valueOf(ColorHelper.fromFloats(1.0F, vec3f.x(), vec3f.y(), vec3f.z()))); ARGB = Codec.withAlternative((Codec)Codec.INT, VECTOR_4F, vec4f -> Integer.valueOf(ColorHelper.fromFloats(vec4f.w(), vec4f.x(), vec4f.y(), vec4f.z()))); UNSIGNED_BYTE = Codec.BYTE.flatComapMap(UnsignedBytes::toInt, value -> (value.intValue() > 255) ? DataResult.error(()) : DataResult.success(Byte.valueOf(value.byteValue())));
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
/* 157 */     NON_NEGATIVE_INT = rangedInt(0, 2147483647, v -> "Value must be non-negative: " + v);
/* 158 */     POSITIVE_INT = rangedInt(1, 2147483647, v -> "Value must be positive: " + v);
/* 159 */     NON_NEGATIVE_FLOAT = rangedInclusiveFloat(0.0F, Float.MAX_VALUE, v -> "Value must be non-negative: " + v);
/* 160 */     POSITIVE_FLOAT = rangedFloat(0.0F, Float.MAX_VALUE, v -> "Value must be positive: " + v); REGULAR_EXPRESSION = Codec.STRING.comapFlatMap(pattern -> {
/*     */           
/*     */           try {
/*     */             return DataResult.success(Pattern.compile(pattern));
/* 164 */           } catch (PatternSyntaxException patternSyntaxException) {
/*     */             return DataResult.error(());
/*     */           } 
/*     */         }Pattern::pattern); }
/*     */    public static final Codec<Instant> INSTANT = formattedTime(DateTimeFormatter.ISO_INSTANT).xmap(Instant::from, Function.identity()); public static final Codec<byte[]> BASE_64; public static final Codec<String> ESCAPED_STRING; public static final Codec<TagEntryId> TAG_ENTRY_ID; public static final Function<Optional<Long>, OptionalLong> OPTIONAL_OF_LONG_TO_OPTIONAL_LONG; public static final Function<OptionalLong, Optional<Long>> OPTIONAL_LONG_TO_OPTIONAL_OF_LONG; public static final Codec<BitSet> BIT_SET; private static final Codec<Property> GAME_PROFILE_PROPERTY; public static final Codec<PropertyMap> GAME_PROFILE_PROPERTY_MAP; public static final Codec<String> PLAYER_NAME; private static final MapCodec<GameProfile> GAME_PROFILE; public static final Codec<GameProfile> GAME_PROFILE_WITH_PROPERTIES; public static final Codec<String> NON_EMPTY_STRING; public static final Codec<Integer> CODEPOINT; public static final Codec<String> IDENTIFIER_PATH; public static final Codec<URI> URI; public static final Codec<String> CHAT_TEXT; static {
/*     */     BASE_64 = Codec.STRING.comapFlatMap(encoded -> {
/*     */           try {
/*     */             return DataResult.success(Base64.getDecoder().decode(encoded));
/* 172 */           } catch (IllegalArgumentException illegalArgumentException) {
/*     */             return DataResult.error(());
/*     */           } 
/*     */         }data -> Base64.getEncoder().encodeToString(data));
/*     */     
/* 177 */     ESCAPED_STRING = Codec.STRING.comapFlatMap(string -> DataResult.success(StringEscapeUtils.unescapeJava(string)), StringEscapeUtils::escapeJava); TAG_ENTRY_ID = Codec.STRING.comapFlatMap(tagEntry -> tagEntry.startsWith("#") ? Identifier.validate(tagEntry.substring(1)).map(()) : Identifier.validate(tagEntry).map(()), TagEntryId::asString);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 185 */     OPTIONAL_OF_LONG_TO_OPTIONAL_LONG = (optional -> (OptionalLong)optional.map(OptionalLong::of).orElseGet(OptionalLong::empty));
/*     */     
/* 187 */     OPTIONAL_LONG_TO_OPTIONAL_OF_LONG = (optionalLong -> optionalLong.isPresent() ? Optional.<Long>of(Long.valueOf(optionalLong.getAsLong())) : Optional.empty()); BIT_SET = Codec.LONG_STREAM.xmap(stream -> BitSet.valueOf(stream.toArray()), set -> Arrays.stream(set.toLongArray()));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 192 */     GAME_PROFILE_PROPERTY = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("name").forGetter(Property::name), (App)Codec.STRING.fieldOf("value").forGetter(Property::value), (App)Codec.STRING.lenientOptionalFieldOf("signature").forGetter(())).apply((Applicative)instance, ())); GAME_PROFILE_PROPERTY_MAP = Codec.either((Codec)Codec.unboundedMap((Codec)Codec.STRING, Codec.STRING.listOf()), GAME_PROFILE_PROPERTY.listOf()).xmap(either -> { PropertyMap propertyMap = new PropertyMap(); either.ifLeft(()).ifRight(()); return propertyMap; }properties -> Either.right(properties.values().stream().toList())); PLAYER_NAME = Codec.string(0, 16).validate(name -> StringHelper.isValidPlayerName(name) ? DataResult.success(name) : DataResult.error(()));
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
/* 222 */     GAME_PROFILE = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Uuids.CODEC.fieldOf("id").forGetter(GameProfile::getId), (App)PLAYER_NAME.fieldOf("name").forGetter(GameProfile::getName)).apply((Applicative)instance, GameProfile::new));
/*     */ 
/*     */ 
/*     */     
/* 226 */     GAME_PROFILE_WITH_PROPERTIES = RecordCodecBuilder.create(instance -> instance.group((App)GAME_PROFILE.forGetter(Function.identity()), (App)GAME_PROFILE_PROPERTY_MAP.lenientOptionalFieldOf("properties", new PropertyMap()).forGetter(GameProfile::getProperties)).apply((Applicative)instance, ()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 236 */     NON_EMPTY_STRING = Codec.STRING.validate(string -> string.isEmpty() ? DataResult.error(()) : DataResult.success(string)); CODEPOINT = Codec.STRING.comapFlatMap(string -> { int[] is = string.codePoints().toArray(); return (is.length != 1) ? DataResult.error(()) : DataResult.success(Integer.valueOf(is[0])); }Character::toString); IDENTIFIER_PATH = Codec.STRING.validate(path -> !Identifier.isPathValid(path) ? DataResult.error(()) : DataResult.success(path)); URI = Codec.STRING.comapFlatMap(value -> {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           try {
/*     */ 
/*     */ 
/*     */             
/*     */             return DataResult.success(Util.validateUri(value));
/* 248 */           } catch (URISyntaxException uRISyntaxException) {
/*     */             Objects.requireNonNull(uRISyntaxException);
/*     */             return DataResult.error(uRISyntaxException::getMessage);
/*     */           } 
/*     */         }URI::toString);
/*     */     CHAT_TEXT = Codec.STRING.validate(s -> {
/*     */           for (int i = 0; i < s.length(); i++) {
/*     */             char c = s.charAt(i);
/*     */             if (!StringHelper.isValidChar(c))
/*     */               return DataResult.error(()); 
/*     */           } 
/*     */           return DataResult.success(s);
/*     */         });
/*     */   }
/*     */   
/*     */   public static <T> Codec<T> fromOps(DynamicOps<T> ops) {
/* 264 */     return Codec.PASSTHROUGH.xmap(dynamic -> dynamic.convert(dynamicOps).getValue(), object -> new Dynamic(dynamicOps, object));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <P, I> Codec<I> createCodecForPairObject(Codec<P> codec, String leftFieldName, String rightFieldName, BiFunction<P, P, DataResult<I>> combineFunction, Function<I, P> leftFunction, Function<I, P> rightFunction) {
/* 275 */     Codec<I> codec2 = Codec.list(codec).comapFlatMap(list -> Util.decodeFixedLengthList(list, 2).flatMap(()), pair -> ImmutableList.of(function.apply(pair), function2.apply(pair)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 285 */     Codec<I> codec3 = RecordCodecBuilder.create(instance -> instance.group((App)codec.fieldOf(string).forGetter(Pair::getFirst), (App)codec.fieldOf(string2).forGetter(Pair::getSecond)).apply((Applicative)instance, Pair::of)).comapFlatMap(pair -> (DataResult)biFunction.apply(pair.getFirst(), pair.getSecond()), pair -> Pair.of(function.apply(pair), function2.apply(pair)));
/*     */     
/* 287 */     Codec<I> codec4 = Codec.withAlternative(codec2, codec3);
/* 288 */     return Codec.either(codec, codec4).comapFlatMap(either -> (DataResult)either.map((), DataResult::success), pair -> {
/*     */           P object = function.apply(pair);
/*     */           P object2 = function2.apply(pair);
/*     */           return Objects.equals(object, object2) ? Either.left(object) : Either.right(pair);
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public static <A> Codec.ResultFunction<A> orElsePartial(A object) {
/* 297 */     return new Codec.ResultFunction<A>(object)
/*     */       {
/*     */         public <T> DataResult<Pair<A, T>> apply(DynamicOps<T> ops, T input, DataResult<Pair<A, T>> result) {
/* 300 */           MutableObject<String> mutableObject = new MutableObject();
/* 301 */           Objects.requireNonNull(mutableObject); Optional<Pair<A, T>> optional = result.resultOrPartial(mutableObject::setValue);
/* 302 */           return optional.isPresent() ? result : DataResult.error(() -> "(" + (String)mutableObject.getValue() + " -> using default)", Pair.of(this.field_35173, input));
/*     */         }
/*     */ 
/*     */         
/*     */         public <T> DataResult<T> coApply(DynamicOps<T> ops, A input, DataResult<T> result) {
/* 307 */           return result;
/*     */         }
/*     */         
/*     */         public String toString() {
/* 311 */           return "OrElsePartial[" + String.valueOf(this.field_35173) + "]";
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public static <E> Codec<E> rawIdChecked(ToIntFunction<E> elementToRawId, IntFunction<E> rawIdToElement, int errorRawId) {
/* 317 */     return Codec.INT.flatXmap(rawId -> (DataResult)Optional.ofNullable(intFunction.apply(rawId.intValue())).map(DataResult::success).orElseGet(()), element -> {
/*     */           int j = toIntFunction.applyAsInt(element);
/*     */           return (j == i) ? DataResult.error(()) : DataResult.success(Integer.valueOf(j));
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <I, E> Codec<E> idChecked(Codec<I> idCodec, Function<I, E> idToElement, Function<E, I> elementToId) {
/* 330 */     return idCodec.flatXmap(id -> {
/*     */           E object = function.apply(id);
/*     */           return (object == null) ? DataResult.error(()) : DataResult.success(object);
/*     */         }element -> {
/*     */           I object = function.apply(element);
/*     */           return (object == null) ? DataResult.error(()) : DataResult.success(object);
/*     */         });
/*     */   }
/*     */   
/*     */   public static <E> Codec<E> orCompressed(Codec<E> uncompressedCodec, Codec<E> compressedCodec) {
/* 340 */     return new Codec<E>(compressedCodec, uncompressedCodec)
/*     */       {
/*     */         public <T> DataResult<T> encode(E input, DynamicOps<T> ops, T prefix) {
/* 343 */           return ops.compressMaps() ? this.field_35662.encode(input, ops, prefix) : this.field_35663.encode(input, ops, prefix);
/*     */         }
/*     */ 
/*     */         
/*     */         public <T> DataResult<Pair<E, T>> decode(DynamicOps<T> ops, T input) {
/* 348 */           return ops.compressMaps() ? this.field_35662.decode(ops, input) : this.field_35663.decode(ops, input);
/*     */         }
/*     */         
/*     */         public String toString() {
/* 352 */           return String.valueOf(this.field_35663) + " orCompressed " + String.valueOf(this.field_35663);
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public static <E> MapCodec<E> orCompressed(MapCodec<E> uncompressedCodec, MapCodec<E> compressedCodec) {
/* 358 */     return new MapCodec<E>(compressedCodec, uncompressedCodec)
/*     */       {
/*     */         public <T> RecordBuilder<T> encode(E input, DynamicOps<T> ops, RecordBuilder<T> prefix) {
/* 361 */           return ops.compressMaps() ? this.field_46237.encode(input, ops, prefix) : this.field_46238.encode(input, ops, prefix);
/*     */         }
/*     */ 
/*     */         
/*     */         public <T> DataResult<E> decode(DynamicOps<T> ops, MapLike<T> input) {
/* 366 */           return ops.compressMaps() ? this.field_46237.decode(ops, input) : this.field_46238.decode(ops, input);
/*     */         }
/*     */ 
/*     */         
/*     */         public <T> Stream<T> keys(DynamicOps<T> ops) {
/* 371 */           return this.field_46237.keys(ops);
/*     */         }
/*     */         
/*     */         public String toString() {
/* 375 */           return String.valueOf(this.field_46238) + " orCompressed " + String.valueOf(this.field_46238);
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public static <E> Codec<E> withLifecycle(Codec<E> originalCodec, Function<E, Lifecycle> entryLifecycleGetter, Function<E, Lifecycle> lifecycleGetter) {
/* 381 */     return originalCodec.mapResult(new Codec.ResultFunction<E>(entryLifecycleGetter, lifecycleGetter)
/*     */         {
/*     */           public <T> DataResult<Pair<E, T>> apply(DynamicOps<T> ops, T input, DataResult<Pair<E, T>> result) {
/* 384 */             return result.result().map(pair -> dataResult.setLifecycle(function.apply(pair.getFirst()))).orElse(result);
/*     */           }
/*     */ 
/*     */           
/*     */           public <T> DataResult<T> coApply(DynamicOps<T> ops, E input, DataResult<T> result) {
/* 389 */             return result.setLifecycle(this.field_35665.apply(input));
/*     */           }
/*     */           
/*     */           public String toString() {
/* 393 */             return "WithLifecycle[" + String.valueOf(this.field_35664) + " " + String.valueOf(this.field_35665) + "]";
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public static <E> Codec<E> withLifecycle(Codec<E> originalCodec, Function<E, Lifecycle> lifecycleGetter) {
/* 399 */     return withLifecycle(originalCodec, lifecycleGetter, lifecycleGetter);
/*     */   }
/*     */   
/*     */   public static <K, V> StrictUnboundedMapCodec<K, V> strictUnboundedMap(Codec<K> keyCodec, Codec<V> elementCodec) {
/* 403 */     return new StrictUnboundedMapCodec<>(keyCodec, elementCodec);
/*     */   }
/*     */   
/*     */   public static <E> Codec<List<E>> listOrSingle(Codec<E> entryCodec) {
/* 407 */     return listOrSingle(entryCodec, entryCodec.listOf());
/*     */   }
/*     */   
/*     */   public static <E> Codec<List<E>> listOrSingle(Codec<E> entryCodec, Codec<List<E>> listCodec) {
/* 411 */     return Codec.either(listCodec, entryCodec)
/* 412 */       .xmap(either -> (List)either.map((), List::of), list -> (list.size() == 1) ? Either.right(list.getFirst()) : Either.left(list));
/*     */   }
/*     */   
/*     */   private static Codec<Integer> rangedInt(int min, int max, Function<Integer, String> messageFactory) {
/* 416 */     return Codec.INT.validate(value -> 
/*     */         
/* 418 */         (value.compareTo(Integer.valueOf(i)) >= 0 && value.compareTo(Integer.valueOf(j)) <= 0) ? DataResult.success(value) : DataResult.error(()));
/*     */   }
/*     */ 
/*     */   
/*     */   public static Codec<Integer> rangedInt(int min, int max) {
/* 423 */     return rangedInt(min, max, value -> "Value must be within range [" + i + ";" + j + "]: " + value);
/*     */   }
/*     */   
/*     */   private static Codec<Float> rangedInclusiveFloat(float minInclusive, float maxInclusive, Function<Float, String> messageFactory) {
/* 427 */     return Codec.FLOAT.validate(value -> 
/*     */         
/* 429 */         (value.compareTo(Float.valueOf(f)) >= 0 && value.compareTo(Float.valueOf(g)) <= 0) ? DataResult.success(value) : DataResult.error(()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Codec<Float> rangedFloat(float minExclusive, float maxInclusive, Function<Float, String> messageFactory) {
/* 436 */     return Codec.FLOAT.validate(value -> 
/*     */         
/* 438 */         (value.compareTo(Float.valueOf(f)) > 0 && value.compareTo(Float.valueOf(g)) <= 0) ? DataResult.success(value) : DataResult.error(()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Codec<Float> rangedInclusiveFloat(float minInclusive, float maxInclusive) {
/* 445 */     return rangedInclusiveFloat(minInclusive, maxInclusive, value -> "Value must be within range [" + f + ";" + g + "]: " + value);
/*     */   }
/*     */   
/*     */   public static <T> Codec<List<T>> nonEmptyList(Codec<List<T>> originalCodec) {
/* 449 */     return originalCodec.validate(list -> list.isEmpty() ? DataResult.error(()) : DataResult.success(list));
/*     */   }
/*     */   
/*     */   public static <T> Codec<RegistryEntryList<T>> nonEmptyEntryList(Codec<RegistryEntryList<T>> originalCodec) {
/* 453 */     return originalCodec.validate(entryList -> entryList.getStorage().right().filter(List::isEmpty).isPresent() ? DataResult.error(()) : DataResult.success(entryList));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <M extends Map<?, ?>> Codec<M> nonEmptyMap(Codec<M> originalCodec) {
/* 461 */     return originalCodec.validate(map -> map.isEmpty() ? DataResult.error(()) : DataResult.success(map));
/*     */   }
/*     */   
/*     */   class ContextRetrievalCodec extends MapCodec<E> {
/*     */     ContextRetrievalCodec(Function retriever) {}
/*     */     
/*     */     public <T> RecordBuilder<T> encode(E input, DynamicOps<T> ops, RecordBuilder<T> prefix) {
/* 468 */       return prefix;
/*     */     }
/*     */ 
/*     */     
/*     */     public <T> DataResult<E> decode(DynamicOps<T> ops, MapLike<T> input) {
/* 473 */       return this.retriever.apply(ops);
/*     */     }
/*     */     
/*     */     public String toString() {
/* 477 */       return "ContextRetrievalCodec[" + String.valueOf(this.retriever) + "]";
/*     */     }
/*     */ 
/*     */     
/*     */     public <T> Stream<T> keys(DynamicOps<T> ops) {
/* 482 */       return Stream.empty();
/*     */     } }
/*     */   
/*     */   public static <E> MapCodec<E> createContextRetrievalCodec(Function<DynamicOps<?>, DataResult<E>> retriever) {
/* 486 */     return new ContextRetrievalCodec(retriever);
/*     */   }
/*     */   
/*     */   public static <E, L extends Collection<E>, T> Function<L, DataResult<L>> createEqualTypeChecker(Function<E, T> typeGetter) {
/* 490 */     return collection -> {
/*     */         Iterator<E> iterator = collection.iterator();
/*     */         if (iterator.hasNext()) {
/*     */           T object = (T)function.apply(iterator.next());
/*     */           while (iterator.hasNext()) {
/*     */             E object2 = iterator.next();
/*     */             T object3 = function.apply(object2);
/*     */             if (object3 != object) {
/*     */               return DataResult.error(());
/*     */             }
/*     */           } 
/*     */         } 
/*     */         return DataResult.success(collection, Lifecycle.stable());
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static <A> Codec<A> exceptionCatching(Codec<A> codec) {
/* 509 */     return Codec.of((Encoder)codec, new Decoder<A>(codec)
/*     */         {
/*     */           public <T> DataResult<Pair<A, T>> decode(DynamicOps<T> ops, T input) {
/*     */             try {
/* 513 */               return this.field_38082.decode(ops, input);
/* 514 */             } catch (Exception exception) {
/* 515 */               return DataResult.error(() -> "Caught exception decoding " + String.valueOf(object) + ": " + exception.getMessage());
/*     */             } 
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public static Codec<TemporalAccessor> formattedTime(DateTimeFormatter formatter) {
/* 522 */     Objects.requireNonNull(formatter); return Codec.STRING.comapFlatMap(string -> {
/*     */           try {
/*     */             return DataResult.success(dateTimeFormatter.parse(string));
/* 525 */           } catch (Exception exception) {
/*     */             Objects.requireNonNull(exception);
/*     */             return DataResult.error(exception::getMessage);
/*     */           } 
/*     */         }formatter::format);
/*     */   }
/*     */   public static MapCodec<OptionalLong> optionalLong(MapCodec<Optional<Long>> codec) {
/* 532 */     return codec.xmap(OPTIONAL_OF_LONG_TO_OPTIONAL_LONG, OPTIONAL_LONG_TO_OPTIONAL_OF_LONG);
/*     */   }
/*     */   
/*     */   public static <K, V> Codec<Map<K, V>> map(Codec<Map<K, V>> codec, int maxLength) {
/* 536 */     return codec.validate(map -> (map.size() > i) ? DataResult.error(()) : DataResult.success(map));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> Codec<Object2BooleanMap<T>> object2BooleanMap(Codec<T> keyCodec) {
/* 544 */     return Codec.unboundedMap(keyCodec, (Codec)Codec.BOOL).xmap(it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap::new, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap::new);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static <K, V> MapCodec<V> parameters(String typeKey, String parametersKey, Codec<K> typeCodec, Function<? super V, ? extends K> typeGetter, Function<? super K, ? extends Codec<? extends V>> parametersCodecGetter) {
/* 555 */     return new MapCodec<V>(typeKey, parametersKey, typeCodec, parametersCodecGetter, typeGetter)
/*     */       {
/*     */         public <T> Stream<T> keys(DynamicOps<T> ops) {
/* 558 */           return Stream.of((T[])new Object[] { ops.createString(this.field_47219), ops.createString(this.field_47220) });
/*     */         }
/*     */ 
/*     */         
/*     */         public <T> DataResult<V> decode(DynamicOps<T> ops, MapLike<T> input) {
/* 563 */           T object = (T)input.get(this.field_47219);
/* 564 */           return (object == null) ? DataResult.error(() -> "Missing \"" + string + "\" in: " + String.valueOf(mapLike)) : this.field_47221.decode(ops, object).flatMap(pair -> {
/*     */                 Objects.requireNonNull(dynamicOps);
/*     */                 T object = Objects.requireNonNullElseGet((T)mapLike.get(string), dynamicOps::emptyMap);
/*     */                 return ((Codec)function.apply(pair.getFirst())).decode(dynamicOps, object).map(Pair::getFirst);
/*     */               });
/*     */         }
/*     */         
/*     */         public <T> RecordBuilder<T> encode(V input, DynamicOps<T> ops, RecordBuilder<T> prefix) {
/* 572 */           K object = this.field_47223.apply(input);
/* 573 */           prefix.add(this.field_47219, this.field_47221.encodeStart(ops, object));
/* 574 */           DataResult<T> dataResult = encode(this.field_47222.apply(object), input, ops);
/* 575 */           if (dataResult.result().isEmpty() || !Objects.equals(dataResult.result().get(), ops.emptyMap())) {
/* 576 */             prefix.add(this.field_47220, dataResult);
/*     */           }
/*     */           
/* 579 */           return prefix;
/*     */         }
/*     */         
/*     */         private <T, V2 extends V> DataResult<T> encode(Codec<V2> codec, V value, DynamicOps<T> ops) {
/* 583 */           return codec.encodeStart(ops, value);
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public static <A> Codec<Optional<A>> optional(Codec<A> codec) {
/* 589 */     return new Codec<Optional<A>>(codec)
/*     */       {
/*     */         public <T> DataResult<Pair<Optional<A>, T>> decode(DynamicOps<T> ops, T input) {
/* 592 */           return isEmpty(ops, input) ? DataResult.success(Pair.of(Optional.empty(), input)) : this.field_50110.decode(ops, input).map(pair -> pair.mapFirst(Optional::of));
/*     */         }
/*     */         
/*     */         private static <T> boolean isEmpty(DynamicOps<T> ops, T input) {
/* 596 */           Optional<MapLike<T>> optional = ops.getMap(input).result();
/* 597 */           return (optional.isPresent() && ((MapLike)optional.get()).entries().findAny().isEmpty());
/*     */         }
/*     */         
/*     */         public <T> DataResult<T> encode(Optional<A> optional, DynamicOps<T> dynamicOps, T object) {
/* 601 */           return optional.isEmpty() ? DataResult.success(dynamicOps.emptyMap()) : this.field_50110.encode(optional.get(), dynamicOps, object);
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public static <E extends Enum<E>> Codec<E> enumByName(Function<String, E> valueOf) {
/* 608 */     return Codec.STRING.comapFlatMap(id -> {
/*     */           try {
/*     */             return DataResult.success(function.apply(id));
/* 611 */           } catch (IllegalArgumentException illegalArgumentException) {
/*     */             return DataResult.error(());
/*     */           } 
/*     */         }Enum::toString);
/*     */   }
/*     */   
/*     */   public static class IdMapper<I, V> {
/*     */     private final BiMap<I, V> values = (BiMap<I, V>)HashBiMap.create();
/*     */     
/*     */     public Codec<V> getCodec(Codec<I> idCodec) {
/* 621 */       BiMap<V, I> biMap = this.values.inverse();
/* 622 */       Objects.requireNonNull(this.values); Objects.requireNonNull(biMap); return Codecs.idChecked(idCodec, this.values::get, biMap::get);
/*     */     }
/*     */     
/*     */     public IdMapper<I, V> put(I id, V value) {
/* 626 */       Objects.requireNonNull(value, () -> "Value for " + String.valueOf(object) + " is null");
/* 627 */       this.values.put(id, value);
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
/* 679 */       return this; } } public static final class StrictUnboundedMapCodec<K, V> extends Record implements Codec<Map<K, V>>, BaseMapCodec<K, V> { private final Codec<K> keyCodec; private final Codec<V> elementCodec; public <T> DataResult<Map<K, V>> decode(DynamicOps<T> ops, MapLike<T> input) { ImmutableMap.Builder<K, V> builder = ImmutableMap.builder(); for (Pair<T, T> pair : (Iterable<Pair<T, T>>)input.entries().toList()) { DataResult<K> dataResult = keyCodec().parse(ops, pair.getFirst()); DataResult<V> dataResult2 = elementCodec().parse(ops, pair.getSecond()); DataResult<Pair<K, V>> dataResult3 = dataResult.apply2stable(Pair::of, dataResult2); Optional<DataResult.Error<Pair<K, V>>> optional = dataResult3.error(); if (optional.isPresent()) { String string = ((DataResult.Error)optional.get()).message(); return DataResult.error(() -> dataResult.result().isPresent() ? ("Map entry '" + String.valueOf(dataResult.result().get()) + "' : " + string) : string); }  if (dataResult3.result().isPresent()) { Pair<K, V> pair2 = dataResult3.result().get(); builder.put(pair2.getFirst(), pair2.getSecond()); continue; }  return DataResult.error(() -> "Empty or invalid map contents are not allowed"); }  ImmutableMap immutableMap = builder.build(); return DataResult.success(immutableMap); } public <T> DataResult<Pair<Map<K, V>, T>> decode(DynamicOps<T> ops, T input) { return ops.getMap(input).setLifecycle(Lifecycle.stable()).flatMap(map -> decode(dynamicOps, map)).map(map -> Pair.of(map, object)); } public <T> DataResult<T> encode(Map<K, V> map, DynamicOps<T> dynamicOps, T object) { return encode(map, dynamicOps, dynamicOps.mapBuilder()).build(object); } public String toString() { return "StrictUnboundedMapCodec[" + String.valueOf(this.keyCodec) + " -> " + String.valueOf(this.elementCodec) + "]"; } public StrictUnboundedMapCodec(Codec<K> keyCodec, Codec<V> elementCodec) { this.keyCodec = keyCodec; this.elementCodec = elementCodec; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/dynamic/Codecs$StrictUnboundedMapCodec;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/dynamic/Codecs$StrictUnboundedMapCodec;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/dynamic/Codecs$StrictUnboundedMapCodec<TK;TV;>; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/dynamic/Codecs$StrictUnboundedMapCodec;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/dynamic/Codecs$StrictUnboundedMapCodec;
/*     */       //   0	8	1	o	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/* 679 */       //   0	8	0	this	Lnet/minecraft/util/dynamic/Codecs$StrictUnboundedMapCodec<TK;TV;>; } public Codec<K> keyCodec() { return this.keyCodec; } public Codec<V> elementCodec() { return this.elementCodec; } } public static final class TagEntryId extends Record { private String asString() { return this.tag ? ("#" + String.valueOf(this.id)) : this.id.toString(); }
/*     */ 
/*     */     
/*     */     private final Identifier id;
/*     */     private final boolean tag;
/*     */     
/*     */     public TagEntryId(Identifier identifier, boolean bl) {
/*     */       this.id = identifier;
/*     */       this.tag = bl;
/*     */     }
/*     */     
/*     */     public String toString() {
/*     */       return asString();
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/dynamic/Codecs$TagEntryId;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/dynamic/Codecs$TagEntryId;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/dynamic/Codecs$TagEntryId;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/dynamic/Codecs$TagEntryId;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Identifier id() {
/*     */       return this.id;
/*     */     }
/*     */     
/*     */     public boolean tag() {
/*     */       return this.tag;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\dynamic\Codecs.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */