/*     */ package net.minecraft.server.function;
/*     */ 
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.ParseResults;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.context.ContextChain;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.command.SingleCommandAction;
/*     */ import net.minecraft.command.SourcedCommandAction;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.server.command.CommandManager;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public interface CommandFunction<T>
/*     */ {
/*     */   Identifier id();
/*     */   
/*     */   Procedure<T> withMacroReplaced(@Nullable NbtCompound paramNbtCompound, CommandDispatcher<T> paramCommandDispatcher) throws MacroException;
/*     */   
/*     */   private static boolean continuesToNextLine(CharSequence string) {
/*  24 */     int i = string.length();
/*  25 */     return (i > 0 && string.charAt(i - 1) == '\\');
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <T extends net.minecraft.server.command.AbstractServerCommandSource<T>> CommandFunction<T> create(Identifier id, CommandDispatcher<T> dispatcher, T source, List<String> lines) {
/*  36 */     FunctionBuilder<T> functionBuilder = new FunctionBuilder<>();
/*     */     
/*  38 */     for (int i = 0; i < lines.size(); i++) {
/*  39 */       String string3; int j = i + 1;
/*  40 */       String string = ((String)lines.get(i)).trim();
/*     */       
/*  42 */       if (continuesToNextLine(string)) {
/*  43 */         StringBuilder stringBuilder = new StringBuilder(string);
/*     */         
/*     */         do {
/*  46 */           if (++i == lines.size()) {
/*  47 */             throw new IllegalArgumentException("Line continuation at end of file");
/*     */           }
/*     */           
/*  50 */           stringBuilder.deleteCharAt(stringBuilder.length() - 1);
/*  51 */           String string2 = ((String)lines.get(i)).trim();
/*  52 */           stringBuilder.append(string2);
/*  53 */           validateCommandLength(stringBuilder);
/*  54 */         } while (continuesToNextLine(stringBuilder));
/*     */         
/*  56 */         string3 = stringBuilder.toString();
/*     */       } else {
/*  58 */         string3 = string;
/*     */       } 
/*     */       
/*  61 */       validateCommandLength(string3);
/*  62 */       StringReader stringReader = new StringReader(string3);
/*  63 */       if (stringReader.canRead() && stringReader.peek() != '#') {
/*  64 */         if (stringReader.peek() == '/') {
/*  65 */           stringReader.skip();
/*  66 */           if (stringReader.peek() == '/') {
/*  67 */             throw new IllegalArgumentException("Unknown or invalid command '" + string3 + "' on line " + j + " (if you intended to make a comment, use '#' not '//')");
/*     */           }
/*     */           
/*  70 */           String string2 = stringReader.readUnquotedString();
/*     */           
/*  72 */           throw new IllegalArgumentException("Unknown or invalid command '" + string3 + "' on line " + j + " (did you mean '" + string2 + "'? Do not use a preceding forwards slash.)");
/*     */         } 
/*     */ 
/*     */         
/*  76 */         if (stringReader.peek() == '$') {
/*  77 */           functionBuilder.addMacroCommand(string3.substring(1), j, source);
/*     */         } else {
/*     */           try {
/*  80 */             functionBuilder.addAction(parse(dispatcher, source, stringReader));
/*  81 */           } catch (CommandSyntaxException commandSyntaxException) {
/*  82 */             throw new IllegalArgumentException("Whilst parsing command on line " + j + ": " + commandSyntaxException.getMessage());
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  88 */     return functionBuilder.toCommandFunction(id);
/*     */   }
/*     */   
/*     */   static void validateCommandLength(CharSequence command) {
/*  92 */     if (command.length() > 2000000) {
/*  93 */       CharSequence charSequence = command.subSequence(0, Math.min(512, 2000000));
/*  94 */       throw new IllegalStateException("Command too long: " + command.length() + " characters, contents: " + String.valueOf(charSequence) + "...");
/*     */     } 
/*     */   }
/*     */   
/*     */   static <T extends net.minecraft.server.command.AbstractServerCommandSource<T>> SourcedCommandAction<T> parse(CommandDispatcher<T> dispatcher, T source, StringReader reader) throws CommandSyntaxException {
/*  99 */     ParseResults<T> parseResults = dispatcher.parse(reader, source);
/* 100 */     CommandManager.throwException(parseResults);
/* 101 */     Optional<ContextChain<T>> optional = ContextChain.tryFlatten(parseResults.getContext().build(reader.getString()));
/* 102 */     if (optional.isEmpty()) {
/* 103 */       throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherUnknownCommand().createWithContext(parseResults.getReader());
/*     */     }
/* 105 */     return (SourcedCommandAction<T>)new SingleCommandAction.Sourced(reader.getString(), optional.get());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\function\CommandFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */