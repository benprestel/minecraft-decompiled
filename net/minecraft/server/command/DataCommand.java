/*     */ package net.minecraft.server.command;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Iterables;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.DoubleArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.builder.ArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.command.BlockDataObject;
/*     */ import net.minecraft.command.DataCommandObject;
/*     */ import net.minecraft.command.EntityDataObject;
/*     */ import net.minecraft.command.StorageDataObject;
/*     */ import net.minecraft.command.argument.NbtCompoundArgumentType;
/*     */ import net.minecraft.command.argument.NbtElementArgumentType;
/*     */ import net.minecraft.command.argument.NbtPathArgumentType;
/*     */ import net.minecraft.nbt.AbstractNbtNumber;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtString;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ 
/*     */ public class DataCommand {
/*     */   private static final DynamicCommandExceptionType GET_INVALID_EXCEPTION;
/*  42 */   private static final SimpleCommandExceptionType MERGE_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.data.merge.failed")); private static final DynamicCommandExceptionType GET_UNKNOWN_EXCEPTION; static { GET_INVALID_EXCEPTION = new DynamicCommandExceptionType(path -> Text.stringifiedTranslatable("commands.data.get.invalid", new Object[] { path }));
/*     */ 
/*     */     
/*  45 */     GET_UNKNOWN_EXCEPTION = new DynamicCommandExceptionType(path -> Text.stringifiedTranslatable("commands.data.get.unknown", new Object[] { path })); } private static final SimpleCommandExceptionType GET_MULTIPLE_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.data.get.multiple")); private static final DynamicCommandExceptionType MODIFY_EXPECTED_OBJECT_EXCEPTION;
/*     */   private static final DynamicCommandExceptionType MODIFY_EXPECTED_VALUE_EXCEPTION;
/*     */   private static final Dynamic2CommandExceptionType MODIFY_INVALID_SUBSTRING_EXCEPTION;
/*     */   
/*  49 */   static { MODIFY_EXPECTED_OBJECT_EXCEPTION = new DynamicCommandExceptionType(nbt -> Text.stringifiedTranslatable("commands.data.modify.expected_object", new Object[] { nbt }));
/*     */ 
/*     */     
/*  52 */     MODIFY_EXPECTED_VALUE_EXCEPTION = new DynamicCommandExceptionType(nbt -> Text.stringifiedTranslatable("commands.data.modify.expected_value", new Object[] { nbt }));
/*     */ 
/*     */     
/*  55 */     MODIFY_INVALID_SUBSTRING_EXCEPTION = new Dynamic2CommandExceptionType((startIndex, endIndex) -> Text.stringifiedTranslatable("commands.data.modify.invalid_substring", new Object[] { startIndex, endIndex })); } public static final List<Function<String, ObjectType>> OBJECT_TYPE_FACTORIES = (List<Function<String, ObjectType>>)ImmutableList.of(EntityDataObject.TYPE_FACTORY, BlockDataObject.TYPE_FACTORY, StorageDataObject.TYPE_FACTORY);
/*     */   
/*     */   public static final List<ObjectType> TARGET_OBJECT_TYPES;
/*     */   public static final List<ObjectType> SOURCE_OBJECT_TYPES;
/*     */   
/*     */   static {
/*  61 */     TARGET_OBJECT_TYPES = (List<ObjectType>)OBJECT_TYPE_FACTORIES.stream().map(factory -> (ObjectType)factory.apply("target")).collect(ImmutableList.toImmutableList());
/*     */ 
/*     */     
/*  64 */     SOURCE_OBJECT_TYPES = (List<ObjectType>)OBJECT_TYPE_FACTORIES.stream().map(factory -> (ObjectType)factory.apply("source")).collect(ImmutableList.toImmutableList());
/*     */   }
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  68 */     LiteralArgumentBuilder<ServerCommandSource> literalArgumentBuilder = (LiteralArgumentBuilder<ServerCommandSource>)CommandManager.literal("data").requires((Predicate)CommandManager.requirePermissionLevel(2));
/*     */     
/*  70 */     for (ObjectType objectType : TARGET_OBJECT_TYPES) {
/*  71 */       ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)literalArgumentBuilder.then(objectType
/*     */ 
/*     */           
/*  74 */           .addArgumentsToBuilder((ArgumentBuilder)CommandManager.literal("merge"), builder -> builder.then(CommandManager.<T>argument("nbt", (ArgumentType<T>)NbtCompoundArgumentType.nbtCompound()).executes(())))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  80 */         .then(objectType
/*     */ 
/*     */           
/*  83 */           .addArgumentsToBuilder((ArgumentBuilder)CommandManager.literal("get"), builder -> builder.executes(()).then(((RequiredArgumentBuilder)CommandManager.<T>argument("path", (ArgumentType<T>)NbtPathArgumentType.nbtPath()).executes(())).then(CommandManager.<T>argument("scale", (ArgumentType<T>)DoubleArgumentType.doubleArg()).executes(()))))))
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
/* 101 */         .then(objectType
/*     */ 
/*     */           
/* 104 */           .addArgumentsToBuilder((ArgumentBuilder)CommandManager.literal("remove"), builder -> builder.then(CommandManager.<T>argument("path", (ArgumentType<T>)NbtPathArgumentType.nbtPath()).executes(())))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 110 */         .then(
/* 111 */           addModifyArgument((builder, modifier) -> builder.then(CommandManager.literal("insert").then(CommandManager.<T>argument("index", (ArgumentType<T>)IntegerArgumentType.integer()).then(modifier.create(())))).then(CommandManager.literal("prepend").then(modifier.create(()))).then(CommandManager.literal("append").then(modifier.create(()))).then(CommandManager.literal("set").then(modifier.create(()))).then(CommandManager.literal("merge").then(modifier.create(())))));
/*     */     }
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
/* 156 */     dispatcher.register(literalArgumentBuilder);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static String asString(NbtElement nbt) throws CommandSyntaxException {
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
/*     */     //   16: lookupswitch default -> 80, 0 -> 44, 1 -> 64
/*     */     //   44: aload_1
/*     */     //   45: checkcast net/minecraft/nbt/NbtString
/*     */     //   48: astore_3
/*     */     //   49: aload_3
/*     */     //   50: invokevirtual value : ()Ljava/lang/String;
/*     */     //   53: astore #5
/*     */     //   55: aload #5
/*     */     //   57: astore #4
/*     */     //   59: aload #4
/*     */     //   61: goto -> 88
/*     */     //   64: aload_1
/*     */     //   65: checkcast net/minecraft/nbt/NbtPrimitive
/*     */     //   68: astore #5
/*     */     //   70: aload #5
/*     */     //   72: invokeinterface toString : ()Ljava/lang/String;
/*     */     //   77: goto -> 88
/*     */     //   80: getstatic net/minecraft/server/command/DataCommand.MODIFY_EXPECTED_VALUE_EXCEPTION : Lcom/mojang/brigadier/exceptions/DynamicCommandExceptionType;
/*     */     //   83: aload_0
/*     */     //   84: invokevirtual create : (Ljava/lang/Object;)Lcom/mojang/brigadier/exceptions/CommandSyntaxException;
/*     */     //   87: athrow
/*     */     //   88: areturn
/*     */     //   89: astore_1
/*     */     //   90: new java/lang/MatchException
/*     */     //   93: dup
/*     */     //   94: aload_1
/*     */     //   95: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   98: aload_1
/*     */     //   99: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */     //   102: athrow
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #160	-> 0
/*     */     //   #161	-> 44
/*     */     //   #162	-> 64
/*     */     //   #163	-> 80
/*     */     //   #160	-> 88
/*     */     //   #162	-> 89
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	103	0	nbt	Lnet/minecraft/nbt/NbtElement;
/*     */     //   59	5	4	string	Ljava/lang/String;
/*     */     //   70	10	5	nbtPrimitive	Lnet/minecraft/nbt/NbtPrimitive;
/*     */     // Exception table:
/*     */     //   from	to	target	type
/*     */     //   50	53	89	java/lang/Throwable
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static List<NbtElement> mapValues(List<NbtElement> list, Processor processor) throws CommandSyntaxException {
/* 168 */     List<NbtElement> list2 = new ArrayList<>(list.size());
/*     */     
/* 170 */     for (NbtElement nbtElement : list) {
/* 171 */       String string = asString(nbtElement);
/* 172 */       list2.add(NbtString.of(processor.process(string)));
/*     */     } 
/*     */     
/* 175 */     return list2;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static ArgumentBuilder<ServerCommandSource, ?> addModifyArgument(BiConsumer<ArgumentBuilder<ServerCommandSource, ?>, ModifyArgumentCreator> subArgumentAdder) {
/* 181 */     LiteralArgumentBuilder<ServerCommandSource> literalArgumentBuilder = CommandManager.literal("modify");
/*     */     
/* 183 */     for (Iterator<ObjectType> iterator = TARGET_OBJECT_TYPES.iterator(); iterator.hasNext(); ) { ObjectType objectType = iterator.next();
/* 184 */       objectType.addArgumentsToBuilder((ArgumentBuilder)literalArgumentBuilder, builder -> {
/*     */             RequiredArgumentBuilder<ServerCommandSource, ?> requiredArgumentBuilder = CommandManager.argument("targetPath", (ArgumentType<?>)NbtPathArgumentType.nbtPath());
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
/*     */             for (ObjectType objectType2 : SOURCE_OBJECT_TYPES) {
/*     */               biConsumer.accept(requiredArgumentBuilder, ());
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
/*     */               biConsumer.accept(requiredArgumentBuilder, ());
/*     */             } 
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
/*     */             biConsumer.accept(requiredArgumentBuilder, ());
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
/*     */             return builder.then((ArgumentBuilder)requiredArgumentBuilder);
/*     */           }); }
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
/* 252 */     return (ArgumentBuilder)literalArgumentBuilder;
/*     */   }
/*     */   
/*     */   private static String substringInternal(String string, int startIndex, int endIndex) throws CommandSyntaxException {
/* 256 */     if (startIndex < 0 || endIndex > string.length() || startIndex > endIndex)
/*     */     {
/*     */       
/* 259 */       throw MODIFY_INVALID_SUBSTRING_EXCEPTION.create(Integer.valueOf(startIndex), Integer.valueOf(endIndex)); } 
/*     */     return string.substring(startIndex, endIndex);
/*     */   }
/*     */   
/*     */   private static String substring(String string, int startIndex, int endIndex) throws CommandSyntaxException {
/* 264 */     int i = string.length();
/* 265 */     int j = getSubstringIndex(startIndex, i);
/* 266 */     int k = getSubstringIndex(endIndex, i);
/* 267 */     return substringInternal(string, j, k);
/*     */   }
/*     */   
/*     */   private static String substring(String string, int startIndex) throws CommandSyntaxException {
/* 271 */     int i = string.length();
/* 272 */     return substringInternal(string, getSubstringIndex(startIndex, i), i);
/*     */   }
/*     */   
/*     */   private static int getSubstringIndex(int index, int length) {
/* 276 */     return (index >= 0) ? index : (length + index);
/*     */   }
/*     */   
/*     */   private static List<NbtElement> getValues(CommandContext<ServerCommandSource> context, ObjectType objectType) throws CommandSyntaxException {
/* 280 */     DataCommandObject dataCommandObject = objectType.getObject(context);
/* 281 */     return (List)Collections.singletonList(dataCommandObject.getNbt());
/*     */   }
/*     */   
/*     */   private static List<NbtElement> getValuesByPath(CommandContext<ServerCommandSource> context, ObjectType objectType) throws CommandSyntaxException {
/* 285 */     DataCommandObject dataCommandObject = objectType.getObject(context);
/* 286 */     NbtPathArgumentType.NbtPath nbtPath = NbtPathArgumentType.getNbtPath(context, "sourcePath");
/* 287 */     return nbtPath.get((NbtElement)dataCommandObject.getNbt());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeModify(CommandContext<ServerCommandSource> context, ObjectType objectType, ModifyOperation modifier, List<NbtElement> elements) throws CommandSyntaxException {
/* 293 */     DataCommandObject dataCommandObject = objectType.getObject(context);
/* 294 */     NbtPathArgumentType.NbtPath nbtPath = NbtPathArgumentType.getNbtPath(context, "targetPath");
/* 295 */     NbtCompound nbtCompound = dataCommandObject.getNbt();
/* 296 */     int i = modifier.modify(context, nbtCompound, nbtPath, elements);
/* 297 */     if (i == 0) {
/* 298 */       throw MERGE_FAILED_EXCEPTION.create();
/*     */     }
/* 300 */     dataCommandObject.setNbt(nbtCompound);
/* 301 */     ((ServerCommandSource)context.getSource()).sendFeedback(() -> dataCommandObject.feedbackModify(), true);
/* 302 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeRemove(ServerCommandSource source, DataCommandObject object, NbtPathArgumentType.NbtPath path) throws CommandSyntaxException {
/* 307 */     NbtCompound nbtCompound = object.getNbt();
/* 308 */     int i = path.remove((NbtElement)nbtCompound);
/* 309 */     if (i == 0) {
/* 310 */       throw MERGE_FAILED_EXCEPTION.create();
/*     */     }
/* 312 */     object.setNbt(nbtCompound);
/* 313 */     source.sendFeedback(() -> dataCommandObject.feedbackModify(), true);
/* 314 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   public static NbtElement getNbt(NbtPathArgumentType.NbtPath path, DataCommandObject object) throws CommandSyntaxException {
/* 319 */     Collection<NbtElement> collection = path.get((NbtElement)object.getNbt());
/* 320 */     Iterator<NbtElement> iterator = collection.iterator();
/* 321 */     NbtElement nbtElement = iterator.next();
/* 322 */     if (iterator.hasNext()) {
/* 323 */       throw GET_MULTIPLE_EXCEPTION.create();
/*     */     }
/* 325 */     return nbtElement;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeGet(ServerCommandSource source, DataCommandObject object, NbtPathArgumentType.NbtPath path) throws CommandSyntaxException {
/*     */     // Byte code:
/*     */     //   0: aload_2
/*     */     //   1: aload_1
/*     */     //   2: invokestatic getNbt : (Lnet/minecraft/command/argument/NbtPathArgumentType$NbtPath;Lnet/minecraft/command/DataCommandObject;)Lnet/minecraft/nbt/NbtElement;
/*     */     //   5: astore_3
/*     */     //   6: aload_3
/*     */     //   7: dup
/*     */     //   8: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   11: pop
/*     */     //   12: astore #5
/*     */     //   14: iconst_0
/*     */     //   15: istore #6
/*     */     //   17: aload #5
/*     */     //   19: iload #6
/*     */     //   21: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */     //   26: tableswitch default -> 60, 0 -> 70, 1 -> 90, 2 -> 107, 3 -> 122, 4 -> 148
/*     */     //   60: new java/lang/MatchException
/*     */     //   63: dup
/*     */     //   64: aconst_null
/*     */     //   65: aconst_null
/*     */     //   66: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */     //   69: athrow
/*     */     //   70: aload #5
/*     */     //   72: checkcast net/minecraft/nbt/AbstractNbtNumber
/*     */     //   75: astore #7
/*     */     //   77: aload #7
/*     */     //   79: invokeinterface doubleValue : ()D
/*     */     //   84: invokestatic floor : (D)I
/*     */     //   87: goto -> 166
/*     */     //   90: aload #5
/*     */     //   92: checkcast net/minecraft/nbt/AbstractNbtList
/*     */     //   95: astore #8
/*     */     //   97: aload #8
/*     */     //   99: invokeinterface size : ()I
/*     */     //   104: goto -> 166
/*     */     //   107: aload #5
/*     */     //   109: checkcast net/minecraft/nbt/NbtCompound
/*     */     //   112: astore #9
/*     */     //   114: aload #9
/*     */     //   116: invokevirtual getSize : ()I
/*     */     //   119: goto -> 166
/*     */     //   122: aload #5
/*     */     //   124: checkcast net/minecraft/nbt/NbtString
/*     */     //   127: astore #10
/*     */     //   129: aload #10
/*     */     //   131: invokevirtual value : ()Ljava/lang/String;
/*     */     //   134: astore #12
/*     */     //   136: aload #12
/*     */     //   138: astore #11
/*     */     //   140: aload #11
/*     */     //   142: invokevirtual length : ()I
/*     */     //   145: goto -> 166
/*     */     //   148: aload #5
/*     */     //   150: checkcast net/minecraft/nbt/NbtEnd
/*     */     //   153: astore #12
/*     */     //   155: getstatic net/minecraft/server/command/DataCommand.GET_UNKNOWN_EXCEPTION : Lcom/mojang/brigadier/exceptions/DynamicCommandExceptionType;
/*     */     //   158: aload_2
/*     */     //   159: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   162: invokevirtual create : (Ljava/lang/Object;)Lcom/mojang/brigadier/exceptions/CommandSyntaxException;
/*     */     //   165: athrow
/*     */     //   166: istore #4
/*     */     //   168: aload_0
/*     */     //   169: aload_1
/*     */     //   170: aload_3
/*     */     //   171: <illegal opcode> get : (Lnet/minecraft/command/DataCommandObject;Lnet/minecraft/nbt/NbtElement;)Ljava/util/function/Supplier;
/*     */     //   176: iconst_0
/*     */     //   177: invokevirtual sendFeedback : (Ljava/util/function/Supplier;Z)V
/*     */     //   180: iload #4
/*     */     //   182: ireturn
/*     */     //   183: astore #5
/*     */     //   185: new java/lang/MatchException
/*     */     //   188: dup
/*     */     //   189: aload #5
/*     */     //   191: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   194: aload #5
/*     */     //   196: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */     //   199: athrow
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #330	-> 0
/*     */     //   #332	-> 6
/*     */     //   #333	-> 70
/*     */     //   #334	-> 90
/*     */     //   #335	-> 107
/*     */     //   #336	-> 122
/*     */     //   #337	-> 148
/*     */     //   #340	-> 168
/*     */     //   #341	-> 180
/*     */     //   #337	-> 183
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	200	0	source	Lnet/minecraft/server/command/ServerCommandSource;
/*     */     //   0	200	1	object	Lnet/minecraft/command/DataCommandObject;
/*     */     //   0	200	2	path	Lnet/minecraft/command/argument/NbtPathArgumentType$NbtPath;
/*     */     //   6	177	3	nbtElement	Lnet/minecraft/nbt/NbtElement;
/*     */     //   77	13	7	abstractNbtNumber	Lnet/minecraft/nbt/AbstractNbtNumber;
/*     */     //   97	10	8	abstractNbtList	Lnet/minecraft/nbt/AbstractNbtList;
/*     */     //   114	8	9	nbtCompound	Lnet/minecraft/nbt/NbtCompound;
/*     */     //   140	8	11	string	Ljava/lang/String;
/*     */     //   155	11	12	nbtEnd	Lnet/minecraft/nbt/NbtEnd;
/*     */     //   168	15	4	i	I
/*     */     // Exception table:
/*     */     //   from	to	target	type
/*     */     //   131	134	183	java/lang/Throwable
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeGet(ServerCommandSource source, DataCommandObject object, NbtPathArgumentType.NbtPath path, double scale) throws CommandSyntaxException {
/* 345 */     NbtElement nbtElement = getNbt(path, object);
/* 346 */     if (!(nbtElement instanceof AbstractNbtNumber)) {
/* 347 */       throw GET_INVALID_EXCEPTION.create(path.toString());
/*     */     }
/* 349 */     int i = MathHelper.floor(((AbstractNbtNumber)nbtElement).doubleValue() * scale);
/* 350 */     source.sendFeedback(() -> dataCommandObject.feedbackGet(nbtPath, d, i), false);
/* 351 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeGet(ServerCommandSource source, DataCommandObject object) throws CommandSyntaxException {
/* 356 */     NbtCompound nbtCompound = object.getNbt();
/* 357 */     source.sendFeedback(() -> dataCommandObject.feedbackQuery((NbtElement)nbtCompound), false);
/* 358 */     return 1;
/*     */   }
/*     */   
/*     */   private static int executeMerge(ServerCommandSource source, DataCommandObject object, NbtCompound nbt) throws CommandSyntaxException {
/* 362 */     NbtCompound nbtCompound = object.getNbt();
/* 363 */     if (NbtPathArgumentType.NbtPath.isTooDeep((NbtElement)nbt, 0)) {
/* 364 */       throw NbtPathArgumentType.TOO_DEEP_EXCEPTION.create();
/*     */     }
/* 366 */     NbtCompound nbtCompound2 = nbtCompound.copy().copyFrom(nbt);
/* 367 */     if (nbtCompound.equals(nbtCompound2)) {
/* 368 */       throw MERGE_FAILED_EXCEPTION.create();
/*     */     }
/* 370 */     object.setNbt(nbtCompound2);
/* 371 */     source.sendFeedback(() -> dataCommandObject.feedbackModify(), true);
/* 372 */     return 1;
/*     */   }
/*     */   
/*     */   public static interface ObjectType {
/*     */     DataCommandObject getObject(CommandContext<ServerCommandSource> param1CommandContext) throws CommandSyntaxException;
/*     */     
/*     */     ArgumentBuilder<ServerCommandSource, ?> addArgumentsToBuilder(ArgumentBuilder<ServerCommandSource, ?> param1ArgumentBuilder, Function<ArgumentBuilder<ServerCommandSource, ?>, ArgumentBuilder<ServerCommandSource, ?>> param1Function);
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface Processor {
/*     */     String process(String param1String) throws CommandSyntaxException;
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface ModifyOperation {
/*     */     int modify(CommandContext<ServerCommandSource> param1CommandContext, NbtCompound param1NbtCompound, NbtPathArgumentType.NbtPath param1NbtPath, List<NbtElement> param1List) throws CommandSyntaxException;
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface ModifyArgumentCreator {
/*     */     ArgumentBuilder<ServerCommandSource, ?> create(DataCommand.ModifyOperation param1ModifyOperation);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\DataCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */