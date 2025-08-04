/*     */ package net.minecraft.util;
/*     */ 
/*     */ import com.google.common.collect.HashMultimap;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.LinkedHashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public interface ErrorReporter {
/*     */   public static final ErrorReporter EMPTY = new ErrorReporter() {
/*     */       public ErrorReporter makeChild(ErrorReporter.Context context) {
/*  22 */         return this;
/*     */       }
/*     */       
/*     */       public void report(ErrorReporter.Error error) {}
/*     */     };
/*     */   
/*     */   ErrorReporter makeChild(Context paramContext);
/*     */   
/*     */   void report(Error paramError);
/*     */   
/*     */   public static final class CriterionContext
/*     */     extends Record
/*     */     implements Context {
/*     */     private final String name;
/*     */     
/*     */     public CriterionContext(String string) {
/*     */       this.name = string;
/*     */     }
/*     */     
/*     */     public String getName() {
/*  42 */       return this.name;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/ErrorReporter$CriterionContext;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$CriterionContext;
/*     */     }
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/ErrorReporter$CriterionContext;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$CriterionContext;
/*     */     }
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/ErrorReporter$CriterionContext;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/ErrorReporter$CriterionContext;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     public String name() {
/*     */       return this.name;
/*     */     } }
/*     */   public static class Impl implements ErrorReporter { public static final ErrorReporter.Context CONTEXT = () -> ""; @Nullable
/*     */     private final Impl parent; private final ErrorReporter.Context context; private final Set<ErrorEntry> errors;
/*     */     public Impl() {
/*  58 */       this(CONTEXT);
/*     */     }
/*     */     
/*     */     public Impl(ErrorReporter.Context context) {
/*  62 */       this.parent = null;
/*  63 */       this.errors = new LinkedHashSet<>();
/*  64 */       this.context = context;
/*     */     }
/*     */     
/*     */     private Impl(Impl parent, ErrorReporter.Context context) {
/*  68 */       this.errors = parent.errors;
/*  69 */       this.parent = parent;
/*  70 */       this.context = context;
/*     */     }
/*     */ 
/*     */     
/*     */     public ErrorReporter makeChild(ErrorReporter.Context context) {
/*  75 */       return new Impl(this, context);
/*     */     }
/*     */ 
/*     */     
/*     */     public void report(ErrorReporter.Error error) {
/*  80 */       this.errors.add(new ErrorEntry(this, error));
/*     */     }
/*     */     
/*     */     public boolean isEmpty() {
/*  84 */       return this.errors.isEmpty();
/*     */     }
/*     */     
/*     */     public void apply(BiConsumer<String, ErrorReporter.Error> consumer) {
/*  88 */       List<ErrorReporter.Context> list = new ArrayList<>();
/*  89 */       StringBuilder stringBuilder = new StringBuilder();
/*     */       
/*  91 */       for (ErrorEntry errorEntry : this.errors) {
/*  92 */         for (Impl impl = errorEntry.source; impl != null; impl = impl.parent) {
/*  93 */           list.add(impl.context);
/*     */         }
/*     */         
/*  96 */         for (int i = list.size() - 1; i >= 0; i--) {
/*  97 */           stringBuilder.append(((ErrorReporter.Context)list.get(i)).getName());
/*     */         }
/*     */         
/* 100 */         consumer.accept(stringBuilder.toString(), errorEntry.error());
/* 101 */         stringBuilder.setLength(0);
/* 102 */         list.clear();
/*     */       } 
/*     */     }
/*     */     
/*     */     public String getErrorsAsString() {
/* 107 */       HashMultimap hashMultimap = HashMultimap.create();
/* 108 */       Objects.requireNonNull(hashMultimap); apply(hashMultimap::put);
/* 109 */       return hashMultimap.asMap().entrySet().stream()
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 114 */         .map(entry -> " at " + (String)entry.getKey() + ": " + (String)((Collection)entry.getValue()).stream().map(ErrorReporter.Error::getMessage).collect(Collectors.joining("; ")))
/*     */ 
/*     */ 
/*     */         
/* 118 */         .collect(Collectors.joining("\n"));
/*     */     }
/*     */     
/*     */     public String getErrorsAsLongString() {
/* 122 */       List<ErrorReporter.Context> list = new ArrayList<>();
/* 123 */       ErrorList errorList = new ErrorList(this.context);
/*     */       
/* 125 */       for (ErrorEntry errorEntry : this.errors) {
/* 126 */         for (Impl impl = errorEntry.source; impl != this; impl = impl.parent) {
/* 127 */           list.add(impl.context);
/*     */         }
/*     */         
/* 130 */         ErrorList errorList2 = errorList;
/*     */         
/* 132 */         for (int i = list.size() - 1; i >= 0; i--) {
/* 133 */           errorList2 = errorList2.get(list.get(i));
/*     */         }
/*     */         
/* 136 */         list.clear();
/* 137 */         errorList2.errors.add(errorEntry.error);
/*     */       } 
/*     */       
/* 140 */       return String.join("\n", (Iterable)errorList.getMessages());
/*     */     } private static final class ErrorEntry extends Record {
/*     */       final ErrorReporter.Impl source; final ErrorReporter.Error error; ErrorEntry(ErrorReporter.Impl impl, ErrorReporter.Error error) { this.source = impl;
/*     */         this.error = error; } public final String toString() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> toString : (Lnet/minecraft/util/ErrorReporter$Impl$ErrorEntry;)Ljava/lang/String;
/*     */         //   6: areturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$Impl$ErrorEntry; } public final int hashCode() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/ErrorReporter$Impl$ErrorEntry;)I
/*     */         //   6: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$Impl$ErrorEntry; }
/*     */       public final boolean equals(Object object) { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: aload_1
/*     */         //   2: <illegal opcode> equals : (Lnet/minecraft/util/ErrorReporter$Impl$ErrorEntry;Ljava/lang/Object;)Z
/*     */         //   7: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	8	0	this	Lnet/minecraft/util/ErrorReporter$Impl$ErrorEntry;
/*     */         //   0	8	1	object	Ljava/lang/Object; }
/*     */       public ErrorReporter.Impl source() { return this.source; }
/*     */       public ErrorReporter.Error error() { return this.error; } }
/*     */     private static final class ErrorList extends Record { private final ErrorReporter.Context element; final List<ErrorReporter.Error> errors; private final Map<ErrorReporter.Context, ErrorList> children;
/*     */       public ErrorList(ErrorReporter.Context context) {
/* 149 */         this(context, new ArrayList<>(), new LinkedHashMap<>());
/*     */       }
/*     */       
/*     */       public ErrorList get(ErrorReporter.Context context) {
/* 153 */         return this.children.computeIfAbsent(context, ErrorList::new);
/*     */       }
/*     */       private ErrorList(ErrorReporter.Context context, List<ErrorReporter.Error> list, Map<ErrorReporter.Context, ErrorList> map) { this.element = context; this.errors = list; this.children = map; }
/*     */       public final String toString() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> toString : (Lnet/minecraft/util/ErrorReporter$Impl$ErrorList;)Ljava/lang/String;
/*     */         //   6: areturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$Impl$ErrorList; }
/*     */       public final int hashCode() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/ErrorReporter$Impl$ErrorList;)I
/*     */         //   6: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$Impl$ErrorList; } public final boolean equals(Object object) { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: aload_1
/*     */         //   2: <illegal opcode> equals : (Lnet/minecraft/util/ErrorReporter$Impl$ErrorList;Ljava/lang/Object;)Z
/*     */         //   7: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	8	0	this	Lnet/minecraft/util/ErrorReporter$Impl$ErrorList;
/* 157 */         //   0	8	1	object	Ljava/lang/Object; } public ErrorReporter.Context element() { return this.element; } public List<ErrorReporter.Error> errors() { return this.errors; } public List<String> getMessages() { int i = this.errors.size();
/* 158 */         int j = this.children.size();
/* 159 */         if (i == 0 && j == 0)
/* 160 */           return List.of(); 
/* 161 */         if (i == 0 && j == 1) {
/* 162 */           List<String> list1 = new ArrayList<>();
/* 163 */           this.children.forEach((context, errors) -> list.addAll(errors.getMessages()));
/* 164 */           list1.set(0, this.element.getName() + this.element.getName());
/* 165 */           return list1;
/* 166 */         }  if (i == 1 && j == 0) {
/* 167 */           return List.of(this.element.getName() + ": " + this.element.getName());
/*     */         }
/* 169 */         List<String> list = new ArrayList<>();
/* 170 */         this.children.forEach((context, errors) -> list.addAll(errors.getMessages()));
/* 171 */         list.replaceAll(message -> "  " + message);
/*     */         
/* 173 */         for (ErrorReporter.Error error : this.errors) {
/* 174 */           list.add("  " + error.getMessage());
/*     */         }
/*     */         
/* 177 */         list.addFirst(this.element.getName() + ":");
/* 178 */         return list; } public Map<ErrorReporter.Context, ErrorList> children() { return this.children; } } } private static final class ErrorList extends Record { private final ErrorReporter.Context element; final List<ErrorReporter.Error> errors; private final Map<ErrorReporter.Context, ErrorList> children; public ErrorList(ErrorReporter.Context context) { this(context, new ArrayList<>(), new LinkedHashMap<>()); } public ErrorList get(ErrorReporter.Context context) { return this.children.computeIfAbsent(context, ErrorList::new); } public List<String> getMessages() { int i = this.errors.size(); int j = this.children.size(); if (i == 0 && j == 0) return List.of();  if (i == 0 && j == 1) { List<String> list1 = new ArrayList<>(); this.children.forEach((context, errors) -> list.addAll(errors.getMessages())); list1.set(0, this.element.getName() + this.element.getName()); return list1; }  if (i == 1 && j == 0) return List.of(this.element.getName() + ": " + this.element.getName());  List<String> list = new ArrayList<>(); this.children.forEach((context, errors) -> list.addAll(errors.getMessages())); list.replaceAll(message -> "  " + message); for (ErrorReporter.Error error : this.errors) list.add("  " + error.getMessage());  list.addFirst(this.element.getName() + ":"); return list; } private ErrorList(ErrorReporter.Context context, List<ErrorReporter.Error> list, Map<ErrorReporter.Context, ErrorList> map) { this.element = context; this.errors = list;
/*     */       this.children = map; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/ErrorReporter$Impl$ErrorList;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$Impl$ErrorList; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/ErrorReporter$Impl$ErrorList;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$Impl$ErrorList; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/ErrorReporter$Impl$ErrorList;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/ErrorReporter$Impl$ErrorList;
/*     */       //   0	8	1	object	Ljava/lang/Object; }
/*     */     public ErrorReporter.Context element() { return this.element; }
/*     */     public List<ErrorReporter.Error> errors() { return this.errors; }
/*     */     public Map<ErrorReporter.Context, ErrorList> children() { return this.children; } }
/*     */   public static final class ListElementContext extends Record implements Context { private final int index;
/*     */     public ListElementContext(int i) { this.index = i; }
/* 187 */     public String getName() { return "[" + this.index + "]"; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/ErrorReporter$ListElementContext;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$ListElementContext; } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/ErrorReporter$ListElementContext;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$ListElementContext;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/ErrorReporter$ListElementContext;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/ErrorReporter$ListElementContext;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public int index() {
/*     */       return this.index;
/*     */     } } public static class Logging extends Impl implements AutoCloseable { private final Logger logger;
/*     */     public Logging(Logger logger) {
/* 195 */       this.logger = logger;
/*     */     }
/*     */     
/*     */     public Logging(ErrorReporter.Context context, Logger logger) {
/* 199 */       super(context);
/* 200 */       this.logger = logger;
/*     */     }
/*     */     
/*     */     public void close() {
/* 204 */       if (!isEmpty())
/* 205 */         this.logger.warn("[{}] Serialization errors:\n{}", this.logger.getName(), getErrorsAsLongString()); 
/*     */     } }
/*     */   public static final class LootTableContext extends Record implements Context { private final RegistryKey<?> id;
/*     */     
/*     */     public LootTableContext(RegistryKey<?> registryKey) {
/*     */       this.id = registryKey;
/*     */     }
/*     */     
/* 213 */     public String getName() { return "{" + String.valueOf(this.id.getValue()) + "@" + String.valueOf(this.id.getRegistry()) + "}"; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/ErrorReporter$LootTableContext;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$LootTableContext; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/ErrorReporter$LootTableContext;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$LootTableContext; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/ErrorReporter$LootTableContext;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/ErrorReporter$LootTableContext;
/*     */       //   0	8	1	object	Ljava/lang/Object; }
/*     */     public RegistryKey<?> id() { return this.id; } }
/*     */   public static final class MapElementContext extends Record implements Context { private final String key;
/*     */     public MapElementContext(String string) {
/*     */       this.key = string;
/*     */     }
/* 220 */     public String getName() { return "." + this.key; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/ErrorReporter$MapElementContext;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$MapElementContext; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/ErrorReporter$MapElementContext;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$MapElementContext; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/ErrorReporter$MapElementContext;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/ErrorReporter$MapElementContext;
/*     */       //   0	8	1	object	Ljava/lang/Object; }
/*     */     public String key() { return this.key; } }
/*     */   public static final class NamedListElementContext extends Record implements Context { private final String key; private final int index;
/*     */     public NamedListElementContext(String string, int i) { this.key = string;
/*     */       this.index = i; }
/* 227 */     public String getName() { return "." + this.key + "[" + this.index + "]"; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/ErrorReporter$NamedListElementContext;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$NamedListElementContext; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/ErrorReporter$NamedListElementContext;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$NamedListElementContext; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/ErrorReporter$NamedListElementContext;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/ErrorReporter$NamedListElementContext;
/*     */       //   0	8	1	object	Ljava/lang/Object; }
/*     */     public String key() { return this.key; }
/*     */     public int index() { return this.index; } }
/*     */   public static final class ReferenceLootTableContext extends Record implements Context { private final RegistryKey<?> id;
/*     */     public ReferenceLootTableContext(RegistryKey<?> registryKey) { this.id = registryKey; }
/*     */     public String getName() {
/* 234 */       return "->{" + String.valueOf(this.id.getValue()) + "@" + String.valueOf(this.id.getRegistry()) + "}";
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/ErrorReporter$ReferenceLootTableContext;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$ReferenceLootTableContext;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/ErrorReporter$ReferenceLootTableContext;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$ReferenceLootTableContext;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/ErrorReporter$ReferenceLootTableContext;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/ErrorReporter$ReferenceLootTableContext;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public RegistryKey<?> id() {
/*     */       return this.id;
/*     */     } }
/*     */ 
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface Context {
/*     */     String getName();
/*     */   }
/*     */   
/*     */   public static interface Error {
/*     */     String getMessage();
/*     */   }
/*     */   
/*     */   private static final class ErrorEntry extends Record {
/*     */     final ErrorReporter.Impl source;
/*     */     final ErrorReporter.Error error;
/*     */     
/*     */     ErrorEntry(ErrorReporter.Impl impl, ErrorReporter.Error error) {
/*     */       this.source = impl;
/*     */       this.error = error;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/ErrorReporter$Impl$ErrorEntry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$Impl$ErrorEntry;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/ErrorReporter$Impl$ErrorEntry;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$Impl$ErrorEntry;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/ErrorReporter$Impl$ErrorEntry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/ErrorReporter$Impl$ErrorEntry;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public ErrorReporter.Impl source() {
/*     */       return this.source;
/*     */     }
/*     */     
/*     */     public ErrorReporter.Error error() {
/*     */       return this.error;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\ErrorReporter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */