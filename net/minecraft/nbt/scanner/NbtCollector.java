/*     */ package net.minecraft.nbt.scanner;
/*     */ 
/*     */ import java.util.ArrayDeque;
/*     */ import java.util.Deque;
/*     */ import net.minecraft.nbt.NbtByte;
/*     */ import net.minecraft.nbt.NbtByteArray;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtDouble;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtEnd;
/*     */ import net.minecraft.nbt.NbtFloat;
/*     */ import net.minecraft.nbt.NbtInt;
/*     */ import net.minecraft.nbt.NbtIntArray;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import net.minecraft.nbt.NbtLong;
/*     */ import net.minecraft.nbt.NbtLongArray;
/*     */ import net.minecraft.nbt.NbtShort;
/*     */ import net.minecraft.nbt.NbtString;
/*     */ import net.minecraft.nbt.NbtType;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NbtCollector
/*     */   implements NbtScanner
/*     */ {
/*     */   private final Deque<Node> queue;
/*     */   
/*     */   public NbtCollector() {
/*  30 */     this.queue = new ArrayDeque<>(); this.queue.addLast(new RootNode());
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public NbtElement getRoot() {
/*  35 */     return ((Node)this.queue.getFirst()).getValue();
/*     */   }
/*     */   
/*     */   protected int getDepth() {
/*  39 */     return this.queue.size() - 1;
/*     */   }
/*     */   
/*     */   private void append(NbtElement nbt) {
/*  43 */     ((Node)this.queue.getLast()).append(nbt);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result visitEnd() {
/*  48 */     append((NbtElement)NbtEnd.INSTANCE);
/*  49 */     return NbtScanner.Result.CONTINUE;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result visitString(String value) {
/*  54 */     append((NbtElement)NbtString.of(value));
/*  55 */     return NbtScanner.Result.CONTINUE;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result visitByte(byte value) {
/*  60 */     append((NbtElement)NbtByte.of(value));
/*  61 */     return NbtScanner.Result.CONTINUE;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result visitShort(short value) {
/*  66 */     append((NbtElement)NbtShort.of(value));
/*  67 */     return NbtScanner.Result.CONTINUE;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result visitInt(int value) {
/*  72 */     append((NbtElement)NbtInt.of(value));
/*  73 */     return NbtScanner.Result.CONTINUE;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result visitLong(long value) {
/*  78 */     append((NbtElement)NbtLong.of(value));
/*  79 */     return NbtScanner.Result.CONTINUE;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result visitFloat(float value) {
/*  84 */     append((NbtElement)NbtFloat.of(value));
/*  85 */     return NbtScanner.Result.CONTINUE;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result visitDouble(double value) {
/*  90 */     append((NbtElement)NbtDouble.of(value));
/*  91 */     return NbtScanner.Result.CONTINUE;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result visitByteArray(byte[] value) {
/*  96 */     append((NbtElement)new NbtByteArray(value));
/*  97 */     return NbtScanner.Result.CONTINUE;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result visitIntArray(int[] value) {
/* 102 */     append((NbtElement)new NbtIntArray(value));
/* 103 */     return NbtScanner.Result.CONTINUE;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result visitLongArray(long[] value) {
/* 108 */     append((NbtElement)new NbtLongArray(value));
/* 109 */     return NbtScanner.Result.CONTINUE;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result visitListMeta(NbtType<?> entryType, int length) {
/* 114 */     return NbtScanner.Result.CONTINUE;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.NestedResult startListItem(NbtType<?> type, int index) {
/* 119 */     pushStack(type);
/* 120 */     return NbtScanner.NestedResult.ENTER;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.NestedResult visitSubNbtType(NbtType<?> type) {
/* 125 */     return NbtScanner.NestedResult.ENTER;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.NestedResult startSubNbt(NbtType<?> type, String key) {
/* 130 */     ((Node)this.queue.getLast()).setKey(key);
/* 131 */     pushStack(type);
/* 132 */     return NbtScanner.NestedResult.ENTER;
/*     */   }
/*     */   
/*     */   private void pushStack(NbtType<?> type) {
/* 136 */     if (type == NbtList.TYPE) {
/* 137 */       this.queue.addLast(new ListNode());
/* 138 */     } else if (type == NbtCompound.TYPE) {
/* 139 */       this.queue.addLast(new CompoundNode());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result endNested() {
/* 145 */     Node node = this.queue.removeLast();
/* 146 */     NbtElement nbtElement = node.getValue();
/* 147 */     if (nbtElement != null) {
/* 148 */       ((Node)this.queue.getLast()).append(nbtElement);
/*     */     }
/*     */     
/* 151 */     return NbtScanner.Result.CONTINUE;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result start(NbtType<?> rootType) {
/* 156 */     pushStack(rootType);
/* 157 */     return NbtScanner.Result.CONTINUE;
/*     */   }
/*     */   
/*     */   private static class CompoundNode
/*     */     implements Node {
/*     */     private final NbtCompound value = new NbtCompound();
/*     */     private String key = "";
/*     */     
/*     */     public void setKey(String key) {
/* 166 */       this.key = key;
/*     */     }
/*     */ 
/*     */     
/*     */     public void append(NbtElement value) {
/* 171 */       this.value.put(this.key, value);
/*     */     }
/*     */ 
/*     */     
/*     */     public NbtElement getValue() {
/* 176 */       return (NbtElement)this.value;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class ListNode
/*     */     implements Node {
/*     */     private final NbtList value = new NbtList();
/*     */     
/*     */     public void append(NbtElement value) {
/* 185 */       this.value.unwrapAndAdd(value);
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
/*     */     public NbtElement getValue()
/*     */     {
/* 216 */       return (NbtElement)this.value; } } private static interface Node { default void setKey(String key) {} void append(NbtElement param1NbtElement); @Nullable NbtElement getValue(); } private static class RootNode implements Node { @Nullable public NbtElement getValue() { return this.value; }
/*     */ 
/*     */     
/*     */     @Nullable
/*     */     private NbtElement value;
/*     */     
/*     */     public void append(NbtElement value) {
/*     */       this.value = value;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\scanner\NbtCollector.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */