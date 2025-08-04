/*    */ package net.minecraft.server.dedicated;
/*    */ 
/*    */ import java.nio.file.Path;
/*    */ import java.util.function.UnaryOperator;
/*    */ 
/*    */ public class ServerPropertiesLoader {
/*    */   private final Path path;
/*    */   private ServerPropertiesHandler propertiesHandler;
/*    */   
/*    */   public ServerPropertiesLoader(Path path) {
/* 11 */     this.path = path;
/* 12 */     this.propertiesHandler = ServerPropertiesHandler.load(path);
/*    */   }
/*    */   
/*    */   public ServerPropertiesHandler getPropertiesHandler() {
/* 16 */     return this.propertiesHandler;
/*    */   }
/*    */   
/*    */   public void store() {
/* 20 */     this.propertiesHandler.saveProperties(this.path);
/*    */   }
/*    */   
/*    */   public ServerPropertiesLoader apply(UnaryOperator<ServerPropertiesHandler> applier) {
/* 24 */     (this.propertiesHandler = applier.apply(this.propertiesHandler)).saveProperties(this.path);
/* 25 */     return this;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\ServerPropertiesLoader.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */