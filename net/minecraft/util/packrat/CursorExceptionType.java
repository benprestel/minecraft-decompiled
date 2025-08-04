/*    */ package net.minecraft.util.packrat;
/*    */ 
/*    */ import com.mojang.brigadier.ImmutableStringReader;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ 
/*    */ public interface CursorExceptionType<T extends Exception>
/*    */ {
/*    */   static CursorExceptionType<CommandSyntaxException> create(SimpleCommandExceptionType type) {
/* 11 */     return (input, cursor) -> simpleCommandExceptionType.createWithContext((ImmutableStringReader)Literals.createReader(input, cursor));
/*    */   }
/*    */   
/*    */   static CursorExceptionType<CommandSyntaxException> create(DynamicCommandExceptionType type, String arg) {
/* 15 */     return (input, cursor) -> dynamicCommandExceptionType.createWithContext((ImmutableStringReader)Literals.createReader(input, cursor), string);
/*    */   }
/*    */   
/*    */   T create(String paramString, int paramInt);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\CursorExceptionType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */