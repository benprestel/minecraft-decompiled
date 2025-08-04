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
/*    */ import java.util.Collections;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.command.CommandSource;
/*    */ import net.minecraft.server.command.CommandManager;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ColumnPos;
/*    */ 
/*    */ public class ColumnPosArgumentType implements ArgumentType<PosArgument> {
/*    */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "0 0", "~ ~", "~1 ~-2", "^ ^", "^-1 ^0" });
/*    */   
/*    */   public static ColumnPosArgumentType columnPos() {
/* 26 */     return new ColumnPosArgumentType();
/*    */   }
/*    */   public static final SimpleCommandExceptionType INCOMPLETE_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.pos2d.incomplete"));
/*    */   public static ColumnPos getColumnPos(CommandContext<ServerCommandSource> context, String name) {
/* 30 */     BlockPos blockPos = ((PosArgument)context.getArgument(name, PosArgument.class)).toAbsoluteBlockPos((ServerCommandSource)context.getSource());
/* 31 */     return new ColumnPos(blockPos.getX(), blockPos.getZ());
/*    */   }
/*    */   
/*    */   public PosArgument parse(StringReader stringReader) throws CommandSyntaxException {
/* 35 */     int i = stringReader.getCursor();
/* 36 */     if (!stringReader.canRead()) {
/* 37 */       throw INCOMPLETE_EXCEPTION.createWithContext(stringReader);
/*    */     }
/* 39 */     CoordinateArgument coordinateArgument = CoordinateArgument.parse(stringReader);
/* 40 */     if (!stringReader.canRead() || stringReader.peek() != ' ') {
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 45 */       stringReader.setCursor(i);
/* 46 */       throw INCOMPLETE_EXCEPTION.createWithContext(stringReader);
/*    */     } 
/*    */     stringReader.skip();
/*    */     CoordinateArgument coordinateArgument2 = CoordinateArgument.parse(stringReader);
/*    */     return new DefaultPosArgument(coordinateArgument, new CoordinateArgument(true, 0.0D), coordinateArgument2);
/*    */   }
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 53 */     if (context.getSource() instanceof CommandSource) {
/*    */       Collection<CommandSource.RelativePosition> collection;
/*    */       
/* 56 */       String string = builder.getRemaining();
/*    */       
/* 58 */       if (!string.isEmpty() && string.charAt(0) == '^') {
/* 59 */         collection = Collections.singleton(CommandSource.RelativePosition.ZERO_LOCAL);
/*    */       } else {
/* 61 */         collection = ((CommandSource)context.getSource()).getBlockPositionSuggestions();
/*    */       } 
/*    */       
/* 64 */       return CommandSource.suggestColumnPositions(string, collection, builder, CommandManager.getCommandValidator(this::parse));
/*    */     } 
/*    */     return Suggestions.empty();
/*    */   }
/*    */   
/*    */   public Collection<String> getExamples() {
/* 70 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ColumnPosArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */