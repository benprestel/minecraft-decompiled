/*     */ package net.minecraft.nbt.visitor;
/*     */ 
/*     */ import com.google.common.base.Strings;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.google.common.collect.Sets;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.regex.Pattern;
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
/*     */ import net.minecraft.util.Util;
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
/*     */ public class NbtOrderedStringFormatter
/*     */   implements NbtElementVisitor
/*     */ {
/*     */   private static final Map<String, List<String>> ENTRY_ORDER_OVERRIDES;
/*     */   private static final Set<String> IGNORED_PATHS = Sets.newHashSet((Object[])new String[] { "{}.size.[]", "{}.data.[].{}", "{}.palette.[].{}", "{}.entities.[].{}" });
/*     */   private static final Pattern SIMPLE_NAME = Pattern.compile("[A-Za-z0-9._+-]+");
/*     */   private static final String KEY_VALUE_SEPARATOR = String.valueOf(':');
/*     */   private static final String ENTRY_SEPARATOR = String.valueOf(',');
/*     */   private static final String SQUARE_OPEN_BRACKET = "[";
/*     */   private static final String SQUARE_CLOSE_BRACKET = "]";
/*     */   private static final String SEMICOLON = ";";
/*     */   private static final String SPACE = " ";
/*     */   private static final String CURLY_OPEN_BRACKET = "{";
/*     */   private static final String CURLY_CLOSE_BRACKET = "}";
/*     */   private static final String NEW_LINE = "\n";
/*     */   private final String prefix;
/*     */   private final int indentationLevel;
/*     */   private final List<String> pathParts;
/*     */   private String result;
/*     */   
/*     */   public NbtOrderedStringFormatter() {
/*  65 */     this("    ", 0, Lists.newArrayList());
/*     */   }
/*     */   
/*     */   public NbtOrderedStringFormatter(String prefix, int indentationLevel, List<String> pathParts) {
/*  69 */     this.result = ""; this.prefix = prefix;
/*  70 */     this.indentationLevel = indentationLevel;
/*  71 */     this.pathParts = pathParts;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String apply(NbtElement element) {
/*  78 */     element.accept(this);
/*  79 */     return this.result;
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitString(NbtString element) {
/*  84 */     this.result = NbtString.escape(element.value());
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitByte(NbtByte element) {
/*  89 */     this.result = "" + element.value() + "b";
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitShort(NbtShort element) {
/*  94 */     this.result = "" + element.value() + "s";
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitInt(NbtInt element) {
/*  99 */     this.result = String.valueOf(element.value());
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitLong(NbtLong element) {
/* 104 */     this.result = "" + element.value() + "L";
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitFloat(NbtFloat element) {
/* 109 */     this.result = "" + element.value() + "f";
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitDouble(NbtDouble element) {
/* 114 */     this.result = "" + element.value() + "d";
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitByteArray(NbtByteArray element) {
/* 119 */     StringBuilder stringBuilder = (new StringBuilder("[")).append("B").append(";");
/* 120 */     byte[] bs = element.getByteArray();
/*     */     
/* 122 */     for (int i = 0; i < bs.length; i++) {
/* 123 */       stringBuilder.append(" ").append(bs[i]).append("B");
/* 124 */       if (i != bs.length - 1) {
/* 125 */         stringBuilder.append(ENTRY_SEPARATOR);
/*     */       }
/*     */     } 
/*     */     
/* 129 */     stringBuilder.append("]");
/* 130 */     this.result = stringBuilder.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitIntArray(NbtIntArray element) {
/* 135 */     StringBuilder stringBuilder = (new StringBuilder("[")).append("I").append(";");
/* 136 */     int[] is = element.getIntArray();
/*     */     
/* 138 */     for (int i = 0; i < is.length; i++) {
/* 139 */       stringBuilder.append(" ").append(is[i]);
/* 140 */       if (i != is.length - 1) {
/* 141 */         stringBuilder.append(ENTRY_SEPARATOR);
/*     */       }
/*     */     } 
/*     */     
/* 145 */     stringBuilder.append("]");
/* 146 */     this.result = stringBuilder.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitLongArray(NbtLongArray element) {
/* 151 */     String string = "L";
/* 152 */     StringBuilder stringBuilder = (new StringBuilder("[")).append("L").append(";");
/* 153 */     long[] ls = element.getLongArray();
/*     */     
/* 155 */     for (int i = 0; i < ls.length; i++) {
/* 156 */       stringBuilder.append(" ").append(ls[i]).append("L");
/* 157 */       if (i != ls.length - 1) {
/* 158 */         stringBuilder.append(ENTRY_SEPARATOR);
/*     */       }
/*     */     } 
/*     */     
/* 162 */     stringBuilder.append("]");
/* 163 */     this.result = stringBuilder.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitList(NbtList element) {
/* 168 */     if (element.isEmpty()) {
/* 169 */       this.result = "[]"; return;
/*     */     } 
/* 171 */     StringBuilder stringBuilder = new StringBuilder("[");
/* 172 */     pushPathPart("[]");
/* 173 */     String string = IGNORED_PATHS.contains(joinPath()) ? "" : this.prefix;
/* 174 */     if (!string.isEmpty()) {
/* 175 */       stringBuilder.append("\n");
/*     */     }
/*     */     
/* 178 */     for (int i = 0; i < element.size(); i++) {
/* 179 */       stringBuilder.append(Strings.repeat(string, this.indentationLevel + 1));
/* 180 */       stringBuilder.append((new NbtOrderedStringFormatter(string, this.indentationLevel + 1, this.pathParts)).apply(element.method_10534(i)));
/* 181 */       if (i != element.size() - 1) {
/* 182 */         stringBuilder.append(ENTRY_SEPARATOR).append(string.isEmpty() ? " " : "\n");
/*     */       }
/*     */     } 
/*     */     
/* 186 */     if (!string.isEmpty()) {
/* 187 */       stringBuilder.append("\n").append(Strings.repeat(string, this.indentationLevel));
/*     */     }
/*     */     
/* 190 */     stringBuilder.append("]");
/* 191 */     this.result = stringBuilder.toString();
/* 192 */     popPathPart();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitCompound(NbtCompound compound) {
/* 198 */     if (compound.isEmpty()) {
/* 199 */       this.result = "{}"; return;
/*     */     } 
/* 201 */     StringBuilder stringBuilder = new StringBuilder("{");
/* 202 */     pushPathPart("{}");
/* 203 */     String string = IGNORED_PATHS.contains(joinPath()) ? "" : this.prefix;
/* 204 */     if (!string.isEmpty()) {
/* 205 */       stringBuilder.append("\n");
/*     */     }
/*     */     
/* 208 */     Collection<String> collection = getSortedNames(compound);
/* 209 */     for (Iterator<String> iterator = collection.iterator(); iterator.hasNext(); ) {
/*     */ 
/*     */       
/* 212 */       String string2 = iterator.next();
/* 213 */       NbtElement nbtElement = compound.get(string2);
/* 214 */       pushPathPart(string2);
/* 215 */       stringBuilder.append(Strings.repeat(string, this.indentationLevel + 1))
/* 216 */         .append(escapeName(string2))
/* 217 */         .append(KEY_VALUE_SEPARATOR)
/* 218 */         .append(" ")
/* 219 */         .append((new NbtOrderedStringFormatter(string, this.indentationLevel + 1, this.pathParts)).apply(nbtElement));
/* 220 */       popPathPart();
/* 221 */       if (iterator.hasNext()) {
/* 222 */         stringBuilder.append(ENTRY_SEPARATOR).append(string.isEmpty() ? " " : "\n");
/*     */       }
/*     */     } 
/*     */     
/* 226 */     if (!string.isEmpty()) {
/* 227 */       stringBuilder.append("\n").append(Strings.repeat(string, this.indentationLevel));
/*     */     }
/*     */     
/* 230 */     stringBuilder.append("}");
/* 231 */     this.result = stringBuilder.toString();
/* 232 */     popPathPart();
/*     */   }
/*     */ 
/*     */   
/*     */   private void popPathPart() {
/* 237 */     this.pathParts.remove(this.pathParts.size() - 1);
/*     */   }
/*     */   
/*     */   private void pushPathPart(String part) {
/* 241 */     this.pathParts.add(part);
/*     */   }
/*     */   
/*     */   protected List<String> getSortedNames(NbtCompound compound) {
/* 245 */     Set<String> set = Sets.newHashSet(compound.getKeys());
/* 246 */     List<String> list = Lists.newArrayList();
/* 247 */     List<String> list2 = ENTRY_ORDER_OVERRIDES.get(joinPath());
/* 248 */     if (list2 != null) {
/* 249 */       for (String string : list2) {
/* 250 */         if (set.remove(string)) {
/* 251 */           list.add(string);
/*     */         }
/*     */       } 
/*     */       
/* 255 */       if (!set.isEmpty()) {
/* 256 */         Objects.requireNonNull(list); set.stream().sorted().forEach(list::add);
/*     */       } 
/*     */     } else {
/* 259 */       list.addAll(set);
/* 260 */       Collections.sort(list);
/*     */     } 
/*     */     
/* 263 */     return list;
/*     */   }
/*     */   
/*     */   public String joinPath() {
/* 267 */     return String.join(".", (Iterable)this.pathParts);
/*     */   }
/*     */   
/*     */   protected static String escapeName(String name) {
/* 271 */     return SIMPLE_NAME.matcher(name).matches() ? name : NbtString.escape(name);
/*     */   }
/*     */   
/*     */   public void visitEnd(NbtEnd element) {}
/*     */   
/*     */   static {
/*     */     ENTRY_ORDER_OVERRIDES = (Map<String, List<String>>)Util.make(Maps.newHashMap(), map -> {
/*     */           map.put("{}", Lists.newArrayList((Object[])new String[] { "DataVersion", "author", "size", "data", "entities", "palette", "palettes" }));
/*     */           map.put("{}.data.[].{}", Lists.newArrayList((Object[])new String[] { "pos", "state", "nbt" }));
/*     */           map.put("{}.entities.[].{}", Lists.newArrayList((Object[])new String[] { "blockPos", "pos" }));
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\visitor\NbtOrderedStringFormatter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */