package net.minecraft.storage;

import com.google.common.collect.AbstractIterator;
import java.util.ListIterator;
import org.jetbrains.annotations.Nullable;

class null extends AbstractIterator<T> {
  null(NbtReadView.NbtTypedListReadView nbtTypedListReadView, ListIterator listIterator) {}
  
  @Nullable
  protected T computeNext() {
    // Byte code:
    //   0: aload_0
    //   1: getfield field_60400 : Ljava/util/ListIterator;
    //   4: invokeinterface hasNext : ()Z
    //   9: ifeq -> 162
    //   12: aload_0
    //   13: getfield field_60400 : Ljava/util/ListIterator;
    //   16: invokeinterface nextIndex : ()I
    //   21: istore_1
    //   22: aload_0
    //   23: getfield field_60400 : Ljava/util/ListIterator;
    //   26: invokeinterface next : ()Ljava/lang/Object;
    //   31: checkcast net/minecraft/nbt/NbtElement
    //   34: astore_2
    //   35: aload_0
    //   36: getfield field_60401 : Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView;
    //   39: getfield typeCodec : Lcom/mojang/serialization/Codec;
    //   42: aload_0
    //   43: getfield field_60401 : Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView;
    //   46: getfield context : Lnet/minecraft/storage/ReadContext;
    //   49: invokevirtual getOps : ()Lcom/mojang/serialization/DynamicOps;
    //   52: aload_2
    //   53: invokeinterface parse : (Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;
    //   58: dup
    //   59: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   62: pop
    //   63: astore_3
    //   64: iconst_0
    //   65: istore #4
    //   67: aload_3
    //   68: iload #4
    //   70: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
    //   75: lookupswitch default -> 100, 0 -> 110, 1 -> 122
    //   100: new java/lang/MatchException
    //   103: dup
    //   104: aconst_null
    //   105: aconst_null
    //   106: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
    //   109: athrow
    //   110: aload_3
    //   111: checkcast com/mojang/serialization/DataResult$Success
    //   114: astore #5
    //   116: aload #5
    //   118: invokevirtual value : ()Ljava/lang/Object;
    //   121: areturn
    //   122: aload_3
    //   123: checkcast com/mojang/serialization/DataResult$Error
    //   126: astore #6
    //   128: aload_0
    //   129: getfield field_60401 : Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView;
    //   132: iload_1
    //   133: aload_2
    //   134: aload #6
    //   136: invokevirtual reportDecodeAtIndexError : (ILnet/minecraft/nbt/NbtElement;Lcom/mojang/serialization/DataResult$Error;)V
    //   139: aload #6
    //   141: invokevirtual partialValue : ()Ljava/util/Optional;
    //   144: invokevirtual isPresent : ()Z
    //   147: ifeq -> 159
    //   150: aload #6
    //   152: invokevirtual partialValue : ()Ljava/util/Optional;
    //   155: invokevirtual get : ()Ljava/lang/Object;
    //   158: areturn
    //   159: goto -> 0
    //   162: aload_0
    //   163: invokevirtual endOfData : ()Ljava/lang/Object;
    //   166: areturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #436	-> 0
    //   #437	-> 12
    //   #438	-> 22
    //   #439	-> 35
    //   #440	-> 110
    //   #441	-> 116
    //   #442	-> 122
    //   #443	-> 128
    //   #444	-> 139
    //   #448	-> 150
    //   #454	-> 162
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	167	0	this	Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView$1;
    //   22	137	1	i	I
    //   35	124	2	nbtElement	Lnet/minecraft/nbt/NbtElement;
    //   116	6	5	success	Lcom/mojang/serialization/DataResult$Success;
    //   128	31	6	error	Lcom/mojang/serialization/DataResult$Error;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	167	0	this	Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView$1;
    //   116	6	5	success	Lcom/mojang/serialization/DataResult$Success<TT;>;
    //   128	31	6	error	Lcom/mojang/serialization/DataResult$Error<TT;>;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\storage\NbtReadView$NbtTypedListReadView$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */