/*    */ package net.minecraft.util.packrat;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public interface IdentifierSuggestable
/*    */   extends Suggestable<StringReader> {
/*    */   Stream<Identifier> possibleIds();
/*    */   
/*    */   default Stream<String> possibleValues(ParsingState<StringReader> parsingState) {
/* 12 */     return possibleIds().map(Identifier::toString);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\IdentifierSuggestable.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */