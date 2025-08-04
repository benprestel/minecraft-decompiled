/*    */ package net.minecraft.util.packrat;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public interface ParseErrorList<S> {
/*    */   void add(int paramInt, Suggestable<S> paramSuggestable, Object paramObject);
/*    */   
/*    */   default void add(int cursor, Object reason) {
/* 11 */     add(cursor, Suggestable.empty(), reason);
/*    */   }
/*    */   
/*    */   void setCursor(int paramInt);
/*    */   
/*    */   public static class Impl<S> implements ParseErrorList<S> {
/*    */     private Entry<S>[] errors = (Entry<S>[])new Entry[16];
/*    */     private int topIndex;
/*    */     private int cursor = -1;
/*    */     
/*    */     private void moveCursor(int cursor) {
/* 22 */       if (cursor > this.cursor) {
/* 23 */         this.cursor = cursor;
/* 24 */         this.topIndex = 0;
/*    */       } 
/*    */     }
/*    */ 
/*    */     
/*    */     public void setCursor(int cursor) {
/* 30 */       moveCursor(cursor);
/*    */     }
/*    */ 
/*    */     
/*    */     public void add(int cursor, Suggestable<S> suggestions, Object reason) {
/* 35 */       moveCursor(cursor);
/* 36 */       if (cursor == this.cursor) {
/* 37 */         add(suggestions, reason);
/*    */       }
/*    */     }
/*    */     
/*    */     private void add(Suggestable<S> suggestions, Object reason) {
/* 42 */       int i = this.errors.length;
/* 43 */       if (this.topIndex >= i) {
/* 44 */         int k = Util.nextCapacity(i, this.topIndex + 1);
/* 45 */         Entry[] arrayOfEntry = new Entry[k];
/* 46 */         System.arraycopy(this.errors, 0, arrayOfEntry, 0, i);
/* 47 */         this.errors = (Entry<S>[])arrayOfEntry;
/*    */       } 
/*    */       
/* 50 */       int j = this.topIndex++;
/* 51 */       Entry<S> entry = this.errors[j];
/* 52 */       if (entry == null) {
/* 53 */         entry = new Entry<>();
/* 54 */         this.errors[j] = entry;
/*    */       } 
/*    */       
/* 57 */       entry.suggestions = suggestions;
/* 58 */       entry.reason = reason;
/*    */     }
/*    */     
/*    */     public List<ParseError<S>> getErrors() {
/* 62 */       int i = this.topIndex;
/* 63 */       if (i == 0) {
/* 64 */         return List.of();
/*    */       }
/* 66 */       List<ParseError<S>> list = new ArrayList<>(i);
/*    */       
/* 68 */       for (int j = 0; j < i; j++) {
/* 69 */         Entry<S> entry = this.errors[j];
/* 70 */         list.add(new ParseError<>(this.cursor, entry.suggestions, entry.reason));
/*    */       } 
/*    */       
/* 73 */       return list;
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     public int getCursor() {
/* 94 */       return this.cursor;
/*    */     }
/*    */     
/*    */     private static class Entry<S> {
/*    */       Suggestable<S> suggestions = Suggestable.empty();
/*    */       Object reason = "empty";
/*    */     }
/*    */   }
/*    */   
/*    */   public static class Noop<S> implements ParseErrorList<S> {
/*    */     public void add(int cursor, Suggestable<S> suggestions, Object reason) {}
/*    */     
/*    */     public void setCursor(int cursor) {}
/*    */   }
/*    */   
/*    */   private static class Entry<S> {
/*    */     Suggestable<S> suggestions = Suggestable.empty();
/*    */     Object reason = "empty";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\ParseErrorList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */