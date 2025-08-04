/*    */ package net.minecraft.resource;
/*    */ 
/*    */ public enum ResourceType
/*    */ {
/*    */   CLIENT_RESOURCES("assets"),
/*    */   SERVER_DATA("data");
/*    */   private final String directory;
/*    */   
/*    */   ResourceType(String directory) {
/* 10 */     this.directory = directory;
/*    */   }
/*    */   
/*    */   public String getDirectory() {
/* 14 */     return this.directory;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ResourceType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */