/*    */ package net.minecraft.resource;
/*    */ 
/*    */ import java.io.BufferedReader;
/*    */ import java.io.FileNotFoundException;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.util.Identifier;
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
/*    */ @FunctionalInterface
/*    */ public interface ResourceFactory
/*    */ {
/*    */   public static final ResourceFactory MISSING = id -> Optional.empty();
/*    */   
/*    */   default Resource getResourceOrThrow(Identifier id) throws FileNotFoundException {
/* 31 */     return getResource(id).<Throwable>orElseThrow(() -> new FileNotFoundException(identifier.toString()));
/*    */   }
/*    */   
/*    */   default InputStream open(Identifier id) throws IOException {
/* 35 */     return getResourceOrThrow(id).getInputStream();
/*    */   }
/*    */   
/*    */   default BufferedReader openAsReader(Identifier id) throws IOException {
/* 39 */     return getResourceOrThrow(id).getReader();
/*    */   }
/*    */   
/*    */   static ResourceFactory fromMap(Map<Identifier, Resource> map) {
/* 43 */     return id -> Optional.ofNullable((Resource)map.get(id));
/*    */   }
/*    */   
/*    */   Optional<Resource> getResource(Identifier paramIdentifier);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ResourceFactory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */