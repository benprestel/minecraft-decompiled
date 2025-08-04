/*     */ package net.minecraft.server.dedicated;
/*     */ 
/*     */ import com.google.common.base.MoreObjects;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.Reader;
/*     */ import java.io.Writer;
/*     */ import java.nio.charset.CharacterCodingException;
/*     */ import java.nio.charset.CharsetDecoder;
/*     */ import java.nio.charset.CodingErrorAction;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.Objects;
/*     */ import java.util.Properties;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.IntFunction;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.function.UnaryOperator;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public abstract class AbstractPropertiesHandler<T extends AbstractPropertiesHandler<T>> {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   protected final Properties properties;
/*     */   
/*     */   public AbstractPropertiesHandler(Properties properties) {
/*  31 */     this.properties = properties;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Properties loadProperties(Path path) {
/*     */     
/*  51 */     try { InputStream inputStream = Files.newInputStream(path, new java.nio.file.OpenOption[0]);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try { CharsetDecoder charsetDecoder = StandardCharsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT);
/*     */ 
/*     */ 
/*     */         
/*     */         Properties properties = new Properties();
/*     */ 
/*     */ 
/*     */         
/*     */         properties.load(new InputStreamReader(inputStream, charsetDecoder));
/*     */ 
/*     */         
/*  67 */         Properties properties1 = properties; if (inputStream != null) inputStream.close();  return properties1; } catch (Throwable throwable) { if (inputStream != null)
/*  68 */           try { inputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (CharacterCodingException characterCodingException)
/*  69 */     { LOGGER.info("Failed to load properties as UTF-8 from file {}, trying ISO_8859_1", path);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  77 */       Reader reader = Files.newBufferedReader(path, StandardCharsets.ISO_8859_1);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try { Properties properties = new Properties();
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         properties.load(reader);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  93 */         Properties properties1 = properties; if (reader != null) reader.close();  return properties1; } catch (Throwable throwable) { if (reader != null)
/*     */           try { reader.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  }
/*  95 */     catch (IOException iOException)
/*  96 */     { LOGGER.error("Failed to load properties from file: {}", path, iOException);
/*  97 */       return new Properties(); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveProperties(Path path) {
/*     */     
/* 110 */     try { Writer writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8, new java.nio.file.OpenOption[0]);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try { this.properties.store(writer, "Minecraft server properties");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 125 */         if (writer != null) writer.close();  } catch (Throwable throwable) { if (writer != null) try { writer.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException iOException)
/* 126 */     { LOGGER.error("Failed to store properties to file: {}", path); }
/*     */   
/*     */   }
/*     */   
/*     */   private static <V extends Number> Function<String, V> wrapNumberParser(Function<String, V> parser) {
/* 131 */     return string -> {
/*     */         try {
/*     */           return function.apply(string);
/* 134 */         } catch (NumberFormatException numberFormatException) {
/*     */           return null;
/*     */         } 
/*     */       };
/*     */   }
/*     */   
/*     */   protected static <V> Function<String, V> combineParser(IntFunction<V> intParser, Function<String, V> fallbackParser) {
/* 141 */     return string -> {
/*     */         try {
/*     */           return intFunction.apply(Integer.parseInt(string));
/* 144 */         } catch (NumberFormatException numberFormatException) {
/*     */           return function.apply(string);
/*     */         } 
/*     */       };
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private String getStringValue(String key) {
/* 152 */     return (String)this.properties.get(key);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected <V> V getDeprecated(String key, Function<String, V> stringifier) {
/* 157 */     String string = getStringValue(key);
/* 158 */     if (string == null) {
/* 159 */       return null;
/*     */     }
/* 161 */     this.properties.remove(key);
/* 162 */     return stringifier.apply(string);
/*     */   }
/*     */ 
/*     */   
/*     */   protected <V> V get(String key, Function<String, V> parser, Function<V, String> stringifier, V fallback) {
/* 167 */     String string = getStringValue(key);
/* 168 */     V object = (V)MoreObjects.firstNonNull((string != null) ? parser.apply(string) : null, fallback);
/* 169 */     this.properties.put(key, stringifier.apply(object));
/* 170 */     return object;
/*     */   }
/*     */   
/*     */   protected <V> PropertyAccessor<V> accessor(String key, Function<String, V> parser, Function<V, String> stringifier, V fallback) {
/* 174 */     String string = getStringValue(key);
/* 175 */     V object = (V)MoreObjects.firstNonNull((string != null) ? parser.apply(string) : null, fallback);
/* 176 */     this.properties.put(key, stringifier.apply(object));
/* 177 */     return new PropertyAccessor<>(this, key, object, stringifier);
/*     */   }
/*     */   
/*     */   protected <V> V get(String key, Function<String, V> parser, UnaryOperator<V> parsedTransformer, Function<V, String> stringifier, V fallback) {
/* 181 */     return get(key, value -> { V object = function.apply(value); return (object != null) ? unaryOperator.apply(object) : null; }stringifier, fallback);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected <V> V get(String key, Function<String, V> parser, V fallback) {
/* 188 */     return get(key, parser, Objects::toString, fallback);
/*     */   }
/*     */   
/*     */   protected <V> PropertyAccessor<V> accessor(String key, Function<String, V> parser, V fallback) {
/* 192 */     return accessor(key, parser, Objects::toString, fallback);
/*     */   }
/*     */   
/*     */   protected String getString(String key, String fallback) {
/* 196 */     return get(key, Function.identity(), Function.identity(), fallback);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected String getDeprecatedString(String key) {
/* 201 */     return getDeprecated(key, Function.identity());
/*     */   }
/*     */   
/*     */   protected int getInt(String key, int fallback) {
/* 205 */     return ((Integer)get(key, wrapNumberParser(Integer::parseInt), Integer.valueOf(fallback))).intValue();
/*     */   }
/*     */   
/*     */   protected PropertyAccessor<Integer> intAccessor(String key, int fallback) {
/* 209 */     return accessor(key, wrapNumberParser(Integer::parseInt), Integer.valueOf(fallback));
/*     */   }
/*     */   
/*     */   protected int transformedParseInt(String key, UnaryOperator<Integer> transformer, int fallback) {
/* 213 */     return ((Integer)get(key, wrapNumberParser(Integer::parseInt), transformer, Objects::toString, Integer.valueOf(fallback))).intValue();
/*     */   }
/*     */   
/*     */   protected long parseLong(String key, long fallback) {
/* 217 */     return ((Long)get(key, wrapNumberParser(Long::parseLong), Long.valueOf(fallback))).longValue();
/*     */   }
/*     */   
/*     */   protected boolean parseBoolean(String key, boolean fallback) {
/* 221 */     return ((Boolean)get(key, Boolean::valueOf, Boolean.valueOf(fallback))).booleanValue();
/*     */   }
/*     */   
/*     */   protected PropertyAccessor<Boolean> booleanAccessor(String key, boolean fallback) {
/* 225 */     return accessor(key, Boolean::valueOf, Boolean.valueOf(fallback));
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected Boolean getDeprecatedBoolean(String key) {
/* 230 */     return getDeprecated(key, Boolean::valueOf);
/*     */   }
/*     */   
/*     */   protected Properties copyProperties() {
/* 234 */     Properties properties = new Properties();
/* 235 */     properties.putAll(this.properties);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 270 */     return properties; } protected abstract T create(DynamicRegistryManager paramDynamicRegistryManager, Properties paramProperties); public class PropertyAccessor<V> implements Supplier<V> { public T set(DynamicRegistryManager registryManager, V value) { Properties properties = this.field_16853.copyProperties(); properties.put(this.key, this.stringifier.apply(value)); return this.field_16853.create(registryManager, properties); }
/*     */ 
/*     */     
/*     */     private final String key;
/*     */     private final V value;
/*     */     private final Function<V, String> stringifier;
/*     */     
/*     */     PropertyAccessor(AbstractPropertiesHandler abstractPropertiesHandler, String key, V value, Function<V, String> stringifier) {
/*     */       this.key = key;
/*     */       this.value = value;
/*     */       this.stringifier = stringifier;
/*     */     }
/*     */     
/*     */     public V get() {
/*     */       return this.value;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\AbstractPropertiesHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */