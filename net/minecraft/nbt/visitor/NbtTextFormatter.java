/*     */ package net.minecraft.nbt.visitor;
/*     */ 
/*     */ import com.google.common.base.Strings;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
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
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Formatting;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NbtTextFormatter
/*     */   implements NbtElementVisitor
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int field_33271 = 8;
/*     */   private static final int field_51497 = 64;
/*     */   private static final int field_51921 = 128;
/*     */   private static final Formatting NAME_COLOR = Formatting.AQUA;
/*     */   private static final Formatting STRING_COLOR = Formatting.GREEN;
/*     */   private static final Formatting NUMBER_COLOR = Formatting.GOLD;
/*     */   private static final Formatting TYPE_SUFFIX_COLOR = Formatting.RED;
/*     */   private static final Pattern SIMPLE_NAME = Pattern.compile("[A-Za-z0-9._+-]+");
/*     */   private static final String SQUARE_OPEN_BRACKET = "[";
/*     */   private static final String SQUARE_CLOSE_BRACKET = "]";
/*     */   private static final String SEMICOLON = ";";
/*     */   private static final String SPACE = " ";
/*     */   private static final String CURLY_OPEN_BRACKET = "{";
/*     */   private static final String CURLY_CLOSE_BRACKET = "}";
/*     */   private static final String NEW_LINE = "\n";
/*     */   private static final String COLON_WITH_SPACE = ": ";
/*     */   private static final String ENTRY_SEPARATOR = String.valueOf(',');
/*     */   private static final String ENTRY_SEPARATOR_WITH_NEW_LINE = ENTRY_SEPARATOR + "\n";
/*     */   private static final String ENTRY_SEPARATOR_WITH_SPACE = ENTRY_SEPARATOR + " ";
/*     */   private static final Text ELLIPSIS = (Text)Text.literal("<...>").formatted(Formatting.GRAY);
/*     */   private static final Text BYTE_TYPE_SUFFIX = (Text)Text.literal("b").formatted(TYPE_SUFFIX_COLOR);
/*     */   private static final Text SHORT_TYPE_SUFFIX = (Text)Text.literal("s").formatted(TYPE_SUFFIX_COLOR);
/*     */   private static final Text INT_TYPE_SUFFIX = (Text)Text.literal("I").formatted(TYPE_SUFFIX_COLOR);
/*     */   private static final Text LONG_TYPE_SUFFIX = (Text)Text.literal("L").formatted(TYPE_SUFFIX_COLOR);
/*     */   private static final Text FLOAT_TYPE_SUFFIX = (Text)Text.literal("f").formatted(TYPE_SUFFIX_COLOR);
/*     */   private static final Text DOUBLE_TYPE_SUFFIX = (Text)Text.literal("d").formatted(TYPE_SUFFIX_COLOR);
/*     */   private static final Text ARRAY_BYTE_TYPE_SUFFIX = (Text)Text.literal("B").formatted(TYPE_SUFFIX_COLOR);
/*     */   private final String prefix;
/*     */   private int indentationLevel;
/*     */   private int depth;
/*     */   private final MutableText result;
/*     */   
/*     */   public NbtTextFormatter(String prefix) {
/*  70 */     this.result = Text.empty(); this.prefix = prefix;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Text apply(NbtElement element) {
/*  77 */     element.accept(this);
/*  78 */     return (Text)this.result;
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitString(NbtString element) {
/*  83 */     String string = NbtString.escape(element.value());
/*  84 */     String string2 = string.substring(0, 1);
/*  85 */     MutableText mutableText = Text.literal(string.substring(1, string.length() - 1)).formatted(STRING_COLOR);
/*  86 */     this.result.append(string2).append((Text)mutableText).append(string2);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitByte(NbtByte element) {
/*  91 */     this.result.append((Text)Text.literal(String.valueOf(element.value())).formatted(NUMBER_COLOR)).append(BYTE_TYPE_SUFFIX);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitShort(NbtShort element) {
/*  96 */     this.result.append((Text)Text.literal(String.valueOf(element.value())).formatted(NUMBER_COLOR)).append(SHORT_TYPE_SUFFIX);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitInt(NbtInt element) {
/* 101 */     this.result.append((Text)Text.literal(String.valueOf(element.value())).formatted(NUMBER_COLOR));
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitLong(NbtLong element) {
/* 106 */     this.result.append((Text)Text.literal(String.valueOf(element.value())).formatted(NUMBER_COLOR)).append(LONG_TYPE_SUFFIX);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitFloat(NbtFloat element) {
/* 111 */     this.result.append((Text)Text.literal(String.valueOf(element.value())).formatted(NUMBER_COLOR)).append(FLOAT_TYPE_SUFFIX);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitDouble(NbtDouble element) {
/* 116 */     this.result.append((Text)Text.literal(String.valueOf(element.value())).formatted(NUMBER_COLOR)).append(DOUBLE_TYPE_SUFFIX);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitByteArray(NbtByteArray element) {
/* 121 */     this.result.append("[").append(ARRAY_BYTE_TYPE_SUFFIX).append(";");
/* 122 */     byte[] bs = element.getByteArray();
/*     */     
/* 124 */     for (int i = 0; i < bs.length && i < 128; i++) {
/* 125 */       MutableText mutableText = Text.literal(String.valueOf(bs[i])).formatted(NUMBER_COLOR);
/* 126 */       this.result.append(" ").append((Text)mutableText).append(ARRAY_BYTE_TYPE_SUFFIX);
/* 127 */       if (i != bs.length - 1) {
/* 128 */         this.result.append(ENTRY_SEPARATOR);
/*     */       }
/*     */     } 
/*     */     
/* 132 */     if (bs.length > 128) {
/* 133 */       this.result.append(ELLIPSIS);
/*     */     }
/*     */     
/* 136 */     this.result.append("]");
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitIntArray(NbtIntArray element) {
/* 141 */     this.result.append("[").append(INT_TYPE_SUFFIX).append(";");
/* 142 */     int[] is = element.getIntArray();
/*     */     
/* 144 */     for (int i = 0; i < is.length && i < 128; i++) {
/* 145 */       this.result.append(" ").append((Text)Text.literal(String.valueOf(is[i])).formatted(NUMBER_COLOR));
/* 146 */       if (i != is.length - 1) {
/* 147 */         this.result.append(ENTRY_SEPARATOR);
/*     */       }
/*     */     } 
/*     */     
/* 151 */     if (is.length > 128) {
/* 152 */       this.result.append(ELLIPSIS);
/*     */     }
/*     */     
/* 155 */     this.result.append("]");
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitLongArray(NbtLongArray element) {
/* 160 */     this.result.append("[").append(LONG_TYPE_SUFFIX).append(";");
/* 161 */     long[] ls = element.getLongArray();
/*     */     
/* 163 */     for (int i = 0; i < ls.length && i < 128; i++) {
/* 164 */       MutableText mutableText = Text.literal(String.valueOf(ls[i])).formatted(NUMBER_COLOR);
/* 165 */       this.result.append(" ").append((Text)mutableText).append(LONG_TYPE_SUFFIX);
/* 166 */       if (i != ls.length - 1) {
/* 167 */         this.result.append(ENTRY_SEPARATOR);
/*     */       }
/*     */     } 
/*     */     
/* 171 */     if (ls.length > 128) {
/* 172 */       this.result.append(ELLIPSIS);
/*     */     }
/*     */     
/* 175 */     this.result.append("]");
/*     */   }
/*     */   
/*     */   private static boolean shouldIndent(NbtList list) {
/* 179 */     if (list.size() >= 8) {
/* 180 */       return false;
/*     */     }
/* 182 */     for (NbtElement nbtElement : list) {
/* 183 */       if (!(nbtElement instanceof net.minecraft.nbt.AbstractNbtNumber)) {
/* 184 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 188 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitList(NbtList element) {
/* 194 */     if (element.isEmpty()) {
/* 195 */       this.result.append("[]"); return;
/* 196 */     }  if (this.depth >= 64) {
/* 197 */       this.result.append("[").append(ELLIPSIS).append("]"); return;
/* 198 */     }  if (!shouldIndent(element)) {
/* 199 */       this.result.append("[");
/*     */       
/* 201 */       for (int i = 0; i < element.size(); i++) {
/* 202 */         if (i != 0) {
/* 203 */           this.result.append(ENTRY_SEPARATOR_WITH_SPACE);
/*     */         }
/*     */         
/* 206 */         formatSubElement(element.method_10534(i), false);
/*     */       } 
/*     */       
/* 209 */       this.result.append("]"); return;
/*     */     } 
/* 211 */     this.result.append("[");
/* 212 */     if (!this.prefix.isEmpty()) {
/* 213 */       this.result.append("\n");
/*     */     }
/*     */     
/* 216 */     String string = Strings.repeat(this.prefix, this.indentationLevel + 1);
/*     */     
/* 218 */     for (int j = 0; j < element.size() && j < 128; j++) {
/* 219 */       this.result.append(string);
/* 220 */       formatSubElement(element.method_10534(j), true);
/* 221 */       if (j != element.size() - 1) {
/* 222 */         this.result.append(this.prefix.isEmpty() ? ENTRY_SEPARATOR_WITH_SPACE : ENTRY_SEPARATOR_WITH_NEW_LINE);
/*     */       }
/*     */     } 
/*     */     
/* 226 */     if (element.size() > 128) {
/* 227 */       this.result.append(string).append(ELLIPSIS);
/*     */     }
/*     */     
/* 230 */     if (!this.prefix.isEmpty()) {
/* 231 */       this.result.append("\n" + Strings.repeat(this.prefix, this.indentationLevel));
/*     */     }
/*     */     
/* 234 */     this.result.append("]");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void visitCompound(NbtCompound compound) {
/* 240 */     if (compound.isEmpty()) {
/* 241 */       this.result.append("{}"); return;
/* 242 */     }  if (this.depth >= 64) {
/* 243 */       this.result.append("{").append(ELLIPSIS).append("}"); return;
/*     */     } 
/* 245 */     this.result.append("{");
/* 246 */     Collection<String> collection = compound.getKeys();
/* 247 */     if (LOGGER.isDebugEnabled()) {
/* 248 */       List<String> list = Lists.newArrayList(compound.getKeys());
/* 249 */       Collections.sort(list);
/* 250 */       collection = list;
/*     */     } 
/*     */     
/* 253 */     if (!this.prefix.isEmpty()) {
/* 254 */       this.result.append("\n");
/*     */     }
/*     */     
/* 257 */     String string = Strings.repeat(this.prefix, this.indentationLevel + 1);
/* 258 */     for (Iterator<String> iterator = collection.iterator(); iterator.hasNext(); ) {
/*     */ 
/*     */       
/* 261 */       String string2 = iterator.next();
/* 262 */       this.result.append(string).append(escapeName(string2)).append(": ");
/* 263 */       formatSubElement(compound.get(string2), true);
/* 264 */       if (iterator.hasNext()) {
/* 265 */         this.result.append(this.prefix.isEmpty() ? ENTRY_SEPARATOR_WITH_SPACE : ENTRY_SEPARATOR_WITH_NEW_LINE);
/*     */       }
/*     */     } 
/*     */     
/* 269 */     if (!this.prefix.isEmpty()) {
/* 270 */       this.result.append("\n" + Strings.repeat(this.prefix, this.indentationLevel));
/*     */     }
/*     */     
/* 273 */     this.result.append("}");
/*     */   }
/*     */ 
/*     */   
/*     */   private void formatSubElement(NbtElement element, boolean indent) {
/* 278 */     if (indent) {
/* 279 */       this.indentationLevel++;
/*     */     }
/*     */     
/* 282 */     this.depth++;
/*     */     
/*     */     try {
/* 285 */       element.accept(this);
/*     */     } finally {
/* 287 */       if (indent) {
/* 288 */         this.indentationLevel--;
/*     */       }
/*     */       
/* 291 */       this.depth--;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected static Text escapeName(String name) {
/* 296 */     if (SIMPLE_NAME.matcher(name).matches()) {
/* 297 */       return (Text)Text.literal(name).formatted(NAME_COLOR);
/*     */     }
/* 299 */     String string = NbtString.escape(name);
/* 300 */     String string2 = string.substring(0, 1);
/* 301 */     MutableText mutableText = Text.literal(string.substring(1, string.length() - 1)).formatted(NAME_COLOR);
/* 302 */     return (Text)Text.literal(string2).append((Text)mutableText).append(string2);
/*     */   }
/*     */   
/*     */   public void visitEnd(NbtEnd element) {}
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\visitor\NbtTextFormatter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */