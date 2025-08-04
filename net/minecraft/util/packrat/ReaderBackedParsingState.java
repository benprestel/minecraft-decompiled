/*    */ package net.minecraft.util.packrat;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ 
/*    */ public class ReaderBackedParsingState extends ParsingStateImpl<StringReader> {
/*    */   private final StringReader reader;
/*    */   
/*    */   public ReaderBackedParsingState(ParseErrorList<StringReader> errors, StringReader reader) {
/*  9 */     super(errors);
/* 10 */     this.reader = reader;
/*    */   }
/*    */   
/*    */   public StringReader getReader() {
/* 14 */     return this.reader;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCursor() {
/* 19 */     return this.reader.getCursor();
/*    */   }
/*    */ 
/*    */   
/*    */   public void setCursor(int cursor) {
/* 24 */     this.reader.setCursor(cursor);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\ReaderBackedParsingState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */