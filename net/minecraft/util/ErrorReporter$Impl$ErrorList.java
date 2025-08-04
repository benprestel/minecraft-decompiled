/*     */ package net.minecraft.util;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class ErrorList
/*     */   extends Record
/*     */ {
/*     */   private final ErrorReporter.Context element;
/*     */   final List<ErrorReporter.Error> errors;
/*     */   private final Map<ErrorReporter.Context, ErrorList> children;
/*     */   
/*     */   public ErrorList(ErrorReporter.Context context) {
/* 149 */     this(context, new ArrayList<>(), new LinkedHashMap<>());
/*     */   }
/*     */   
/*     */   public ErrorList get(ErrorReporter.Context context) {
/* 153 */     return this.children.computeIfAbsent(context, ErrorList::new);
/*     */   }
/*     */   
/*     */   public List<String> getMessages() {
/* 157 */     int i = this.errors.size();
/* 158 */     int j = this.children.size();
/* 159 */     if (i == 0 && j == 0)
/* 160 */       return List.of(); 
/* 161 */     if (i == 0 && j == 1) {
/* 162 */       List<String> list1 = new ArrayList<>();
/* 163 */       this.children.forEach((context, errors) -> list.addAll(errors.getMessages()));
/* 164 */       list1.set(0, this.element.getName() + this.element.getName());
/* 165 */       return list1;
/* 166 */     }  if (i == 1 && j == 0) {
/* 167 */       return List.of(this.element.getName() + ": " + this.element.getName());
/*     */     }
/* 169 */     List<String> list = new ArrayList<>();
/* 170 */     this.children.forEach((context, errors) -> list.addAll(errors.getMessages()));
/* 171 */     list.replaceAll(message -> "  " + message);
/*     */     
/* 173 */     for (ErrorReporter.Error error : this.errors) {
/* 174 */       list.add("  " + error.getMessage());
/*     */     }
/*     */     
/* 177 */     list.addFirst(this.element.getName() + ":");
/* 178 */     return list;
/*     */   }
/*     */   
/*     */   private ErrorList(ErrorReporter.Context context, List<ErrorReporter.Error> list, Map<ErrorReporter.Context, ErrorList> map) {
/*     */     this.element = context;
/*     */     this.errors = list;
/*     */     this.children = map;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/ErrorReporter$Impl$ErrorList;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$Impl$ErrorList;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/ErrorReporter$Impl$ErrorList;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$Impl$ErrorList;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/ErrorReporter$Impl$ErrorList;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/util/ErrorReporter$Impl$ErrorList;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public ErrorReporter.Context element() {
/*     */     return this.element;
/*     */   }
/*     */   
/*     */   public List<ErrorReporter.Error> errors() {
/*     */     return this.errors;
/*     */   }
/*     */   
/*     */   public Map<ErrorReporter.Context, ErrorList> children() {
/*     */     return this.children;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\ErrorReporter$Impl$ErrorList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */