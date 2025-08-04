/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.tree.ArgumentCommandNode;
/*     */ import com.mojang.brigadier.tree.CommandNode;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
/*     */ import java.util.HashSet;
/*     */ import java.util.Set;
/*     */ import net.minecraft.command.argument.serialize.ArgumentSerializer;
/*     */ import net.minecraft.registry.Registries;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ArgumentHelper
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final byte MIN_FLAG = 1;
/*     */   private static final byte MAX_FLAG = 2;
/*     */   
/*     */   public static int getMinMaxFlag(boolean hasMin, boolean hasMax) {
/*  27 */     int i = 0;
/*  28 */     if (hasMin) {
/*  29 */       i |= 0x1;
/*     */     }
/*     */     
/*  32 */     if (hasMax) {
/*  33 */       i |= 0x2;
/*     */     }
/*     */     
/*  36 */     return i;
/*     */   }
/*     */   
/*     */   public static boolean hasMinFlag(byte flags) {
/*  40 */     return ((flags & 0x1) != 0);
/*     */   }
/*     */   
/*     */   public static boolean hasMaxFlag(byte flags) {
/*  44 */     return ((flags & 0x2) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <A extends ArgumentType<?>, T extends ArgumentSerializer.ArgumentTypeProperties<A>> void writeArgumentTypeProperties(JsonObject json, ArgumentSerializer<A, T> serializer, ArgumentSerializer.ArgumentTypeProperties<A> properties) {
/*  50 */     serializer.writeJson(properties, json);
/*     */   }
/*     */   
/*     */   private static <T extends ArgumentType<?>> void writeArgument(JsonObject json, T argumentType) {
/*  54 */     ArgumentSerializer.ArgumentTypeProperties<T> argumentTypeProperties = ArgumentTypes.getArgumentTypeProperties(argumentType);
/*  55 */     json.addProperty("type", "argument");
/*  56 */     json.addProperty("parser", String.valueOf(Registries.COMMAND_ARGUMENT_TYPE.getId(argumentTypeProperties.getSerializer())));
/*  57 */     JsonObject jsonObject = new JsonObject();
/*  58 */     writeArgumentTypeProperties(jsonObject, argumentTypeProperties.getSerializer(), argumentTypeProperties);
/*  59 */     if (!jsonObject.isEmpty()) {
/*  60 */       json.add("properties", (JsonElement)jsonObject);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <S> JsonObject toJson(CommandDispatcher<S> dispatcher, CommandNode<S> node) {
/*     */     // Byte code:
/*     */     //   0: new com/google/gson/JsonObject
/*     */     //   3: dup
/*     */     //   4: invokespecial <init> : ()V
/*     */     //   7: astore_2
/*     */     //   8: aload_1
/*     */     //   9: dup
/*     */     //   10: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   13: pop
/*     */     //   14: astore_3
/*     */     //   15: iconst_0
/*     */     //   16: istore #4
/*     */     //   18: aload_3
/*     */     //   19: iload #4
/*     */     //   21: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */     //   26: tableswitch default -> 104, 0 -> 52, 1 -> 69, 2 -> 86
/*     */     //   52: aload_3
/*     */     //   53: checkcast com/mojang/brigadier/tree/RootCommandNode
/*     */     //   56: astore #5
/*     */     //   58: aload_2
/*     */     //   59: ldc 'type'
/*     */     //   61: ldc 'root'
/*     */     //   63: invokevirtual addProperty : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   66: goto -> 127
/*     */     //   69: aload_3
/*     */     //   70: checkcast com/mojang/brigadier/tree/LiteralCommandNode
/*     */     //   73: astore #6
/*     */     //   75: aload_2
/*     */     //   76: ldc 'type'
/*     */     //   78: ldc 'literal'
/*     */     //   80: invokevirtual addProperty : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   83: goto -> 127
/*     */     //   86: aload_3
/*     */     //   87: checkcast com/mojang/brigadier/tree/ArgumentCommandNode
/*     */     //   90: astore #7
/*     */     //   92: aload_2
/*     */     //   93: aload #7
/*     */     //   95: invokevirtual getType : ()Lcom/mojang/brigadier/arguments/ArgumentType;
/*     */     //   98: invokestatic writeArgument : (Lcom/google/gson/JsonObject;Lcom/mojang/brigadier/arguments/ArgumentType;)V
/*     */     //   101: goto -> 127
/*     */     //   104: getstatic net/minecraft/command/argument/ArgumentHelper.LOGGER : Lorg/slf4j/Logger;
/*     */     //   107: ldc 'Could not serialize node {} ({})!'
/*     */     //   109: aload_1
/*     */     //   110: aload_1
/*     */     //   111: invokevirtual getClass : ()Ljava/lang/Class;
/*     */     //   114: invokeinterface error : (Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
/*     */     //   119: aload_2
/*     */     //   120: ldc 'type'
/*     */     //   122: ldc 'unknown'
/*     */     //   124: invokevirtual addProperty : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   127: aload_1
/*     */     //   128: invokevirtual getChildren : ()Ljava/util/Collection;
/*     */     //   131: astore_3
/*     */     //   132: aload_3
/*     */     //   133: invokeinterface isEmpty : ()Z
/*     */     //   138: ifne -> 207
/*     */     //   141: new com/google/gson/JsonObject
/*     */     //   144: dup
/*     */     //   145: invokespecial <init> : ()V
/*     */     //   148: astore #4
/*     */     //   150: aload_3
/*     */     //   151: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   156: astore #5
/*     */     //   158: aload #5
/*     */     //   160: invokeinterface hasNext : ()Z
/*     */     //   165: ifeq -> 199
/*     */     //   168: aload #5
/*     */     //   170: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   175: checkcast com/mojang/brigadier/tree/CommandNode
/*     */     //   178: astore #6
/*     */     //   180: aload #4
/*     */     //   182: aload #6
/*     */     //   184: invokevirtual getName : ()Ljava/lang/String;
/*     */     //   187: aload_0
/*     */     //   188: aload #6
/*     */     //   190: invokestatic toJson : (Lcom/mojang/brigadier/CommandDispatcher;Lcom/mojang/brigadier/tree/CommandNode;)Lcom/google/gson/JsonObject;
/*     */     //   193: invokevirtual add : (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
/*     */     //   196: goto -> 158
/*     */     //   199: aload_2
/*     */     //   200: ldc 'children'
/*     */     //   202: aload #4
/*     */     //   204: invokevirtual add : (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
/*     */     //   207: aload_1
/*     */     //   208: invokevirtual getCommand : ()Lcom/mojang/brigadier/Command;
/*     */     //   211: ifnull -> 224
/*     */     //   214: aload_2
/*     */     //   215: ldc 'executable'
/*     */     //   217: iconst_1
/*     */     //   218: invokestatic valueOf : (Z)Ljava/lang/Boolean;
/*     */     //   221: invokevirtual addProperty : (Ljava/lang/String;Ljava/lang/Boolean;)V
/*     */     //   224: aload_1
/*     */     //   225: invokevirtual getRequirement : ()Ljava/util/function/Predicate;
/*     */     //   228: astore #5
/*     */     //   230: aload #5
/*     */     //   232: instanceof net/minecraft/command/PermissionLevelPredicate
/*     */     //   235: ifeq -> 261
/*     */     //   238: aload #5
/*     */     //   240: checkcast net/minecraft/command/PermissionLevelPredicate
/*     */     //   243: astore #4
/*     */     //   245: aload_2
/*     */     //   246: ldc 'required_level'
/*     */     //   248: aload #4
/*     */     //   250: invokeinterface requiredLevel : ()I
/*     */     //   255: invokestatic valueOf : (I)Ljava/lang/Integer;
/*     */     //   258: invokevirtual addProperty : (Ljava/lang/String;Ljava/lang/Number;)V
/*     */     //   261: aload_1
/*     */     //   262: invokevirtual getRedirect : ()Lcom/mojang/brigadier/tree/CommandNode;
/*     */     //   265: ifnull -> 346
/*     */     //   268: aload_0
/*     */     //   269: aload_1
/*     */     //   270: invokevirtual getRedirect : ()Lcom/mojang/brigadier/tree/CommandNode;
/*     */     //   273: invokevirtual getPath : (Lcom/mojang/brigadier/tree/CommandNode;)Ljava/util/Collection;
/*     */     //   276: astore #4
/*     */     //   278: aload #4
/*     */     //   280: invokeinterface isEmpty : ()Z
/*     */     //   285: ifne -> 346
/*     */     //   288: new com/google/gson/JsonArray
/*     */     //   291: dup
/*     */     //   292: invokespecial <init> : ()V
/*     */     //   295: astore #5
/*     */     //   297: aload #4
/*     */     //   299: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   304: astore #6
/*     */     //   306: aload #6
/*     */     //   308: invokeinterface hasNext : ()Z
/*     */     //   313: ifeq -> 338
/*     */     //   316: aload #6
/*     */     //   318: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   323: checkcast java/lang/String
/*     */     //   326: astore #7
/*     */     //   328: aload #5
/*     */     //   330: aload #7
/*     */     //   332: invokevirtual add : (Ljava/lang/String;)V
/*     */     //   335: goto -> 306
/*     */     //   338: aload_2
/*     */     //   339: ldc 'redirect'
/*     */     //   341: aload #5
/*     */     //   343: invokevirtual add : (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
/*     */     //   346: aload_2
/*     */     //   347: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #65	-> 0
/*     */     //   #66	-> 8
/*     */     //   #67	-> 52
/*     */     //   #70	-> 69
/*     */     //   #73	-> 86
/*     */     //   #74	-> 92
/*     */     //   #77	-> 104
/*     */     //   #78	-> 119
/*     */     //   #81	-> 127
/*     */     //   #82	-> 132
/*     */     //   #83	-> 141
/*     */     //   #85	-> 150
/*     */     //   #86	-> 180
/*     */     //   #89	-> 199
/*     */     //   #92	-> 207
/*     */     //   #93	-> 214
/*     */     //   #96	-> 224
/*     */     //   #97	-> 245
/*     */     //   #100	-> 261
/*     */     //   #101	-> 268
/*     */     //   #102	-> 278
/*     */     //   #103	-> 288
/*     */     //   #105	-> 297
/*     */     //   #106	-> 328
/*     */     //   #109	-> 338
/*     */     //   #113	-> 346
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	348	0	dispatcher	Lcom/mojang/brigadier/CommandDispatcher;
/*     */     //   0	348	1	node	Lcom/mojang/brigadier/tree/CommandNode;
/*     */     //   8	340	2	jsonObject	Lcom/google/gson/JsonObject;
/*     */     //   58	11	5	rootCommandNode	Lcom/mojang/brigadier/tree/RootCommandNode;
/*     */     //   75	11	6	literalCommandNode	Lcom/mojang/brigadier/tree/LiteralCommandNode;
/*     */     //   92	12	7	argumentCommandNode	Lcom/mojang/brigadier/tree/ArgumentCommandNode;
/*     */     //   132	216	3	collection	Ljava/util/Collection;
/*     */     //   150	57	4	jsonObject2	Lcom/google/gson/JsonObject;
/*     */     //   180	16	6	commandNode	Lcom/mojang/brigadier/tree/CommandNode;
/*     */     //   245	16	4	permissionLevelPredicate	Lnet/minecraft/command/PermissionLevelPredicate;
/*     */     //   278	68	4	collection2	Ljava/util/Collection;
/*     */     //   297	49	5	jsonArray	Lcom/google/gson/JsonArray;
/*     */     //   328	7	7	string	Ljava/lang/String;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	348	0	dispatcher	Lcom/mojang/brigadier/CommandDispatcher<TS;>;
/*     */     //   0	348	1	node	Lcom/mojang/brigadier/tree/CommandNode<TS;>;
/*     */     //   58	11	5	rootCommandNode	Lcom/mojang/brigadier/tree/RootCommandNode<TS;>;
/*     */     //   75	11	6	literalCommandNode	Lcom/mojang/brigadier/tree/LiteralCommandNode<TS;>;
/*     */     //   92	12	7	argumentCommandNode	Lcom/mojang/brigadier/tree/ArgumentCommandNode<TS;*>;
/*     */     //   132	216	3	collection	Ljava/util/Collection<Lcom/mojang/brigadier/tree/CommandNode<TS;>;>;
/*     */     //   180	16	6	commandNode	Lcom/mojang/brigadier/tree/CommandNode<TS;>;
/*     */     //   245	16	4	permissionLevelPredicate	Lnet/minecraft/command/PermissionLevelPredicate<*>;
/*     */     //   278	68	4	collection2	Ljava/util/Collection<Ljava/lang/String;>;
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
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> Set<ArgumentType<?>> collectUsedArgumentTypes(CommandNode<T> rootNode) {
/* 117 */     ReferenceOpenHashSet referenceOpenHashSet = new ReferenceOpenHashSet();
/* 118 */     Set<ArgumentType<?>> set2 = new HashSet<>();
/* 119 */     collectUsedArgumentTypes(rootNode, set2, (Set<CommandNode<T>>)referenceOpenHashSet);
/* 120 */     return set2;
/*     */   }
/*     */   
/*     */   private static <T> void collectUsedArgumentTypes(CommandNode<T> node, Set<ArgumentType<?>> usedArgumentTypes, Set<CommandNode<T>> visitedNodes) {
/* 124 */     if (!visitedNodes.add(node))
/* 125 */       return;  if (node instanceof ArgumentCommandNode) { ArgumentCommandNode<T, ?> argumentCommandNode = (ArgumentCommandNode)node;
/* 126 */       usedArgumentTypes.add(argumentCommandNode.getType()); }
/*     */ 
/*     */     
/* 129 */     node.getChildren().forEach(child -> collectUsedArgumentTypes(child, set, set2));
/* 130 */     CommandNode<T> commandNode = node.getRedirect();
/* 131 */     if (commandNode != null)
/* 132 */       collectUsedArgumentTypes(commandNode, usedArgumentTypes, visitedNodes); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ArgumentHelper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */