/*     */ package net.minecraft.network.packet.s2c.play;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.builder.ArgumentBuilder;
/*     */ import com.mojang.brigadier.tree.ArgumentCommandNode;
/*     */ import com.mojang.brigadier.tree.CommandNode;
/*     */ import com.mojang.brigadier.tree.RootCommandNode;
/*     */ import it.unimi.dsi.fastutil.ints.IntCollection;
/*     */ import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.ints.IntSet;
/*     */ import it.unimi.dsi.fastutil.ints.IntSets;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMaps;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.ArrayDeque;
/*     */ import java.util.List;
/*     */ import java.util.Queue;
/*     */ import java.util.function.BiPredicate;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.argument.serialize.ArgumentSerializer;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketDecoder;
/*     */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.PacketType;
/*     */ import net.minecraft.network.packet.PlayPackets;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class CommandTreeS2CPacket implements Packet<ClientPlayPacketListener> {
/*     */   public static final PacketCodec<PacketByteBuf, CommandTreeS2CPacket> CODEC = Packet.createCodec(CommandTreeS2CPacket::write, CommandTreeS2CPacket::new);
/*     */   private static final byte NODE_TYPE_MASK = 3;
/*     */   private static final byte EXECUTABLE = 4;
/*     */   private static final byte HAS_REDIRECT = 8;
/*     */   private static final byte HAS_SUGGESTION_PROVIDER = 16;
/*     */   private static final byte REQUIRES_LEVEL = 32;
/*     */   private static final byte NODE_TYPE_ROOT = 0;
/*     */   private static final byte NODE_TYPE_LITERAL = 1;
/*     */   private static final byte NODE_TYPE_ARGUMENT = 2;
/*     */   private final int rootSize;
/*     */   private final List<CommandNodeData> nodes;
/*     */   
/*     */   public <S> CommandTreeS2CPacket(RootCommandNode<S> rootIndex, CommandNodeInspector<S> inspector) {
/*  48 */     Object2IntMap<CommandNode<S>> object2IntMap = traverse(rootIndex);
/*  49 */     this.nodes = collectNodes(object2IntMap, inspector);
/*  50 */     this.rootSize = object2IntMap.getInt(rootIndex);
/*     */   }
/*     */   
/*     */   private CommandTreeS2CPacket(PacketByteBuf buf) {
/*  54 */     this.nodes = buf.readList(CommandTreeS2CPacket::readCommandNode);
/*  55 */     this.rootSize = buf.readVarInt();
/*  56 */     validate(this.nodes);
/*     */   }
/*     */   
/*     */   private void write(PacketByteBuf buf) {
/*  60 */     buf.writeCollection(this.nodes, (buf2, node) -> node.write(buf2));
/*  61 */     buf.writeVarInt(this.rootSize);
/*     */   }
/*     */   
/*     */   private static void validate(List<CommandNodeData> nodeDatas, BiPredicate<CommandNodeData, IntSet> validator) {
/*  65 */     IntOpenHashSet intOpenHashSet = new IntOpenHashSet((IntCollection)IntSets.fromTo(0, nodeDatas.size()));
/*     */     
/*  67 */     while (!intOpenHashSet.isEmpty()) {
/*  68 */       boolean bl = intOpenHashSet.removeIf(i -> index.test(list.get(i), intSet));
/*  69 */       if (!bl) {
/*  70 */         throw new IllegalStateException("Server sent an impossible command tree");
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void validate(List<CommandNodeData> nodeDatas) {
/*  76 */     validate(nodeDatas, CommandNodeData::validateRedirectNodeIndex);
/*  77 */     validate(nodeDatas, CommandNodeData::validateChildNodeIndices);
/*     */   }
/*     */   
/*     */   private static <S> Object2IntMap<CommandNode<S>> traverse(RootCommandNode<S> commandTree) {
/*  81 */     Object2IntOpenHashMap object2IntOpenHashMap = new Object2IntOpenHashMap();
/*  82 */     Queue<CommandNode<S>> queue = new ArrayDeque<>();
/*  83 */     queue.add(commandTree);
/*     */     
/*     */     CommandNode<S> commandNode;
/*  86 */     while ((commandNode = queue.poll()) != null) {
/*  87 */       if (object2IntOpenHashMap.containsKey(commandNode))
/*  88 */         continue;  int i = object2IntOpenHashMap.size();
/*  89 */       object2IntOpenHashMap.put(commandNode, i);
/*  90 */       queue.addAll(commandNode.getChildren());
/*  91 */       if (commandNode.getRedirect() != null) {
/*  92 */         queue.add(commandNode.getRedirect());
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  97 */     return (Object2IntMap<CommandNode<S>>)object2IntOpenHashMap;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <S> List<CommandNodeData> collectNodes(Object2IntMap<CommandNode<S>> nodeOrdinals, CommandNodeInspector<S> inspector) {
/* 103 */     ObjectArrayList<CommandNodeData> objectArrayList = new ObjectArrayList(nodeOrdinals.size());
/* 104 */     objectArrayList.size(nodeOrdinals.size());
/*     */     
/* 106 */     for (ObjectIterator<Object2IntMap.Entry<CommandNode<S>>> objectIterator = Object2IntMaps.fastIterable(nodeOrdinals).iterator(); objectIterator.hasNext(); ) { Object2IntMap.Entry<CommandNode<S>> entry = objectIterator.next();
/* 107 */       objectArrayList.set(entry.getIntValue(), createNodeData((CommandNode<S>)entry.getKey(), inspector, nodeOrdinals)); }
/*     */ 
/*     */     
/* 110 */     return (List<CommandNodeData>)objectArrayList;
/*     */   }
/*     */   
/*     */   private static CommandNodeData readCommandNode(PacketByteBuf buf) {
/* 114 */     byte b = buf.readByte();
/* 115 */     int[] is = buf.readIntArray();
/* 116 */     int i = ((b & 0x8) != 0) ? buf.readVarInt() : 0;
/* 117 */     SuggestableNode suggestableNode = readArgumentBuilder(buf, b);
/* 118 */     return new CommandNodeData(suggestableNode, b, i, is);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static SuggestableNode readArgumentBuilder(PacketByteBuf buf, byte flags) {
/* 123 */     int i = flags & 0x3;
/* 124 */     if (i == 2) {
/* 125 */       String string = buf.readString();
/* 126 */       int j = buf.readVarInt();
/* 127 */       ArgumentSerializer<?, ?> argumentSerializer = (ArgumentSerializer<?, ?>)Registries.COMMAND_ARGUMENT_TYPE.get(j);
/* 128 */       if (argumentSerializer == null) {
/* 129 */         return null;
/*     */       }
/* 131 */       ArgumentSerializer.ArgumentTypeProperties<?> argumentTypeProperties = argumentSerializer.fromPacket(buf);
/* 132 */       Identifier identifier = ((flags & 0x10) != 0) ? buf.readIdentifier() : null;
/* 133 */       return new ArgumentNode(string, argumentTypeProperties, identifier);
/*     */     } 
/* 135 */     if (i == 1) {
/* 136 */       String string = buf.readString();
/* 137 */       return new LiteralNode(string);
/*     */     } 
/* 139 */     return null;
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
/*     */   private static <S> CommandNodeData createNodeData(CommandNode<S> node, CommandNodeInspector<S> inspector, Object2IntMap<CommandNode<S>> nodeOrdinals) {
/*     */     // Byte code:
/*     */     //   0: iconst_0
/*     */     //   1: istore_3
/*     */     //   2: aload_0
/*     */     //   3: invokevirtual getRedirect : ()Lcom/mojang/brigadier/tree/CommandNode;
/*     */     //   6: ifnull -> 29
/*     */     //   9: iload_3
/*     */     //   10: bipush #8
/*     */     //   12: ior
/*     */     //   13: istore_3
/*     */     //   14: aload_2
/*     */     //   15: aload_0
/*     */     //   16: invokevirtual getRedirect : ()Lcom/mojang/brigadier/tree/CommandNode;
/*     */     //   19: invokeinterface getInt : (Ljava/lang/Object;)I
/*     */     //   24: istore #4
/*     */     //   26: goto -> 32
/*     */     //   29: iconst_0
/*     */     //   30: istore #4
/*     */     //   32: aload_1
/*     */     //   33: aload_0
/*     */     //   34: invokeinterface isExecutable : (Lcom/mojang/brigadier/tree/CommandNode;)Z
/*     */     //   39: ifeq -> 46
/*     */     //   42: iload_3
/*     */     //   43: iconst_4
/*     */     //   44: ior
/*     */     //   45: istore_3
/*     */     //   46: aload_1
/*     */     //   47: aload_0
/*     */     //   48: invokeinterface hasRequiredLevel : (Lcom/mojang/brigadier/tree/CommandNode;)Z
/*     */     //   53: ifeq -> 61
/*     */     //   56: iload_3
/*     */     //   57: bipush #32
/*     */     //   59: ior
/*     */     //   60: istore_3
/*     */     //   61: aload_0
/*     */     //   62: dup
/*     */     //   63: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   66: pop
/*     */     //   67: astore #6
/*     */     //   69: iconst_0
/*     */     //   70: istore #7
/*     */     //   72: aload #6
/*     */     //   74: iload #7
/*     */     //   76: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */     //   81: tableswitch default -> 211, 0 -> 108, 1 -> 125, 2 -> 183
/*     */     //   108: aload #6
/*     */     //   110: checkcast com/mojang/brigadier/tree/RootCommandNode
/*     */     //   113: astore #8
/*     */     //   115: iload_3
/*     */     //   116: iconst_0
/*     */     //   117: ior
/*     */     //   118: istore_3
/*     */     //   119: aconst_null
/*     */     //   120: astore #5
/*     */     //   122: goto -> 228
/*     */     //   125: aload #6
/*     */     //   127: checkcast com/mojang/brigadier/tree/ArgumentCommandNode
/*     */     //   130: astore #9
/*     */     //   132: aload_1
/*     */     //   133: aload #9
/*     */     //   135: invokeinterface getSuggestionProviderId : (Lcom/mojang/brigadier/tree/ArgumentCommandNode;)Lnet/minecraft/util/Identifier;
/*     */     //   140: astore #10
/*     */     //   142: new net/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$ArgumentNode
/*     */     //   145: dup
/*     */     //   146: aload #9
/*     */     //   148: invokevirtual getName : ()Ljava/lang/String;
/*     */     //   151: aload #9
/*     */     //   153: invokevirtual getType : ()Lcom/mojang/brigadier/arguments/ArgumentType;
/*     */     //   156: invokestatic getArgumentTypeProperties : (Lcom/mojang/brigadier/arguments/ArgumentType;)Lnet/minecraft/command/argument/serialize/ArgumentSerializer$ArgumentTypeProperties;
/*     */     //   159: aload #10
/*     */     //   161: invokespecial <init> : (Ljava/lang/String;Lnet/minecraft/command/argument/serialize/ArgumentSerializer$ArgumentTypeProperties;Lnet/minecraft/util/Identifier;)V
/*     */     //   164: astore #5
/*     */     //   166: iload_3
/*     */     //   167: iconst_2
/*     */     //   168: ior
/*     */     //   169: istore_3
/*     */     //   170: aload #10
/*     */     //   172: ifnull -> 180
/*     */     //   175: iload_3
/*     */     //   176: bipush #16
/*     */     //   178: ior
/*     */     //   179: istore_3
/*     */     //   180: goto -> 228
/*     */     //   183: aload #6
/*     */     //   185: checkcast com/mojang/brigadier/tree/LiteralCommandNode
/*     */     //   188: astore #10
/*     */     //   190: new net/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$LiteralNode
/*     */     //   193: dup
/*     */     //   194: aload #10
/*     */     //   196: invokevirtual getLiteral : ()Ljava/lang/String;
/*     */     //   199: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   202: astore #5
/*     */     //   204: iload_3
/*     */     //   205: iconst_1
/*     */     //   206: ior
/*     */     //   207: istore_3
/*     */     //   208: goto -> 228
/*     */     //   211: new java/lang/UnsupportedOperationException
/*     */     //   214: dup
/*     */     //   215: aload_0
/*     */     //   216: invokestatic valueOf : (Ljava/lang/Object;)Ljava/lang/String;
/*     */     //   219: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   224: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   227: athrow
/*     */     //   228: aload_0
/*     */     //   229: invokevirtual getChildren : ()Ljava/util/Collection;
/*     */     //   232: invokeinterface stream : ()Ljava/util/stream/Stream;
/*     */     //   237: aload_2
/*     */     //   238: dup
/*     */     //   239: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   242: pop
/*     */     //   243: <illegal opcode> applyAsInt : (Lit/unimi/dsi/fastutil/objects/Object2IntMap;)Ljava/util/function/ToIntFunction;
/*     */     //   248: invokeinterface mapToInt : (Ljava/util/function/ToIntFunction;)Ljava/util/stream/IntStream;
/*     */     //   253: invokeinterface toArray : ()[I
/*     */     //   258: astore #6
/*     */     //   260: new net/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$CommandNodeData
/*     */     //   263: dup
/*     */     //   264: aload #5
/*     */     //   266: iload_3
/*     */     //   267: iload #4
/*     */     //   269: aload #6
/*     */     //   271: invokespecial <init> : (Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$SuggestableNode;II[I)V
/*     */     //   274: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #146	-> 0
/*     */     //   #148	-> 2
/*     */     //   #149	-> 9
/*     */     //   #150	-> 14
/*     */     //   #152	-> 29
/*     */     //   #155	-> 32
/*     */     //   #156	-> 42
/*     */     //   #159	-> 46
/*     */     //   #160	-> 56
/*     */     //   #164	-> 61
/*     */     //   #165	-> 108
/*     */     //   #166	-> 115
/*     */     //   #167	-> 119
/*     */     //   #168	-> 122
/*     */     //   #169	-> 125
/*     */     //   #170	-> 132
/*     */     //   #172	-> 142
/*     */     //   #174	-> 166
/*     */     //   #175	-> 170
/*     */     //   #176	-> 175
/*     */     //   #179	-> 183
/*     */     //   #180	-> 190
/*     */     //   #181	-> 204
/*     */     //   #182	-> 208
/*     */     //   #184	-> 211
/*     */     //   #187	-> 228
/*     */     //   #188	-> 260
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	275	0	node	Lcom/mojang/brigadier/tree/CommandNode;
/*     */     //   0	275	1	inspector	Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$CommandNodeInspector;
/*     */     //   0	275	2	nodeOrdinals	Lit/unimi/dsi/fastutil/objects/Object2IntMap;
/*     */     //   2	273	3	i	I
/*     */     //   26	3	4	j	I
/*     */     //   32	243	4	j	I
/*     */     //   115	10	8	rootCommandNode	Lcom/mojang/brigadier/tree/RootCommandNode;
/*     */     //   122	3	5	suggestableNode	Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$SuggestableNode;
/*     */     //   132	51	9	argumentCommandNode	Lcom/mojang/brigadier/tree/ArgumentCommandNode;
/*     */     //   142	38	10	identifier	Lnet/minecraft/util/Identifier;
/*     */     //   166	17	5	suggestableNode	Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$SuggestableNode;
/*     */     //   190	21	10	literalCommandNode	Lcom/mojang/brigadier/tree/LiteralCommandNode;
/*     */     //   204	7	5	suggestableNode	Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$SuggestableNode;
/*     */     //   228	47	5	suggestableNode	Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$SuggestableNode;
/*     */     //   260	15	6	is	[I
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	275	0	node	Lcom/mojang/brigadier/tree/CommandNode<TS;>;
/*     */     //   0	275	1	inspector	Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$CommandNodeInspector<TS;>;
/*     */     //   0	275	2	nodeOrdinals	Lit/unimi/dsi/fastutil/objects/Object2IntMap<Lcom/mojang/brigadier/tree/CommandNode<TS;>;>;
/*     */     //   115	10	8	rootCommandNode	Lcom/mojang/brigadier/tree/RootCommandNode<TS;>;
/*     */     //   132	51	9	argumentCommandNode	Lcom/mojang/brigadier/tree/ArgumentCommandNode<TS;*>;
/*     */     //   190	21	10	literalCommandNode	Lcom/mojang/brigadier/tree/LiteralCommandNode<TS;>;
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
/*     */   public PacketType<CommandTreeS2CPacket> getPacketType() {
/* 193 */     return PlayPackets.COMMANDS;
/*     */   }
/*     */   
/*     */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 197 */     clientPlayPacketListener.onCommandTree(this);
/*     */   }
/*     */   
/*     */   public <S> RootCommandNode<S> getCommandTree(CommandRegistryAccess commandRegistryAccess, NodeFactory<S> nodeFactory) {
/* 201 */     return (RootCommandNode<S>)(new CommandTree(commandRegistryAccess, nodeFactory, this.nodes)).getNode(this.rootSize);
/*     */   } private static final class ArgumentNode extends Record implements SuggestableNode { private final String name; private final ArgumentSerializer.ArgumentTypeProperties<?> properties; @Nullable
/*     */     private final Identifier id; ArgumentNode(String string, ArgumentSerializer.ArgumentTypeProperties<?> argumentTypeProperties, @Nullable Identifier identifier) {
/*     */       this.name = string;
/*     */       this.properties = argumentTypeProperties;
/*     */       this.id = identifier;
/*     */     } public <S> ArgumentBuilder<S, ?> createArgumentBuilder(CommandRegistryAccess commandRegistryAccess, CommandTreeS2CPacket.NodeFactory<S> nodeFactory) {
/* 208 */       ArgumentType<?> argumentType = this.properties.createType(commandRegistryAccess);
/* 209 */       return nodeFactory.argument(this.name, argumentType, this.id);
/*     */     }
/*     */ 
/*     */     
/*     */     public void write(PacketByteBuf buf) {
/* 214 */       buf.writeString(this.name);
/* 215 */       write(buf, this.properties);
/* 216 */       if (this.id != null) {
/* 217 */         buf.writeIdentifier(this.id);
/*     */       }
/*     */     }
/*     */     
/*     */     private static <A extends ArgumentType<?>> void write(PacketByteBuf buf, ArgumentSerializer.ArgumentTypeProperties<A> properties) {
/* 222 */       write(buf, properties.getSerializer(), properties);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private static <A extends ArgumentType<?>, T extends ArgumentSerializer.ArgumentTypeProperties<A>> void write(PacketByteBuf buf, ArgumentSerializer<A, T> serializer, ArgumentSerializer.ArgumentTypeProperties<A> properties) {
/* 228 */       buf.writeVarInt(Registries.COMMAND_ARGUMENT_TYPE.getRawId(serializer));
/* 229 */       serializer.writePacket(properties, buf);
/*     */     }
/*     */     public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$ArgumentNode;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$ArgumentNode; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$ArgumentNode;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$ArgumentNode; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$ArgumentNode;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$ArgumentNode;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public String name() { return this.name; } public ArgumentSerializer.ArgumentTypeProperties<?> properties() { return this.properties; } @Nullable public Identifier id() { return this.id; } }
/*     */    private static final class CommandNodeData extends Record
/*     */   {
/*     */     @Nullable
/* 236 */     final CommandTreeS2CPacket.SuggestableNode suggestableNode; final int flags; public void write(PacketByteBuf buf) { buf.writeByte(this.flags);
/* 237 */       buf.writeIntArray(this.childNodeIndices);
/* 238 */       if ((this.flags & 0x8) != 0) {
/* 239 */         buf.writeVarInt(this.redirectNodeIndex);
/*     */       }
/*     */       
/* 242 */       if (this.suggestableNode != null)
/* 243 */         this.suggestableNode.write(buf);  }
/*     */     final int redirectNodeIndex; final int[] childNodeIndices; CommandNodeData(@Nullable CommandTreeS2CPacket.SuggestableNode suggestableNode, int flags, int redirectNodeIndex, int[] childNodeIndices) { this.suggestableNode = suggestableNode;
/*     */       this.flags = flags;
/*     */       this.redirectNodeIndex = redirectNodeIndex;
/*     */       this.childNodeIndices = childNodeIndices; } public boolean validateRedirectNodeIndex(IntSet indices) {
/* 248 */       return ((this.flags & 0x8) != 0) ? (!indices.contains(this.redirectNodeIndex)) : true;
/*     */     }
/*     */     
/*     */     public boolean validateChildNodeIndices(IntSet indices) {
/* 252 */       for (int i : this.childNodeIndices) {
/* 253 */         if (indices.contains(i)) {
/* 254 */           return false;
/*     */         }
/*     */       } 
/*     */       
/* 258 */       return true;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$CommandNodeData;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$CommandNodeData;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$CommandNodeData;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$CommandNodeData;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$CommandNodeData;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$CommandNodeData;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } @Nullable
/*     */     public CommandTreeS2CPacket.SuggestableNode suggestableNode() {
/*     */       return this.suggestableNode;
/*     */     }
/*     */     public int flags() {
/*     */       return this.flags;
/*     */     }
/*     */     public int redirectNodeIndex() {
/*     */       return this.redirectNodeIndex;
/*     */     }
/*     */     public int[] childNodeIndices() {
/*     */       return this.childNodeIndices;
/*     */     } }
/*     */   private static class CommandTree<S> { private final CommandRegistryAccess commandRegistryAccess; private final CommandTreeS2CPacket.NodeFactory<S> nodeFactory; private final List<CommandTreeS2CPacket.CommandNodeData> nodeDatas; private final List<CommandNode<S>> nodes;
/*     */     CommandTree(CommandRegistryAccess commandRegistryAccess, CommandTreeS2CPacket.NodeFactory<S> nodeFactory, List<CommandTreeS2CPacket.CommandNodeData> nodeDatas) {
/* 280 */       this.commandRegistryAccess = commandRegistryAccess;
/* 281 */       this.nodeFactory = nodeFactory;
/* 282 */       this.nodeDatas = nodeDatas;
/* 283 */       ObjectArrayList<CommandNode<S>> objectArrayList = new ObjectArrayList();
/* 284 */       objectArrayList.size(nodeDatas.size());
/* 285 */       this.nodes = (List<CommandNode<S>>)objectArrayList;
/*     */     }
/*     */     
/*     */     public CommandNode<S> getNode(int index) {
/* 289 */       CommandNode<S> commandNode2, commandNode = this.nodes.get(index);
/* 290 */       if (commandNode != null) {
/* 291 */         return commandNode;
/*     */       }
/* 293 */       CommandTreeS2CPacket.CommandNodeData commandNodeData = this.nodeDatas.get(index);
/*     */       
/* 295 */       if (commandNodeData.suggestableNode == null) {
/* 296 */         RootCommandNode rootCommandNode = new RootCommandNode();
/*     */       } else {
/* 298 */         ArgumentBuilder<S, ?> argumentBuilder = commandNodeData.suggestableNode.createArgumentBuilder(this.commandRegistryAccess, this.nodeFactory);
/* 299 */         if ((commandNodeData.flags & 0x8) != 0) {
/* 300 */           argumentBuilder.redirect(getNode(commandNodeData.redirectNodeIndex));
/*     */         }
/*     */         
/* 303 */         boolean bl = ((commandNodeData.flags & 0x4) != 0);
/* 304 */         boolean bl2 = ((commandNodeData.flags & 0x20) != 0);
/* 305 */         commandNode2 = this.nodeFactory.modifyNode(argumentBuilder, bl, bl2).build();
/*     */       } 
/*     */       
/* 308 */       this.nodes.set(index, commandNode2);
/*     */       
/* 310 */       for (int i : commandNodeData.childNodeIndices) {
/* 311 */         CommandNode<S> commandNode3 = getNode(i);
/* 312 */         if (!(commandNode3 instanceof RootCommandNode)) {
/* 313 */           commandNode2.addChild(commandNode3);
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 331 */       return commandNode2;
/*     */     } }
/*     */ 
/*     */   
/*     */   private static final class LiteralNode extends Record implements SuggestableNode {
/*     */     private final String literal;
/*     */     
/*     */     LiteralNode(String literal) {
/*     */       this.literal = literal;
/*     */     }
/*     */     
/*     */     public <S> ArgumentBuilder<S, ?> createArgumentBuilder(CommandRegistryAccess commandRegistryAccess, CommandTreeS2CPacket.NodeFactory<S> nodeFactory) {
/*     */       return nodeFactory.literal(this.literal);
/*     */     }
/*     */     
/*     */     public void write(PacketByteBuf buf) {
/*     */       buf.writeString(this.literal);
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$LiteralNode;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$LiteralNode;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$LiteralNode;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$LiteralNode;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$LiteralNode;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/CommandTreeS2CPacket$LiteralNode;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public String literal() {
/*     */       return this.literal;
/*     */     }
/*     */   }
/*     */   
/*     */   public static interface CommandNodeInspector<S> {
/*     */     @Nullable
/*     */     Identifier getSuggestionProviderId(ArgumentCommandNode<S, ?> param1ArgumentCommandNode);
/*     */     
/*     */     boolean isExecutable(CommandNode<S> param1CommandNode);
/*     */     
/*     */     boolean hasRequiredLevel(CommandNode<S> param1CommandNode);
/*     */   }
/*     */   
/*     */   private static interface SuggestableNode {
/*     */     <S> ArgumentBuilder<S, ?> createArgumentBuilder(CommandRegistryAccess param1CommandRegistryAccess, CommandTreeS2CPacket.NodeFactory<S> param1NodeFactory);
/*     */     
/*     */     void write(PacketByteBuf param1PacketByteBuf);
/*     */   }
/*     */   
/*     */   public static interface NodeFactory<S> {
/*     */     ArgumentBuilder<S, ?> literal(String param1String);
/*     */     
/*     */     ArgumentBuilder<S, ?> argument(String param1String, ArgumentType<?> param1ArgumentType, @Nullable Identifier param1Identifier);
/*     */     
/*     */     ArgumentBuilder<S, ?> modifyNode(ArgumentBuilder<S, ?> param1ArgumentBuilder, boolean param1Boolean1, boolean param1Boolean2);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\CommandTreeS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */