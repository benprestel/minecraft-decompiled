/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.function.CommandFunction;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ 
/*     */ public class CommandFunctionArgumentType
/*     */   implements ArgumentType<CommandFunctionArgumentType.FunctionArgument> {
/*  21 */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "foo", "foo:bar", "#foo" }); private static final DynamicCommandExceptionType UNKNOWN_FUNCTION_TAG_EXCEPTION; static { UNKNOWN_FUNCTION_TAG_EXCEPTION = new DynamicCommandExceptionType(id -> Text.stringifiedTranslatable("arguments.function.tag.unknown", new Object[] { id }));
/*     */ 
/*     */     
/*  24 */     UNKNOWN_FUNCTION_EXCEPTION = new DynamicCommandExceptionType(id -> Text.stringifiedTranslatable("arguments.function.unknown", new Object[] { id })); }
/*     */   
/*     */   private static final DynamicCommandExceptionType UNKNOWN_FUNCTION_EXCEPTION;
/*     */   public static CommandFunctionArgumentType commandFunction() {
/*  28 */     return new CommandFunctionArgumentType();
/*     */   }
/*     */   
/*     */   public FunctionArgument parse(StringReader stringReader) throws CommandSyntaxException {
/*  32 */     if (stringReader.canRead() && stringReader.peek() == '#') {
/*  33 */       stringReader.skip();
/*  34 */       Identifier identifier1 = Identifier.fromCommandInput(stringReader);
/*  35 */       return new FunctionArgument(this, identifier1)
/*     */         {
/*     */           public Collection<CommandFunction<ServerCommandSource>> getFunctions(CommandContext<ServerCommandSource> context) throws CommandSyntaxException {
/*  38 */             return CommandFunctionArgumentType.getFunctionTag(context, this.field_10785);
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public Pair<Identifier, Either<CommandFunction<ServerCommandSource>, Collection<CommandFunction<ServerCommandSource>>>> getFunctionOrTag(CommandContext<ServerCommandSource> context) throws CommandSyntaxException {
/*  45 */             return Pair.of(this.field_10785, Either.right(CommandFunctionArgumentType.getFunctionTag(context, this.field_10785)));
/*     */           }
/*     */ 
/*     */           
/*     */           public Pair<Identifier, Collection<CommandFunction<ServerCommandSource>>> getIdentifiedFunctions(CommandContext<ServerCommandSource> context) throws CommandSyntaxException {
/*  50 */             return Pair.of(this.field_10785, CommandFunctionArgumentType.getFunctionTag(context, this.field_10785));
/*     */           }
/*     */         };
/*     */     } 
/*  54 */     Identifier identifier = Identifier.fromCommandInput(stringReader);
/*  55 */     return new FunctionArgument(this, identifier)
/*     */       {
/*     */         public Collection<CommandFunction<ServerCommandSource>> getFunctions(CommandContext<ServerCommandSource> context) throws CommandSyntaxException {
/*  58 */           return Collections.singleton(CommandFunctionArgumentType.getFunction(context, this.field_10787));
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         public Pair<Identifier, Either<CommandFunction<ServerCommandSource>, Collection<CommandFunction<ServerCommandSource>>>> getFunctionOrTag(CommandContext<ServerCommandSource> context) throws CommandSyntaxException {
/*  65 */           return Pair.of(this.field_10787, Either.left(CommandFunctionArgumentType.getFunction(context, this.field_10787)));
/*     */         }
/*     */ 
/*     */         
/*     */         public Pair<Identifier, Collection<CommandFunction<ServerCommandSource>>> getIdentifiedFunctions(CommandContext<ServerCommandSource> context) throws CommandSyntaxException {
/*  70 */           return Pair.of(this.field_10787, Collections.singleton(CommandFunctionArgumentType.getFunction(context, this.field_10787)));
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   static CommandFunction<ServerCommandSource> getFunction(CommandContext<ServerCommandSource> context, Identifier id) throws CommandSyntaxException {
/*  77 */     return (CommandFunction<ServerCommandSource>)((ServerCommandSource)context.getSource()).getServer().getCommandFunctionManager().getFunction(id)
/*     */ 
/*     */ 
/*     */       
/*  81 */       .orElseThrow(() -> UNKNOWN_FUNCTION_EXCEPTION.create(identifier.toString()));
/*     */   }
/*     */   
/*     */   static Collection<CommandFunction<ServerCommandSource>> getFunctionTag(CommandContext<ServerCommandSource> context, Identifier id) throws CommandSyntaxException {
/*  85 */     Collection<CommandFunction<ServerCommandSource>> collection = ((ServerCommandSource)context.getSource()).getServer().getCommandFunctionManager().getTag(id);
/*  86 */     if (collection == null) {
/*  87 */       throw UNKNOWN_FUNCTION_TAG_EXCEPTION.create(id.toString());
/*     */     }
/*  89 */     return collection;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Collection<CommandFunction<ServerCommandSource>> getFunctions(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  94 */     return ((FunctionArgument)context.getArgument(name, FunctionArgument.class)).getFunctions(context);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Pair<Identifier, Either<CommandFunction<ServerCommandSource>, Collection<CommandFunction<ServerCommandSource>>>> getFunctionOrTag(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/* 100 */     return ((FunctionArgument)context.getArgument(name, FunctionArgument.class)).getFunctionOrTag(context);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Pair<Identifier, Collection<CommandFunction<ServerCommandSource>>> getIdentifiedFunctions(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/* 106 */     return ((FunctionArgument)context.getArgument(name, FunctionArgument.class)).getIdentifiedFunctions(context);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Collection<String> getExamples() {
/* 112 */     return EXAMPLES;
/*     */   }
/*     */   
/*     */   public static interface FunctionArgument {
/*     */     Collection<CommandFunction<ServerCommandSource>> getFunctions(CommandContext<ServerCommandSource> param1CommandContext) throws CommandSyntaxException;
/*     */     
/*     */     Pair<Identifier, Either<CommandFunction<ServerCommandSource>, Collection<CommandFunction<ServerCommandSource>>>> getFunctionOrTag(CommandContext<ServerCommandSource> param1CommandContext) throws CommandSyntaxException;
/*     */     
/*     */     Pair<Identifier, Collection<CommandFunction<ServerCommandSource>>> getIdentifiedFunctions(CommandContext<ServerCommandSource> param1CommandContext) throws CommandSyntaxException;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\CommandFunctionArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */