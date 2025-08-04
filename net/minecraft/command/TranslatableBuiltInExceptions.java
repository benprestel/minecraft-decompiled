/*     */ package net.minecraft.command;
/*     */ 
/*     */ import com.mojang.brigadier.Message;
/*     */ 
/*     */ public class TranslatableBuiltInExceptions implements BuiltInExceptionProvider {
/*     */   private static final Dynamic2CommandExceptionType DOUBLE_TOO_LOW;
/*     */   private static final Dynamic2CommandExceptionType DOUBLE_TOO_HIGH;
/*     */   private static final Dynamic2CommandExceptionType FLOAT_TOO_LOW;
/*     */   private static final Dynamic2CommandExceptionType FLOAT_TOO_HIGH;
/*     */   
/*  11 */   static { DOUBLE_TOO_LOW = new Dynamic2CommandExceptionType((found, min) -> Text.stringifiedTranslatable("argument.double.low", new Object[] { min, found }));
/*     */ 
/*     */     
/*  14 */     DOUBLE_TOO_HIGH = new Dynamic2CommandExceptionType((found, max) -> Text.stringifiedTranslatable("argument.double.big", new Object[] { max, found }));
/*     */ 
/*     */     
/*  17 */     FLOAT_TOO_LOW = new Dynamic2CommandExceptionType((found, min) -> Text.stringifiedTranslatable("argument.float.low", new Object[] { min, found }));
/*     */ 
/*     */     
/*  20 */     FLOAT_TOO_HIGH = new Dynamic2CommandExceptionType((found, max) -> Text.stringifiedTranslatable("argument.float.big", new Object[] { max, found }));
/*     */ 
/*     */     
/*  23 */     INTEGER_TOO_LOW = new Dynamic2CommandExceptionType((found, min) -> Text.stringifiedTranslatable("argument.integer.low", new Object[] { min, found }));
/*     */ 
/*     */     
/*  26 */     INTEGER_TOO_HIGH = new Dynamic2CommandExceptionType((found, max) -> Text.stringifiedTranslatable("argument.integer.big", new Object[] { max, found }));
/*     */ 
/*     */     
/*  29 */     LONG_TOO_LOW = new Dynamic2CommandExceptionType((found, min) -> Text.stringifiedTranslatable("argument.long.low", new Object[] { min, found }));
/*     */ 
/*     */     
/*  32 */     LONG_TOO_HIGH = new Dynamic2CommandExceptionType((found, max) -> Text.stringifiedTranslatable("argument.long.big", new Object[] { max, found }));
/*     */ 
/*     */     
/*  35 */     LITERAL_INCORRECT = new DynamicCommandExceptionType(expected -> Text.stringifiedTranslatable("argument.literal.incorrect", new Object[] { expected })); } private static final Dynamic2CommandExceptionType INTEGER_TOO_LOW; private static final Dynamic2CommandExceptionType INTEGER_TOO_HIGH; private static final Dynamic2CommandExceptionType LONG_TOO_LOW; private static final Dynamic2CommandExceptionType LONG_TOO_HIGH; private static final DynamicCommandExceptionType LITERAL_INCORRECT; private static final SimpleCommandExceptionType READER_EXPECTED_START_QUOTE = new SimpleCommandExceptionType((Message)Text.translatable("parsing.quote.expected.start")); private static final SimpleCommandExceptionType READER_EXPECTED_END_QUOTE = new SimpleCommandExceptionType((Message)Text.translatable("parsing.quote.expected.end"));
/*     */   private static final DynamicCommandExceptionType READER_INVALID_ESCAPE;
/*     */   private static final DynamicCommandExceptionType READER_INVALID_BOOL;
/*     */   private static final DynamicCommandExceptionType READER_INVALID_INT;
/*     */   
/*  40 */   static { READER_INVALID_ESCAPE = new DynamicCommandExceptionType(character -> Text.stringifiedTranslatable("parsing.quote.escape", new Object[] { character }));
/*     */ 
/*     */     
/*  43 */     READER_INVALID_BOOL = new DynamicCommandExceptionType(value -> Text.stringifiedTranslatable("parsing.bool.invalid", new Object[] { value }));
/*     */ 
/*     */     
/*  46 */     READER_INVALID_INT = new DynamicCommandExceptionType(value -> Text.stringifiedTranslatable("parsing.int.invalid", new Object[] { value })); } private static final SimpleCommandExceptionType READER_EXPECTED_INT = new SimpleCommandExceptionType((Message)Text.translatable("parsing.int.expected"));
/*     */   
/*     */   private static final DynamicCommandExceptionType READER_INVALID_LONG;
/*     */   
/*  50 */   private static final SimpleCommandExceptionType READER_EXPECTED_LONG = new SimpleCommandExceptionType((Message)Text.translatable("parsing.long.expected")); private static final DynamicCommandExceptionType READER_INVALID_DOUBLE; static { READER_INVALID_LONG = new DynamicCommandExceptionType(value -> Text.stringifiedTranslatable("parsing.long.invalid", new Object[] { value })); }
/*     */ 
/*     */ 
/*     */   
/*  54 */   private static final SimpleCommandExceptionType READER_EXPECTED_DOUBLE = new SimpleCommandExceptionType((Message)Text.translatable("parsing.double.expected")); private static final DynamicCommandExceptionType READER_INVALID_FLOAT; static { READER_INVALID_DOUBLE = new DynamicCommandExceptionType(value -> Text.stringifiedTranslatable("parsing.double.invalid", new Object[] { value })); }
/*     */ 
/*     */ 
/*     */   
/*  58 */   private static final SimpleCommandExceptionType READER_EXPECTED_FLOAT = new SimpleCommandExceptionType((Message)Text.translatable("parsing.float.expected")); private static final SimpleCommandExceptionType READER_EXPECTED_BOOL = new SimpleCommandExceptionType((Message)Text.translatable("parsing.bool.expected")); private static final DynamicCommandExceptionType READER_EXPECTED_SYMBOL; static { READER_INVALID_FLOAT = new DynamicCommandExceptionType(value -> Text.stringifiedTranslatable("parsing.float.invalid", new Object[] { value })); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  63 */   private static final SimpleCommandExceptionType DISPATCHER_UNKNOWN_COMMAND = new SimpleCommandExceptionType((Message)Text.translatable("command.unknown.command")); private static final SimpleCommandExceptionType DISPATCHER_UNKNOWN_ARGUMENT = new SimpleCommandExceptionType((Message)Text.translatable("command.unknown.argument")); private static final SimpleCommandExceptionType DISPATCHER_EXPECTED_ARGUMENT_SEPARATOR = new SimpleCommandExceptionType((Message)Text.translatable("command.expected.separator")); private static final DynamicCommandExceptionType DISPATCHER_PARSE_EXCEPTION; static { READER_EXPECTED_SYMBOL = new DynamicCommandExceptionType(symbol -> Text.stringifiedTranslatable("parsing.expected", new Object[] { symbol })); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static {
/*  71 */     DISPATCHER_PARSE_EXCEPTION = new DynamicCommandExceptionType(message -> Text.stringifiedTranslatable("command.exception", new Object[] { message }));
/*     */   }
/*     */ 
/*     */   
/*     */   public Dynamic2CommandExceptionType doubleTooLow() {
/*  76 */     return DOUBLE_TOO_LOW;
/*     */   }
/*     */ 
/*     */   
/*     */   public Dynamic2CommandExceptionType doubleTooHigh() {
/*  81 */     return DOUBLE_TOO_HIGH;
/*     */   }
/*     */ 
/*     */   
/*     */   public Dynamic2CommandExceptionType floatTooLow() {
/*  86 */     return FLOAT_TOO_LOW;
/*     */   }
/*     */ 
/*     */   
/*     */   public Dynamic2CommandExceptionType floatTooHigh() {
/*  91 */     return FLOAT_TOO_HIGH;
/*     */   }
/*     */ 
/*     */   
/*     */   public Dynamic2CommandExceptionType integerTooLow() {
/*  96 */     return INTEGER_TOO_LOW;
/*     */   }
/*     */ 
/*     */   
/*     */   public Dynamic2CommandExceptionType integerTooHigh() {
/* 101 */     return INTEGER_TOO_HIGH;
/*     */   }
/*     */ 
/*     */   
/*     */   public Dynamic2CommandExceptionType longTooLow() {
/* 106 */     return LONG_TOO_LOW;
/*     */   }
/*     */ 
/*     */   
/*     */   public Dynamic2CommandExceptionType longTooHigh() {
/* 111 */     return LONG_TOO_HIGH;
/*     */   }
/*     */ 
/*     */   
/*     */   public DynamicCommandExceptionType literalIncorrect() {
/* 116 */     return LITERAL_INCORRECT;
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleCommandExceptionType readerExpectedStartOfQuote() {
/* 121 */     return READER_EXPECTED_START_QUOTE;
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleCommandExceptionType readerExpectedEndOfQuote() {
/* 126 */     return READER_EXPECTED_END_QUOTE;
/*     */   }
/*     */ 
/*     */   
/*     */   public DynamicCommandExceptionType readerInvalidEscape() {
/* 131 */     return READER_INVALID_ESCAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public DynamicCommandExceptionType readerInvalidBool() {
/* 136 */     return READER_INVALID_BOOL;
/*     */   }
/*     */ 
/*     */   
/*     */   public DynamicCommandExceptionType readerInvalidInt() {
/* 141 */     return READER_INVALID_INT;
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleCommandExceptionType readerExpectedInt() {
/* 146 */     return READER_EXPECTED_INT;
/*     */   }
/*     */ 
/*     */   
/*     */   public DynamicCommandExceptionType readerInvalidLong() {
/* 151 */     return READER_INVALID_LONG;
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleCommandExceptionType readerExpectedLong() {
/* 156 */     return READER_EXPECTED_LONG;
/*     */   }
/*     */ 
/*     */   
/*     */   public DynamicCommandExceptionType readerInvalidDouble() {
/* 161 */     return READER_INVALID_DOUBLE;
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleCommandExceptionType readerExpectedDouble() {
/* 166 */     return READER_EXPECTED_DOUBLE;
/*     */   }
/*     */ 
/*     */   
/*     */   public DynamicCommandExceptionType readerInvalidFloat() {
/* 171 */     return READER_INVALID_FLOAT;
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleCommandExceptionType readerExpectedFloat() {
/* 176 */     return READER_EXPECTED_FLOAT;
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleCommandExceptionType readerExpectedBool() {
/* 181 */     return READER_EXPECTED_BOOL;
/*     */   }
/*     */ 
/*     */   
/*     */   public DynamicCommandExceptionType readerExpectedSymbol() {
/* 186 */     return READER_EXPECTED_SYMBOL;
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleCommandExceptionType dispatcherUnknownCommand() {
/* 191 */     return DISPATCHER_UNKNOWN_COMMAND;
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleCommandExceptionType dispatcherUnknownArgument() {
/* 196 */     return DISPATCHER_UNKNOWN_ARGUMENT;
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleCommandExceptionType dispatcherExpectedArgumentSeparator() {
/* 201 */     return DISPATCHER_EXPECTED_ARGUMENT_SEPARATOR;
/*     */   }
/*     */ 
/*     */   
/*     */   public DynamicCommandExceptionType dispatcherParseException() {
/* 206 */     return DISPATCHER_PARSE_EXCEPTION;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\TranslatableBuiltInExceptions.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */