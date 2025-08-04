/*    */ package net.minecraft.util;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import java.io.IOException;
/*    */ import java.io.Writer;
/*    */ import java.util.List;
/*    */ import java.util.stream.Collectors;
/*    */ import java.util.stream.Stream;
/*    */ import org.apache.commons.lang3.StringEscapeUtils;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class CsvWriter {
/*    */   private static final String CRLF = "\r\n";
/*    */   private static final String COMMA = ",";
/*    */   private final Writer writer;
/*    */   private final int column;
/*    */   
/*    */   CsvWriter(Writer writer, List<String> columns) throws IOException {
/* 19 */     this.writer = writer;
/* 20 */     this.column = columns.size();
/* 21 */     printRow(columns.stream());
/*    */   }
/*    */   
/*    */   public static Header makeHeader() {
/* 25 */     return new Header();
/*    */   }
/*    */   
/*    */   public void printRow(Object... columns) throws IOException {
/* 29 */     if (columns.length != this.column) {
/* 30 */       throw new IllegalArgumentException("Invalid number of columns, expected " + this.column + ", but got " + columns.length);
/*    */     }
/* 32 */     printRow(Stream.of(columns));
/*    */   }
/*    */ 
/*    */   
/*    */   private void printRow(Stream<?> columns) throws IOException {
/* 37 */     this.writer.write((String)columns.<CharSequence>map(CsvWriter::escape).collect(Collectors.joining(",")) + "\r\n");
/*    */   }
/*    */   
/*    */   private static String escape(@Nullable Object o) {
/* 41 */     return StringEscapeUtils.escapeCsv((o != null) ? o.toString() : "[null]");
/*    */   }
/*    */   
/*    */   public static class Header {
/*    */     private final List<String> columns = Lists.newArrayList();
/*    */     
/*    */     public Header addColumn(String name) {
/* 48 */       this.columns.add(name);
/* 49 */       return this;
/*    */     }
/*    */     
/*    */     public CsvWriter startBody(Writer writer) throws IOException {
/* 53 */       return new CsvWriter(writer, this.columns);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\CsvWriter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */