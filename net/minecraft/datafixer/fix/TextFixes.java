/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.google.gson.JsonElement;
/*    */ import com.google.gson.JsonObject;
/*    */ import com.google.gson.JsonParseException;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.util.JsonHelper;
/*    */ import net.minecraft.util.LenientJsonParser;
/*    */ 
/*    */ public class TextFixes {
/*    */   private static final String EMPTY_TEXT = text("");
/*    */   
/*    */   public static <T> Dynamic<T> text(DynamicOps<T> ops, String string) {
/* 16 */     String string2 = text(string);
/* 17 */     return new Dynamic(ops, ops.createString(string2));
/*    */   }
/*    */   
/*    */   public static <T> Dynamic<T> empty(DynamicOps<T> ops) {
/* 21 */     return new Dynamic(ops, ops.createString(EMPTY_TEXT));
/*    */   }
/*    */   
/*    */   public static String text(String string) {
/* 25 */     JsonObject jsonObject = new JsonObject();
/* 26 */     jsonObject.addProperty("text", string);
/* 27 */     return JsonHelper.toSortedString((JsonElement)jsonObject);
/*    */   }
/*    */   
/*    */   public static String translate(String string) {
/* 31 */     JsonObject jsonObject = new JsonObject();
/* 32 */     jsonObject.addProperty("translate", string);
/* 33 */     return JsonHelper.toSortedString((JsonElement)jsonObject);
/*    */   }
/*    */   
/*    */   public static <T> Dynamic<T> translate(DynamicOps<T> ops, String key) {
/* 37 */     String string = translate(key);
/* 38 */     return new Dynamic(ops, ops.createString(string));
/*    */   }
/*    */   
/*    */   public static String parseLenientJson(String json) {
/* 42 */     if (json.isEmpty() || json.equals("null"))
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 59 */       return EMPTY_TEXT; }  char c = json.charAt(0); char d = json.charAt(json.length() - 1); if ((c == '"' && d == '"') || (c == '{' && d == '}') || (c == '[' && d == ']'))
/*    */       try {
/*    */         JsonElement jsonElement = LenientJsonParser.parse(json); if (jsonElement.isJsonPrimitive())
/*    */           return text(jsonElement.getAsString());  return JsonHelper.toSortedString(jsonElement);
/*    */       } catch (JsonParseException jsonParseException) {} 
/*    */     return text(json); } public static Optional<String> getTranslate(String json) { try {
/* 65 */       JsonElement jsonElement = LenientJsonParser.parse(json);
/* 66 */       if (jsonElement.isJsonObject()) {
/* 67 */         JsonObject jsonObject = jsonElement.getAsJsonObject();
/* 68 */         JsonElement jsonElement2 = jsonObject.get("translate");
/* 69 */         if (jsonElement2 != null && jsonElement2.isJsonPrimitive()) {
/* 70 */           return Optional.of(jsonElement2.getAsString());
/*    */         }
/*    */       } 
/* 73 */     } catch (JsonParseException jsonParseException) {}
/*    */ 
/*    */     
/* 76 */     return Optional.empty(); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\TextFixes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */