/*    */ package net.minecraft.util.logging;
/*    */ 
/*    */ import com.google.gson.JsonElement;
/*    */ import com.google.gson.JsonParseException;
/*    */ import com.google.gson.JsonParser;
/*    */ import com.google.gson.stream.JsonReader;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.mojang.serialization.JsonOps;
/*    */ import java.io.EOFException;
/*    */ import java.io.IOException;
/*    */ import java.util.function.Function;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements LogReader<T>
/*    */ {
/*    */   null(JsonReader jsonReader, Codec codec) {}
/*    */   
/*    */   @Nullable
/*    */   public T read() throws IOException {
/*    */     try {
/* 25 */       if (!this.field_41302.hasNext()) {
/* 26 */         return null;
/*    */       }
/* 28 */       JsonElement jsonElement = JsonParser.parseReader(this.field_41302);
/* 29 */       return (T)this.field_41303.parse((DynamicOps)JsonOps.INSTANCE, jsonElement).getOrThrow(IOException::new);
/*    */     }
/* 31 */     catch (JsonParseException jsonParseException) {
/* 32 */       throw new IOException(jsonParseException);
/* 33 */     } catch (EOFException eOFException) {
/* 34 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public void close() throws IOException {
/* 39 */     this.field_41302.close();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\logging\LogReader$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */