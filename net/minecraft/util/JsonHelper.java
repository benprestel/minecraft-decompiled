/*     */ package net.minecraft.util;
/*     */ 
/*     */ import com.google.gson.Gson;
/*     */ import com.google.gson.GsonBuilder;
/*     */ import com.google.gson.JsonArray;
/*     */ import com.google.gson.JsonDeserializationContext;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.google.gson.JsonParseException;
/*     */ import com.google.gson.JsonPrimitive;
/*     */ import com.google.gson.JsonSyntaxException;
/*     */ import com.google.gson.Strictness;
/*     */ import com.google.gson.internal.Streams;
/*     */ import com.google.gson.reflect.TypeToken;
/*     */ import com.google.gson.stream.JsonReader;
/*     */ import com.google.gson.stream.JsonWriter;
/*     */ import java.io.IOException;
/*     */ import java.io.Reader;
/*     */ import java.io.StringReader;
/*     */ import java.io.StringWriter;
/*     */ import java.io.UncheckedIOException;
/*     */ import java.math.BigDecimal;
/*     */ import java.math.BigInteger;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import org.apache.commons.lang3.StringUtils;
/*     */ import org.jetbrains.annotations.Contract;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JsonHelper
/*     */ {
/*     */   private static final Gson GSON = (new GsonBuilder()).create();
/*     */   
/*     */   public static boolean hasString(JsonObject object, String element) {
/*  43 */     return !hasPrimitive(object, element) ? false : object.getAsJsonPrimitive(element).isString();
/*     */   }
/*     */   
/*     */   public static boolean isString(JsonElement element) {
/*  47 */     return !element.isJsonPrimitive() ? false : element.getAsJsonPrimitive().isString();
/*     */   }
/*     */   
/*     */   public static boolean hasNumber(JsonObject object, String element) {
/*  51 */     return !hasPrimitive(object, element) ? false : object.getAsJsonPrimitive(element).isNumber();
/*     */   }
/*     */   
/*     */   public static boolean isNumber(JsonElement element) {
/*  55 */     return !element.isJsonPrimitive() ? false : element.getAsJsonPrimitive().isNumber();
/*     */   }
/*     */   
/*     */   public static boolean hasBoolean(JsonObject object, String element) {
/*  59 */     return !hasPrimitive(object, element) ? false : object.getAsJsonPrimitive(element).isBoolean();
/*     */   }
/*     */   
/*     */   public static boolean isBoolean(JsonElement object) {
/*  63 */     return !object.isJsonPrimitive() ? false : object.getAsJsonPrimitive().isBoolean();
/*     */   }
/*     */   
/*     */   public static boolean hasArray(JsonObject object, String element) {
/*  67 */     return !hasElement(object, element) ? false : object.get(element).isJsonArray();
/*     */   }
/*     */   
/*     */   public static boolean hasJsonObject(JsonObject object, String element) {
/*  71 */     return !hasElement(object, element) ? false : object.get(element).isJsonObject();
/*     */   }
/*     */   
/*     */   public static boolean hasPrimitive(JsonObject object, String element) {
/*  75 */     return !hasElement(object, element) ? false : object.get(element).isJsonPrimitive();
/*     */   }
/*     */   
/*     */   public static boolean hasElement(@Nullable JsonObject object, String element) {
/*  79 */     return (object == null) ? false : ((object.get(element) != null));
/*     */   }
/*     */   
/*     */   public static JsonElement getElement(JsonObject object, String name) {
/*  83 */     JsonElement jsonElement = object.get(name);
/*  84 */     if (jsonElement == null || jsonElement.isJsonNull())
/*     */     {
/*     */       
/*  87 */       throw new JsonSyntaxException("Missing field " + name); } 
/*     */     return jsonElement;
/*     */   }
/*     */   
/*     */   public static String asString(JsonElement element, String name) {
/*  92 */     if (element.isJsonPrimitive()) {
/*  93 */       return element.getAsString();
/*     */     }
/*  95 */     throw new JsonSyntaxException("Expected " + name + " to be a string, was " + getType(element));
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getString(JsonObject object, String element) {
/* 100 */     if (object.has(element)) {
/* 101 */       return asString(object.get(element), element);
/*     */     }
/* 103 */     throw new JsonSyntaxException("Missing " + element + ", expected to find a string");
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @Contract("_,_,!null->!null;_,_,null->_")
/*     */   public static String getString(JsonObject object, String element, @Nullable String defaultStr) {
/* 110 */     return object.has(element) ? asString(object.get(element), element) : defaultStr;
/*     */   }
/*     */   
/*     */   public static RegistryEntry<Item> asItem(JsonElement element, String name) {
/* 114 */     if (element.isJsonPrimitive()) {
/* 115 */       String string = element.getAsString();
/* 116 */       return (RegistryEntry<Item>)Registries.ITEM.getEntry(Identifier.of(string))
/*     */         
/* 118 */         .orElseThrow(() -> new JsonSyntaxException("Expected " + string + " to be an item, was unknown string '" + string2 + "'"));
/*     */     } 
/* 120 */     throw new JsonSyntaxException("Expected " + name + " to be an item, was " + getType(element));
/*     */   }
/*     */ 
/*     */   
/*     */   public static RegistryEntry<Item> getItem(JsonObject object, String key) {
/* 125 */     if (object.has(key)) {
/* 126 */       return asItem(object.get(key), key);
/*     */     }
/* 128 */     throw new JsonSyntaxException("Missing " + key + ", expected to find an item");
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @Contract("_,_,!null->!null;_,_,null->_")
/*     */   public static RegistryEntry<Item> getItem(JsonObject object, String key, @Nullable RegistryEntry<Item> defaultValue) {
/* 135 */     return object.has(key) ? asItem(object.get(key), key) : defaultValue;
/*     */   }
/*     */   
/*     */   public static boolean asBoolean(JsonElement element, String name) {
/* 139 */     if (element.isJsonPrimitive()) {
/* 140 */       return element.getAsBoolean();
/*     */     }
/* 142 */     throw new JsonSyntaxException("Expected " + name + " to be a Boolean, was " + getType(element));
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean getBoolean(JsonObject object, String element) {
/* 147 */     if (object.has(element)) {
/* 148 */       return asBoolean(object.get(element), element);
/*     */     }
/* 150 */     throw new JsonSyntaxException("Missing " + element + ", expected to find a Boolean");
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean getBoolean(JsonObject object, String element, boolean defaultBoolean) {
/* 155 */     return object.has(element) ? asBoolean(object.get(element), element) : defaultBoolean;
/*     */   }
/*     */   
/*     */   public static double asDouble(JsonElement object, String name) {
/* 159 */     if (object.isJsonPrimitive() && object.getAsJsonPrimitive().isNumber()) {
/* 160 */       return object.getAsDouble();
/*     */     }
/* 162 */     throw new JsonSyntaxException("Expected " + name + " to be a Double, was " + getType(object));
/*     */   }
/*     */ 
/*     */   
/*     */   public static double getDouble(JsonObject object, String element) {
/* 167 */     if (object.has(element)) {
/* 168 */       return asDouble(object.get(element), element);
/*     */     }
/* 170 */     throw new JsonSyntaxException("Missing " + element + ", expected to find a Double");
/*     */   }
/*     */ 
/*     */   
/*     */   public static double getDouble(JsonObject object, String element, double defaultDouble) {
/* 175 */     return object.has(element) ? asDouble(object.get(element), element) : defaultDouble;
/*     */   }
/*     */   
/*     */   public static float asFloat(JsonElement element, String name) {
/* 179 */     if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) {
/* 180 */       return element.getAsFloat();
/*     */     }
/* 182 */     throw new JsonSyntaxException("Expected " + name + " to be a Float, was " + getType(element));
/*     */   }
/*     */ 
/*     */   
/*     */   public static float getFloat(JsonObject object, String element) {
/* 187 */     if (object.has(element)) {
/* 188 */       return asFloat(object.get(element), element);
/*     */     }
/* 190 */     throw new JsonSyntaxException("Missing " + element + ", expected to find a Float");
/*     */   }
/*     */ 
/*     */   
/*     */   public static float getFloat(JsonObject object, String element, float defaultFloat) {
/* 195 */     return object.has(element) ? asFloat(object.get(element), element) : defaultFloat;
/*     */   }
/*     */   
/*     */   public static long asLong(JsonElement element, String name) {
/* 199 */     if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) {
/* 200 */       return element.getAsLong();
/*     */     }
/* 202 */     throw new JsonSyntaxException("Expected " + name + " to be a Long, was " + getType(element));
/*     */   }
/*     */ 
/*     */   
/*     */   public static long getLong(JsonObject object, String name) {
/* 207 */     if (object.has(name)) {
/* 208 */       return asLong(object.get(name), name);
/*     */     }
/* 210 */     throw new JsonSyntaxException("Missing " + name + ", expected to find a Long");
/*     */   }
/*     */ 
/*     */   
/*     */   public static long getLong(JsonObject object, String element, long defaultLong) {
/* 215 */     return object.has(element) ? asLong(object.get(element), element) : defaultLong;
/*     */   }
/*     */   
/*     */   public static int asInt(JsonElement element, String name) {
/* 219 */     if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) {
/* 220 */       return element.getAsInt();
/*     */     }
/* 222 */     throw new JsonSyntaxException("Expected " + name + " to be a Int, was " + getType(element));
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getInt(JsonObject object, String element) {
/* 227 */     if (object.has(element)) {
/* 228 */       return asInt(object.get(element), element);
/*     */     }
/* 230 */     throw new JsonSyntaxException("Missing " + element + ", expected to find a Int");
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getInt(JsonObject object, String element, int defaultInt) {
/* 235 */     return object.has(element) ? asInt(object.get(element), element) : defaultInt;
/*     */   }
/*     */   
/*     */   public static byte asByte(JsonElement element, String name) {
/* 239 */     if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) {
/* 240 */       return element.getAsByte();
/*     */     }
/* 242 */     throw new JsonSyntaxException("Expected " + name + " to be a Byte, was " + getType(element));
/*     */   }
/*     */ 
/*     */   
/*     */   public static byte getByte(JsonObject object, String element) {
/* 247 */     if (object.has(element)) {
/* 248 */       return asByte(object.get(element), element);
/*     */     }
/* 250 */     throw new JsonSyntaxException("Missing " + element + ", expected to find a Byte");
/*     */   }
/*     */ 
/*     */   
/*     */   public static byte getByte(JsonObject object, String element, byte defaultByte) {
/* 255 */     return object.has(element) ? asByte(object.get(element), element) : defaultByte;
/*     */   }
/*     */   
/*     */   public static char asChar(JsonElement element, String name) {
/* 259 */     if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) {
/* 260 */       return element.getAsCharacter();
/*     */     }
/* 262 */     throw new JsonSyntaxException("Expected " + name + " to be a Character, was " + getType(element));
/*     */   }
/*     */ 
/*     */   
/*     */   public static char getChar(JsonObject object, String element) {
/* 267 */     if (object.has(element)) {
/* 268 */       return asChar(object.get(element), element);
/*     */     }
/* 270 */     throw new JsonSyntaxException("Missing " + element + ", expected to find a Character");
/*     */   }
/*     */ 
/*     */   
/*     */   public static char getChar(JsonObject object, String element, char defaultChar) {
/* 275 */     return object.has(element) ? asChar(object.get(element), element) : defaultChar;
/*     */   }
/*     */   
/*     */   public static BigDecimal asBigDecimal(JsonElement element, String name) {
/* 279 */     if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) {
/* 280 */       return element.getAsBigDecimal();
/*     */     }
/* 282 */     throw new JsonSyntaxException("Expected " + name + " to be a BigDecimal, was " + getType(element));
/*     */   }
/*     */ 
/*     */   
/*     */   public static BigDecimal getBigDecimal(JsonObject object, String element) {
/* 287 */     if (object.has(element)) {
/* 288 */       return asBigDecimal(object.get(element), element);
/*     */     }
/* 290 */     throw new JsonSyntaxException("Missing " + element + ", expected to find a BigDecimal");
/*     */   }
/*     */ 
/*     */   
/*     */   public static BigDecimal getBigDecimal(JsonObject object, String element, BigDecimal defaultBigDecimal) {
/* 295 */     return object.has(element) ? asBigDecimal(object.get(element), element) : defaultBigDecimal;
/*     */   }
/*     */   
/*     */   public static BigInteger asBigInteger(JsonElement element, String name) {
/* 299 */     if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) {
/* 300 */       return element.getAsBigInteger();
/*     */     }
/* 302 */     throw new JsonSyntaxException("Expected " + name + " to be a BigInteger, was " + getType(element));
/*     */   }
/*     */ 
/*     */   
/*     */   public static BigInteger getBigInteger(JsonObject object, String element) {
/* 307 */     if (object.has(element)) {
/* 308 */       return asBigInteger(object.get(element), element);
/*     */     }
/* 310 */     throw new JsonSyntaxException("Missing " + element + ", expected to find a BigInteger");
/*     */   }
/*     */ 
/*     */   
/*     */   public static BigInteger getBigInteger(JsonObject object, String element, BigInteger defaultBigInteger) {
/* 315 */     return object.has(element) ? asBigInteger(object.get(element), element) : defaultBigInteger;
/*     */   }
/*     */   
/*     */   public static short asShort(JsonElement element, String name) {
/* 319 */     if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) {
/* 320 */       return element.getAsShort();
/*     */     }
/* 322 */     throw new JsonSyntaxException("Expected " + name + " to be a Short, was " + getType(element));
/*     */   }
/*     */ 
/*     */   
/*     */   public static short getShort(JsonObject object, String element) {
/* 327 */     if (object.has(element)) {
/* 328 */       return asShort(object.get(element), element);
/*     */     }
/* 330 */     throw new JsonSyntaxException("Missing " + element + ", expected to find a Short");
/*     */   }
/*     */ 
/*     */   
/*     */   public static short getShort(JsonObject object, String element, short defaultShort) {
/* 335 */     return object.has(element) ? asShort(object.get(element), element) : defaultShort;
/*     */   }
/*     */   
/*     */   public static JsonObject asObject(JsonElement element, String name) {
/* 339 */     if (element.isJsonObject()) {
/* 340 */       return element.getAsJsonObject();
/*     */     }
/* 342 */     throw new JsonSyntaxException("Expected " + name + " to be a JsonObject, was " + getType(element));
/*     */   }
/*     */ 
/*     */   
/*     */   public static JsonObject getObject(JsonObject object, String element) {
/* 347 */     if (object.has(element)) {
/* 348 */       return asObject(object.get(element), element);
/*     */     }
/* 350 */     throw new JsonSyntaxException("Missing " + element + ", expected to find a JsonObject");
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @Contract("_,_,!null->!null;_,_,null->_")
/*     */   public static JsonObject getObject(JsonObject object, String element, @Nullable JsonObject defaultObject) {
/* 357 */     return object.has(element) ? asObject(object.get(element), element) : defaultObject;
/*     */   }
/*     */   
/*     */   public static JsonArray asArray(JsonElement element, String name) {
/* 361 */     if (element.isJsonArray()) {
/* 362 */       return element.getAsJsonArray();
/*     */     }
/* 364 */     throw new JsonSyntaxException("Expected " + name + " to be a JsonArray, was " + getType(element));
/*     */   }
/*     */ 
/*     */   
/*     */   public static JsonArray getArray(JsonObject object, String element) {
/* 369 */     if (object.has(element)) {
/* 370 */       return asArray(object.get(element), element);
/*     */     }
/* 372 */     throw new JsonSyntaxException("Missing " + element + ", expected to find a JsonArray");
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @Contract("_,_,!null->!null;_,_,null->_")
/*     */   public static JsonArray getArray(JsonObject object, String name, @Nullable JsonArray defaultArray) {
/* 379 */     return object.has(name) ? asArray(object.get(name), name) : defaultArray;
/*     */   }
/*     */   
/*     */   public static <T> T deserialize(@Nullable JsonElement element, String name, JsonDeserializationContext context, Class<? extends T> type) {
/* 383 */     if (element != null) {
/* 384 */       return (T)context.deserialize(element, type);
/*     */     }
/* 386 */     throw new JsonSyntaxException("Missing " + name);
/*     */   }
/*     */ 
/*     */   
/*     */   public static <T> T deserialize(JsonObject object, String element, JsonDeserializationContext context, Class<? extends T> type) {
/* 391 */     if (object.has(element)) {
/* 392 */       return deserialize(object.get(element), element, context, type);
/*     */     }
/* 394 */     throw new JsonSyntaxException("Missing " + element);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @Contract("_,_,!null,_,_->!null;_,_,null,_,_->_")
/*     */   public static <T> T deserialize(JsonObject object, String element, @Nullable T defaultValue, JsonDeserializationContext context, Class<? extends T> type) {
/* 401 */     return object.has(element) ? deserialize(object.get(element), element, context, type) : defaultValue;
/*     */   }
/*     */   
/*     */   public static String getType(@Nullable JsonElement element) {
/* 405 */     String string = StringUtils.abbreviateMiddle(String.valueOf(element), "...", 10);
/* 406 */     if (element == null)
/* 407 */       return "null (missing)"; 
/* 408 */     if (element.isJsonNull())
/* 409 */       return "null (json)"; 
/* 410 */     if (element.isJsonArray())
/* 411 */       return "an array (" + string + ")"; 
/* 412 */     if (element.isJsonObject()) {
/* 413 */       return "an object (" + string + ")";
/*     */     }
/* 415 */     if (element.isJsonPrimitive()) {
/* 416 */       JsonPrimitive jsonPrimitive = element.getAsJsonPrimitive();
/* 417 */       if (jsonPrimitive.isNumber()) {
/* 418 */         return "a number (" + string + ")";
/*     */       }
/*     */       
/* 421 */       if (jsonPrimitive.isBoolean()) {
/* 422 */         return "a boolean (" + string + ")";
/*     */       }
/*     */     } 
/*     */     
/* 426 */     return string;
/*     */   }
/*     */ 
/*     */   
/*     */   public static <T> T deserialize(Gson gson, Reader reader, Class<T> type) {
/*     */     try {
/* 432 */       JsonReader jsonReader = new JsonReader(reader);
/* 433 */       jsonReader.setStrictness(Strictness.STRICT);
/* 434 */       T object = (T)gson.getAdapter(type).read(jsonReader);
/* 435 */       if (object == null) {
/* 436 */         throw new JsonParseException("JSON data was null or empty");
/*     */       }
/* 438 */       return object;
/*     */     }
/* 440 */     catch (IOException iOException) {
/* 441 */       throw new JsonParseException(iOException);
/*     */     } 
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static <T> T deserializeNullable(Gson gson, Reader reader, TypeToken<T> typeToken) {
/*     */     try {
/* 448 */       JsonReader jsonReader = new JsonReader(reader);
/* 449 */       jsonReader.setStrictness(Strictness.STRICT);
/* 450 */       return (T)gson.getAdapter(typeToken).read(jsonReader);
/* 451 */     } catch (IOException iOException) {
/* 452 */       throw new JsonParseException(iOException);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static <T> T deserialize(Gson gson, Reader reader, TypeToken<T> typeToken) {
/* 457 */     T object = deserializeNullable(gson, reader, typeToken);
/* 458 */     if (object == null) {
/* 459 */       throw new JsonParseException("JSON data was null or empty");
/*     */     }
/* 461 */     return object;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static <T> T deserialize(Gson gson, String content, TypeToken<T> typeToken) {
/* 467 */     return deserializeNullable(gson, new StringReader(content), typeToken);
/*     */   }
/*     */   
/*     */   public static <T> T deserialize(Gson gson, String content, Class<T> type) {
/* 471 */     return deserialize(gson, new StringReader(content), type);
/*     */   }
/*     */   
/*     */   public static JsonObject deserialize(String content) {
/* 475 */     return deserialize(new StringReader(content));
/*     */   }
/*     */   
/*     */   public static JsonObject deserialize(Reader reader) {
/* 479 */     return deserialize(GSON, reader, JsonObject.class);
/*     */   }
/*     */   
/*     */   public static JsonArray deserializeArray(String content) {
/* 483 */     return deserializeArray(new StringReader(content));
/*     */   }
/*     */   
/*     */   public static JsonArray deserializeArray(Reader reader) {
/* 487 */     return deserialize(GSON, reader, JsonArray.class);
/*     */   }
/*     */   
/*     */   public static String toSortedString(JsonElement json) {
/* 491 */     StringWriter stringWriter = new StringWriter();
/* 492 */     JsonWriter jsonWriter = new JsonWriter(stringWriter);
/*     */     
/*     */     try {
/* 495 */       writeSorted(jsonWriter, json, Comparator.naturalOrder());
/* 496 */     } catch (IOException iOException) {
/* 497 */       throw new AssertionError(iOException);
/*     */     } 
/*     */     
/* 500 */     return stringWriter.toString();
/*     */   }
/*     */   
/*     */   public static void writeSorted(JsonWriter writer, @Nullable JsonElement json, @Nullable Comparator<String> comparator) throws IOException {
/* 504 */     if (json == null || json.isJsonNull()) {
/* 505 */       writer.nullValue();
/* 506 */     } else if (json.isJsonPrimitive()) {
/* 507 */       JsonPrimitive jsonPrimitive = json.getAsJsonPrimitive();
/* 508 */       if (jsonPrimitive.isNumber()) {
/* 509 */         writer.value(jsonPrimitive.getAsNumber());
/* 510 */       } else if (jsonPrimitive.isBoolean()) {
/* 511 */         writer.value(jsonPrimitive.getAsBoolean());
/*     */       } else {
/* 513 */         writer.value(jsonPrimitive.getAsString());
/*     */       } 
/* 515 */     } else if (json.isJsonArray()) {
/* 516 */       writer.beginArray();
/*     */       
/* 518 */       for (JsonElement jsonElement : json.getAsJsonArray()) {
/* 519 */         writeSorted(writer, jsonElement, comparator);
/*     */       }
/*     */       
/* 522 */       writer.endArray();
/*     */     }
/* 524 */     else if (json.isJsonObject()) {
/*     */ 
/*     */ 
/*     */       
/* 528 */       writer.beginObject();
/*     */       
/* 530 */       for (Map.Entry<String, JsonElement> entry : sort(json.getAsJsonObject().entrySet(), comparator)) {
/* 531 */         writer.name(entry.getKey());
/* 532 */         writeSorted(writer, entry.getValue(), comparator);
/*     */       } 
/*     */       
/* 535 */       writer.endObject();
/*     */     } else {
/*     */       throw new IllegalArgumentException("Couldn't write " + String.valueOf(json.getClass()));
/*     */     } 
/*     */   } private static Collection<Map.Entry<String, JsonElement>> sort(Collection<Map.Entry<String, JsonElement>> entries, @Nullable Comparator<String> comparator) {
/* 540 */     if (comparator == null) {
/* 541 */       return entries;
/*     */     }
/* 543 */     List<Map.Entry<String, JsonElement>> list = new ArrayList<>(entries);
/* 544 */     list.sort((Comparator)Map.Entry.comparingByKey(comparator));
/* 545 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isTooLarge(JsonElement json, int maxLength) {
/*     */     try {
/* 551 */       Streams.write(json, new JsonWriter(Streams.writerForAppendable(new CharacterCounter(maxLength))));
/*     */     }
/* 553 */     catch (IllegalStateException illegalStateException) {
/* 554 */       return true;
/* 555 */     } catch (IOException iOException) {
/* 556 */       throw new UncheckedIOException(iOException);
/*     */     } 
/*     */     return false;
/*     */   }
/*     */   
/*     */   private static class CharacterCounter implements Appendable { private int length;
/*     */     private final int maxLength;
/*     */     
/*     */     public CharacterCounter(int maxLength) {
/* 565 */       this.maxLength = maxLength;
/*     */     }
/*     */     
/*     */     private Appendable addCharacters(int count) {
/* 569 */       this.length += count;
/* 570 */       if (this.length > this.maxLength) {
/* 571 */         throw new IllegalStateException("Character count over limit: " + this.length + " > " + this.maxLength);
/*     */       }
/* 573 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Appendable append(CharSequence charSequence) {
/* 578 */       return addCharacters(charSequence.length());
/*     */     }
/*     */     
/*     */     public Appendable append(CharSequence charSequence, int from, int to) {
/* 582 */       return addCharacters(to - from);
/*     */     }
/*     */     
/*     */     public Appendable append(char c) {
/* 586 */       return addCharacters(1);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\JsonHelper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */