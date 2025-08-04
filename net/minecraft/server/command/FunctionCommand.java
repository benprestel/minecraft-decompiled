/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.builder.ArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.context.ContextChain;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.Collection;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.command.ControlFlowAware;
/*     */ import net.minecraft.command.DataCommandObject;
/*     */ import net.minecraft.command.ExecutionControl;
/*     */ import net.minecraft.command.ExecutionFlags;
/*     */ import net.minecraft.command.ReturnValueConsumer;
/*     */ import net.minecraft.command.argument.NbtCompoundArgumentType;
/*     */ import net.minecraft.command.argument.NbtPathArgumentType;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.server.function.CommandFunction;
/*     */ import net.minecraft.server.function.CommandFunctionManager;
/*     */ import net.minecraft.server.function.MacroException;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.Texts;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class FunctionCommand {
/*     */   private static final DynamicCommandExceptionType ARGUMENT_NOT_COMPOUND_EXCEPTION;
/*     */   static final DynamicCommandExceptionType NO_FUNCTIONS_EXCEPTION;
/*     */   
/*  38 */   static { ARGUMENT_NOT_COMPOUND_EXCEPTION = new DynamicCommandExceptionType(argument -> Text.stringifiedTranslatable("commands.function.error.argument_not_compound", new Object[] { argument }));
/*     */ 
/*     */     
/*  41 */     NO_FUNCTIONS_EXCEPTION = new DynamicCommandExceptionType(argument -> Text.stringifiedTranslatable("commands.function.scheduled.no_functions", new Object[] { argument }));
/*     */ 
/*     */ 
/*     */     
/*  45 */     INSTANTIATION_FAILURE_EXCEPTION = new Dynamic2CommandExceptionType((argument, argument2) -> Text.stringifiedTranslatable("commands.function.instantiationFailure", new Object[] { argument, argument2 })); SUGGESTION_PROVIDER = ((context, builder) -> { CommandFunctionManager commandFunctionManager = ((ServerCommandSource)context.getSource()).getServer().getCommandFunctionManager(); CommandSource.suggestIdentifiers(commandFunctionManager.getFunctionTags(), builder, "#"); return CommandSource.suggestIdentifiers(commandFunctionManager.getAllFunctions(), builder); }); } @VisibleForTesting public static final Dynamic2CommandExceptionType INSTANTIATION_FAILURE_EXCEPTION; public static final SuggestionProvider<ServerCommandSource> SUGGESTION_PROVIDER; static final ResultConsumer<ServerCommandSource> RESULT_REPORTER = new ResultConsumer<ServerCommandSource>()
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void accept(ServerCommandSource serverCommandSource, Identifier identifier, int i)
/*     */       {
/*  54 */         serverCommandSource.sendFeedback(() -> Text.translatable("commands.function.result", new Object[] { Text.of(identifier), Integer.valueOf(i) }), true);
/*     */       }
/*     */     };
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  59 */     LiteralArgumentBuilder<ServerCommandSource> literalArgumentBuilder = CommandManager.literal("with");
/*     */     
/*  61 */     for (DataCommand.ObjectType objectType : DataCommand.SOURCE_OBJECT_TYPES) {
/*  62 */       objectType.addArgumentsToBuilder((ArgumentBuilder)literalArgumentBuilder, builder -> builder.executes((com.mojang.brigadier.Command)new Command(objectType)
/*     */             {
/*     */               protected NbtCompound getArguments(CommandContext<ServerCommandSource> context) throws CommandSyntaxException {
/*  65 */                 return this.field_46647.getObject(context).getNbt();
/*     */               }
/*     */             }).then(CommandManager.<T>argument("path", (ArgumentType<T>)NbtPathArgumentType.nbtPath()).executes((com.mojang.brigadier.Command)new Command(objectType)
/*     */               {
/*     */                 protected NbtCompound getArguments(CommandContext<ServerCommandSource> context) throws CommandSyntaxException {
/*  70 */                   return FunctionCommand.getArgument(NbtPathArgumentType.getNbtPath(context, "path"), this.field_46648.getObject(context));
/*     */                 }
/*     */               })));
/*     */     } 
/*     */     
/*  75 */     dispatcher.register(
/*  76 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("function")
/*  77 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  78 */         .then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("name", (ArgumentType<T>)CommandFunctionArgumentType.commandFunction()).suggests(SUGGESTION_PROVIDER).executes((com.mojang.brigadier.Command)new Command()
/*     */             {
/*     */               @Nullable
/*     */               protected NbtCompound getArguments(CommandContext<ServerCommandSource> context) {
/*  82 */                 return null;
/*     */               }
/*  84 */             })).then(CommandManager.<T>argument("arguments", (ArgumentType<T>)NbtCompoundArgumentType.nbtCompound()).executes((com.mojang.brigadier.Command)new Command()
/*     */               {
/*     */                 protected NbtCompound getArguments(CommandContext<ServerCommandSource> context) {
/*  87 */                   return NbtCompoundArgumentType.getNbtCompound(context, "arguments");
/*     */                 }
/*  89 */               }))).then((ArgumentBuilder)literalArgumentBuilder)));
/*     */   }
/*     */ 
/*     */   
/*     */   static NbtCompound getArgument(NbtPathArgumentType.NbtPath path, DataCommandObject object) throws CommandSyntaxException {
/*  94 */     NbtElement nbtElement = DataCommand.getNbt(path, object);
/*  95 */     if (nbtElement instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)nbtElement;
/*  96 */       return nbtCompound; }
/*     */     
/*  98 */     throw ARGUMENT_NOT_COMPOUND_EXCEPTION.create(nbtElement.getNbtType().getCrashReportName());
/*     */   }
/*     */ 
/*     */   
/*     */   public static ServerCommandSource createFunctionCommandSource(ServerCommandSource source) {
/* 103 */     return source.withSilent().withMaxLevel(2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T extends AbstractServerCommandSource<T>> void enqueueAction(Collection<CommandFunction<T>> commandFunctions, @Nullable NbtCompound args, T parentSource, T functionSource, ExecutionControl<T> control, ResultConsumer<T> resultConsumer, ExecutionFlags flags) throws CommandSyntaxException {
/* 115 */     if (flags.isInsideReturnRun()) {
/* 116 */       enqueueInReturnRun(commandFunctions, args, parentSource, functionSource, control, resultConsumer);
/*     */     } else {
/* 118 */       enqueueOutsideReturnRun(commandFunctions, args, parentSource, functionSource, control, resultConsumer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T extends AbstractServerCommandSource<T>> void enqueueFunction(@Nullable NbtCompound args, ExecutionControl<T> control, CommandDispatcher<T> dispatcher, T source, CommandFunction<T> function, Identifier id, ReturnValueConsumer returnValueConsumer, boolean propagateReturn) throws CommandSyntaxException {
/*     */     try {
/* 133 */       Procedure<T> procedure = function.withMacroReplaced(args, dispatcher);
/* 134 */       control.enqueueAction((new CommandFunctionAction(procedure, returnValueConsumer, propagateReturn)).bind(source));
/* 135 */     } catch (MacroException macroException) {
/* 136 */       throw INSTANTIATION_FAILURE_EXCEPTION.create(id, macroException.getMessage());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T extends AbstractServerCommandSource<T>> ReturnValueConsumer wrapReturnValueConsumer(T flags, ResultConsumer<T> resultConsumer, Identifier id, ReturnValueConsumer wrapped) {
/* 143 */     return flags.isSilent() ? wrapped : ((successful, returnValue) -> {
/*     */         resultConsumer.accept(abstractServerCommandSource, identifier, returnValue);
/*     */         returnValueConsumer.onResult(successful, returnValue);
/*     */       });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T extends AbstractServerCommandSource<T>> void enqueueInReturnRun(Collection<CommandFunction<T>> functions, @Nullable NbtCompound args, T parentSource, T functionSource, ExecutionControl<T> control, ResultConsumer<T> resultConsumer) throws CommandSyntaxException {
/* 157 */     CommandDispatcher<T> commandDispatcher = parentSource.getDispatcher();
/* 158 */     T abstractServerCommandSource = functionSource.withDummyReturnValueConsumer();
/* 159 */     ReturnValueConsumer returnValueConsumer = ReturnValueConsumer.chain(parentSource.getReturnValueConsumer(), control.getFrame().returnValueConsumer());
/*     */     
/* 161 */     for (CommandFunction<T> commandFunction : functions) {
/* 162 */       Identifier identifier = commandFunction.id();
/* 163 */       ReturnValueConsumer returnValueConsumer2 = wrapReturnValueConsumer(parentSource, resultConsumer, identifier, returnValueConsumer);
/* 164 */       enqueueFunction(args, control, commandDispatcher, abstractServerCommandSource, commandFunction, identifier, returnValueConsumer2, true);
/*     */     } 
/*     */     
/* 167 */     control.enqueueAction(FallthroughCommandAction.getInstance());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T extends AbstractServerCommandSource<T>> void enqueueOutsideReturnRun(Collection<CommandFunction<T>> functions, @Nullable NbtCompound args, T parentSource, T functionSource, ExecutionControl<T> control, ResultConsumer<T> resultConsumer) throws CommandSyntaxException {
/* 178 */     CommandDispatcher<T> commandDispatcher = parentSource.getDispatcher();
/* 179 */     T abstractServerCommandSource = functionSource.withDummyReturnValueConsumer();
/* 180 */     ReturnValueConsumer returnValueConsumer = parentSource.getReturnValueConsumer();
/* 181 */     if (functions.isEmpty())
/* 182 */       return;  if (functions.size() == 1) {
/* 183 */       CommandFunction<T> commandFunction = functions.iterator().next();
/* 184 */       Identifier identifier = commandFunction.id();
/* 185 */       ReturnValueConsumer returnValueConsumer2 = wrapReturnValueConsumer(parentSource, resultConsumer, identifier, returnValueConsumer);
/* 186 */       enqueueFunction(args, control, commandDispatcher, abstractServerCommandSource, commandFunction, identifier, returnValueConsumer2, false);
/* 187 */     } else if (returnValueConsumer == ReturnValueConsumer.EMPTY) {
/* 188 */       for (CommandFunction<T> commandFunction2 : functions) {
/* 189 */         Identifier identifier2 = commandFunction2.id();
/* 190 */         ReturnValueConsumer returnValueConsumer3 = wrapReturnValueConsumer(parentSource, resultConsumer, identifier2, returnValueConsumer);
/* 191 */         enqueueFunction(args, control, commandDispatcher, abstractServerCommandSource, commandFunction2, identifier2, returnValueConsumer3, false);
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */ 
/*     */       
/* 204 */       ReturnValueAdder returnValueAdder = new ReturnValueAdder();
/* 205 */       ReturnValueConsumer returnValueConsumer4 = (successful, returnValue) -> returnValueAdder.onSuccess(returnValue);
/*     */       
/* 207 */       for (CommandFunction<T> commandFunction3 : functions) {
/* 208 */         Identifier identifier3 = commandFunction3.id();
/* 209 */         ReturnValueConsumer returnValueConsumer5 = wrapReturnValueConsumer(parentSource, resultConsumer, identifier3, returnValueConsumer4);
/* 210 */         enqueueFunction(args, control, commandDispatcher, abstractServerCommandSource, commandFunction3, identifier3, returnValueConsumer5, false);
/*     */       } 
/*     */       
/* 213 */       control.enqueueAction((context, frame) -> {
/*     */             if (returnValueAdder.successful)
/*     */               returnValueConsumer.onSuccess(returnValueAdder.returnValue); 
/*     */           });
/*     */     } 
/*     */   }
/*     */   
/*     */   class ReturnValueAdder {
/*     */     boolean successful;
/*     */     int returnValue;
/*     */     
/*     */     public void onSuccess(int returnValue) {
/*     */       this.successful = true;
/*     */       this.returnValue += returnValue;
/*     */     }
/*     */   }
/*     */   
/*     */   private static abstract class Command extends ControlFlowAware.Helper<ServerCommandSource> implements ControlFlowAware.Command<ServerCommandSource> {
/*     */     public void executeInner(ServerCommandSource serverCommandSource, ContextChain<ServerCommandSource> contextChain, ExecutionFlags executionFlags, ExecutionControl<ServerCommandSource> executionControl) throws CommandSyntaxException {
/* 232 */       CommandContext<ServerCommandSource> commandContext = contextChain.getTopContext().copyFor(serverCommandSource);
/* 233 */       Pair<Identifier, Collection<CommandFunction<ServerCommandSource>>> pair = CommandFunctionArgumentType.getIdentifiedFunctions(commandContext, "name");
/* 234 */       Collection<CommandFunction<ServerCommandSource>> collection = (Collection<CommandFunction<ServerCommandSource>>)pair.getSecond();
/* 235 */       if (collection.isEmpty()) {
/* 236 */         throw FunctionCommand.NO_FUNCTIONS_EXCEPTION.create(Text.of((Identifier)pair.getFirst()));
/*     */       }
/* 238 */       NbtCompound nbtCompound = getArguments(commandContext);
/* 239 */       ServerCommandSource serverCommandSource2 = FunctionCommand.createFunctionCommandSource(serverCommandSource);
/* 240 */       if (collection.size() == 1) {
/*     */         
/* 242 */         serverCommandSource.sendFeedback(() -> Text.translatable("commands.function.scheduled.single", new Object[] { Text.of(((CommandFunction)collection.iterator().next()).id()) }), true);
/*     */       }
/*     */       else {
/*     */         
/* 246 */         serverCommandSource.sendFeedback(() -> Text.translatable("commands.function.scheduled.multiple", new Object[] { Texts.join(collection.stream().map(CommandFunction::id).toList(), Text::of) }), true);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 251 */       FunctionCommand.enqueueAction(collection, nbtCompound, serverCommandSource, serverCommandSource2, executionControl, FunctionCommand.RESULT_REPORTER, executionFlags);
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     protected abstract NbtCompound getArguments(CommandContext<ServerCommandSource> param1CommandContext) throws CommandSyntaxException;
/*     */   }
/*     */   
/*     */   public static interface ResultConsumer<T> {
/*     */     void accept(T param1T, Identifier param1Identifier, int param1Int);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\FunctionCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */