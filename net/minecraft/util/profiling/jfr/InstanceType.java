/*    */ package net.minecraft.util.profiling.jfr;
/*    */ 
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ 
/*    */ public enum InstanceType
/*    */ {
/*    */   CLIENT("client"),
/*    */   SERVER("server");
/*    */   private final String name;
/*    */   
/*    */   InstanceType(String name) {
/* 12 */     this.name = name;
/*    */   }
/*    */   
/*    */   public static InstanceType get(MinecraftServer server) {
/* 16 */     return server.isDedicated() ? SERVER : CLIENT;
/*    */   }
/*    */   
/*    */   public String getName() {
/* 20 */     return this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\InstanceType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */