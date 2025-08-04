/*    */ package net.minecraft.util.packrat;
/*    */ 
/*    */ import com.mojang.brigadier.ImmutableStringReader;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import net.minecraft.util.Identifier;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public abstract class IdentifiableParsingRule<C, V> implements ParsingRule<StringReader, V>, IdentifierSuggestable {
/*    */   private final ParsingRuleEntry<StringReader, Identifier> idParsingRule;
/*    */   protected final C callbacks;
/*    */   private final CursorExceptionType<CommandSyntaxException> exception;
/*    */   
/*    */   protected IdentifiableParsingRule(ParsingRuleEntry<StringReader, Identifier> idParsingRule, C callbacks) {
/* 15 */     this.idParsingRule = idParsingRule;
/* 16 */     this.callbacks = callbacks;
/* 17 */     this.exception = CursorExceptionType.create(Identifier.COMMAND_EXCEPTION);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public V parse(ParsingState<StringReader> state) {
/* 23 */     ((StringReader)state.getReader()).skipWhitespace();
/* 24 */     int i = state.getCursor();
/* 25 */     Identifier identifier = state.<Identifier>parse(this.idParsingRule);
/* 26 */     if (identifier != null) {
/*    */       try {
/* 28 */         return parse((ImmutableStringReader)state.getReader(), identifier);
/* 29 */       } catch (Exception exception) {
/* 30 */         state.getErrors().add(i, this, exception);
/* 31 */         return null;
/*    */       } 
/*    */     }
/* 34 */     state.getErrors().add(i, this, this.exception);
/* 35 */     return null;
/*    */   }
/*    */   
/*    */   protected abstract V parse(ImmutableStringReader paramImmutableStringReader, Identifier paramIdentifier) throws Exception;
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\IdentifiableParsingRule.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */