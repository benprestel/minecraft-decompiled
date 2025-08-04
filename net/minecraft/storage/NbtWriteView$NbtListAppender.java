/*     */ package net.minecraft.storage;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class NbtListAppender<T>
/*     */   implements WriteView.ListAppender<T>
/*     */ {
/*     */   private final ErrorReporter reporter;
/*     */   private final String key;
/*     */   private final DynamicOps<NbtElement> ops;
/*     */   private final Codec<T> codec;
/*     */   private final NbtList list;
/*     */   
/*     */   NbtListAppender(ErrorReporter reporter, String key, DynamicOps<NbtElement> ops, Codec<T> codec, NbtList list) {
/* 185 */     this.reporter = reporter;
/* 186 */     this.key = key;
/* 187 */     this.ops = ops;
/* 188 */     this.codec = codec;
/* 189 */     this.list = list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void add(T value) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: getfield codec : Lcom/mojang/serialization/Codec;
/*     */     //   4: aload_0
/*     */     //   5: getfield ops : Lcom/mojang/serialization/DynamicOps;
/*     */     //   8: aload_1
/*     */     //   9: invokeinterface encodeStart : (Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;
/*     */     //   14: dup
/*     */     //   15: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   18: pop
/*     */     //   19: astore_2
/*     */     //   20: iconst_0
/*     */     //   21: istore_3
/*     */     //   22: aload_2
/*     */     //   23: iload_3
/*     */     //   24: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */     //   29: lookupswitch default -> 56, 0 -> 66, 1 -> 91
/*     */     //   56: new java/lang/MatchException
/*     */     //   59: dup
/*     */     //   60: aconst_null
/*     */     //   61: aconst_null
/*     */     //   62: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */     //   65: athrow
/*     */     //   66: aload_2
/*     */     //   67: checkcast com/mojang/serialization/DataResult$Success
/*     */     //   70: astore #4
/*     */     //   72: aload_0
/*     */     //   73: getfield list : Lnet/minecraft/nbt/NbtList;
/*     */     //   76: aload #4
/*     */     //   78: invokevirtual value : ()Ljava/lang/Object;
/*     */     //   81: checkcast net/minecraft/nbt/NbtElement
/*     */     //   84: invokevirtual add : (Ljava/lang/Object;)Z
/*     */     //   87: pop
/*     */     //   88: goto -> 142
/*     */     //   91: aload_2
/*     */     //   92: checkcast com/mojang/serialization/DataResult$Error
/*     */     //   95: astore #5
/*     */     //   97: aload_0
/*     */     //   98: getfield reporter : Lnet/minecraft/util/ErrorReporter;
/*     */     //   101: new net/minecraft/storage/NbtWriteView$AppendToListError
/*     */     //   104: dup
/*     */     //   105: aload_0
/*     */     //   106: getfield key : Ljava/lang/String;
/*     */     //   109: aload_1
/*     */     //   110: aload #5
/*     */     //   112: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Object;Lcom/mojang/serialization/DataResult$Error;)V
/*     */     //   115: invokeinterface report : (Lnet/minecraft/util/ErrorReporter$Error;)V
/*     */     //   120: aload #5
/*     */     //   122: invokevirtual partialValue : ()Ljava/util/Optional;
/*     */     //   125: aload_0
/*     */     //   126: getfield list : Lnet/minecraft/nbt/NbtList;
/*     */     //   129: dup
/*     */     //   130: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   133: pop
/*     */     //   134: <illegal opcode> accept : (Lnet/minecraft/nbt/NbtList;)Ljava/util/function/Consumer;
/*     */     //   139: invokevirtual ifPresent : (Ljava/util/function/Consumer;)V
/*     */     //   142: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #194	-> 0
/*     */     //   #195	-> 66
/*     */     //   #198	-> 91
/*     */     //   #199	-> 97
/*     */     //   #200	-> 120
/*     */     //   #205	-> 142
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	143	0	this	Lnet/minecraft/storage/NbtWriteView$NbtListAppender;
/*     */     //   0	143	1	value	Ljava/lang/Object;
/*     */     //   72	19	4	success	Lcom/mojang/serialization/DataResult$Success;
/*     */     //   97	45	5	error	Lcom/mojang/serialization/DataResult$Error;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	143	0	this	Lnet/minecraft/storage/NbtWriteView$NbtListAppender<TT;>;
/*     */     //   0	143	1	value	TT;
/*     */     //   72	19	4	success	Lcom/mojang/serialization/DataResult$Success<Lnet/minecraft/nbt/NbtElement;>;
/*     */     //   97	45	5	error	Lcom/mojang/serialization/DataResult$Error<Lnet/minecraft/nbt/NbtElement;>;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 209 */     return this.list.isEmpty();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\storage\NbtWriteView$NbtListAppender.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */