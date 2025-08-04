/*    */ package net.minecraft.gametest;
/*    */ 
/*    */ import net.minecraft.SharedConstants;
/*    */ import net.minecraft.obfuscate.DontObfuscate;
/*    */ import net.minecraft.test.TestBootstrap;
/*    */ 
/*    */ public class Main {
/*    */   @DontObfuscate
/*    */   public static void main(String[] args) throws Exception {
/* 10 */     SharedConstants.createGameVersion();
/* 11 */     TestBootstrap.run(args, string -> {
/*    */         
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\gametest\Main.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */