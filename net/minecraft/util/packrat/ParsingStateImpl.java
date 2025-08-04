/*     */ package net.minecraft.util.packrat;
/*     */ 
/*     */ import net.minecraft.util.Util;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class ParsingStateImpl<S> implements ParsingState<S> {
/*     */   private MemoizedData[] memoStack;
/*     */   private final ParseErrorList<S> errors;
/*     */   private final ParseResults results;
/*     */   private Cutter[] cutters;
/*     */   private int topCutterIndex;
/*     */   private final ErrorSuppressing errorSuppressingState;
/*     */   
/*     */   protected ParsingStateImpl(ParseErrorList<S> errors) {
/*  15 */     this.memoStack = new MemoizedData[256]; this.results = new ParseResults(); this.cutters = new Cutter[16]; this.errorSuppressingState = new ErrorSuppressing(this); this.errors = errors;
/*     */   }
/*     */ 
/*     */   
/*     */   public ParseResults getResults() {
/*  20 */     return this.results;
/*     */   }
/*     */ 
/*     */   
/*     */   public ParseErrorList<S> getErrors() {
/*  25 */     return this.errors;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public <T> T parse(ParsingRuleEntry<S, T> rule) {
/*     */     MemoizedValue<T> memoizedValue2;
/*  31 */     int i = getCursor();
/*  32 */     MemoizedData memoizedData = pushMemoizedData(i);
/*  33 */     int j = memoizedData.get(rule.getSymbol());
/*  34 */     if (j != -1) {
/*  35 */       MemoizedValue<T> memoizedValue = memoizedData.get(j);
/*  36 */       if (memoizedValue != null) {
/*  37 */         if (memoizedValue == MemoizedValue.EMPTY) {
/*  38 */           return null;
/*     */         }
/*     */         
/*  41 */         setCursor(memoizedValue.markAfterParse);
/*  42 */         return memoizedValue.value;
/*     */       } 
/*     */     } else {
/*  45 */       j = memoizedData.push(rule.getSymbol());
/*     */     } 
/*     */     
/*  48 */     T object = rule.getRule().parse(this);
/*     */     
/*  50 */     if (object == null) {
/*  51 */       memoizedValue2 = MemoizedValue.empty();
/*     */     } else {
/*  53 */       int k = getCursor();
/*  54 */       memoizedValue2 = new MemoizedValue<>(object, k);
/*     */     } 
/*     */     
/*  57 */     memoizedData.put(j, memoizedValue2);
/*  58 */     return object;
/*     */   }
/*     */   
/*     */   private MemoizedData pushMemoizedData(int cursor) {
/*  62 */     int i = this.memoStack.length;
/*  63 */     if (cursor >= i) {
/*  64 */       int j = Util.nextCapacity(i, cursor + 1);
/*  65 */       MemoizedData[] memoizedDatas = new MemoizedData[j];
/*  66 */       System.arraycopy(this.memoStack, 0, memoizedDatas, 0, i);
/*  67 */       this.memoStack = memoizedDatas;
/*     */     } 
/*     */     
/*  70 */     MemoizedData memoizedData = this.memoStack[cursor];
/*  71 */     if (memoizedData == null) {
/*  72 */       memoizedData = new MemoizedData();
/*  73 */       this.memoStack[cursor] = memoizedData;
/*     */     } 
/*     */     
/*  76 */     return memoizedData;
/*     */   }
/*     */ 
/*     */   
/*     */   public Cut pushCutter() {
/*  81 */     int i = this.cutters.length;
/*  82 */     if (this.topCutterIndex >= i) {
/*  83 */       int k = Util.nextCapacity(i, this.topCutterIndex + 1);
/*  84 */       Cutter[] cutters = new Cutter[k];
/*  85 */       System.arraycopy(this.cutters, 0, cutters, 0, i);
/*  86 */       this.cutters = cutters;
/*     */     } 
/*     */     
/*  89 */     int j = this.topCutterIndex++;
/*  90 */     Cutter cutter = this.cutters[j];
/*  91 */     if (cutter == null) {
/*  92 */       cutter = new Cutter();
/*  93 */       this.cutters[j] = cutter;
/*     */     } else {
/*  95 */       cutter.reset();
/*     */     } 
/*     */     
/*  98 */     return cutter;
/*     */   }
/*     */ 
/*     */   
/*     */   public void popCutter() {
/* 103 */     this.topCutterIndex--;
/*     */   }
/*     */ 
/*     */   
/*     */   public ParsingState<S> getErrorSuppressingState() {
/* 108 */     return this.errorSuppressingState;
/*     */   }
/*     */   
/*     */   private static class Cutter
/*     */     implements Cut {
/*     */     private boolean cut;
/*     */     
/*     */     public void cut() {
/* 116 */       this.cut = true;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isCut() {
/* 121 */       return this.cut;
/*     */     }
/*     */     
/*     */     public void reset() {
/* 125 */       this.cut = false;
/*     */     } }
/*     */   
/*     */   private class ErrorSuppressing implements ParsingState<S> {
/*     */     private final ParseErrorList<S> errors = new ParseErrorList.Noop<>();
/*     */     
/*     */     ErrorSuppressing(ParsingStateImpl parsingStateImpl) {}
/*     */     
/*     */     public ParseErrorList<S> getErrors() {
/* 134 */       return this.errors;
/*     */     }
/*     */ 
/*     */     
/*     */     public ParseResults getResults() {
/* 139 */       return this.field_57520.getResults();
/*     */     }
/*     */ 
/*     */     
/*     */     @Nullable
/*     */     public <T> T parse(ParsingRuleEntry<S, T> rule) {
/* 145 */       return this.field_57520.parse(rule);
/*     */     }
/*     */ 
/*     */     
/*     */     public S getReader() {
/* 150 */       return this.field_57520.getReader();
/*     */     }
/*     */ 
/*     */     
/*     */     public int getCursor() {
/* 155 */       return this.field_57520.getCursor();
/*     */     }
/*     */ 
/*     */     
/*     */     public void setCursor(int cursor) {
/* 160 */       this.field_57520.setCursor(cursor);
/*     */     }
/*     */ 
/*     */     
/*     */     public Cut pushCutter() {
/* 165 */       return this.field_57520.pushCutter();
/*     */     }
/*     */ 
/*     */     
/*     */     public void popCutter() {
/* 170 */       this.field_57520.popCutter();
/*     */     }
/*     */ 
/*     */     
/*     */     public ParsingState<S> getErrorSuppressingState() {
/* 175 */       return this;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class MemoizedData {
/*     */     public static final int SIZE_PER_SYMBOL = 2;
/*     */     private static final int MISSING = -1;
/*     */     private Object[] values = new Object[16];
/*     */     private int top;
/*     */     
/*     */     public int get(Symbol<?> symbol) {
/* 186 */       for (int i = 0; i < this.top; i += 2) {
/* 187 */         if (this.values[i] == symbol) {
/* 188 */           return i;
/*     */         }
/*     */       } 
/*     */       
/* 192 */       return -1;
/*     */     }
/*     */     
/*     */     public int push(Symbol<?> symbol) {
/* 196 */       int i = this.top;
/* 197 */       this.top += 2;
/* 198 */       int j = i + 1;
/* 199 */       int k = this.values.length;
/* 200 */       if (j >= k) {
/* 201 */         int l = Util.nextCapacity(k, j + 1);
/* 202 */         Object[] objects = new Object[l];
/* 203 */         System.arraycopy(this.values, 0, objects, 0, k);
/* 204 */         this.values = objects;
/*     */       } 
/*     */       
/* 207 */       this.values[i] = symbol;
/* 208 */       return i;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public <T> ParsingStateImpl.MemoizedValue<T> get(int index) {
/* 213 */       return (ParsingStateImpl.MemoizedValue<T>)this.values[index + 1];
/*     */     }
/*     */     
/*     */     public void put(int index, ParsingStateImpl.MemoizedValue<?> value) {
/* 217 */       this.values[index + 1] = value;
/*     */     } }
/*     */   
/*     */   private static final class MemoizedValue<T> extends Record {
/*     */     @Nullable
/*     */     final T value;
/*     */     
/*     */     public static <T> MemoizedValue<T> empty() {
/* 225 */       return (MemoizedValue)EMPTY;
/*     */     }
/*     */     
/*     */     final int markAfterParse;
/*     */     public static final MemoizedValue<?> EMPTY = new MemoizedValue(null, -1);
/*     */     
/*     */     MemoizedValue(@Nullable T object, int i) {
/*     */       this.value = object;
/*     */       this.markAfterParse = i;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/packrat/ParsingStateImpl$MemoizedValue;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/ParsingStateImpl$MemoizedValue;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/ParsingStateImpl$MemoizedValue<TT;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/packrat/ParsingStateImpl$MemoizedValue;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/ParsingStateImpl$MemoizedValue;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/packrat/ParsingStateImpl$MemoizedValue<TT;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/packrat/ParsingStateImpl$MemoizedValue;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/packrat/ParsingStateImpl$MemoizedValue;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/util/packrat/ParsingStateImpl$MemoizedValue<TT;>;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public T value() {
/*     */       return this.value;
/*     */     }
/*     */     
/*     */     public int markAfterParse() {
/*     */       return this.markAfterParse;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\ParsingStateImpl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */