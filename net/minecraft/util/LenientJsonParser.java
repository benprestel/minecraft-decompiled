/*    */ package net.minecraft.util;
/*    */ 
/*    */ import com.google.gson.JsonElement;
/*    */ import com.google.gson.JsonIOException;
/*    */ import com.google.gson.JsonParser;
/*    */ import com.google.gson.JsonSyntaxException;
/*    */ import java.io.Reader;
/*    */ 
/*    */ public class LenientJsonParser {
/*    */   public static JsonElement parse(Reader reader) throws JsonIOException, JsonSyntaxException {
/* 11 */     return JsonParser.parseReader(reader);
/*    */   }
/*    */   
/*    */   public static JsonElement parse(String json) throws JsonSyntaxException {
/* 15 */     return JsonParser.parseString(json);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\LenientJsonParser.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */