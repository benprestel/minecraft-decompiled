/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.google.common.collect.Iterables;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.nbt.AbstractNbtList;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtHelper;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import net.minecraft.nbt.StringNbtReader;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.text.Text;
/*     */ import org.apache.commons.lang3.mutable.MutableBoolean;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NbtPathArgumentType
/*     */   implements ArgumentType<NbtPathArgumentType.NbtPath>
/*     */ {
/*  41 */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "foo", "foo.bar", "foo[0]", "[0]", "[]", "{foo=bar}" }); public static final SimpleCommandExceptionType INVALID_PATH_NODE_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("arguments.nbtpath.node.invalid")); public static final SimpleCommandExceptionType TOO_DEEP_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("arguments.nbtpath.too_deep")); public static final DynamicCommandExceptionType NOTHING_FOUND_EXCEPTION; static final DynamicCommandExceptionType EXPECTED_LIST_EXCEPTION; static final DynamicCommandExceptionType INVALID_INDEX_EXCEPTION; private static final char LEFT_SQUARE_BRACKET = '['; private static final char RIGHT_SQUARE_BRACKET = ']'; private static final char LEFT_CURLY_BRACKET = '{'; private static final char RIGHT_CURLY_BRACKET = '}'; private static final char DOUBLE_QUOTE = '"'; private static final char SINGLE_QUOTE = '\''; static { NOTHING_FOUND_EXCEPTION = new DynamicCommandExceptionType(path -> Text.stringifiedTranslatable("arguments.nbtpath.nothing_found", new Object[] { path }));
/*     */ 
/*     */     
/*  44 */     EXPECTED_LIST_EXCEPTION = new DynamicCommandExceptionType(nbt -> Text.stringifiedTranslatable("commands.data.modify.expected_list", new Object[] { nbt }));
/*     */ 
/*     */     
/*  47 */     INVALID_INDEX_EXCEPTION = new DynamicCommandExceptionType(index -> Text.stringifiedTranslatable("commands.data.modify.invalid_index", new Object[] { index })); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NbtPathArgumentType nbtPath() {
/*  57 */     return new NbtPathArgumentType();
/*     */   }
/*     */   
/*     */   public static NbtPath getNbtPath(CommandContext<ServerCommandSource> context, String name) {
/*  61 */     return (NbtPath)context.getArgument(name, NbtPath.class);
/*     */   }
/*     */   
/*     */   public NbtPath parse(StringReader stringReader) throws CommandSyntaxException {
/*  65 */     List<PathNode> list = Lists.newArrayList();
/*  66 */     int i = stringReader.getCursor();
/*  67 */     Object2IntOpenHashMap object2IntOpenHashMap = new Object2IntOpenHashMap();
/*  68 */     boolean bl = true;
/*     */     
/*  70 */     while (stringReader.canRead() && stringReader.peek() != ' ') {
/*  71 */       PathNode pathNode = parseNode(stringReader, bl);
/*  72 */       list.add(pathNode);
/*  73 */       object2IntOpenHashMap.put(pathNode, stringReader.getCursor() - i);
/*  74 */       bl = false;
/*  75 */       if (stringReader.canRead()) {
/*  76 */         char c = stringReader.peek();
/*  77 */         if (c != ' ' && c != '[' && c != '{') {
/*  78 */           stringReader.expect('.');
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  84 */     return new NbtPath(stringReader.getString().substring(i, stringReader.getCursor()), list.<PathNode>toArray(new PathNode[0]), (Object2IntMap<PathNode>)object2IntOpenHashMap);
/*     */   }
/*     */   private static PathNode parseNode(StringReader reader, boolean root) throws CommandSyntaxException {
/*     */     NbtCompound nbtCompound;
/*     */     int i;
/*     */     NbtCompound nbtCompound2;
/*     */     int j;
/*  91 */     switch (reader.peek())
/*     */     
/*     */     { 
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
/*     */       case '{':
/* 110 */         if (!root) {
/* 111 */           throw INVALID_PATH_NODE_EXCEPTION.createWithContext(reader);
/*     */         }
/*     */         
/* 114 */         nbtCompound = StringNbtReader.readCompoundAsArgument(reader);
/*     */       case '[': reader.skip(); i = reader.peek(); nbtCompound2 = StringNbtReader.readCompoundAsArgument(reader); reader.expect(']'); reader.skip(); j = reader.readInt(); reader.expect(']'); return (i == 123) ? new FilteredListElementNode(nbtCompound2) : ((i == 93) ? AllListElementNode.INSTANCE : new IndexedListElementNode(j));
/*     */       case '"': case '\'':
/* 117 */        }  return readCompoundChildNode(reader, readName(reader));
/*     */   }
/*     */ 
/*     */   
/*     */   private static PathNode readCompoundChildNode(StringReader reader, String name) throws CommandSyntaxException {
/* 122 */     if (name.isEmpty())
/* 123 */       throw INVALID_PATH_NODE_EXCEPTION.createWithContext(reader); 
/* 124 */     if (reader.canRead() && reader.peek() == '{') {
/* 125 */       NbtCompound nbtCompound = StringNbtReader.readCompoundAsArgument(reader);
/* 126 */       return new FilteredNamedNode(name, nbtCompound);
/*     */     } 
/* 128 */     return new NamedNode(name);
/*     */   }
/*     */ 
/*     */   
/*     */   private static String readName(StringReader reader) throws CommandSyntaxException {
/* 133 */     int i = reader.getCursor();
/*     */     
/* 135 */     while (reader.canRead() && isNameCharacter(reader.peek())) {
/* 136 */       reader.skip();
/*     */     }
/*     */     
/* 139 */     if (reader.getCursor() == i) {
/* 140 */       throw INVALID_PATH_NODE_EXCEPTION.createWithContext(reader);
/*     */     }
/* 142 */     return reader.getString().substring(i, reader.getCursor());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Collection<String> getExamples() {
/* 148 */     return EXAMPLES;
/*     */   }
/*     */   
/*     */   private static boolean isNameCharacter(char c) {
/* 152 */     return (c != ' ' && c != '"' && c != '\'' && c != '[' && c != ']' && c != '.' && c != '{' && c != '}');
/*     */   }
/*     */   
/*     */   static Predicate<NbtElement> getPredicate(NbtCompound filter) {
/* 156 */     return nbt -> NbtHelper.matches((NbtElement)nbtCompound, nbt, true);
/*     */   }
/*     */ 
/*     */   
/*     */   private static class AllListElementNode
/*     */     implements PathNode
/*     */   {
/*     */     public static final AllListElementNode INSTANCE = new AllListElementNode();
/*     */ 
/*     */     
/*     */     public void get(NbtElement current, List<NbtElement> results) {
/* 167 */       if (current instanceof AbstractNbtList) { AbstractNbtList abstractNbtList = (AbstractNbtList)current;
/* 168 */         Iterables.addAll(results, (Iterable)abstractNbtList); }
/*     */     
/*     */     }
/*     */ 
/*     */     
/*     */     public void getOrInit(NbtElement current, Supplier<NbtElement> source, List<NbtElement> results) {
/* 174 */       if (current instanceof AbstractNbtList) { AbstractNbtList abstractNbtList = (AbstractNbtList)current;
/* 175 */         if (abstractNbtList.isEmpty()) {
/* 176 */           NbtElement nbtElement = source.get();
/* 177 */           if (abstractNbtList.addElement(0, nbtElement)) {
/* 178 */             results.add(nbtElement);
/*     */           }
/*     */         } else {
/* 181 */           Iterables.addAll(results, (Iterable)abstractNbtList);
/*     */         }  }
/*     */     
/*     */     }
/*     */ 
/*     */     
/*     */     public NbtElement init() {
/* 188 */       return (NbtElement)new NbtList();
/*     */     }
/*     */ 
/*     */     
/*     */     public int set(NbtElement current, Supplier<NbtElement> source) {
/* 193 */       if (current instanceof AbstractNbtList) { AbstractNbtList abstractNbtList = (AbstractNbtList)current;
/*     */ 
/*     */         
/* 196 */         int i = abstractNbtList.size();
/* 197 */         if (i == 0) {
/* 198 */           abstractNbtList.addElement(0, source.get());
/* 199 */           return 1;
/*     */         } 
/* 201 */         NbtElement nbtElement = source.get();
/* 202 */         Objects.requireNonNull(nbtElement); int j = i - (int)abstractNbtList.stream().filter(nbtElement::equals).count();
/* 203 */         if (j == 0) {
/* 204 */           return 0;
/*     */         }
/* 206 */         abstractNbtList.clear();
/* 207 */         if (!abstractNbtList.addElement(0, nbtElement)) {
/* 208 */           return 0;
/*     */         }
/* 210 */         for (int k = 1; k < i; k++) {
/* 211 */           abstractNbtList.addElement(k, source.get());
/*     */         }
/*     */         
/* 214 */         return j; }
/*     */       
/*     */       return 0;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int clear(NbtElement current) {
/* 223 */       if (current instanceof AbstractNbtList) { AbstractNbtList abstractNbtList = (AbstractNbtList)current;
/* 224 */         int i = abstractNbtList.size();
/* 225 */         if (i > 0) {
/* 226 */           abstractNbtList.clear();
/* 227 */           return i;
/*     */         }  }
/*     */ 
/*     */       
/* 231 */       return 0;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class FilteredListElementNode implements PathNode {
/*     */     private final NbtCompound filter;
/*     */     private final Predicate<NbtElement> predicate;
/*     */     
/*     */     public FilteredListElementNode(NbtCompound filter) {
/* 240 */       this.filter = filter;
/* 241 */       this.predicate = NbtPathArgumentType.getPredicate(filter);
/*     */     }
/*     */ 
/*     */     
/*     */     public void get(NbtElement current, List<NbtElement> results) {
/* 246 */       if (current instanceof NbtList) { NbtList nbtList = (NbtList)current;
/* 247 */         Objects.requireNonNull(results); nbtList.stream().filter(this.predicate).forEach(results::add); }
/*     */     
/*     */     }
/*     */ 
/*     */     
/*     */     public void getOrInit(NbtElement current, Supplier<NbtElement> source, List<NbtElement> results) {
/* 253 */       MutableBoolean mutableBoolean = new MutableBoolean();
/* 254 */       if (current instanceof NbtList) { NbtList nbtList = (NbtList)current;
/* 255 */         nbtList.stream().filter(this.predicate).forEach(nbt -> {
/*     */               list.add(nbt);
/*     */               mutableBoolean.setTrue();
/*     */             });
/* 259 */         if (mutableBoolean.isFalse()) {
/* 260 */           NbtCompound nbtCompound = this.filter.copy();
/* 261 */           nbtList.add(nbtCompound);
/* 262 */           results.add(nbtCompound);
/*     */         }  }
/*     */     
/*     */     }
/*     */ 
/*     */     
/*     */     public NbtElement init() {
/* 269 */       return (NbtElement)new NbtList();
/*     */     }
/*     */ 
/*     */     
/*     */     public int set(NbtElement current, Supplier<NbtElement> source) {
/* 274 */       int i = 0;
/* 275 */       if (current instanceof NbtList) { NbtList nbtList = (NbtList)current;
/* 276 */         int j = nbtList.size();
/* 277 */         if (j == 0) {
/* 278 */           nbtList.add(source.get());
/* 279 */           i++;
/*     */         } else {
/* 281 */           for (int k = 0; k < j; k++) {
/* 282 */             NbtElement nbtElement = nbtList.method_10534(k);
/* 283 */             if (this.predicate.test(nbtElement)) {
/* 284 */               NbtElement nbtElement2 = source.get();
/* 285 */               if (!nbtElement2.equals(nbtElement) && nbtList.setElement(k, nbtElement2)) {
/* 286 */                 i++;
/*     */               }
/*     */             } 
/*     */           } 
/*     */         }  }
/*     */ 
/*     */       
/* 293 */       return i;
/*     */     }
/*     */ 
/*     */     
/*     */     public int clear(NbtElement current) {
/* 298 */       int i = 0;
/* 299 */       if (current instanceof NbtList) { NbtList nbtList = (NbtList)current;
/* 300 */         for (int j = nbtList.size() - 1; j >= 0; j--) {
/* 301 */           if (this.predicate.test(nbtList.method_10534(j))) {
/* 302 */             nbtList.method_10536(j);
/* 303 */             i++;
/*     */           } 
/*     */         }  }
/*     */ 
/*     */       
/* 308 */       return i;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class FilteredNamedNode implements PathNode {
/*     */     private final String name;
/*     */     private final NbtCompound filter;
/*     */     private final Predicate<NbtElement> predicate;
/*     */     
/*     */     public FilteredNamedNode(String name, NbtCompound filter) {
/* 318 */       this.name = name;
/* 319 */       this.filter = filter;
/* 320 */       this.predicate = NbtPathArgumentType.getPredicate(filter);
/*     */     }
/*     */ 
/*     */     
/*     */     public void get(NbtElement current, List<NbtElement> results) {
/* 325 */       if (current instanceof NbtCompound) {
/* 326 */         NbtElement nbtElement = ((NbtCompound)current).get(this.name);
/* 327 */         if (this.predicate.test(nbtElement)) {
/* 328 */           results.add(nbtElement);
/*     */         }
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void getOrInit(NbtElement current, Supplier<NbtElement> source, List<NbtElement> results) {
/* 335 */       if (current instanceof NbtCompound) { NbtCompound nbtCompound1, nbtCompound = (NbtCompound)current;
/* 336 */         NbtElement nbtElement = nbtCompound.get(this.name);
/* 337 */         if (nbtElement == null) {
/* 338 */           nbtCompound1 = this.filter.copy();
/* 339 */           nbtCompound.put(this.name, (NbtElement)nbtCompound1);
/* 340 */           results.add(nbtCompound1);
/* 341 */         } else if (this.predicate.test(nbtCompound1)) {
/* 342 */           results.add(nbtCompound1);
/*     */         }  }
/*     */     
/*     */     }
/*     */ 
/*     */     
/*     */     public NbtElement init() {
/* 349 */       return (NbtElement)new NbtCompound();
/*     */     }
/*     */ 
/*     */     
/*     */     public int set(NbtElement current, Supplier<NbtElement> source) {
/* 354 */       if (current instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)current;
/* 355 */         NbtElement nbtElement = nbtCompound.get(this.name);
/* 356 */         if (this.predicate.test(nbtElement)) {
/* 357 */           NbtElement nbtElement2 = source.get();
/* 358 */           if (!nbtElement2.equals(nbtElement)) {
/* 359 */             nbtCompound.put(this.name, nbtElement2);
/* 360 */             return 1;
/*     */           } 
/*     */         }  }
/*     */ 
/*     */       
/* 365 */       return 0;
/*     */     }
/*     */ 
/*     */     
/*     */     public int clear(NbtElement current) {
/* 370 */       if (current instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)current;
/* 371 */         NbtElement nbtElement = nbtCompound.get(this.name);
/* 372 */         if (this.predicate.test(nbtElement)) {
/* 373 */           nbtCompound.remove(this.name);
/* 374 */           return 1;
/*     */         }  }
/*     */ 
/*     */       
/* 378 */       return 0;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class FilteredRootNode implements PathNode {
/*     */     private final Predicate<NbtElement> matcher;
/*     */     
/*     */     public FilteredRootNode(NbtCompound filter) {
/* 386 */       this.matcher = NbtPathArgumentType.getPredicate(filter);
/*     */     }
/*     */ 
/*     */     
/*     */     public void get(NbtElement current, List<NbtElement> results) {
/* 391 */       if (current instanceof NbtCompound && this.matcher.test(current)) {
/* 392 */         results.add(current);
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     public void getOrInit(NbtElement current, Supplier<NbtElement> source, List<NbtElement> results) {
/* 398 */       get(current, results);
/*     */     }
/*     */ 
/*     */     
/*     */     public NbtElement init() {
/* 403 */       return (NbtElement)new NbtCompound();
/*     */     }
/*     */ 
/*     */     
/*     */     public int set(NbtElement current, Supplier<NbtElement> source) {
/* 408 */       return 0;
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
/*     */     public int clear(NbtElement current)
/*     */     {
/* 753 */       return 0; } } private static class IndexedListElementNode implements PathNode { private final int index; public IndexedListElementNode(int index) { this.index = index; } public void get(NbtElement current, List<NbtElement> results) { if (current instanceof AbstractNbtList) { AbstractNbtList abstractNbtList = (AbstractNbtList)current; int i = abstractNbtList.size(); int j = (this.index < 0) ? (i + this.index) : this.index; if (0 <= j && j < i) results.add(abstractNbtList.method_10534(j));  }  } public void getOrInit(NbtElement current, Supplier<NbtElement> source, List<NbtElement> results) { get(current, results); } public NbtElement init() { return (NbtElement)new NbtList(); } public int set(NbtElement current, Supplier<NbtElement> source) { if (current instanceof AbstractNbtList) { AbstractNbtList abstractNbtList = (AbstractNbtList)current; int i = abstractNbtList.size(); int j = (this.index < 0) ? (i + this.index) : this.index; if (0 <= j && j < i) { NbtElement nbtElement = abstractNbtList.method_10534(j); NbtElement nbtElement2 = source.get(); if (!nbtElement2.equals(nbtElement) && abstractNbtList.setElement(j, nbtElement2)) return 1;  }  }  return 0; } public int clear(NbtElement current) { if (current instanceof AbstractNbtList) { AbstractNbtList abstractNbtList = (AbstractNbtList)current; int i = abstractNbtList.size(); int j = (this.index < 0) ? (i + this.index) : this.index; if (0 <= j && j < i) { abstractNbtList.method_10536(j); return 1; }  }  return 0; } } private static class NamedNode implements PathNode { private final String name; public NamedNode(String name) { this.name = name; } public void get(NbtElement current, List<NbtElement> results) { if (current instanceof NbtCompound) { NbtElement nbtElement = ((NbtCompound)current).get(this.name); if (nbtElement != null) results.add(nbtElement);  }  } public void getOrInit(NbtElement current, Supplier<NbtElement> source, List<NbtElement> results) { if (current instanceof NbtCompound) { NbtElement nbtElement; NbtCompound nbtCompound = (NbtCompound)current; if (nbtCompound.contains(this.name)) { nbtElement = nbtCompound.get(this.name); } else { nbtElement = source.get(); nbtCompound.put(this.name, nbtElement); }  results.add(nbtElement); }  } public NbtElement init() { return (NbtElement)new NbtCompound(); } public int set(NbtElement current, Supplier<NbtElement> source) { if (current instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)current; NbtElement nbtElement = source.get(); NbtElement nbtElement2 = nbtCompound.put(this.name, nbtElement); if (!nbtElement.equals(nbtElement2)) return 1;  }  return 0; } public int clear(NbtElement current) { if (current instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)current; if (nbtCompound.contains(this.name)) { nbtCompound.remove(this.name); return 1; }  }  return 0; } } public static class NbtPath { private final String string; private final Object2IntMap<NbtPathArgumentType.PathNode> nodeEndIndices; private final NbtPathArgumentType.PathNode[] nodes; public static final Codec<NbtPath> CODEC; public static NbtPath parse(String path) throws CommandSyntaxException { return (new NbtPathArgumentType()).parse(new StringReader(path)); } public NbtPath(String string, NbtPathArgumentType.PathNode[] nodes, Object2IntMap<NbtPathArgumentType.PathNode> nodeEndIndices) { this.string = string; this.nodes = nodes; this.nodeEndIndices = nodeEndIndices; } public List<NbtElement> get(NbtElement element) throws CommandSyntaxException { List<NbtElement> list = Collections.singletonList(element); for (NbtPathArgumentType.PathNode pathNode : this.nodes) { list = pathNode.get(list); if (list.isEmpty()) throw createNothingFoundException(pathNode);  }  return list; } public int count(NbtElement element) { List<NbtElement> list = Collections.singletonList(element); for (NbtPathArgumentType.PathNode pathNode : this.nodes) { list = pathNode.get(list); if (list.isEmpty()) return 0;  }  return list.size(); } private List<NbtElement> getTerminals(NbtElement start) throws CommandSyntaxException { List<NbtElement> list = Collections.singletonList(start); for (int i = 0; i < this.nodes.length - 1; i++) { NbtPathArgumentType.PathNode pathNode = this.nodes[i]; int j = i + 1; Objects.requireNonNull(this.nodes[j]); list = pathNode.getOrInit(list, this.nodes[j]::init); if (list.isEmpty()) throw createNothingFoundException(pathNode);  }  return list; } public List<NbtElement> getOrInit(NbtElement element, Supplier<NbtElement> source) throws CommandSyntaxException { List<NbtElement> list = getTerminals(element); NbtPathArgumentType.PathNode pathNode = this.nodes[this.nodes.length - 1]; return pathNode.getOrInit(list, source); } private static int forEach(List<NbtElement> elements, Function<NbtElement, Integer> operation) { return ((Integer)elements.stream().<Integer>map(operation).reduce(Integer.valueOf(0), (a, b) -> Integer.valueOf(a.intValue() + b.intValue()))).intValue(); } public static boolean isTooDeep(NbtElement element, int depth) { if (depth >= 512) return true;  if (element instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)element; for (NbtElement nbtElement : nbtCompound.values()) { if (isTooDeep(nbtElement, depth + 1)) return true;  }  } else if (element instanceof NbtList) { NbtList nbtList = (NbtList)element; for (NbtElement nbtElement : nbtList) { if (isTooDeep(nbtElement, depth + 1)) return true;  }  }  return false; } public int put(NbtElement element, NbtElement source) throws CommandSyntaxException { if (isTooDeep(source, getDepth())) throw NbtPathArgumentType.TOO_DEEP_EXCEPTION.create();  NbtElement nbtElement = source.copy(); List<NbtElement> list = getTerminals(element); if (list.isEmpty()) return 0;  NbtPathArgumentType.PathNode pathNode = this.nodes[this.nodes.length - 1]; MutableBoolean mutableBoolean = new MutableBoolean(false); return forEach(list, nbt -> Integer.valueOf(pathNode.set(nbt, ()))); } private int getDepth() { return this.nodes.length; } public int insert(int index, NbtCompound compound, List<NbtElement> elements) throws CommandSyntaxException { List<NbtElement> list = new ArrayList<>(elements.size()); for (NbtElement nbtElement : elements) { NbtElement nbtElement2 = nbtElement.copy(); list.add(nbtElement2); if (isTooDeep(nbtElement2, getDepth())) throw NbtPathArgumentType.TOO_DEEP_EXCEPTION.create();  }  Collection<NbtElement> collection = getOrInit((NbtElement)compound, NbtList::new); int i = 0; boolean bl = false; for (NbtElement nbtElement3 : collection) { AbstractNbtList abstractNbtList; if (nbtElement3 instanceof AbstractNbtList) { abstractNbtList = (AbstractNbtList)nbtElement3; } else { throw NbtPathArgumentType.EXPECTED_LIST_EXCEPTION.create(nbtElement3); }  boolean bl2 = false; int j = (index < 0) ? (abstractNbtList.size() + index + 1) : index; for (NbtElement nbtElement4 : list) { try { if (abstractNbtList.addElement(j, bl ? nbtElement4.copy() : nbtElement4)) { j++; bl2 = true; }  } catch (IndexOutOfBoundsException indexOutOfBoundsException) { throw NbtPathArgumentType.INVALID_INDEX_EXCEPTION.create(Integer.valueOf(j)); }  }  bl = true; i += bl2 ? 1 : 0; }  return i; } public int remove(NbtElement element) { List<NbtElement> list = Collections.singletonList(element); for (int i = 0; i < this.nodes.length - 1; i++) list = this.nodes[i].get(list);  NbtPathArgumentType.PathNode pathNode = this.nodes[this.nodes.length - 1]; Objects.requireNonNull(pathNode); return forEach(list, pathNode::clear); } private CommandSyntaxException createNothingFoundException(NbtPathArgumentType.PathNode node) { int i = this.nodeEndIndices.getInt(node); return NbtPathArgumentType.NOTHING_FOUND_EXCEPTION.create(this.string.substring(0, i)); } public String toString() { return this.string; } public String getString() { return this.string; } static { CODEC = Codec.STRING.comapFlatMap(path -> { try { NbtPath nbtPath = (new NbtPathArgumentType()).parse(new StringReader(path)); return (Function)DataResult.success(nbtPath); } catch (CommandSyntaxException commandSyntaxException) { return (Function)DataResult.error(()); }  }NbtPath::getString); } } private static interface PathNode { default List<NbtElement> process(List<NbtElement> elements, BiConsumer<NbtElement, List<NbtElement>> action) { List<NbtElement> list = Lists.newArrayList(); for (NbtElement nbtElement : elements) action.accept(nbtElement, list);  return list; }
/*     */ 
/*     */     
/*     */     default List<NbtElement> get(List<NbtElement> elements) {
/*     */       return process(elements, this::get);
/*     */     }
/*     */     
/*     */     default List<NbtElement> getOrInit(List<NbtElement> elements, Supplier<NbtElement> supplier) {
/*     */       return process(elements, (current, results) -> getOrInit(current, supplier, results));
/*     */     }
/*     */     
/*     */     void get(NbtElement param1NbtElement, List<NbtElement> param1List);
/*     */     
/*     */     void getOrInit(NbtElement param1NbtElement, Supplier<NbtElement> param1Supplier, List<NbtElement> param1List);
/*     */     
/*     */     NbtElement init();
/*     */     
/*     */     int set(NbtElement param1NbtElement, Supplier<NbtElement> param1Supplier);
/*     */     
/*     */     int clear(NbtElement param1NbtElement); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\NbtPathArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */