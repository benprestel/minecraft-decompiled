/*    */ package net.minecraft.server;
/*    */ 
/*    */ import com.google.gson.JsonObject;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public abstract class ServerConfigEntry<T> {
/*    */   @Nullable
/*    */   private final T key;
/*    */   
/*    */   public ServerConfigEntry(@Nullable T key) {
/* 11 */     this.key = key;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   T getKey() {
/* 16 */     return this.key;
/*    */   }
/*    */   
/*    */   boolean isInvalid() {
/* 20 */     return false;
/*    */   }
/*    */   
/*    */   protected abstract void write(JsonObject paramJsonObject);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\ServerConfigEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */