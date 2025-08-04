/*     */ package net.minecraft.util;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.gson.Gson;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.regex.Pattern;
/*     */ import net.minecraft.text.CharacterVisitor;
/*     */ import net.minecraft.text.OrderedText;
/*     */ import net.minecraft.text.StringVisitable;
/*     */ import net.minecraft.text.Style;
/*     */ import net.minecraft.text.TextVisitFactory;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public abstract class Language {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final Gson GSON = new Gson();
/*     */   private static final Pattern TOKEN_PATTERN = Pattern.compile("%(\\d+\\$)?[\\d.]*[df]");
/*     */   public static final String DEFAULT_LANGUAGE = "en_us";
/*     */   private static volatile Language instance = create();
/*     */   
/*     */   private static Language create() {
/*  34 */     DeprecatedLanguageData deprecatedLanguageData = DeprecatedLanguageData.create();
/*  35 */     Map<String, String> map = new HashMap<>();
/*  36 */     Objects.requireNonNull(map); BiConsumer<String, String> biConsumer = map::put;
/*  37 */     load(biConsumer, "/assets/minecraft/lang/en_us.json");
/*  38 */     deprecatedLanguageData.apply(map);
/*  39 */     Map<String, String> map2 = Map.copyOf(map);
/*  40 */     return new Language(map2)
/*     */       {
/*     */         public String get(String key, String fallback) {
/*  43 */           return (String)this.field_25308.getOrDefault(key, fallback);
/*     */         }
/*     */ 
/*     */         
/*     */         public boolean hasTranslation(String key) {
/*  48 */           return this.field_25308.containsKey(key);
/*     */         }
/*     */ 
/*     */         
/*     */         public boolean isRightToLeft() {
/*  53 */           return false;
/*     */         }
/*     */ 
/*     */         
/*     */         public OrderedText reorder(StringVisitable text) {
/*  58 */           return visitor -> stringVisitable.visit((), Style.EMPTY).isPresent();
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void load(BiConsumer<String, String> entryConsumer, String path) {
/*     */     
/*  72 */     try { InputStream inputStream = Language.class.getResourceAsStream(path);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try { load(inputStream, entryConsumer);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  87 */         if (inputStream != null) inputStream.close();  } catch (Throwable throwable) { if (inputStream != null) try { inputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException|com.google.gson.JsonParseException exception)
/*  88 */     { LOGGER.error("Couldn't read strings from {}", path, exception); }
/*     */   
/*     */   }
/*     */   
/*     */   public static void load(InputStream inputStream, BiConsumer<String, String> entryConsumer) {
/*  93 */     JsonObject jsonObject = (JsonObject)GSON.fromJson(new InputStreamReader(inputStream, StandardCharsets.UTF_8), JsonObject.class);
/*     */     
/*  95 */     for (Map.Entry<String, JsonElement> entry : (Iterable<Map.Entry<String, JsonElement>>)jsonObject.entrySet()) {
/*  96 */       String string = TOKEN_PATTERN.matcher(JsonHelper.asString(entry.getValue(), entry.getKey())).replaceAll("%$1s");
/*  97 */       entryConsumer.accept(entry.getKey(), string);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static Language getInstance() {
/* 102 */     return instance;
/*     */   }
/*     */   
/*     */   public static void setInstance(Language language) {
/* 106 */     instance = language;
/*     */   }
/*     */   
/*     */   public String get(String key) {
/* 110 */     return get(key, key);
/*     */   }
/*     */   
/*     */   public abstract String get(String paramString1, String paramString2);
/*     */   
/*     */   public abstract boolean hasTranslation(String paramString);
/*     */   
/*     */   public abstract boolean isRightToLeft();
/*     */   
/*     */   public abstract OrderedText reorder(StringVisitable paramStringVisitable);
/*     */   
/*     */   public List<OrderedText> reorder(List<StringVisitable> texts) {
/* 122 */     return (List<OrderedText>)texts.stream().map(this::reorder).collect(ImmutableList.toImmutableList());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\Language.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */