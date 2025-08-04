/*     */ package net.minecraft.storage;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import net.minecraft.nbt.NbtOps;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class NbtWriteView
/*     */   implements WriteView {
/*     */   private final ErrorReporter reporter;
/*     */   private final DynamicOps<NbtElement> ops;
/*     */   private final NbtCompound nbt;
/*     */   
/*     */   NbtWriteView(ErrorReporter reporter, DynamicOps<NbtElement> ops, NbtCompound nbt) {
/*  22 */     this.reporter = reporter;
/*  23 */     this.ops = ops;
/*  24 */     this.nbt = nbt;
/*     */   }
/*     */   
/*     */   public static NbtWriteView create(ErrorReporter reporter, RegistryWrapper.WrapperLookup registries) {
/*  28 */     return new NbtWriteView(reporter, (DynamicOps<NbtElement>)registries.getOps((DynamicOps)NbtOps.INSTANCE), new NbtCompound());
/*     */   }
/*     */   
/*     */   public static NbtWriteView create(ErrorReporter reporter) {
/*  32 */     return new NbtWriteView(reporter, (DynamicOps<NbtElement>)NbtOps.INSTANCE, new NbtCompound());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public <T> void put(String key, Codec<T> codec, T value) {
/*     */     // Byte code:
/*     */     //   0: aload_2
/*     */     //   1: aload_0
/*     */     //   2: getfield ops : Lcom/mojang/serialization/DynamicOps;
/*     */     //   5: aload_3
/*     */     //   6: invokeinterface encodeStart : (Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;
/*     */     //   11: dup
/*     */     //   12: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   15: pop
/*     */     //   16: astore #4
/*     */     //   18: iconst_0
/*     */     //   19: istore #5
/*     */     //   21: aload #4
/*     */     //   23: iload #5
/*     */     //   25: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */     //   30: lookupswitch default -> 56, 0 -> 66, 1 -> 93
/*     */     //   56: new java/lang/MatchException
/*     */     //   59: dup
/*     */     //   60: aconst_null
/*     */     //   61: aconst_null
/*     */     //   62: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */     //   65: athrow
/*     */     //   66: aload #4
/*     */     //   68: checkcast com/mojang/serialization/DataResult$Success
/*     */     //   71: astore #6
/*     */     //   73: aload_0
/*     */     //   74: getfield nbt : Lnet/minecraft/nbt/NbtCompound;
/*     */     //   77: aload_1
/*     */     //   78: aload #6
/*     */     //   80: invokevirtual value : ()Ljava/lang/Object;
/*     */     //   83: checkcast net/minecraft/nbt/NbtElement
/*     */     //   86: invokevirtual put : (Ljava/lang/String;Lnet/minecraft/nbt/NbtElement;)Lnet/minecraft/nbt/NbtElement;
/*     */     //   89: pop
/*     */     //   90: goto -> 135
/*     */     //   93: aload #4
/*     */     //   95: checkcast com/mojang/serialization/DataResult$Error
/*     */     //   98: astore #7
/*     */     //   100: aload_0
/*     */     //   101: getfield reporter : Lnet/minecraft/util/ErrorReporter;
/*     */     //   104: new net/minecraft/storage/NbtWriteView$EncodeFieldError
/*     */     //   107: dup
/*     */     //   108: aload_1
/*     */     //   109: aload_3
/*     */     //   110: aload #7
/*     */     //   112: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Object;Lcom/mojang/serialization/DataResult$Error;)V
/*     */     //   115: invokeinterface report : (Lnet/minecraft/util/ErrorReporter$Error;)V
/*     */     //   120: aload #7
/*     */     //   122: invokevirtual partialValue : ()Ljava/util/Optional;
/*     */     //   125: aload_0
/*     */     //   126: aload_1
/*     */     //   127: <illegal opcode> accept : (Lnet/minecraft/storage/NbtWriteView;Ljava/lang/String;)Ljava/util/function/Consumer;
/*     */     //   132: invokevirtual ifPresent : (Ljava/util/function/Consumer;)V
/*     */     //   135: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #37	-> 0
/*     */     //   #38	-> 66
/*     */     //   #41	-> 93
/*     */     //   #42	-> 100
/*     */     //   #43	-> 120
/*     */     //   #48	-> 135
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	136	0	this	Lnet/minecraft/storage/NbtWriteView;
/*     */     //   0	136	1	key	Ljava/lang/String;
/*     */     //   0	136	2	codec	Lcom/mojang/serialization/Codec;
/*     */     //   0	136	3	value	Ljava/lang/Object;
/*     */     //   73	20	6	success	Lcom/mojang/serialization/DataResult$Success;
/*     */     //   100	35	7	error	Lcom/mojang/serialization/DataResult$Error;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	136	2	codec	Lcom/mojang/serialization/Codec<TT;>;
/*     */     //   0	136	3	value	TT;
/*     */     //   73	20	6	success	Lcom/mojang/serialization/DataResult$Success<Lnet/minecraft/nbt/NbtElement;>;
/*     */     //   100	35	7	error	Lcom/mojang/serialization/DataResult$Error<Lnet/minecraft/nbt/NbtElement;>;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public <T> void putNullable(String key, Codec<T> codec, @Nullable T value) {
/*  52 */     if (value != null) {
/*  53 */       put(key, codec, value);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public <T> void put(MapCodec<T> codec, T value) {
/*     */     // Byte code:
/*     */     //   0: aload_1
/*     */     //   1: invokevirtual encoder : ()Lcom/mojang/serialization/Encoder;
/*     */     //   4: aload_0
/*     */     //   5: getfield ops : Lcom/mojang/serialization/DynamicOps;
/*     */     //   8: aload_2
/*     */     //   9: invokeinterface encodeStart : (Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;
/*     */     //   14: dup
/*     */     //   15: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   18: pop
/*     */     //   19: astore_3
/*     */     //   20: iconst_0
/*     */     //   21: istore #4
/*     */     //   23: aload_3
/*     */     //   24: iload #4
/*     */     //   26: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */     //   31: lookupswitch default -> 56, 0 -> 66, 1 -> 91
/*     */     //   56: new java/lang/MatchException
/*     */     //   59: dup
/*     */     //   60: aconst_null
/*     */     //   61: aconst_null
/*     */     //   62: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */     //   65: athrow
/*     */     //   66: aload_3
/*     */     //   67: checkcast com/mojang/serialization/DataResult$Success
/*     */     //   70: astore #5
/*     */     //   72: aload_0
/*     */     //   73: getfield nbt : Lnet/minecraft/nbt/NbtCompound;
/*     */     //   76: aload #5
/*     */     //   78: invokevirtual value : ()Ljava/lang/Object;
/*     */     //   81: checkcast net/minecraft/nbt/NbtCompound
/*     */     //   84: invokevirtual copyFrom : (Lnet/minecraft/nbt/NbtCompound;)Lnet/minecraft/nbt/NbtCompound;
/*     */     //   87: pop
/*     */     //   88: goto -> 130
/*     */     //   91: aload_3
/*     */     //   92: checkcast com/mojang/serialization/DataResult$Error
/*     */     //   95: astore #6
/*     */     //   97: aload_0
/*     */     //   98: getfield reporter : Lnet/minecraft/util/ErrorReporter;
/*     */     //   101: new net/minecraft/storage/NbtWriteView$MergeError
/*     */     //   104: dup
/*     */     //   105: aload_2
/*     */     //   106: aload #6
/*     */     //   108: invokespecial <init> : (Ljava/lang/Object;Lcom/mojang/serialization/DataResult$Error;)V
/*     */     //   111: invokeinterface report : (Lnet/minecraft/util/ErrorReporter$Error;)V
/*     */     //   116: aload #6
/*     */     //   118: invokevirtual partialValue : ()Ljava/util/Optional;
/*     */     //   121: aload_0
/*     */     //   122: <illegal opcode> accept : (Lnet/minecraft/storage/NbtWriteView;)Ljava/util/function/Consumer;
/*     */     //   127: invokevirtual ifPresent : (Ljava/util/function/Consumer;)V
/*     */     //   130: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #59	-> 0
/*     */     //   #60	-> 66
/*     */     //   #63	-> 91
/*     */     //   #64	-> 97
/*     */     //   #65	-> 116
/*     */     //   #70	-> 130
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	131	0	this	Lnet/minecraft/storage/NbtWriteView;
/*     */     //   0	131	1	codec	Lcom/mojang/serialization/MapCodec;
/*     */     //   0	131	2	value	Ljava/lang/Object;
/*     */     //   72	19	5	success	Lcom/mojang/serialization/DataResult$Success;
/*     */     //   97	33	6	error	Lcom/mojang/serialization/DataResult$Error;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	131	1	codec	Lcom/mojang/serialization/MapCodec<TT;>;
/*     */     //   0	131	2	value	TT;
/*     */     //   72	19	5	success	Lcom/mojang/serialization/DataResult$Success<Lnet/minecraft/nbt/NbtElement;>;
/*     */     //   97	33	6	error	Lcom/mojang/serialization/DataResult$Error<Lnet/minecraft/nbt/NbtElement;>;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void putBoolean(String key, boolean value) {
/*  74 */     this.nbt.putBoolean(key, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void putByte(String key, byte value) {
/*  79 */     this.nbt.putByte(key, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void putShort(String key, short value) {
/*  84 */     this.nbt.putShort(key, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void putInt(String key, int value) {
/*  89 */     this.nbt.putInt(key, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void putLong(String key, long value) {
/*  94 */     this.nbt.putLong(key, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void putFloat(String key, float value) {
/*  99 */     this.nbt.putFloat(key, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void putDouble(String key, double value) {
/* 104 */     this.nbt.putDouble(key, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void putString(String key, String value) {
/* 109 */     this.nbt.putString(key, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void putIntArray(String key, int[] value) {
/* 114 */     this.nbt.putIntArray(key, value);
/*     */   }
/*     */   
/*     */   private ErrorReporter makeChildReporter(String key) {
/* 118 */     return this.reporter.makeChild((ErrorReporter.Context)new ErrorReporter.MapElementContext(key));
/*     */   }
/*     */ 
/*     */   
/*     */   public WriteView get(String key) {
/* 123 */     NbtCompound nbtCompound = new NbtCompound();
/* 124 */     this.nbt.put(key, (NbtElement)nbtCompound);
/* 125 */     return new NbtWriteView(makeChildReporter(key), this.ops, nbtCompound);
/*     */   }
/*     */ 
/*     */   
/*     */   public WriteView.ListView getList(String key) {
/* 130 */     NbtList nbtList = new NbtList();
/* 131 */     this.nbt.put(key, (NbtElement)nbtList);
/* 132 */     return new NbtListView(key, this.reporter, this.ops, nbtList);
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> WriteView.ListAppender<T> getListAppender(String key, Codec<T> codec) {
/* 137 */     NbtList nbtList = new NbtList();
/* 138 */     this.nbt.put(key, (NbtElement)nbtList);
/* 139 */     return new NbtListAppender<>(this.reporter, key, this.ops, codec, nbtList);
/*     */   }
/*     */ 
/*     */   
/*     */   public void remove(String key) {
/* 144 */     this.nbt.remove(key);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 149 */     return this.nbt.isEmpty();
/*     */   }
/*     */   
/*     */   public NbtCompound getNbt() {
/* 153 */     return this.nbt;
/*     */   }
/*     */   public static final class AppendToListError extends Record implements ErrorReporter.Error
/*     */   {
/*     */     private final String name; private final Object value; private final DataResult.Error<?> error; public AppendToListError(String string, Object object, DataResult.Error<?> error) { this.name = string;
/*     */       this.value = object;
/*     */       this.error = error; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/storage/NbtWriteView$AppendToListError;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/storage/NbtWriteView$AppendToListError; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/storage/NbtWriteView$AppendToListError;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/storage/NbtWriteView$AppendToListError; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/storage/NbtWriteView$AppendToListError;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/storage/NbtWriteView$AppendToListError;
/* 159 */       //   0	8	1	object	Ljava/lang/Object; } public String getMessage() { return "Failed to append value '" + String.valueOf(this.value) + "' to list '" + this.name + "': " + this.error.message(); }
/*     */     public String name() { return this.name; } public Object value() { return this.value; } public DataResult.Error<?> error() { return this.error; }
/*     */   } public static final class EncodeFieldError extends Record implements ErrorReporter.Error
/*     */   {
/*     */     private final String name; private final Object value; private final DataResult.Error<?> error; public EncodeFieldError(String string, Object object, DataResult.Error<?> error) { this.name = string;
/*     */       this.value = object;
/*     */       this.error = error; } public String getMessage() {
/* 166 */       return "Failed to encode value '" + String.valueOf(this.value) + "' to field '" + this.name + "': " + this.error.message();
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/storage/NbtWriteView$EncodeFieldError;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/storage/NbtWriteView$EncodeFieldError;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/storage/NbtWriteView$EncodeFieldError;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/storage/NbtWriteView$EncodeFieldError;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/storage/NbtWriteView$EncodeFieldError;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/storage/NbtWriteView$EncodeFieldError;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     public String name() {
/*     */       return this.name;
/*     */     }
/*     */     public Object value() {
/*     */       return this.value;
/*     */     }
/*     */     public DataResult.Error<?> error() {
/*     */       return this.error;
/*     */     } }
/*     */   private static class NbtListAppender<T> implements WriteView.ListAppender<T> { private final ErrorReporter reporter; private final String key; private final DynamicOps<NbtElement> ops; private final Codec<T> codec; private final NbtList list;
/*     */     NbtListAppender(ErrorReporter reporter, String key, DynamicOps<NbtElement> ops, Codec<T> codec, NbtList list) {
/* 185 */       this.reporter = reporter;
/* 186 */       this.key = key;
/* 187 */       this.ops = ops;
/* 188 */       this.codec = codec;
/* 189 */       this.list = list;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void add(T value) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: getfield codec : Lcom/mojang/serialization/Codec;
/*     */       //   4: aload_0
/*     */       //   5: getfield ops : Lcom/mojang/serialization/DynamicOps;
/*     */       //   8: aload_1
/*     */       //   9: invokeinterface encodeStart : (Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;
/*     */       //   14: dup
/*     */       //   15: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */       //   18: pop
/*     */       //   19: astore_2
/*     */       //   20: iconst_0
/*     */       //   21: istore_3
/*     */       //   22: aload_2
/*     */       //   23: iload_3
/*     */       //   24: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */       //   29: lookupswitch default -> 56, 0 -> 66, 1 -> 91
/*     */       //   56: new java/lang/MatchException
/*     */       //   59: dup
/*     */       //   60: aconst_null
/*     */       //   61: aconst_null
/*     */       //   62: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */       //   65: athrow
/*     */       //   66: aload_2
/*     */       //   67: checkcast com/mojang/serialization/DataResult$Success
/*     */       //   70: astore #4
/*     */       //   72: aload_0
/*     */       //   73: getfield list : Lnet/minecraft/nbt/NbtList;
/*     */       //   76: aload #4
/*     */       //   78: invokevirtual value : ()Ljava/lang/Object;
/*     */       //   81: checkcast net/minecraft/nbt/NbtElement
/*     */       //   84: invokevirtual add : (Ljava/lang/Object;)Z
/*     */       //   87: pop
/*     */       //   88: goto -> 142
/*     */       //   91: aload_2
/*     */       //   92: checkcast com/mojang/serialization/DataResult$Error
/*     */       //   95: astore #5
/*     */       //   97: aload_0
/*     */       //   98: getfield reporter : Lnet/minecraft/util/ErrorReporter;
/*     */       //   101: new net/minecraft/storage/NbtWriteView$AppendToListError
/*     */       //   104: dup
/*     */       //   105: aload_0
/*     */       //   106: getfield key : Ljava/lang/String;
/*     */       //   109: aload_1
/*     */       //   110: aload #5
/*     */       //   112: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Object;Lcom/mojang/serialization/DataResult$Error;)V
/*     */       //   115: invokeinterface report : (Lnet/minecraft/util/ErrorReporter$Error;)V
/*     */       //   120: aload #5
/*     */       //   122: invokevirtual partialValue : ()Ljava/util/Optional;
/*     */       //   125: aload_0
/*     */       //   126: getfield list : Lnet/minecraft/nbt/NbtList;
/*     */       //   129: dup
/*     */       //   130: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */       //   133: pop
/*     */       //   134: <illegal opcode> accept : (Lnet/minecraft/nbt/NbtList;)Ljava/util/function/Consumer;
/*     */       //   139: invokevirtual ifPresent : (Ljava/util/function/Consumer;)V
/*     */       //   142: return
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #194	-> 0
/*     */       //   #195	-> 66
/*     */       //   #198	-> 91
/*     */       //   #199	-> 97
/*     */       //   #200	-> 120
/*     */       //   #205	-> 142
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	143	0	this	Lnet/minecraft/storage/NbtWriteView$NbtListAppender;
/*     */       //   0	143	1	value	Ljava/lang/Object;
/*     */       //   72	19	4	success	Lcom/mojang/serialization/DataResult$Success;
/*     */       //   97	45	5	error	Lcom/mojang/serialization/DataResult$Error;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	143	0	this	Lnet/minecraft/storage/NbtWriteView$NbtListAppender<TT;>;
/*     */       //   0	143	1	value	TT;
/*     */       //   72	19	4	success	Lcom/mojang/serialization/DataResult$Success<Lnet/minecraft/nbt/NbtElement;>;
/*     */       //   97	45	5	error	Lcom/mojang/serialization/DataResult$Error<Lnet/minecraft/nbt/NbtElement;>;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean isEmpty() {
/* 209 */       return this.list.isEmpty();
/*     */     } }
/*     */ 
/*     */   
/*     */   private static class NbtListView implements WriteView.ListView {
/*     */     private final String key;
/*     */     private final ErrorReporter reporter;
/*     */     private final DynamicOps<NbtElement> ops;
/*     */     private final NbtList list;
/*     */     
/*     */     NbtListView(String key, ErrorReporter reporter, DynamicOps<NbtElement> ops, NbtList list) {
/* 220 */       this.key = key;
/* 221 */       this.reporter = reporter;
/* 222 */       this.ops = ops;
/* 223 */       this.list = list;
/*     */     }
/*     */ 
/*     */     
/*     */     public WriteView add() {
/* 228 */       int i = this.list.size();
/* 229 */       NbtCompound nbtCompound = new NbtCompound();
/* 230 */       this.list.add(nbtCompound);
/* 231 */       return new NbtWriteView(this.reporter.makeChild((ErrorReporter.Context)new ErrorReporter.NamedListElementContext(this.key, i)), this.ops, nbtCompound);
/*     */     }
/*     */ 
/*     */     
/*     */     public void removeLast() {
/* 236 */       this.list.removeLast();
/*     */     }
/*     */     
/*     */     public boolean isEmpty()
/*     */     {
/* 241 */       return this.list.isEmpty(); } } public static final class MergeError extends Record implements ErrorReporter.Error { private final Object value; private final DataResult.Error<?> error; public MergeError(Object object, DataResult.Error<?> error) { this.value = object; this.error = error; } public String getMessage() { return "Failed to merge value '" + String.valueOf(this.value) + "' to an object: " + this.error.message(); }
/*     */ 
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/storage/NbtWriteView$MergeError;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/storage/NbtWriteView$MergeError;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/storage/NbtWriteView$MergeError;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/storage/NbtWriteView$MergeError;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/storage/NbtWriteView$MergeError;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/storage/NbtWriteView$MergeError;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Object value() {
/*     */       return this.value;
/*     */     }
/*     */     
/*     */     public DataResult.Error<?> error() {
/*     */       return this.error;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\storage\NbtWriteView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */