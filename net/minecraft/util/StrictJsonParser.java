/*    */ package net.minecraft.util;
/*    */ 
/*    */ import com.google.gson.JsonElement;
/*    */ import com.google.gson.JsonIOException;
/*    */ import com.google.gson.JsonParser;
/*    */ import com.google.gson.JsonSyntaxException;
/*    */ import com.google.gson.Strictness;
/*    */ import com.google.gson.stream.JsonReader;
/*    */ import com.google.gson.stream.JsonToken;
/*    */ import com.google.gson.stream.MalformedJsonException;
/*    */ import java.io.IOException;
/*    */ import java.io.Reader;
/*    */ import java.io.StringReader;
/*    */ 
/*    */ public class StrictJsonParser {
/*    */   public static JsonElement parse(Reader reader) throws JsonIOException, JsonSyntaxException {
/*    */     try {
/* 18 */       JsonReader jsonReader = new JsonReader(reader);
/* 19 */       jsonReader.setStrictness(Strictness.STRICT);
/* 20 */       JsonElement jsonElement = JsonParser.parseReader(jsonReader);
/* 21 */       if (!jsonElement.isJsonNull() && jsonReader.peek() != JsonToken.END_DOCUMENT) {
/* 22 */         throw new JsonSyntaxException("Did not consume the entire document.");
/*    */       }
/* 24 */       return jsonElement;
/*    */     }
/* 26 */     catch (MalformedJsonException|NumberFormatException exception) {
/* 27 */       throw new JsonSyntaxException(exception);
/* 28 */     } catch (IOException iOException) {
/* 29 */       throw new JsonIOException(iOException);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static JsonElement parse(String json) throws JsonSyntaxException {
/* 34 */     return parse(new StringReader(json));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\StrictJsonParser.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */