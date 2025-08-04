/*     */ package net.minecraft.nbt;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.JavaOps;
/*     */ import it.unimi.dsi.fastutil.bytes.ByteArrayList;
/*     */ import it.unimi.dsi.fastutil.chars.CharList;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.HexFormat;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.regex.Pattern;
/*     */ import java.util.stream.IntStream;
/*     */ import java.util.stream.LongStream;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.packrat.CursorExceptionType;
/*     */ import net.minecraft.util.packrat.Literals;
/*     */ import net.minecraft.util.packrat.NumeralParsingRule;
/*     */ import net.minecraft.util.packrat.PackratParser;
/*     */ import net.minecraft.util.packrat.ParseResults;
/*     */ import net.minecraft.util.packrat.ParsingRule;
/*     */ import net.minecraft.util.packrat.ParsingRuleEntry;
/*     */ import net.minecraft.util.packrat.ParsingRules;
/*     */ import net.minecraft.util.packrat.ParsingState;
/*     */ import net.minecraft.util.packrat.PatternParsingRule;
/*     */ import net.minecraft.util.packrat.Symbol;
/*     */ import net.minecraft.util.packrat.Term;
/*     */ import net.minecraft.util.packrat.TokenParsingRule;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SnbtParsing {
/*     */   private static final DynamicCommandExceptionType NUMBER_PARSE_FAILURE_EXCEPTION;
/*     */   static final DynamicCommandExceptionType EXPECTED_HEX_ESCAPE_EXCEPTION;
/*     */   private static final DynamicCommandExceptionType INVALID_CODEPOINT_EXCEPTION;
/*     */   private static final DynamicCommandExceptionType NO_SUCH_OPERATION_EXCEPTION;
/*     */   
/*  44 */   static { NUMBER_PARSE_FAILURE_EXCEPTION = new DynamicCommandExceptionType(value -> Text.stringifiedTranslatable("snbt.parser.number_parse_failure", new Object[] { value }));
/*     */ 
/*     */     
/*  47 */     EXPECTED_HEX_ESCAPE_EXCEPTION = new DynamicCommandExceptionType(length -> Text.stringifiedTranslatable("snbt.parser.expected_hex_escape", new Object[] { length }));
/*     */ 
/*     */     
/*  50 */     INVALID_CODEPOINT_EXCEPTION = new DynamicCommandExceptionType(value -> Text.stringifiedTranslatable("snbt.parser.invalid_codepoint", new Object[] { value }));
/*     */ 
/*     */     
/*  53 */     NO_SUCH_OPERATION_EXCEPTION = new DynamicCommandExceptionType(operation -> Text.stringifiedTranslatable("snbt.parser.no_such_operation", new Object[] { operation })); } static final CursorExceptionType<CommandSyntaxException> EXPECTED_INTEGER_TYPE_EXCEPTION = CursorExceptionType.create(new SimpleCommandExceptionType((Message)Text.translatable("snbt.parser.expected_integer_type"))); private static final CursorExceptionType<CommandSyntaxException> EXPECTED_FLOAT_TYPE_EXCEPTION = CursorExceptionType.create(new SimpleCommandExceptionType((Message)Text.translatable("snbt.parser.expected_float_type"))); static final CursorExceptionType<CommandSyntaxException> EXPECTED_NON_NEGATIVE_NUMBER_EXCEPTION = CursorExceptionType.create(new SimpleCommandExceptionType((Message)Text.translatable("snbt.parser.expected_non_negative_number"))); private static final CursorExceptionType<CommandSyntaxException> INVALID_CHARACTER_NAME_EXCEPTION = CursorExceptionType.create(new SimpleCommandExceptionType((Message)Text.translatable("snbt.parser.invalid_character_name"))); static final CursorExceptionType<CommandSyntaxException> INVALID_ARRAY_ELEMENT_TYPE_EXCEPTION = CursorExceptionType.create(new SimpleCommandExceptionType((Message)Text.translatable("snbt.parser.invalid_array_element_type"))); private static final CursorExceptionType<CommandSyntaxException> INVALID_UNQUOTED_START_EXCEPTION = CursorExceptionType.create(new SimpleCommandExceptionType((Message)Text.translatable("snbt.parser.invalid_unquoted_start"))); private static final CursorExceptionType<CommandSyntaxException> EXPECTED_UNQUOTED_STRING_EXCEPTION = CursorExceptionType.create(new SimpleCommandExceptionType((Message)Text.translatable("snbt.parser.expected_unquoted_string"))); private static final CursorExceptionType<CommandSyntaxException> INVALID_STRING_CONTENTS_EXCEPTION = CursorExceptionType.create(new SimpleCommandExceptionType((Message)Text.translatable("snbt.parser.invalid_string_contents"))); private static final CursorExceptionType<CommandSyntaxException> EXPECTED_BINARY_NUMERAL_EXCEPTION = CursorExceptionType.create(new SimpleCommandExceptionType((Message)Text.translatable("snbt.parser.expected_binary_numeral"))); private static final CursorExceptionType<CommandSyntaxException> UNDERSCORE_NOT_ALLOWED_EXCEPTION = CursorExceptionType.create(new SimpleCommandExceptionType((Message)Text.translatable("snbt.parser.underscore_not_allowed"))); private static final CursorExceptionType<CommandSyntaxException> EXPECTED_DECIMAL_NUMERAL_EXCEPTION = CursorExceptionType.create(new SimpleCommandExceptionType((Message)Text.translatable("snbt.parser.expected_decimal_numeral"))); private static final CursorExceptionType<CommandSyntaxException> EXPECTED_HEX_NUMERAL_EXCEPTION = CursorExceptionType.create(new SimpleCommandExceptionType((Message)Text.translatable("snbt.parser.expected_hex_numeral"))); private static final CursorExceptionType<CommandSyntaxException> EMPTY_KEY_EXCEPTION = CursorExceptionType.create(new SimpleCommandExceptionType((Message)Text.translatable("snbt.parser.empty_key"))); private static final CursorExceptionType<CommandSyntaxException> LEADING_ZERO_NOT_ALLOWED_EXCEPTION = CursorExceptionType.create(new SimpleCommandExceptionType((Message)Text.translatable("snbt.parser.leading_zero_not_allowed"))); private static final CursorExceptionType<CommandSyntaxException> INFINITY_NOT_ALLOWED_EXCEPTION = CursorExceptionType.create(new SimpleCommandExceptionType((Message)Text.translatable("snbt.parser.infinity_not_allowed"))); private static final HexFormat HEX_FORMAT = HexFormat.of().withUpperCase(); private static final NumeralParsingRule BINARY_RULE = new NumeralParsingRule(EXPECTED_BINARY_NUMERAL_EXCEPTION, UNDERSCORE_NOT_ALLOWED_EXCEPTION)
/*     */     {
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       protected boolean accepts(char c)
/*     */       {
/* 104 */         switch (c) { case '0': case '1': case '_':  }  return false;
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */   
/*     */   private static final NumeralParsingRule DECIMAL_RULE = new NumeralParsingRule(EXPECTED_DECIMAL_NUMERAL_EXCEPTION, UNDERSCORE_NOT_ALLOWED_EXCEPTION)
/*     */     {
/*     */       protected boolean accepts(char c) {
/* 113 */         switch (c) { case '0': case '1': case '2': case '3': case '4': case '5': case '6': case '7': case '8': case '9': case '_':  }  return false;
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */   
/*     */   private static final NumeralParsingRule HEX_RULE = new NumeralParsingRule(EXPECTED_HEX_NUMERAL_EXCEPTION, UNDERSCORE_NOT_ALLOWED_EXCEPTION)
/*     */     {
/*     */       protected boolean accepts(char c) {
/* 122 */         switch (c) { case '0': case '1': case '2': case '3': case '4': case '5': case '6': case '7': case '8': case '9': case 'A': case 'B': case 'C': case 'D': case 'E': case 'F': case '_': case 'a': case 'b': case 'c': case 'd': case 'e': case 'f':  }  return false;
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */   
/*     */   private static final TokenParsingRule UNQUOTED_STRING_RULE = new TokenParsingRule(1, INVALID_STRING_CONTENTS_EXCEPTION)
/*     */     {
/*     */       protected boolean isValidChar(char c) {
/* 131 */         switch (c) { case '"': case '\'': case '\\':  }  return true;
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */   
/*     */   private static final Literals.CharacterLiteral DECIMAL_CHAR = new Literals.CharacterLiteral(CharList.of())
/*     */     {
/*     */       protected boolean accepts(char c) {
/* 140 */         return SnbtParsing.isPartOfDecimal(c);
/*     */       }
/*     */     };
/*     */   private static final Pattern UNICODE_NAME_PATTERN = Pattern.compile("[-a-zA-Z0-9 ]+");
/*     */   
/*     */   static CursorExceptionType<CommandSyntaxException> toNumberParseFailure(NumberFormatException exception) {
/* 146 */     return CursorExceptionType.create(NUMBER_PARSE_FAILURE_EXCEPTION, exception.getMessage());
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static String escapeSpecialChar(char c) {
/* 151 */     switch (c) { case '\b': case '\t': case '\n': case '\f': case '\r':  }  return 
/*     */ 
/*     */ 
/*     */       
/* 155 */       (c < ' ') ? ("x" + HEX_FORMAT.toHexDigits((byte)c)) : null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean canUnquotedStringStartWith(char c) {
/* 162 */     return !isPartOfDecimal(c);
/*     */   }
/*     */   
/*     */   static boolean isPartOfDecimal(char c) {
/* 166 */     switch (c) { case '+': case '-': case '.': case '0': case '1': case '2': case '3': case '4': case '5': case '6': case '7': case '8': case '9':  }  return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static boolean containsUnderscore(String string) {
/* 173 */     return (string.indexOf('_') != -1);
/*     */   }
/*     */   
/*     */   private static void skipUnderscoreAndAppend(StringBuilder builder, String value) {
/* 177 */     append(builder, value, containsUnderscore(value));
/*     */   }
/*     */   
/*     */   static void append(StringBuilder builder, String value, boolean skipUnderscore) {
/* 181 */     if (skipUnderscore) {
/* 182 */       for (char c : value.toCharArray()) {
/* 183 */         if (c != '_') {
/* 184 */           builder.append(c);
/*     */         }
/*     */       } 
/*     */     } else {
/* 188 */       builder.append(value);
/*     */     } 
/*     */   }
/*     */   
/*     */   static short parseUnsignedShort(String value, int radix) {
/* 193 */     int i = Integer.parseInt(value, radix);
/* 194 */     if (i >> 16 == 0) {
/* 195 */       return (short)i;
/*     */     }
/* 197 */     throw new NumberFormatException("out of range: " + i);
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
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static <T> T decodeFloat(DynamicOps<T> ops, Sign sign, @Nullable String intPart, @Nullable String fractionalPart, @Nullable SignedValue<String> exponent, @Nullable NumericType type, ParsingState<?> state) {
/*     */     // Byte code:
/*     */     //   0: new java/lang/StringBuilder
/*     */     //   3: dup
/*     */     //   4: invokespecial <init> : ()V
/*     */     //   7: astore #7
/*     */     //   9: aload_1
/*     */     //   10: aload #7
/*     */     //   12: invokevirtual append : (Ljava/lang/StringBuilder;)V
/*     */     //   15: aload_2
/*     */     //   16: ifnull -> 25
/*     */     //   19: aload #7
/*     */     //   21: aload_2
/*     */     //   22: invokestatic skipUnderscoreAndAppend : (Ljava/lang/StringBuilder;Ljava/lang/String;)V
/*     */     //   25: aload_3
/*     */     //   26: ifnull -> 43
/*     */     //   29: aload #7
/*     */     //   31: bipush #46
/*     */     //   33: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   36: pop
/*     */     //   37: aload #7
/*     */     //   39: aload_3
/*     */     //   40: invokestatic skipUnderscoreAndAppend : (Ljava/lang/StringBuilder;Ljava/lang/String;)V
/*     */     //   43: aload #4
/*     */     //   45: ifnull -> 79
/*     */     //   48: aload #7
/*     */     //   50: bipush #101
/*     */     //   52: invokevirtual append : (C)Ljava/lang/StringBuilder;
/*     */     //   55: pop
/*     */     //   56: aload #4
/*     */     //   58: invokevirtual sign : ()Lnet/minecraft/nbt/SnbtParsing$Sign;
/*     */     //   61: aload #7
/*     */     //   63: invokevirtual append : (Ljava/lang/StringBuilder;)V
/*     */     //   66: aload #7
/*     */     //   68: aload #4
/*     */     //   70: getfield value : Ljava/lang/Object;
/*     */     //   73: checkcast java/lang/String
/*     */     //   76: invokestatic skipUnderscoreAndAppend : (Ljava/lang/StringBuilder;Ljava/lang/String;)V
/*     */     //   79: aload #7
/*     */     //   81: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   84: astore #8
/*     */     //   86: aload #5
/*     */     //   88: astore #9
/*     */     //   90: iconst_0
/*     */     //   91: istore #10
/*     */     //   93: aload #9
/*     */     //   95: iload #10
/*     */     //   97: <illegal opcode> enumSwitch : (Lnet/minecraft/nbt/SnbtParsing$NumericType;I)I
/*     */     //   102: tableswitch default -> 170, -1 -> 156, 0 -> 128, 1 -> 142
/*     */     //   128: aload_0
/*     */     //   129: aload #6
/*     */     //   131: aload #8
/*     */     //   133: invokestatic parseFiniteFloat : (Lcom/mojang/serialization/DynamicOps;Lnet/minecraft/util/packrat/ParsingState;Ljava/lang/String;)Ljava/lang/Object;
/*     */     //   136: checkcast java/lang/Object
/*     */     //   139: goto -> 193
/*     */     //   142: aload_0
/*     */     //   143: aload #6
/*     */     //   145: aload #8
/*     */     //   147: invokestatic parseFiniteDouble : (Lcom/mojang/serialization/DynamicOps;Lnet/minecraft/util/packrat/ParsingState;Ljava/lang/String;)Ljava/lang/Object;
/*     */     //   150: checkcast java/lang/Object
/*     */     //   153: goto -> 193
/*     */     //   156: aload_0
/*     */     //   157: aload #6
/*     */     //   159: aload #8
/*     */     //   161: invokestatic parseFiniteDouble : (Lcom/mojang/serialization/DynamicOps;Lnet/minecraft/util/packrat/ParsingState;Ljava/lang/String;)Ljava/lang/Object;
/*     */     //   164: checkcast java/lang/Object
/*     */     //   167: goto -> 193
/*     */     //   170: aload #6
/*     */     //   172: invokeinterface getErrors : ()Lnet/minecraft/util/packrat/ParseErrorList;
/*     */     //   177: aload #6
/*     */     //   179: invokeinterface getCursor : ()I
/*     */     //   184: getstatic net/minecraft/nbt/SnbtParsing.EXPECTED_FLOAT_TYPE_EXCEPTION : Lnet/minecraft/util/packrat/CursorExceptionType;
/*     */     //   187: invokeinterface add : (ILjava/lang/Object;)V
/*     */     //   192: aconst_null
/*     */     //   193: areturn
/*     */     //   194: astore #8
/*     */     //   196: aload #6
/*     */     //   198: invokeinterface getErrors : ()Lnet/minecraft/util/packrat/ParseErrorList;
/*     */     //   203: aload #6
/*     */     //   205: invokeinterface getCursor : ()I
/*     */     //   210: aload #8
/*     */     //   212: invokestatic toNumberParseFailure : (Ljava/lang/NumberFormatException;)Lnet/minecraft/util/packrat/CursorExceptionType;
/*     */     //   215: invokeinterface add : (ILjava/lang/Object;)V
/*     */     //   220: aconst_null
/*     */     //   221: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #211	-> 0
/*     */     //   #212	-> 9
/*     */     //   #213	-> 15
/*     */     //   #214	-> 19
/*     */     //   #217	-> 25
/*     */     //   #218	-> 29
/*     */     //   #219	-> 37
/*     */     //   #222	-> 43
/*     */     //   #223	-> 48
/*     */     //   #224	-> 56
/*     */     //   #225	-> 66
/*     */     //   #229	-> 79
/*     */     //   #231	-> 86
/*     */     //   #233	-> 128
/*     */     //   #234	-> 142
/*     */     //   #232	-> 156
/*     */     //   #236	-> 170
/*     */     //   #237	-> 192
/*     */     //   #231	-> 193
/*     */     //   #240	-> 194
/*     */     //   #241	-> 196
/*     */     //   #242	-> 220
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	222	0	ops	Lcom/mojang/serialization/DynamicOps;
/*     */     //   0	222	1	sign	Lnet/minecraft/nbt/SnbtParsing$Sign;
/*     */     //   0	222	2	intPart	Ljava/lang/String;
/*     */     //   0	222	3	fractionalPart	Ljava/lang/String;
/*     */     //   0	222	4	exponent	Lnet/minecraft/nbt/SnbtParsing$SignedValue;
/*     */     //   0	222	5	type	Lnet/minecraft/nbt/SnbtParsing$NumericType;
/*     */     //   0	222	6	state	Lnet/minecraft/util/packrat/ParsingState;
/*     */     //   9	213	7	stringBuilder	Ljava/lang/StringBuilder;
/*     */     //   86	108	8	string	Ljava/lang/String;
/*     */     //   196	26	8	numberFormatException	Ljava/lang/NumberFormatException;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	222	0	ops	Lcom/mojang/serialization/DynamicOps<TT;>;
/*     */     //   0	222	4	exponent	Lnet/minecraft/nbt/SnbtParsing$SignedValue<Ljava/lang/String;>;
/*     */     //   0	222	6	state	Lnet/minecraft/util/packrat/ParsingState<*>;
/*     */     // Exception table:
/*     */     //   from	to	target	type
/*     */     //   79	193	194	java/lang/NumberFormatException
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
/*     */   
/*     */   @Nullable
/*     */   private static <T> T parseFiniteFloat(DynamicOps<T> ops, ParsingState<?> state, String value) {
/* 248 */     float f = Float.parseFloat(value);
/* 249 */     if (!Float.isFinite(f)) {
/* 250 */       state.getErrors().add(state.getCursor(), INFINITY_NOT_ALLOWED_EXCEPTION);
/* 251 */       return null;
/*     */     } 
/* 253 */     return (T)ops.createFloat(f);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static <T> T parseFiniteDouble(DynamicOps<T> ops, ParsingState<?> state, String value) {
/* 259 */     double d = Double.parseDouble(value);
/* 260 */     if (!Double.isFinite(d)) {
/* 261 */       state.getErrors().add(state.getCursor(), INFINITY_NOT_ALLOWED_EXCEPTION);
/* 262 */       return null;
/*     */     } 
/* 264 */     return (T)ops.createDouble(d);
/*     */   }
/*     */ 
/*     */   
/*     */   private static String join(List<String> values) {
/* 269 */     switch (values.size()) { case 0: case 1:  }  return 
/*     */ 
/*     */       
/* 272 */       String.join("", (Iterable)values);
/*     */   }
/*     */ 
/*     */   
/*     */   public static <T> PackratParser<T> createParser(DynamicOps<T> ops) {
/* 277 */     T object = (T)ops.createBoolean(true);
/* 278 */     T object2 = (T)ops.createBoolean(false);
/* 279 */     T object3 = (T)ops.emptyMap();
/* 280 */     T object4 = (T)ops.emptyList();
/* 281 */     ParsingRules<StringReader> parsingRules = new ParsingRules();
/* 282 */     Symbol<Sign> symbol = Symbol.of("sign");
/* 283 */     parsingRules.set(symbol, 
/*     */         
/* 285 */         Term.anyOf(new Term[] {
/* 286 */             Term.sequence(new Term[] { Literals.character('+'), Term.always(symbol, Sign.PLUS)
/* 287 */               }), Term.sequence(new Term[] { Literals.character('-'), Term.always(symbol, Sign.MINUS) })
/*     */           }), results -> (Sign)results.getOrThrow(symbol));
/*     */ 
/*     */     
/* 291 */     Symbol<NumberSuffix> symbol2 = Symbol.of("integer_suffix");
/* 292 */     parsingRules.set(symbol2, 
/*     */         
/* 294 */         Term.anyOf(new Term[] {
/* 295 */             Term.sequence(new Term[] {
/* 296 */                 Literals.character('u', 'U'), 
/* 297 */                 Term.anyOf(new Term[] {
/*     */                     
/* 299 */                     Term.sequence(new Term[] { Literals.character('b', 'B'), Term.always(symbol2, new NumberSuffix(Signedness.UNSIGNED, NumericType.BYTE))
/*     */ 
/*     */                       
/* 302 */                       }), Term.sequence(new Term[] { Literals.character('s', 'S'), Term.always(symbol2, new NumberSuffix(Signedness.UNSIGNED, NumericType.SHORT))
/*     */ 
/*     */                       
/* 305 */                       }), Term.sequence(new Term[] { Literals.character('i', 'I'), Term.always(symbol2, new NumberSuffix(Signedness.UNSIGNED, NumericType.INT))
/*     */ 
/*     */                       
/* 308 */                       }), Term.sequence(new Term[] { Literals.character('l', 'L'), Term.always(symbol2, new NumberSuffix(Signedness.UNSIGNED, NumericType.LONG))
/*     */                       })
/*     */                   
/*     */                   })
/* 312 */               }), Term.sequence(new Term[] {
/* 313 */                 Literals.character('s', 'S'), 
/* 314 */                 Term.anyOf(new Term[] {
/*     */                     
/* 316 */                     Term.sequence(new Term[] { Literals.character('b', 'B'), Term.always(symbol2, new NumberSuffix(Signedness.SIGNED, NumericType.BYTE))
/*     */ 
/*     */                       
/* 319 */                       }), Term.sequence(new Term[] { Literals.character('s', 'S'), Term.always(symbol2, new NumberSuffix(Signedness.SIGNED, NumericType.SHORT))
/*     */ 
/*     */                       
/* 322 */                       }), Term.sequence(new Term[] { Literals.character('i', 'I'), Term.always(symbol2, new NumberSuffix(Signedness.SIGNED, NumericType.INT))
/*     */ 
/*     */                       
/* 325 */                       }), Term.sequence(new Term[] { Literals.character('l', 'L'), Term.always(symbol2, new NumberSuffix(Signedness.SIGNED, NumericType.LONG))
/*     */                       })
/*     */                   
/*     */                   })
/* 329 */               }), Term.sequence(new Term[] { Literals.character('b', 'B'), Term.always(symbol2, new NumberSuffix(null, NumericType.BYTE))
/* 330 */               }), Term.sequence(new Term[] { Literals.character('s', 'S'), Term.always(symbol2, new NumberSuffix(null, NumericType.SHORT))
/* 331 */               }), Term.sequence(new Term[] { Literals.character('i', 'I'), Term.always(symbol2, new NumberSuffix(null, NumericType.INT))
/* 332 */               }), Term.sequence(new Term[] { Literals.character('l', 'L'), Term.always(symbol2, new NumberSuffix(null, NumericType.LONG)) })
/*     */           }), results -> (NumberSuffix)results.getOrThrow(symbol));
/*     */ 
/*     */     
/* 336 */     Symbol<String> symbol3 = Symbol.of("binary_numeral");
/* 337 */     parsingRules.set(symbol3, (ParsingRule)BINARY_RULE);
/* 338 */     Symbol<String> symbol4 = Symbol.of("decimal_numeral");
/* 339 */     parsingRules.set(symbol4, (ParsingRule)DECIMAL_RULE);
/* 340 */     Symbol<String> symbol5 = Symbol.of("hex_numeral");
/* 341 */     parsingRules.set(symbol5, (ParsingRule)HEX_RULE);
/* 342 */     Symbol<IntValue> symbol6 = Symbol.of("integer_literal");
/* 343 */     ParsingRuleEntry<StringReader, IntValue> parsingRuleEntry = parsingRules.set(symbol6, 
/*     */         
/* 345 */         Term.sequence(new Term[] {
/* 346 */             Term.optional(parsingRules.term(symbol)), 
/* 347 */             Term.anyOf(new Term[] {
/* 348 */                 Term.sequence(new Term[] {
/* 349 */                     Literals.character('0'), 
/* 350 */                     Term.cutting(), 
/* 351 */                     Term.anyOf(new Term[] {
/* 352 */                         Term.sequence(new Term[] { Literals.character('x', 'X'), Term.cutting(), parsingRules.term(symbol5)
/* 353 */                           }), Term.sequence(new Term[] { Literals.character('b', 'B'), parsingRules.term(symbol3)
/* 354 */                           }), Term.sequence(new Term[] { parsingRules.term(symbol4), Term.cutting(), Term.fail(LEADING_ZERO_NOT_ALLOWED_EXCEPTION)
/* 355 */                           }), Term.always(symbol4, "0")
/*     */                       
/*     */                       })
/* 358 */                   }), parsingRules.term(symbol4)
/*     */               
/* 360 */               }), Term.optional(parsingRules.term(symbol2))
/*     */           }), results -> {
/*     */           NumberSuffix numberSuffix = (NumberSuffix)results.getOrDefault(symbol, NumberSuffix.DEFAULT);
/*     */           
/*     */           Sign sign = (Sign)results.getOrDefault(symbol2, Sign.PLUS);
/*     */           
/*     */           String string = (String)results.get(symbol3);
/*     */           
/*     */           if (string != null) {
/*     */             return new IntValue(sign, Radix.DECIMAL, string, numberSuffix);
/*     */           }
/*     */           
/*     */           String string2 = (String)results.get(symbol4);
/*     */           if (string2 != null) {
/*     */             return new IntValue(sign, Radix.HEX, string2, numberSuffix);
/*     */           }
/*     */           String string3 = (String)results.getOrThrow(symbol5);
/*     */           return new IntValue(sign, Radix.BINARY, string3, numberSuffix);
/*     */         });
/* 379 */     Symbol<NumericType> symbol7 = Symbol.of("float_type_suffix");
/* 380 */     parsingRules.set(symbol7, 
/*     */         
/* 382 */         Term.anyOf(new Term[] {
/* 383 */             Term.sequence(new Term[] { Literals.character('f', 'F'), Term.always(symbol7, NumericType.FLOAT)
/* 384 */               }), Term.sequence(new Term[] { Literals.character('d', 'D'), Term.always(symbol7, NumericType.DOUBLE) })
/*     */           }), results -> (NumericType)results.getOrThrow(symbol));
/*     */ 
/*     */     
/* 388 */     Symbol<SignedValue<String>> symbol8 = Symbol.of("float_exponent_part");
/* 389 */     parsingRules.set(symbol8, 
/*     */         
/* 391 */         Term.sequence(new Term[] { Literals.character('e', 'E'), Term.optional(parsingRules.term(symbol)), parsingRules.term(symbol4) }), results -> new SignedValue<>((Sign)results.getOrDefault(symbol, Sign.PLUS), (String)results.getOrThrow(symbol2)));
/*     */ 
/*     */     
/* 394 */     Symbol<String> symbol9 = Symbol.of("float_whole_part");
/* 395 */     Symbol<String> symbol10 = Symbol.of("float_fraction_part");
/* 396 */     Symbol<T> symbol11 = Symbol.of("float_literal");
/* 397 */     parsingRules.set(symbol11, 
/*     */         
/* 399 */         Term.sequence(new Term[] {
/* 400 */             Term.optional(parsingRules.term(symbol)), 
/* 401 */             Term.anyOf(new Term[] {
/*     */                 
/* 403 */                 Term.sequence(new Term[] { parsingRules.term(symbol4, symbol9), Literals.character('.'), Term.cutting(), Term.optional(parsingRules.term(symbol4, symbol10)), Term.optional(parsingRules.term(symbol8)), Term.optional(parsingRules.term(symbol7))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 411 */                   }), Term.sequence(new Term[] { Literals.character('.'), Term.cutting(), parsingRules.term(symbol4, symbol10), Term.optional(parsingRules.term(symbol8)), Term.optional(parsingRules.term(symbol7))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 417 */                   }), Term.sequence(new Term[] { parsingRules.term(symbol4, symbol9), parsingRules.term(symbol8), Term.cutting(), Term.optional(parsingRules.term(symbol7))
/* 418 */                   }), Term.sequence(new Term[] { parsingRules.term(symbol4, symbol9), Term.optional(parsingRules.term(symbol8)), parsingRules.term(symbol7) })
/*     */               })
/*     */           }), state -> {
/*     */           ParseResults parseResults = state.getResults();
/*     */           
/*     */           Sign sign = (Sign)parseResults.getOrDefault(symbol, Sign.PLUS);
/*     */           
/*     */           String string = (String)parseResults.get(symbol2);
/*     */           String string2 = (String)parseResults.get(symbol3);
/*     */           SignedValue<String> signedValue = (SignedValue<String>)parseResults.get(symbol4);
/*     */           NumericType numericType = (NumericType)parseResults.get(symbol5);
/*     */           return decodeFloat(dynamicOps, sign, string, string2, signedValue, numericType, state);
/*     */         });
/* 431 */     Symbol<String> symbol12 = Symbol.of("string_hex_2");
/* 432 */     parsingRules.set(symbol12, (ParsingRule)new HexParsingRule(2));
/* 433 */     Symbol<String> symbol13 = Symbol.of("string_hex_4");
/* 434 */     parsingRules.set(symbol13, (ParsingRule)new HexParsingRule(4));
/* 435 */     Symbol<String> symbol14 = Symbol.of("string_hex_8");
/* 436 */     parsingRules.set(symbol14, (ParsingRule)new HexParsingRule(8));
/* 437 */     Symbol<String> symbol15 = Symbol.of("string_unicode_name");
/* 438 */     parsingRules.set(symbol15, (ParsingRule)new PatternParsingRule(UNICODE_NAME_PATTERN, INVALID_CHARACTER_NAME_EXCEPTION));
/* 439 */     Symbol<String> symbol16 = Symbol.of("string_escape_sequence");
/* 440 */     parsingRules.set(symbol16, 
/*     */         
/* 442 */         Term.anyOf(new Term[] { 
/* 443 */             Term.sequence(new Term[] { Literals.character('b'), Term.always(symbol16, "\b")
/* 444 */               }), Term.sequence(new Term[] { Literals.character('s'), Term.always(symbol16, " ")
/* 445 */               }), Term.sequence(new Term[] { Literals.character('t'), Term.always(symbol16, "\t")
/* 446 */               }), Term.sequence(new Term[] { Literals.character('n'), Term.always(symbol16, "\n")
/* 447 */               }), Term.sequence(new Term[] { Literals.character('f'), Term.always(symbol16, "\f")
/* 448 */               }), Term.sequence(new Term[] { Literals.character('r'), Term.always(symbol16, "\r")
/* 449 */               }), Term.sequence(new Term[] { Literals.character('\\'), Term.always(symbol16, "\\")
/* 450 */               }), Term.sequence(new Term[] { Literals.character('\''), Term.always(symbol16, "'")
/* 451 */               }), Term.sequence(new Term[] { Literals.character('"'), Term.always(symbol16, "\"")
/* 452 */               }), Term.sequence(new Term[] { Literals.character('x'), parsingRules.term(symbol12) }), 
/* 453 */             Term.sequence(new Term[] { Literals.character('u'), parsingRules.term(symbol13)
/* 454 */               }), Term.sequence(new Term[] { Literals.character('U'), parsingRules.term(symbol14)
/* 455 */               }), Term.sequence(new Term[] { Literals.character('N'), Literals.character('{'), parsingRules.term(symbol15), Literals.character('}') }) }), state -> {
/*     */           int j;
/*     */           
/*     */           ParseResults parseResults = state.getResults();
/*     */           
/*     */           String string = (String)parseResults.getAny(new Symbol[] { symbol });
/*     */           
/*     */           if (string != null) {
/*     */             return string;
/*     */           }
/*     */           
/*     */           String string2 = (String)parseResults.getAny(new Symbol[] { symbol2, symbol3, symbol4 });
/*     */           if (string2 != null) {
/*     */             int i = HexFormat.fromHexDigits(string2);
/*     */             if (!Character.isValidCodePoint(i)) {
/*     */               state.getErrors().add(state.getCursor(), CursorExceptionType.create(INVALID_CODEPOINT_EXCEPTION, String.format(Locale.ROOT, "U+%08X", new Object[] { Integer.valueOf(i) })));
/*     */               return null;
/*     */             } 
/*     */             return Character.toString(i);
/*     */           } 
/*     */           String string3 = (String)parseResults.getOrThrow(symbol5);
/*     */           try {
/*     */             j = Character.codePointOf(string3);
/* 478 */           } catch (IllegalArgumentException illegalArgumentException) {
/*     */             state.getErrors().add(state.getCursor(), INVALID_CHARACTER_NAME_EXCEPTION);
/*     */ 
/*     */             
/*     */             return null;
/*     */           } 
/*     */           
/*     */           return Character.toString(j);
/*     */         });
/*     */     
/* 488 */     Symbol<String> symbol17 = Symbol.of("string_plain_contents");
/* 489 */     parsingRules.set(symbol17, (ParsingRule)UNQUOTED_STRING_RULE);
/* 490 */     Symbol<List<String>> symbol18 = Symbol.of("string_chunks");
/* 491 */     Symbol<String> symbol19 = Symbol.of("string_contents");
/* 492 */     Symbol<String> symbol20 = Symbol.of("single_quoted_string_chunk");
/* 493 */     ParsingRuleEntry<StringReader, String> parsingRuleEntry2 = parsingRules.set(symbol20, 
/*     */         
/* 495 */         Term.anyOf(new Term[] {
/* 496 */             parsingRules.term(symbol17, symbol19), 
/* 497 */             Term.sequence(new Term[] { Literals.character('\\'), parsingRules.term(symbol16, symbol19)
/* 498 */               }), Term.sequence(new Term[] { Literals.character('"'), Term.always(symbol19, "\"") })
/*     */           }), results -> (String)results.getOrThrow(symbol));
/*     */ 
/*     */     
/* 502 */     Symbol<String> symbol21 = Symbol.of("single_quoted_string_contents");
/* 503 */     parsingRules.set(symbol21, Term.repeated(parsingRuleEntry2, symbol18), results -> join((List<String>)results.getOrThrow(symbol)));
/* 504 */     Symbol<String> symbol22 = Symbol.of("double_quoted_string_chunk");
/* 505 */     ParsingRuleEntry<StringReader, String> parsingRuleEntry3 = parsingRules.set(symbol22, 
/*     */         
/* 507 */         Term.anyOf(new Term[] {
/* 508 */             parsingRules.term(symbol17, symbol19), 
/* 509 */             Term.sequence(new Term[] { Literals.character('\\'), parsingRules.term(symbol16, symbol19)
/* 510 */               }), Term.sequence(new Term[] { Literals.character('\''), Term.always(symbol19, "'") })
/*     */           }), results -> (String)results.getOrThrow(symbol));
/*     */ 
/*     */     
/* 514 */     Symbol<String> symbol23 = Symbol.of("double_quoted_string_contents");
/* 515 */     parsingRules.set(symbol23, Term.repeated(parsingRuleEntry3, symbol18), results -> join((List<String>)results.getOrThrow(symbol)));
/* 516 */     Symbol<String> symbol24 = Symbol.of("quoted_string_literal");
/* 517 */     parsingRules.set(symbol24, 
/*     */         
/* 519 */         Term.anyOf(new Term[] {
/* 520 */             Term.sequence(new Term[] { Literals.character('"'), Term.cutting(), Term.optional(parsingRules.term(symbol23, symbol19)), Literals.character('"')
/* 521 */               }), Term.sequence(new Term[] { Literals.character('\''), Term.optional(parsingRules.term(symbol21, symbol19)), Literals.character('\'') })
/*     */           }), results -> (String)results.getOrThrow(symbol));
/*     */ 
/*     */     
/* 525 */     Symbol<String> symbol25 = Symbol.of("unquoted_string");
/* 526 */     parsingRules.set(symbol25, (ParsingRule)new UnquotedStringParsingRule(1, EXPECTED_UNQUOTED_STRING_EXCEPTION));
/* 527 */     Symbol<T> symbol26 = Symbol.of("literal");
/* 528 */     Symbol<List<T>> symbol27 = Symbol.of("arguments");
/* 529 */     parsingRules.set(symbol27, 
/*     */         
/* 531 */         Term.repeatWithPossiblyTrailingSeparator(parsingRules.getOrCreate(symbol26), symbol27, Literals.character(',')), parseResults -> (List)parseResults.getOrThrow(symbol));
/*     */ 
/*     */     
/* 534 */     Symbol<T> symbol28 = Symbol.of("unquoted_string_or_builtin");
/* 535 */     parsingRules.set(symbol28, 
/*     */         
/* 537 */         Term.sequence(new Term[] { parsingRules.term(symbol25), Term.optional(Term.sequence(new Term[] { Literals.character('('), parsingRules.term(symbol27), Literals.character(')') }, )) }, ), state -> {
/*     */           ParseResults parseResults = state.getResults();
/*     */           
/*     */           String string = (String)parseResults.getOrThrow(symbol);
/*     */           
/*     */           if (string.isEmpty() || !canUnquotedStringStartWith(string.charAt(0))) {
/*     */             state.getErrors().add(state.getCursor(), SnbtOperation.SUGGESTIONS, INVALID_UNQUOTED_START_EXCEPTION);
/*     */             
/*     */             return null;
/*     */           } 
/*     */           
/*     */           List<T> list = (List<T>)parseResults.get(symbol2);
/*     */           
/*     */           if (list != null) {
/*     */             SnbtOperation.Type type = new SnbtOperation.Type(string, list.size());
/*     */             
/*     */             SnbtOperation.Operator operator = SnbtOperation.OPERATIONS.get(type);
/*     */             
/*     */             if (operator != null) {
/*     */               return (ParsingRule.RuleAction)operator.apply(dynamicOps, list, state);
/*     */             }
/*     */             state.getErrors().add(state.getCursor(), CursorExceptionType.create(NO_SUCH_OPERATION_EXCEPTION, type.toString()));
/*     */             return null;
/*     */           } 
/*     */           return string.equalsIgnoreCase("true") ? object : (string.equalsIgnoreCase("false") ? object2 : dynamicOps.createString(string));
/*     */         });
/* 563 */     Symbol<String> symbol29 = Symbol.of("map_key");
/* 564 */     parsingRules.set(symbol29, Term.anyOf(new Term[] { parsingRules.term(symbol24), parsingRules.term(symbol25) }, ), results -> (String)results.getAnyOrThrow(new Symbol[] { symbol, symbol2 }));
/* 565 */     Symbol<Map.Entry<String, T>> symbol30 = Symbol.of("map_entry");
/* 566 */     ParsingRuleEntry<StringReader, Map.Entry<String, T>> parsingRuleEntry4 = parsingRules.set(symbol30, 
/* 567 */         Term.sequence(new Term[] { parsingRules.term(symbol29), Literals.character(':'), parsingRules.term(symbol26) }, ), state -> {
/*     */           ParseResults parseResults = state.getResults();
/*     */           
/*     */           String string = (String)parseResults.getOrThrow(symbol);
/*     */           
/*     */           if (string.isEmpty()) {
/*     */             state.getErrors().add(state.getCursor(), EMPTY_KEY_EXCEPTION);
/*     */             return null;
/*     */           } 
/*     */           T object = (T)parseResults.getOrThrow(symbol2);
/*     */           return Map.entry(string, object);
/*     */         });
/* 579 */     Symbol<List<Map.Entry<String, T>>> symbol31 = Symbol.of("map_entries");
/* 580 */     parsingRules.set(symbol31, 
/* 581 */         Term.repeatWithPossiblyTrailingSeparator(parsingRuleEntry4, symbol31, Literals.character(',')), results -> (List)results.getOrThrow(symbol));
/*     */     
/* 583 */     Symbol<T> symbol32 = Symbol.of("map_literal");
/* 584 */     parsingRules.set(symbol32, Term.sequence(new Term[] { Literals.character('{'), parsingRules.term(symbol31), Literals.character('}') }, ), results -> {
/*     */           List<Map.Entry<String, T>> list = (List<Map.Entry<String, T>>)results.getOrThrow(symbol);
/*     */           
/*     */           if (list.isEmpty()) {
/*     */             return object;
/*     */           }
/*     */           
/*     */           ImmutableMap.Builder<T, T> builder = ImmutableMap.builderWithExpectedSize(list.size());
/*     */           
/*     */           for (Map.Entry<String, T> entry : list) {
/*     */             builder.put(dynamicOps.createString(entry.getKey()), entry.getValue());
/*     */           }
/*     */           return dynamicOps.createMap((Map)builder.buildKeepingLast());
/*     */         });
/* 598 */     Symbol<List<T>> symbol33 = Symbol.of("list_entries");
/* 599 */     parsingRules.set(symbol33, 
/*     */         
/* 601 */         Term.repeatWithPossiblyTrailingSeparator(parsingRules.getOrCreate(symbol26), symbol33, Literals.character(',')), results -> (List)results.getOrThrow(symbol));
/*     */ 
/*     */     
/* 604 */     Symbol<ArrayType> symbol34 = Symbol.of("array_prefix");
/* 605 */     parsingRules.set(symbol34, 
/*     */         
/* 607 */         Term.anyOf(new Term[] {
/* 608 */             Term.sequence(new Term[] { Literals.character('B'), Term.always(symbol34, ArrayType.BYTE)
/* 609 */               }), Term.sequence(new Term[] { Literals.character('L'), Term.always(symbol34, ArrayType.LONG)
/* 610 */               }), Term.sequence(new Term[] { Literals.character('I'), Term.always(symbol34, ArrayType.INT) })
/*     */           }), results -> (ArrayType)results.getOrThrow(symbol));
/*     */ 
/*     */     
/* 614 */     Symbol<List<IntValue>> symbol35 = Symbol.of("int_array_entries");
/* 615 */     parsingRules.set(symbol35, 
/* 616 */         Term.repeatWithPossiblyTrailingSeparator(parsingRuleEntry, symbol35, Literals.character(',')), results -> (List)results.getOrThrow(symbol));
/*     */     
/* 618 */     Symbol<T> symbol36 = Symbol.of("list_literal");
/* 619 */     parsingRules.set(symbol36, 
/*     */         
/* 621 */         Term.sequence(new Term[] {
/* 622 */             Literals.character('['), 
/* 623 */             Term.anyOf(new Term[] { Term.sequence(new Term[] { parsingRules.term(symbol34), Literals.character(';'), parsingRules.term(symbol35) }, ), parsingRules.term(symbol33)
/* 624 */               }, ), Literals.character(']')
/*     */           }, ), state -> {
/*     */           ParseResults parseResults = state.getResults();
/*     */           
/*     */           ArrayType arrayType = (ArrayType)parseResults.get(symbol);
/*     */           
/*     */           if (arrayType != null) {
/*     */             List<IntValue> list1 = (List<IntValue>)parseResults.getOrThrow(symbol2);
/*     */             
/*     */             return list1.isEmpty() ? arrayType.createEmpty(dynamicOps) : arrayType.decode(dynamicOps, list1, state);
/*     */           } 
/*     */           List<T> list = (List<T>)parseResults.getOrThrow(symbol3);
/*     */           return list.isEmpty() ? object : dynamicOps.createList(list.stream());
/*     */         });
/* 638 */     ParsingRuleEntry<StringReader, T> parsingRuleEntry5 = parsingRules.set(symbol26, 
/*     */         
/* 640 */         Term.anyOf(new Term[] {
/* 641 */             Term.sequence(new Term[] { Term.positiveLookahead((Term)DECIMAL_CHAR), Term.anyOf(new Term[] { parsingRules.term(symbol11, symbol26), parsingRules.term(symbol6)
/* 642 */                   }) }), Term.sequence(new Term[] { Term.positiveLookahead(Literals.character('"', '\'')), Term.cutting(), parsingRules.term(symbol24)
/* 643 */               }), Term.sequence(new Term[] { Term.positiveLookahead(Literals.character('{')), Term.cutting(), parsingRules.term(symbol32, symbol26)
/* 644 */               }), Term.sequence(new Term[] { Term.positiveLookahead(Literals.character('[')), Term.cutting(), parsingRules.term(symbol36, symbol26) }), parsingRules
/* 645 */             .term(symbol28, symbol26)
/*     */           }), state -> {
/*     */           ParseResults parseResults = state.getResults();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           String string = (String)parseResults.get(symbol);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           if (string != null) {
/*     */             return dynamicOps.createString(string);
/*     */           }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           IntValue intValue = (IntValue)parseResults.get(symbol2);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           return (intValue != null) ? intValue.decode(dynamicOps, state) : parseResults.getOrThrow(symbol3);
/*     */         });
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 891 */     return new PackratParser(parsingRules, parsingRuleEntry5);
/*     */   }
/*     */   
/*     */   private enum ArrayType {
/*     */     BYTE((String)SnbtParsing.NumericType.BYTE, new SnbtParsing.NumericType[0]) {
/*     */       private static final ByteBuffer EMPTY_BUFFER = ByteBuffer.wrap(new byte[0]);
/*     */       
/*     */       public <T> T createEmpty(DynamicOps<T> ops) {
/*     */         return (T)ops.createByteList(EMPTY_BUFFER);
/*     */       }
/*     */       
/*     */       @Nullable
/*     */       public <T> T decode(DynamicOps<T> ops, List<SnbtParsing.IntValue> values, ParsingState<?> state) {
/*     */         ByteArrayList byteArrayList = new ByteArrayList();
/*     */         for (SnbtParsing.IntValue intValue : values) {
/*     */           Number number = decode(intValue, state);
/*     */           if (number == null)
/*     */             return null; 
/*     */           byteArrayList.add(number.byteValue());
/*     */         } 
/*     */         return (T)ops.createByteList(ByteBuffer.wrap(byteArrayList.toByteArray()));
/*     */       }
/*     */     },
/*     */     INT((String)SnbtParsing.NumericType.INT, new SnbtParsing.NumericType[] { SnbtParsing.NumericType.BYTE, SnbtParsing.NumericType.SHORT }) {
/*     */       public <T> T createEmpty(DynamicOps<T> ops) {
/*     */         return (T)ops.createIntList(IntStream.empty());
/*     */       }
/*     */       
/*     */       @Nullable
/*     */       public <T> T decode(DynamicOps<T> ops, List<SnbtParsing.IntValue> values, ParsingState<?> state) {
/*     */         IntStream.Builder builder = IntStream.builder();
/*     */         for (SnbtParsing.IntValue intValue : values) {
/*     */           Number number = decode(intValue, state);
/*     */           if (number == null)
/*     */             return null; 
/*     */           builder.add(number.intValue());
/*     */         } 
/*     */         return (T)ops.createIntList(builder.build());
/*     */       }
/*     */     },
/*     */     LONG((String)SnbtParsing.NumericType.LONG, new SnbtParsing.NumericType[] { SnbtParsing.NumericType.BYTE, SnbtParsing.NumericType.SHORT, SnbtParsing.NumericType.INT }) {
/*     */       public <T> T createEmpty(DynamicOps<T> ops) {
/*     */         return (T)ops.createLongList(LongStream.empty());
/*     */       }
/*     */       
/*     */       @Nullable
/*     */       public <T> T decode(DynamicOps<T> ops, List<SnbtParsing.IntValue> values, ParsingState<?> state) {
/*     */         LongStream.Builder builder = LongStream.builder();
/*     */         for (SnbtParsing.IntValue intValue : values) {
/*     */           Number number = decode(intValue, state);
/*     */           if (number == null)
/*     */             return null; 
/*     */           builder.add(number.longValue());
/*     */         } 
/*     */         return (T)ops.createLongList(builder.build());
/*     */       }
/*     */     };
/*     */     private final SnbtParsing.NumericType elementType;
/*     */     private final Set<SnbtParsing.NumericType> castableTypes;
/*     */     
/*     */     ArrayType(SnbtParsing.NumericType elementType, SnbtParsing.NumericType... castableTypes) {
/*     */       this.castableTypes = Set.of(castableTypes);
/*     */       this.elementType = elementType;
/*     */     }
/*     */     
/*     */     public boolean isTypeAllowed(SnbtParsing.NumericType type) {
/*     */       return (type == this.elementType || this.castableTypes.contains(type));
/*     */     }
/*     */     
/*     */     public abstract <T> T createEmpty(DynamicOps<T> param1DynamicOps);
/*     */     
/*     */     @Nullable
/*     */     public abstract <T> T decode(DynamicOps<T> param1DynamicOps, List<SnbtParsing.IntValue> param1List, ParsingState<?> param1ParsingState);
/*     */     
/*     */     @Nullable
/*     */     protected Number decode(SnbtParsing.IntValue value, ParsingState<?> state) {
/*     */       SnbtParsing.NumericType numericType = getType(value.suffix);
/*     */       if (numericType == null) {
/*     */         state.getErrors().add(state.getCursor(), SnbtParsing.INVALID_ARRAY_ELEMENT_TYPE_EXCEPTION);
/*     */         return null;
/*     */       } 
/*     */       return value.<Number>decode((DynamicOps<Number>)JavaOps.INSTANCE, numericType, state);
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     private SnbtParsing.NumericType getType(SnbtParsing.NumberSuffix suffix) {
/*     */       SnbtParsing.NumericType numericType = suffix.type();
/*     */       if (numericType == null)
/*     */         return this.elementType; 
/*     */       return !isTypeAllowed(numericType) ? null : numericType;
/*     */     }
/*     */   }
/*     */   
/*     */   enum null {
/*     */     private static final ByteBuffer EMPTY_BUFFER = ByteBuffer.wrap(new byte[0]);
/*     */     
/*     */     public <T> T createEmpty(DynamicOps<T> ops) {
/*     */       return (T)ops.createByteList(EMPTY_BUFFER);
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public <T> T decode(DynamicOps<T> ops, List<SnbtParsing.IntValue> values, ParsingState<?> state) {
/*     */       ByteArrayList byteArrayList = new ByteArrayList();
/*     */       for (SnbtParsing.IntValue intValue : values) {
/*     */         Number number = decode(intValue, state);
/*     */         if (number == null)
/*     */           return null; 
/*     */         byteArrayList.add(number.byteValue());
/*     */       } 
/*     */       return (T)ops.createByteList(ByteBuffer.wrap(byteArrayList.toByteArray()));
/*     */     }
/*     */   }
/*     */   
/*     */   enum null {
/*     */     public <T> T createEmpty(DynamicOps<T> ops) {
/*     */       return (T)ops.createIntList(IntStream.empty());
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public <T> T decode(DynamicOps<T> ops, List<SnbtParsing.IntValue> values, ParsingState<?> state) {
/*     */       IntStream.Builder builder = IntStream.builder();
/*     */       for (SnbtParsing.IntValue intValue : values) {
/*     */         Number number = decode(intValue, state);
/*     */         if (number == null)
/*     */           return null; 
/*     */         builder.add(number.intValue());
/*     */       } 
/*     */       return (T)ops.createIntList(builder.build());
/*     */     }
/*     */   }
/*     */   
/*     */   enum null {
/*     */     public <T> T createEmpty(DynamicOps<T> ops) {
/*     */       return (T)ops.createLongList(LongStream.empty());
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public <T> T decode(DynamicOps<T> ops, List<SnbtParsing.IntValue> values, ParsingState<?> state) {
/*     */       LongStream.Builder builder = LongStream.builder();
/*     */       for (SnbtParsing.IntValue intValue : values) {
/*     */         Number number = decode(intValue, state);
/*     */         if (number == null)
/*     */           return null; 
/*     */         builder.add(number.longValue());
/*     */       } 
/*     */       return (T)ops.createLongList(builder.build());
/*     */     }
/*     */   }
/*     */   
/*     */   private static class HexParsingRule extends TokenParsingRule {
/*     */     public HexParsingRule(int length) {
/*     */       super(length, length, CursorExceptionType.create(SnbtParsing.EXPECTED_HEX_ESCAPE_EXCEPTION, String.valueOf(length)));
/*     */     }
/*     */     
/*     */     protected boolean isValidChar(char c) {
/*     */       switch (c) {
/*     */         case '0':
/*     */         case '1':
/*     */         case '2':
/*     */         case '3':
/*     */         case '4':
/*     */         case '5':
/*     */         case '6':
/*     */         case '7':
/*     */         case '8':
/*     */         case '9':
/*     */         case 'A':
/*     */         case 'B':
/*     */         case 'C':
/*     */         case 'D':
/*     */         case 'E':
/*     */         case 'F':
/*     */         case 'a':
/*     */         case 'b':
/*     */         case 'c':
/*     */         case 'd':
/*     */         case 'e':
/*     */         case 'f':
/*     */         
/*     */       } 
/*     */       return false;
/*     */     }
/*     */   }
/*     */   
/*     */   private static final class IntValue extends Record {
/*     */     private final SnbtParsing.Sign sign;
/*     */     private final SnbtParsing.Radix base;
/*     */     private final String digits;
/*     */     final SnbtParsing.NumberSuffix suffix;
/*     */     
/*     */     IntValue(SnbtParsing.Sign sign, SnbtParsing.Radix radix, String string, SnbtParsing.NumberSuffix numberSuffix) {
/*     */       this.sign = sign;
/*     */       this.base = radix;
/*     */       this.digits = string;
/*     */       this.suffix = numberSuffix;
/*     */     }
/*     */     
/*     */     private SnbtParsing.Signedness getSignedness() {
/*     */       if (this.suffix.signed != null)
/*     */         return this.suffix.signed; 
/*     */       switch (this.base.ordinal()) {
/*     */         default:
/*     */           throw new MatchException(null, null);
/*     */         case 0:
/*     */         case 2:
/*     */         
/*     */         case 1:
/*     */           break;
/*     */       } 
/*     */       return SnbtParsing.Signedness.SIGNED;
/*     */     }
/*     */     
/*     */     private String toString(SnbtParsing.Sign sign) {
/*     */       boolean bl = SnbtParsing.containsUnderscore(this.digits);
/*     */       if (sign == SnbtParsing.Sign.MINUS || bl) {
/*     */         StringBuilder stringBuilder = new StringBuilder();
/*     */         sign.append(stringBuilder);
/*     */         SnbtParsing.append(stringBuilder, this.digits, bl);
/*     */         return stringBuilder.toString();
/*     */       } 
/*     */       return this.digits;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public <T> T decode(DynamicOps<T> ops, ParsingState<?> state) {
/*     */       return decode(ops, Objects.<SnbtParsing.NumericType>requireNonNullElse(this.suffix.type, SnbtParsing.NumericType.INT), state);
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public <T> T decode(DynamicOps<T> ops, SnbtParsing.NumericType type, ParsingState<?> state) {
/*     */       boolean bl = (getSignedness() == SnbtParsing.Signedness.SIGNED);
/*     */       if (!bl && this.sign == SnbtParsing.Sign.MINUS) {
/*     */         state.getErrors().add(state.getCursor(), SnbtParsing.EXPECTED_NON_NEGATIVE_NUMBER_EXCEPTION);
/*     */         return null;
/*     */       } 
/*     */       String string = toString(this.sign);
/*     */       switch (this.base.ordinal()) {
/*     */         default:
/*     */           throw new MatchException(null, null);
/*     */         case 0:
/*     */         
/*     */         case 1:
/*     */         
/*     */         case 2:
/*     */           break;
/*     */       } 
/*     */       int i = 16;
/*     */       try {
/*     */         if (bl) {
/*     */           switch (type.ordinal()) {
/*     */             case 2:
/*     */             
/*     */             case 3:
/*     */             
/*     */             case 4:
/*     */             
/*     */             case 5:
/*     */             
/*     */           } 
/*     */           state.getErrors().add(state.getCursor(), SnbtParsing.EXPECTED_INTEGER_TYPE_EXCEPTION);
/*     */           return null;
/*     */         } 
/*     */         switch (type.ordinal()) {
/*     */           case 2:
/*     */           
/*     */           case 3:
/*     */           
/*     */           case 4:
/*     */           
/*     */           case 5:
/*     */           
/*     */         } 
/*     */         state.getErrors().add(state.getCursor(), SnbtParsing.EXPECTED_INTEGER_TYPE_EXCEPTION);
/*     */         return null;
/*     */       } catch (NumberFormatException numberFormatException) {
/*     */         state.getErrors().add(state.getCursor(), SnbtParsing.toNumberParseFailure(numberFormatException));
/*     */         return null;
/*     */       } 
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/nbt/SnbtParsing$IntValue;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/nbt/SnbtParsing$IntValue;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/nbt/SnbtParsing$IntValue;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/nbt/SnbtParsing$IntValue;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/nbt/SnbtParsing$IntValue;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/nbt/SnbtParsing$IntValue;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public SnbtParsing.Sign sign() {
/*     */       return this.sign;
/*     */     }
/*     */     
/*     */     public SnbtParsing.Radix base() {
/*     */       return this.base;
/*     */     }
/*     */     
/*     */     public String digits() {
/*     */       return this.digits;
/*     */     }
/*     */     
/*     */     public SnbtParsing.NumberSuffix suffix() {
/*     */       return this.suffix;
/*     */     }
/*     */   }
/*     */   
/*     */   private enum Sign {
/*     */     PLUS, MINUS;
/*     */     
/*     */     public void append(StringBuilder builder) {
/*     */       if (this == MINUS)
/*     */         builder.append("-"); 
/*     */     }
/*     */   }
/*     */   
/*     */   private static final class SignedValue<T> extends Record {
/*     */     private final SnbtParsing.Sign sign;
/*     */     final T value;
/*     */     
/*     */     SignedValue(SnbtParsing.Sign sign, T object) {
/*     */       this.sign = sign;
/*     */       this.value = object;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/nbt/SnbtParsing$SignedValue;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/nbt/SnbtParsing$SignedValue;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/nbt/SnbtParsing$SignedValue<TT;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/nbt/SnbtParsing$SignedValue;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/nbt/SnbtParsing$SignedValue;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/nbt/SnbtParsing$SignedValue<TT;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/nbt/SnbtParsing$SignedValue;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/nbt/SnbtParsing$SignedValue;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/nbt/SnbtParsing$SignedValue<TT;>;
/*     */     }
/*     */     
/*     */     public SnbtParsing.Sign sign() {
/*     */       return this.sign;
/*     */     }
/*     */     
/*     */     public T value() {
/*     */       return this.value;
/*     */     }
/*     */   }
/*     */   
/*     */   private enum NumericType {
/*     */     FLOAT, DOUBLE, BYTE, SHORT, INT, LONG;
/*     */   }
/*     */   
/*     */   private static final class NumberSuffix extends Record {
/*     */     @Nullable
/*     */     final SnbtParsing.Signedness signed;
/*     */     @Nullable
/*     */     final SnbtParsing.NumericType type;
/*     */     public static final NumberSuffix DEFAULT = new NumberSuffix(null, null);
/*     */     
/*     */     NumberSuffix(@Nullable SnbtParsing.Signedness signedness, @Nullable SnbtParsing.NumericType numericType) {
/*     */       this.signed = signedness;
/*     */       this.type = numericType;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/nbt/SnbtParsing$NumberSuffix;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/nbt/SnbtParsing$NumberSuffix;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/nbt/SnbtParsing$NumberSuffix;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/nbt/SnbtParsing$NumberSuffix;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/nbt/SnbtParsing$NumberSuffix;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/nbt/SnbtParsing$NumberSuffix;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public SnbtParsing.Signedness signed() {
/*     */       return this.signed;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public SnbtParsing.NumericType type() {
/*     */       return this.type;
/*     */     }
/*     */   }
/*     */   
/*     */   private enum Signedness {
/*     */     SIGNED, UNSIGNED;
/*     */   }
/*     */   
/*     */   private enum Radix {
/*     */     BINARY, DECIMAL, HEX;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\SnbtParsing.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */