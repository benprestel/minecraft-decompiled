/*     */ package net.minecraft.server.function;
/*     */ 
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import it.unimi.dsi.fastutil.ints.IntList;
/*     */ import it.unimi.dsi.fastutil.ints.IntLists;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
/*     */ import java.text.DecimalFormat;
/*     */ import java.text.DecimalFormatSymbols;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import net.minecraft.command.MacroInvocation;
/*     */ import net.minecraft.command.SourcedCommandAction;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.server.command.AbstractServerCommandSource;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Macro<T extends AbstractServerCommandSource<T>>
/*     */   implements CommandFunction<T>
/*     */ {
/*     */   private static final DecimalFormat DECIMAL_FORMAT;
/*     */   private static final int CACHE_SIZE = 8;
/*     */   private final List<String> varNames;
/*     */   private final Object2ObjectLinkedOpenHashMap<List<String>, Procedure<T>> cache;
/*     */   private final Identifier id;
/*     */   private final List<Line<T>> lines;
/*     */   
/*     */   public Macro(Identifier id, List<Line<T>> lines, List<String> varNames) {
/*  43 */     this.cache = new Object2ObjectLinkedOpenHashMap(8, 0.25F); this.id = id;
/*  44 */     this.lines = lines;
/*  45 */     this.varNames = varNames;
/*     */   }
/*     */ 
/*     */   
/*     */   public Identifier id() {
/*  50 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public Procedure<T> withMacroReplaced(@Nullable NbtCompound arguments, CommandDispatcher<T> dispatcher) throws MacroException {
/*  55 */     if (arguments == null) {
/*  56 */       throw new MacroException(Text.translatable("commands.function.error.missing_arguments", new Object[] { Text.of(id()) }));
/*     */     }
/*  58 */     List<String> list = new ArrayList<>(this.varNames.size());
/*     */     
/*  60 */     for (String string : this.varNames) {
/*  61 */       NbtElement nbtElement = arguments.get(string);
/*  62 */       if (nbtElement == null) {
/*  63 */         throw new MacroException(Text.translatable("commands.function.error.missing_argument", new Object[] { Text.of(id()), string }));
/*     */       }
/*     */       
/*  66 */       list.add(toString(nbtElement));
/*     */     } 
/*     */     
/*  69 */     Procedure<T> procedure = (Procedure<T>)this.cache.getAndMoveToLast(list);
/*  70 */     if (procedure != null) {
/*  71 */       return procedure;
/*     */     }
/*  73 */     if (this.cache.size() >= 8) {
/*  74 */       this.cache.removeFirst();
/*     */     }
/*     */     
/*  77 */     Procedure<T> procedure2 = withMacroReplaced(this.varNames, list, dispatcher);
/*  78 */     this.cache.put(list, procedure2);
/*  79 */     return procedure2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static String toString(NbtElement nbt) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: dup
/*     */     //   2: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   5: pop
/*     */     //   6: astore_1
/*     */     //   7: iconst_0
/*     */     //   8: istore_2
/*     */     //   9: aload_1
/*     */     //   10: iload_2
/*     */     //   11: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */     //   16: tableswitch default -> 208, 0 -> 56, 1 -> 83, 2 -> 111, 3 -> 136, 4 -> 161, 5 -> 186
/*     */     //   56: aload_1
/*     */     //   57: checkcast net/minecraft/nbt/NbtFloat
/*     */     //   60: astore_3
/*     */     //   61: aload_3
/*     */     //   62: invokevirtual value : ()F
/*     */     //   65: fstore #5
/*     */     //   67: fload #5
/*     */     //   69: fstore #4
/*     */     //   71: getstatic net/minecraft/server/function/Macro.DECIMAL_FORMAT : Ljava/text/DecimalFormat;
/*     */     //   74: fload #4
/*     */     //   76: f2d
/*     */     //   77: invokevirtual format : (D)Ljava/lang/String;
/*     */     //   80: goto -> 214
/*     */     //   83: aload_1
/*     */     //   84: checkcast net/minecraft/nbt/NbtDouble
/*     */     //   87: astore #5
/*     */     //   89: aload #5
/*     */     //   91: invokevirtual value : ()D
/*     */     //   94: dstore #8
/*     */     //   96: dload #8
/*     */     //   98: dstore #6
/*     */     //   100: getstatic net/minecraft/server/function/Macro.DECIMAL_FORMAT : Ljava/text/DecimalFormat;
/*     */     //   103: dload #6
/*     */     //   105: invokevirtual format : (D)Ljava/lang/String;
/*     */     //   108: goto -> 214
/*     */     //   111: aload_1
/*     */     //   112: checkcast net/minecraft/nbt/NbtByte
/*     */     //   115: astore #8
/*     */     //   117: aload #8
/*     */     //   119: invokevirtual value : ()B
/*     */     //   122: istore #10
/*     */     //   124: iload #10
/*     */     //   126: istore #9
/*     */     //   128: iload #9
/*     */     //   130: invokestatic valueOf : (I)Ljava/lang/String;
/*     */     //   133: goto -> 214
/*     */     //   136: aload_1
/*     */     //   137: checkcast net/minecraft/nbt/NbtShort
/*     */     //   140: astore #10
/*     */     //   142: aload #10
/*     */     //   144: invokevirtual value : ()S
/*     */     //   147: istore #12
/*     */     //   149: iload #12
/*     */     //   151: istore #11
/*     */     //   153: iload #11
/*     */     //   155: invokestatic valueOf : (I)Ljava/lang/String;
/*     */     //   158: goto -> 214
/*     */     //   161: aload_1
/*     */     //   162: checkcast net/minecraft/nbt/NbtLong
/*     */     //   165: astore #12
/*     */     //   167: aload #12
/*     */     //   169: invokevirtual value : ()J
/*     */     //   172: lstore #15
/*     */     //   174: lload #15
/*     */     //   176: lstore #13
/*     */     //   178: lload #13
/*     */     //   180: invokestatic valueOf : (J)Ljava/lang/String;
/*     */     //   183: goto -> 214
/*     */     //   186: aload_1
/*     */     //   187: checkcast net/minecraft/nbt/NbtString
/*     */     //   190: astore #15
/*     */     //   192: aload #15
/*     */     //   194: invokevirtual value : ()Ljava/lang/String;
/*     */     //   197: astore #17
/*     */     //   199: aload #17
/*     */     //   201: astore #16
/*     */     //   203: aload #16
/*     */     //   205: goto -> 214
/*     */     //   208: aload_0
/*     */     //   209: invokeinterface toString : ()Ljava/lang/String;
/*     */     //   214: areturn
/*     */     //   215: astore_1
/*     */     //   216: new java/lang/MatchException
/*     */     //   219: dup
/*     */     //   220: aload_1
/*     */     //   221: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   224: aload_1
/*     */     //   225: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */     //   228: athrow
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #85	-> 0
/*     */     //   #86	-> 56
/*     */     //   #87	-> 83
/*     */     //   #88	-> 111
/*     */     //   #89	-> 136
/*     */     //   #90	-> 161
/*     */     //   #91	-> 186
/*     */     //   #92	-> 208
/*     */     //   #85	-> 214
/*     */     //   #91	-> 215
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	229	0	nbt	Lnet/minecraft/nbt/NbtElement;
/*     */     //   71	12	4	f	F
/*     */     //   100	11	6	d	D
/*     */     //   128	8	9	b	B
/*     */     //   153	8	11	s	S
/*     */     //   178	8	13	l	J
/*     */     //   203	5	16	string	Ljava/lang/String;
/*     */     // Exception table:
/*     */     //   from	to	target	type
/*     */     //   62	65	215	java/lang/Throwable
/*     */     //   91	94	215	java/lang/Throwable
/*     */     //   119	122	215	java/lang/Throwable
/*     */     //   144	147	215	java/lang/Throwable
/*     */     //   169	172	215	java/lang/Throwable
/*     */     //   194	197	215	java/lang/Throwable
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addArgumentsByIndices(List<String> arguments, IntList indices, List<String> out) {
/*  97 */     out.clear();
/*  98 */     indices.forEach(index -> list.add(list2.get(index)));
/*     */   } static { DECIMAL_FORMAT = (DecimalFormat)Util.make(new DecimalFormat("#"), format -> {
/*     */           format.setMaximumFractionDigits(15);
/*     */           format.setDecimalFormatSymbols(DecimalFormatSymbols.getInstance(Locale.US));
/* 102 */         }); } private Procedure<T> withMacroReplaced(List<String> varNames, List<String> arguments, CommandDispatcher<T> dispatcher) throws MacroException { List<SourcedCommandAction<T>> list = new ArrayList<>(this.lines.size());
/* 103 */     List<String> list2 = new ArrayList<>(arguments.size());
/*     */     
/* 105 */     for (Line<T> line : this.lines) {
/* 106 */       addArgumentsByIndices(arguments, line.getDependentVariables(), list2);
/* 107 */       list.add(line.instantiate(list2, dispatcher, this.id));
/*     */     } 
/*     */     
/* 110 */     return new ExpandedMacro<>(id().withPath(path -> path + "/" + path), list); }
/*     */ 
/*     */   
/*     */   static class FixedLine<T>
/*     */     implements Line<T>
/*     */   {
/*     */     public FixedLine(SourcedCommandAction<T> action) {
/* 117 */       this.action = action;
/*     */     }
/*     */     private final SourcedCommandAction<T> action;
/*     */     
/*     */     public IntList getDependentVariables() {
/* 122 */       return IntLists.emptyList();
/*     */     }
/*     */ 
/*     */     
/*     */     public SourcedCommandAction<T> instantiate(List<String> args, CommandDispatcher<T> dispatcher, Identifier id) {
/* 127 */       return this.action;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   static class VariableLine<T extends AbstractServerCommandSource<T>>
/*     */     implements Line<T>
/*     */   {
/*     */     private final MacroInvocation invocation;
/*     */     
/*     */     private final IntList variableIndices;
/*     */     
/*     */     private final T source;
/*     */ 
/*     */     
/*     */     public VariableLine(MacroInvocation invocation, IntList variableIndices, T source) {
/* 143 */       this.invocation = invocation;
/* 144 */       this.variableIndices = variableIndices;
/* 145 */       this.source = source;
/*     */     }
/*     */ 
/*     */     
/*     */     public IntList getDependentVariables() {
/* 150 */       return this.variableIndices;
/*     */     }
/*     */ 
/*     */     
/*     */     public SourcedCommandAction<T> instantiate(List<String> args, CommandDispatcher<T> dispatcher, Identifier id) throws MacroException {
/* 155 */       String string = this.invocation.apply(args);
/*     */       
/*     */       try {
/* 158 */         return CommandFunction.parse(dispatcher, this.source, new StringReader(string));
/* 159 */       } catch (CommandSyntaxException commandSyntaxException) {
/* 160 */         throw new MacroException(Text.translatable("commands.function.error.parse", new Object[] { Text.of(id), string, commandSyntaxException.getMessage() }));
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   static interface Line<T> {
/*     */     IntList getDependentVariables();
/*     */     
/*     */     SourcedCommandAction<T> instantiate(List<String> param1List, CommandDispatcher<T> param1CommandDispatcher, Identifier param1Identifier) throws MacroException;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\function\Macro.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */