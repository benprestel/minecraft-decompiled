/*    */ package net.minecraft.util.packrat;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import net.minecraft.util.Identifier;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public class AnyIdParsingRule
/*    */   implements ParsingRule<StringReader, Identifier>
/*    */ {
/*    */   public static final ParsingRule<StringReader, Identifier> INSTANCE = new AnyIdParsingRule();
/*    */   
/*    */   @Nullable
/*    */   public Identifier parse(ParsingState<StringReader> parsingState) {
/* 16 */     ((StringReader)parsingState.getReader()).skipWhitespace();
/*    */     
/*    */     try {
/* 19 */       return Identifier.fromCommandInputNonEmpty(parsingState.getReader());
/* 20 */     } catch (CommandSyntaxException commandSyntaxException) {
/* 21 */       return null;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\AnyIdParsingRule.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */