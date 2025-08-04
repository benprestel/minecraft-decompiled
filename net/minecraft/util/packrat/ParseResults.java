/*     */ package net.minecraft.util.packrat;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import java.util.Arrays;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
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
/*     */ public final class ParseResults
/*     */ {
/*     */   private static final int MISSING = -1;
/*     */   private static final Object FRAME;
/*     */   private static final int ENTRY_SIZE = 2;
/*  23 */   private Object[] stack = new Object[128]; private int stackTop = 0; private int stackBottom = 0; public ParseResults() { this.stack[0] = FRAME;
/*  24 */     this.stack[1] = null; }
/*     */ 
/*     */   
/*     */   private int indexOf(Symbol<?> symbol) {
/*  28 */     for (int i = this.stackTop; i > this.stackBottom; i -= 2) {
/*  29 */       Object object = this.stack[i];
/*     */       
/*  31 */       if (!field_57528 && !(object instanceof Symbol)) throw new AssertionError();
/*     */       
/*  33 */       if (object == symbol) {
/*  34 */         return i + 1;
/*     */       }
/*     */     } 
/*     */     
/*  38 */     return -1;
/*     */   }
/*     */   
/*     */   public int indexOf(Symbol<?>... symbols) {
/*  42 */     for (int i = this.stackTop; i > this.stackBottom; i -= 2) {
/*  43 */       Object object = this.stack[i];
/*     */       
/*  45 */       if (!field_57528 && !(object instanceof Symbol)) throw new AssertionError();
/*     */       
/*  47 */       for (Symbol<?> symbol : symbols) {
/*  48 */         if (symbol == object) {
/*  49 */           return i + 1;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  54 */     return -1;
/*     */   }
/*     */   
/*     */   private void expandIfNeeded(int amount) {
/*  58 */     int i = this.stack.length;
/*  59 */     int j = this.stackTop + 1;
/*  60 */     int k = j + amount * 2;
/*  61 */     if (k >= i) {
/*  62 */       int l = Util.nextCapacity(i, k + 1);
/*  63 */       Object[] objects = new Object[l];
/*  64 */       System.arraycopy(this.stack, 0, objects, 0, i);
/*  65 */       this.stack = objects;
/*     */     } 
/*     */     
/*  68 */     if (!field_57528 && !isValid()) throw new AssertionError(); 
/*     */   }
/*     */   
/*     */   private void addFrame() {
/*  72 */     this.stackTop += 2;
/*  73 */     this.stack[this.stackTop] = FRAME;
/*  74 */     this.stack[this.stackTop + 1] = Integer.valueOf(this.stackBottom);
/*  75 */     this.stackBottom = this.stackTop;
/*     */   }
/*     */   
/*     */   public void pushFrame() {
/*  79 */     expandIfNeeded(1);
/*  80 */     addFrame();
/*     */     
/*  82 */     if (!field_57528 && !isValid()) throw new AssertionError(); 
/*     */   }
/*     */   
/*     */   private int getPreviousStackBottom(int current) {
/*  86 */     return ((Integer)this.stack[current + 1]).intValue();
/*     */   }
/*     */   
/*     */   public void popFrame() {
/*  90 */     if (!field_57528 && this.stackBottom == 0) throw new AssertionError();
/*     */     
/*  92 */     this.stackTop = this.stackBottom - 2;
/*  93 */     this.stackBottom = getPreviousStackBottom(this.stackBottom);
/*     */     
/*  95 */     if (!field_57528 && !isValid()) throw new AssertionError(); 
/*     */   }
/*     */   
/*     */   public void duplicateFrames() {
/*  99 */     int i = this.stackBottom;
/* 100 */     int j = (this.stackTop - this.stackBottom) / 2;
/* 101 */     expandIfNeeded(j + 1);
/* 102 */     addFrame();
/* 103 */     int k = i + 2;
/* 104 */     int l = this.stackTop;
/*     */     
/* 106 */     for (int m = 0; m < j; m++) {
/* 107 */       l += 2;
/* 108 */       Object object = this.stack[k];
/*     */       
/* 110 */       if (!field_57528 && object == null) throw new AssertionError();
/*     */       
/* 112 */       this.stack[l] = object;
/* 113 */       this.stack[l + 1] = null;
/* 114 */       k += 2;
/*     */     } 
/*     */     
/* 117 */     this.stackTop = l;
/*     */     
/* 119 */     if (!field_57528 && !isValid()) throw new AssertionError(); 
/*     */   }
/*     */   
/*     */   public void clearFrameValues() {
/* 123 */     for (int i = this.stackTop; i > this.stackBottom; i -= 2) {
/* 124 */       if (!field_57528 && !(this.stack[i] instanceof Symbol)) throw new AssertionError();
/*     */       
/* 126 */       this.stack[i + 1] = null;
/*     */     } 
/*     */     
/* 129 */     if (!field_57528 && !isValid()) throw new AssertionError(); 
/*     */   }
/*     */   
/*     */   public void chooseCurrentFrame() {
/* 133 */     int i = getPreviousStackBottom(this.stackBottom);
/* 134 */     int j = i;
/* 135 */     int k = this.stackBottom;
/*     */     
/* 137 */     while (k < this.stackTop) {
/* 138 */       j += 2;
/* 139 */       k += 2;
/* 140 */       Object object = this.stack[k];
/*     */       
/* 142 */       if (!field_57528 && !(object instanceof Symbol)) throw new AssertionError();
/*     */       
/* 144 */       Object object2 = this.stack[k + 1];
/* 145 */       Object object3 = this.stack[j];
/* 146 */       if (object3 != object) {
/* 147 */         this.stack[j] = object;
/* 148 */         this.stack[j + 1] = object2; continue;
/* 149 */       }  if (object2 != null) {
/* 150 */         this.stack[j + 1] = object2;
/*     */       }
/*     */     } 
/*     */     
/* 154 */     this.stackTop = j;
/* 155 */     this.stackBottom = i;
/*     */     
/* 157 */     if (!field_57528 && !isValid()) throw new AssertionError(); 
/*     */   }
/*     */   
/*     */   public <T> void put(Symbol<T> symbol, @Nullable T value) {
/* 161 */     int i = indexOf(symbol);
/* 162 */     if (i != -1) {
/* 163 */       this.stack[i] = value;
/*     */     } else {
/* 165 */       expandIfNeeded(1);
/* 166 */       this.stackTop += 2;
/* 167 */       this.stack[this.stackTop] = symbol;
/* 168 */       this.stack[this.stackTop + 1] = value;
/*     */     } 
/*     */     
/* 171 */     if (!field_57528 && !isValid()) throw new AssertionError(); 
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(Symbol<T> symbol) {
/* 176 */     int i = indexOf(symbol);
/* 177 */     return (i != -1) ? (T)this.stack[i] : null;
/*     */   }
/*     */   
/*     */   public <T> T getOrThrow(Symbol<T> symbol) {
/* 181 */     int i = indexOf(symbol);
/* 182 */     if (i == -1) {
/* 183 */       throw new IllegalArgumentException("No value for atom " + String.valueOf(symbol));
/*     */     }
/* 185 */     return (T)this.stack[i];
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> T getOrDefault(Symbol<T> symbol, T fallback) {
/* 190 */     int i = indexOf(symbol);
/* 191 */     return (i != -1) ? (T)this.stack[i] : fallback;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   @SafeVarargs
/*     */   public final <T> T getAny(Symbol<? extends T>... symbols) {
/* 197 */     int i = indexOf((Symbol<?>[])symbols);
/* 198 */     return (i != -1) ? (T)this.stack[i] : null;
/*     */   }
/*     */   
/*     */   @SafeVarargs
/*     */   public final <T> T getAnyOrThrow(Symbol<? extends T>... symbols) {
/* 203 */     int i = indexOf((Symbol<?>[])symbols);
/* 204 */     if (i == -1) {
/* 205 */       throw new IllegalArgumentException("No value for atoms " + Arrays.toString(symbols));
/*     */     }
/* 207 */     return (T)this.stack[i];
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 212 */     StringBuilder stringBuilder = new StringBuilder();
/* 213 */     boolean bl = true;
/*     */     
/* 215 */     for (int i = 0; i <= this.stackTop; i += 2) {
/* 216 */       Object object = this.stack[i];
/* 217 */       Object object2 = this.stack[i + 1];
/* 218 */       if (object == FRAME) {
/* 219 */         stringBuilder.append('|');
/* 220 */         bl = true;
/*     */       } else {
/* 222 */         if (!bl) {
/* 223 */           stringBuilder.append(',');
/*     */         }
/*     */         
/* 226 */         bl = false;
/* 227 */         stringBuilder.append(object).append(':').append(object2);
/*     */       } 
/*     */     } 
/*     */     
/* 231 */     return stringBuilder.toString();
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public Map<Symbol<?>, ?> toSymbolKeyedMap() {
/* 236 */     HashMap<Symbol<?>, Object> hashMap = new HashMap<>();
/*     */     
/* 238 */     for (int i = this.stackTop; i > this.stackBottom; i -= 2) {
/* 239 */       Object object = this.stack[i];
/* 240 */       Object object2 = this.stack[i + 1];
/* 241 */       hashMap.put((Symbol)object, object2);
/*     */     } 
/*     */     
/* 244 */     return hashMap;
/*     */   }
/*     */   
/*     */   public boolean areFramesPlacedCorrectly() {
/* 248 */     for (int i = this.stackTop; i > 0; i--) {
/* 249 */       if (this.stack[i] == FRAME) {
/* 250 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 254 */     if (this.stack[0] != FRAME) {
/* 255 */       throw new IllegalStateException("Corrupted stack");
/*     */     }
/* 257 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean isValid() {
/* 262 */     if (!field_57528 && this.stackBottom < 0) throw new AssertionError();
/*     */     
/* 264 */     if (!field_57528 && this.stackTop < this.stackBottom) throw new AssertionError(); 
/*     */     int i;
/* 266 */     for (i = 0; i <= this.stackTop; i += 2) {
/* 267 */       Object object = this.stack[i];
/* 268 */       if (object != FRAME && !(object instanceof Symbol)) {
/* 269 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 273 */     for (i = this.stackBottom; i != 0; i = getPreviousStackBottom(i)) {
/* 274 */       Object object = this.stack[i];
/* 275 */       if (object != FRAME) {
/* 276 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 280 */     return true;
/*     */   }
/*     */   
/*     */   static {
/*     */     FRAME = new Object() {
/*     */         public String toString() {
/*     */           return "frame";
/*     */         }
/*     */       };
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\ParseResults.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */