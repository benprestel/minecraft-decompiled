/*    */ package net.minecraft.util;
/*    */ 
/*    */ import org.apache.commons.lang3.StringEscapeUtils;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InvalidIdentifierException
/*    */   extends RuntimeException
/*    */ {
/*    */   public InvalidIdentifierException(String message) {
/* 12 */     super(StringEscapeUtils.escapeJava(message));
/*    */   }
/*    */   
/*    */   public InvalidIdentifierException(String message, Throwable throwable) {
/* 16 */     super(StringEscapeUtils.escapeJava(message), throwable);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\InvalidIdentifierException.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */