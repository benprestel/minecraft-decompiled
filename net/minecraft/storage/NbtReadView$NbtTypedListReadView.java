/*     */ package net.minecraft.storage;
/*     */ 
/*     */ import com.google.common.collect.AbstractIterator;
/*     */ import com.google.common.collect.Streams;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import java.util.Iterator;
/*     */ import java.util.ListIterator;
/*     */ import java.util.Objects;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import net.minecraft.util.ErrorReporter;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class NbtTypedListReadView<T>
/*     */   implements ReadView.TypedListReadView<T>
/*     */ {
/*     */   private final ErrorReporter reporter;
/*     */   private final String name;
/*     */   final ReadContext context;
/*     */   final Codec<T> typeCodec;
/*     */   private final NbtList list;
/*     */   
/*     */   NbtTypedListReadView(ErrorReporter reporter, String name, ReadContext context, Codec<T> typeCodec, NbtList list) {
/* 400 */     this.reporter = reporter;
/* 401 */     this.name = name;
/* 402 */     this.context = context;
/* 403 */     this.typeCodec = typeCodec;
/* 404 */     this.list = list;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 409 */     return this.list.isEmpty();
/*     */   }
/*     */   
/*     */   void reportDecodeAtIndexError(int index, NbtElement element, DataResult.Error<?> error) {
/* 413 */     this.reporter.report(new NbtReadView.DecodeAtIndexError(this.name, index, element, error));
/*     */   }
/*     */ 
/*     */   
/*     */   public Stream<T> stream() {
/* 418 */     return Streams.mapWithIndex(this.list.stream(), (element, index) -> {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           // Byte code:
/*     */           //   0: aload_0
/*     */           //   1: getfield typeCodec : Lcom/mojang/serialization/Codec;
/*     */           //   4: aload_0
/*     */           //   5: getfield context : Lnet/minecraft/storage/ReadContext;
/*     */           //   8: invokevirtual getOps : ()Lcom/mojang/serialization/DynamicOps;
/*     */           //   11: aload_1
/*     */           //   12: invokeinterface parse : (Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;
/*     */           //   17: dup
/*     */           //   18: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */           //   21: pop
/*     */           //   22: astore #4
/*     */           //   24: iconst_0
/*     */           //   25: istore #5
/*     */           //   27: aload #4
/*     */           //   29: iload #5
/*     */           //   31: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */           //   36: lookupswitch default -> 64, 0 -> 74, 1 -> 92
/*     */           //   64: new java/lang/MatchException
/*     */           //   67: dup
/*     */           //   68: aconst_null
/*     */           //   69: aconst_null
/*     */           //   70: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */           //   73: athrow
/*     */           //   74: aload #4
/*     */           //   76: checkcast com/mojang/serialization/DataResult$Success
/*     */           //   79: astore #6
/*     */           //   81: aload #6
/*     */           //   83: invokevirtual value : ()Ljava/lang/Object;
/*     */           //   86: checkcast java/lang/Object
/*     */           //   89: goto -> 120
/*     */           //   92: aload #4
/*     */           //   94: checkcast com/mojang/serialization/DataResult$Error
/*     */           //   97: astore #7
/*     */           //   99: aload_0
/*     */           //   100: lload_2
/*     */           //   101: l2i
/*     */           //   102: aload_1
/*     */           //   103: aload #7
/*     */           //   105: invokevirtual reportDecodeAtIndexError : (ILnet/minecraft/nbt/NbtElement;Lcom/mojang/serialization/DataResult$Error;)V
/*     */           //   108: aload #7
/*     */           //   110: invokevirtual partialValue : ()Ljava/util/Optional;
/*     */           //   113: aconst_null
/*     */           //   114: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */           //   117: checkcast java/lang/Object
/*     */           //   120: areturn
/*     */           // Line number table:
/*     */           //   Java source line number -> byte code offset
/*     */           //   #419	-> 0
/*     */           //   #420	-> 74
/*     */           //   #419	-> 92
/*     */           //   #422	-> 99
/*     */           //   #423	-> 108
/*     */           //   #419	-> 120
/*     */           // Local variable table:
/*     */           //   start	length	slot	name	descriptor
/*     */           //   0	121	0	this	Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView;
/*     */           //   0	121	1	element	Lnet/minecraft/nbt/NbtElement;
/*     */           //   0	121	2	index	J
/*     */           //   24	96	4	dataResult	Lcom/mojang/serialization/DataResult;
/*     */           //   27	93	5	i	I
/*     */           //   81	11	6	success	Lcom/mojang/serialization/DataResult$Success;
/*     */           //   99	21	7	error	Lcom/mojang/serialization/DataResult$Error;
/*     */           // Local variable type table:
/*     */           //   start	length	slot	name	signature
/*     */           //   0	121	0	this	Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView<TT;>;
/*     */           //   81	11	6	success	Lcom/mojang/serialization/DataResult$Success<TT;>;
/*     */           //   99	21	7	error	Lcom/mojang/serialization/DataResult$Error<TT;>;
/* 427 */         }).filter(Objects::nonNull);
/*     */   }
/*     */   
/*     */   public Iterator<T> iterator() {
/* 431 */     ListIterator<NbtElement> listIterator = this.list.listIterator();
/* 432 */     return (Iterator<T>)new AbstractIterator<T>(this, listIterator) {
/*     */         @Nullable
/*     */         protected T computeNext() {
/*     */           // Byte code:
/*     */           //   0: aload_0
/*     */           //   1: getfield field_60400 : Ljava/util/ListIterator;
/*     */           //   4: invokeinterface hasNext : ()Z
/*     */           //   9: ifeq -> 162
/*     */           //   12: aload_0
/*     */           //   13: getfield field_60400 : Ljava/util/ListIterator;
/*     */           //   16: invokeinterface nextIndex : ()I
/*     */           //   21: istore_1
/*     */           //   22: aload_0
/*     */           //   23: getfield field_60400 : Ljava/util/ListIterator;
/*     */           //   26: invokeinterface next : ()Ljava/lang/Object;
/*     */           //   31: checkcast net/minecraft/nbt/NbtElement
/*     */           //   34: astore_2
/*     */           //   35: aload_0
/*     */           //   36: getfield field_60401 : Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView;
/*     */           //   39: getfield typeCodec : Lcom/mojang/serialization/Codec;
/*     */           //   42: aload_0
/*     */           //   43: getfield field_60401 : Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView;
/*     */           //   46: getfield context : Lnet/minecraft/storage/ReadContext;
/*     */           //   49: invokevirtual getOps : ()Lcom/mojang/serialization/DynamicOps;
/*     */           //   52: aload_2
/*     */           //   53: invokeinterface parse : (Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;
/*     */           //   58: dup
/*     */           //   59: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */           //   62: pop
/*     */           //   63: astore_3
/*     */           //   64: iconst_0
/*     */           //   65: istore #4
/*     */           //   67: aload_3
/*     */           //   68: iload #4
/*     */           //   70: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */           //   75: lookupswitch default -> 100, 0 -> 110, 1 -> 122
/*     */           //   100: new java/lang/MatchException
/*     */           //   103: dup
/*     */           //   104: aconst_null
/*     */           //   105: aconst_null
/*     */           //   106: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */           //   109: athrow
/*     */           //   110: aload_3
/*     */           //   111: checkcast com/mojang/serialization/DataResult$Success
/*     */           //   114: astore #5
/*     */           //   116: aload #5
/*     */           //   118: invokevirtual value : ()Ljava/lang/Object;
/*     */           //   121: areturn
/*     */           //   122: aload_3
/*     */           //   123: checkcast com/mojang/serialization/DataResult$Error
/*     */           //   126: astore #6
/*     */           //   128: aload_0
/*     */           //   129: getfield field_60401 : Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView;
/*     */           //   132: iload_1
/*     */           //   133: aload_2
/*     */           //   134: aload #6
/*     */           //   136: invokevirtual reportDecodeAtIndexError : (ILnet/minecraft/nbt/NbtElement;Lcom/mojang/serialization/DataResult$Error;)V
/*     */           //   139: aload #6
/*     */           //   141: invokevirtual partialValue : ()Ljava/util/Optional;
/*     */           //   144: invokevirtual isPresent : ()Z
/*     */           //   147: ifeq -> 159
/*     */           //   150: aload #6
/*     */           //   152: invokevirtual partialValue : ()Ljava/util/Optional;
/*     */           //   155: invokevirtual get : ()Ljava/lang/Object;
/*     */           //   158: areturn
/*     */           //   159: goto -> 0
/*     */           //   162: aload_0
/*     */           //   163: invokevirtual endOfData : ()Ljava/lang/Object;
/*     */           //   166: areturn
/*     */           // Line number table:
/*     */           //   Java source line number -> byte code offset
/*     */           //   #436	-> 0
/*     */           //   #437	-> 12
/*     */           //   #438	-> 22
/*     */           //   #439	-> 35
/*     */           //   #440	-> 110
/*     */           //   #441	-> 116
/*     */           //   #442	-> 122
/*     */           //   #443	-> 128
/*     */           //   #444	-> 139
/*     */           //   #448	-> 150
/*     */           //   #454	-> 162
/*     */           // Local variable table:
/*     */           //   start	length	slot	name	descriptor
/*     */           //   0	167	0	this	Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView$1;
/*     */           //   22	137	1	i	I
/*     */           //   35	124	2	nbtElement	Lnet/minecraft/nbt/NbtElement;
/*     */           //   116	6	5	success	Lcom/mojang/serialization/DataResult$Success;
/*     */           //   128	31	6	error	Lcom/mojang/serialization/DataResult$Error;
/*     */           // Local variable type table:
/*     */           //   start	length	slot	name	signature
/*     */           //   0	167	0	this	Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView$1;
/*     */           //   116	6	5	success	Lcom/mojang/serialization/DataResult$Success<TT;>;
/*     */           //   128	31	6	error	Lcom/mojang/serialization/DataResult$Error<TT;>;
/*     */         }
/*     */       };
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\storage\NbtReadView$NbtTypedListReadView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */