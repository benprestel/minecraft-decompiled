/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import net.minecraft.util.function.CharPredicate;
/*    */ 
/*    */ public class ArgumentReaderUtils {
/*    */   public static String readWhileMatching(StringReader stringReader, CharPredicate predicate) {
/*  8 */     int i = stringReader.getCursor();
/*    */     
/* 10 */     while (stringReader.canRead() && predicate.test(stringReader.peek())) {
/* 11 */       stringReader.skip();
/*    */     }
/*    */     
/* 14 */     return stringReader.getString().substring(i, stringReader.getCursor());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ArgumentReaderUtils.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */