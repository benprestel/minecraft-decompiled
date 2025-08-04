/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import com.mojang.brigadier.suggestion.Suggestions;
/*    */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.command.CommandSource;
/*    */ import net.minecraft.scoreboard.ScoreAccess;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ public class OperationArgumentType
/*    */   implements ArgumentType<OperationArgumentType.Operation> {
/*    */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "=", ">", "<" });
/*    */   
/*    */   public static OperationArgumentType operation() {
/* 25 */     return new OperationArgumentType();
/*    */   }
/*    */   private static final SimpleCommandExceptionType INVALID_OPERATION = new SimpleCommandExceptionType((Message)Text.translatable("arguments.operation.invalid")); private static final SimpleCommandExceptionType DIVISION_ZERO_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("arguments.operation.div0"));
/*    */   public static Operation getOperation(CommandContext<ServerCommandSource> context, String name) {
/* 29 */     return (Operation)context.getArgument(name, Operation.class);
/*    */   }
/*    */   
/*    */   public Operation parse(StringReader stringReader) throws CommandSyntaxException {
/* 33 */     if (stringReader.canRead()) {
/*    */ 
/*    */       
/* 36 */       int i = stringReader.getCursor();
/*    */       
/* 38 */       while (stringReader.canRead() && stringReader.peek() != ' ') {
/* 39 */         stringReader.skip();
/*    */       }
/*    */       
/* 42 */       return getOperator(stringReader.getString().substring(i, stringReader.getCursor()));
/*    */     } 
/*    */     throw INVALID_OPERATION.createWithContext(stringReader);
/*    */   }
/*    */   
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 48 */     return CommandSource.suggestMatching(new String[] { "=", "+=", "-=", "*=", "/=", "%=", "<", ">", "><" }, builder);
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 53 */     return EXAMPLES;
/*    */   }
/*    */   
/*    */   private static Operation getOperator(String operator) throws CommandSyntaxException {
/* 57 */     if (operator.equals("><")) return (a, b) -> {
/*    */           int i = a.getScore(); a.setScore(b.getScore());
/*    */           b.setScore(i);
/*    */         }; 
/* 61 */     return getIntOperator(operator);
/*    */   }
/*    */   
/*    */   private static IntOperator getIntOperator(String operator) throws CommandSyntaxException {
/* 65 */     switch (operator) {
/*    */       case "=":
/*    */       
/*    */       
/*    */       case "+=":
/*    */       
/*    */       
/*    */       case "-=":
/*    */       
/*    */       
/*    */       case "*=":
/*    */       
/*    */       case "/=":
/*    */       
/*    */       case "%=":
/*    */       
/*    */       case "<":
/*    */       
/*    */       case ">":
/*    */       
/*    */     } 
/* 86 */     throw INVALID_OPERATION.create();
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface Operation {
/*    */     void apply(ScoreAccess param1ScoreAccess1, ScoreAccess param1ScoreAccess2) throws CommandSyntaxException; }
/*    */   
/*    */   @FunctionalInterface
/*    */   private static interface IntOperator extends Operation {
/*    */     default void apply(ScoreAccess scoreAccess, ScoreAccess scoreAccess2) throws CommandSyntaxException {
/* 96 */       scoreAccess.setScore(apply(scoreAccess.getScore(), scoreAccess2.getScore()));
/*    */     }
/*    */     
/*    */     int apply(int param1Int1, int param1Int2) throws CommandSyntaxException;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\OperationArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */