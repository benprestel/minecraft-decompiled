/*     */ package net.minecraft.text;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.util.Language;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TranslatableTextContent
/*     */   implements TextContent
/*     */ {
/*  33 */   public static final Object[] EMPTY_ARGUMENTS = new Object[0]; private static final Codec<Object> OBJECT_ARGUMENT_CODEC = Codecs.BASIC_OBJECT.validate(TranslatableTextContent::validate); public static final TextContent.Type<TranslatableTextContent> TYPE = new TextContent.Type<>(CODEC, "translatable"); private static final StringVisitable LITERAL_PERCENT_SIGN = StringVisitable.plain("%"); private static final StringVisitable NULL_ARGUMENT = StringVisitable.plain("null"); private static final Pattern ARG_FORMAT = Pattern.compile("%(?:(\\d+)\\$)?([A-Za-z%]|$)"); static { ARGUMENT_CODEC = Codec.either(OBJECT_ARGUMENT_CODEC, TextCodecs.CODEC).xmap(either -> either.map((), ()), argument -> { Text text = (Text)argument; return (Function)((argument instanceof Text) ? Either.right(text) : Either.left(argument)); }); CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.STRING.fieldOf("translate").forGetter(()), (App)Codec.STRING.lenientOptionalFieldOf("fallback").forGetter(()), (App)ARGUMENT_CODEC.listOf().optionalFieldOf("with").forGetter(())).apply((Applicative)instance, TranslatableTextContent::of)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static DataResult<Object> validate(@Nullable Object object) {
/*  53 */     return !isPrimitive(object) ? DataResult.error(() -> "This value needs to be parsed as component") : DataResult.success(object);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isPrimitive(@Nullable Object argument) {
/*  63 */     return (argument instanceof Number || argument instanceof Boolean || argument instanceof String);
/*     */   }
/*     */   
/*     */   private static Optional<List<Object>> toOptionalList(Object[] args) {
/*  67 */     return (args.length == 0) ? Optional.<List<Object>>empty() : Optional.<List<Object>>of(Arrays.asList(args));
/*     */   }
/*     */   
/*     */   private static Object[] toArray(Optional<List<Object>> args) {
/*  71 */     return args.<Object[]>map(list -> list.isEmpty() ? EMPTY_ARGUMENTS : list.toArray()).orElse(EMPTY_ARGUMENTS);
/*     */   }
/*     */   
/*     */   private static TranslatableTextContent of(String key, Optional<String> fallback, Optional<List<Object>> args) {
/*  75 */     return new TranslatableTextContent(key, fallback.orElse(null), toArray(args));
/*     */   }
/*     */ 
/*     */   
/*  79 */   private List<StringVisitable> translations = (List<StringVisitable>)ImmutableList.of(); private static final Codec<Object> ARGUMENT_CODEC; public static final MapCodec<TranslatableTextContent> CODEC; private final String key; public TranslatableTextContent(String key, @Nullable String fallback, Object[] args) { this.key = key;
/*  80 */     this.fallback = fallback;
/*  81 */     this.args = args; }
/*     */    @Nullable
/*     */   private final String fallback; private final Object[] args; @Nullable
/*     */   private Language languageCache;
/*     */   public TextContent.Type<?> getType() {
/*  86 */     return TYPE;
/*     */   }
/*     */   
/*     */   private void updateTranslations() {
/*  90 */     Language language = Language.getInstance();
/*  91 */     if (language == this.languageCache)
/*  92 */       return;  this.languageCache = language;
/*  93 */     String string = (this.fallback != null) ? language.get(this.key, this.fallback) : language.get(this.key);
/*     */     
/*     */     try {
/*  96 */       ImmutableList.Builder<StringVisitable> builder = ImmutableList.builder();
/*  97 */       Objects.requireNonNull(builder); forEachPart(string, builder::add);
/*  98 */       this.translations = (List<StringVisitable>)builder.build();
/*  99 */     } catch (TranslationException translationException) {
/* 100 */       this.translations = (List<StringVisitable>)ImmutableList.of(StringVisitable.plain(string));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void forEachPart(String translation, Consumer<StringVisitable> partsConsumer) {
/* 106 */     Matcher matcher = ARG_FORMAT.matcher(translation);
/*     */     
/*     */     try {
/* 109 */       int i = 0;
/* 110 */       int j = 0;
/*     */       
/* 112 */       while (matcher.find(j)) {
/* 113 */         int k = matcher.start();
/* 114 */         int l = matcher.end();
/* 115 */         if (k > j) {
/* 116 */           String str = translation.substring(j, k);
/* 117 */           if (str.indexOf('%') != -1) {
/* 118 */             throw new IllegalArgumentException();
/*     */           }
/*     */           
/* 121 */           partsConsumer.accept(StringVisitable.plain(str));
/*     */         } 
/*     */         
/* 124 */         String string = matcher.group(2);
/* 125 */         String string2 = translation.substring(k, l);
/* 126 */         if ("%".equals(string) && "%%".equals(string2)) {
/* 127 */           partsConsumer.accept(LITERAL_PERCENT_SIGN);
/*     */         }
/* 129 */         else if ("s".equals(string)) {
/*     */ 
/*     */ 
/*     */           
/* 133 */           String string3 = matcher.group(1);
/* 134 */           int m = (string3 != null) ? (Integer.parseInt(string3) - 1) : i++;
/* 135 */           partsConsumer.accept(getArg(m));
/*     */         } else {
/*     */           throw new TranslationException(this, "Unsupported format: '" + string2 + "'");
/* 138 */         }  j = l;
/*     */       } 
/*     */       
/* 141 */       if (j < translation.length()) {
/* 142 */         String string4 = translation.substring(j);
/* 143 */         if (string4.indexOf('%') != -1) {
/* 144 */           throw new IllegalArgumentException();
/*     */         }
/*     */         
/* 147 */         partsConsumer.accept(StringVisitable.plain(string4));
/*     */       } 
/* 149 */     } catch (IllegalArgumentException illegalArgumentException) {
/* 150 */       throw new TranslationException(this, illegalArgumentException);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final StringVisitable getArg(int index) {
/* 155 */     if (index < 0 || index >= this.args.length)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 163 */       throw new TranslationException(this, index); } 
/*     */     Object object = this.args[index];
/*     */     if (object instanceof Text) {
/*     */       Text text = (Text)object;
/*     */       return text;
/*     */     } 
/* 169 */     return (object == null) ? NULL_ARGUMENT : StringVisitable.plain(object.toString()); } public <T> Optional<T> visit(StringVisitable.StyledVisitor<T> visitor, Style style) { updateTranslations();
/*     */     
/* 171 */     for (StringVisitable stringVisitable : this.translations) {
/* 172 */       Optional<T> optional = stringVisitable.visit(visitor, style);
/* 173 */       if (optional.isPresent()) {
/* 174 */         return optional;
/*     */       }
/*     */     } 
/*     */     
/* 178 */     return Optional.empty(); }
/*     */ 
/*     */ 
/*     */   
/*     */   public <T> Optional<T> visit(StringVisitable.Visitor<T> visitor) {
/* 183 */     updateTranslations();
/*     */     
/* 185 */     for (StringVisitable stringVisitable : this.translations) {
/* 186 */       Optional<T> optional = stringVisitable.visit(visitor);
/* 187 */       if (optional.isPresent()) {
/* 188 */         return optional;
/*     */       }
/*     */     } 
/*     */     
/* 192 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public MutableText parse(@Nullable ServerCommandSource source, @Nullable Entity sender, int depth) throws CommandSyntaxException {
/* 197 */     Object[] objects = new Object[this.args.length];
/*     */     
/* 199 */     for (int i = 0; i < objects.length; i++) {
/* 200 */       Object object = this.args[i];
/* 201 */       if (object instanceof Text) { Text text = (Text)object;
/* 202 */         objects[i] = Texts.parse(source, text, sender, depth); }
/*     */       else
/* 204 */       { objects[i] = object; }
/*     */     
/*     */     } 
/*     */     
/* 208 */     return MutableText.of(new TranslatableTextContent(this.key, this.fallback, objects));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: if_acmpne -> 7
/*     */     //   5: iconst_1
/*     */     //   6: ireturn
/*     */     //   7: aload_1
/*     */     //   8: instanceof net/minecraft/text/TranslatableTextContent
/*     */     //   11: ifeq -> 65
/*     */     //   14: aload_1
/*     */     //   15: checkcast net/minecraft/text/TranslatableTextContent
/*     */     //   18: astore_2
/*     */     //   19: aload_0
/*     */     //   20: getfield key : Ljava/lang/String;
/*     */     //   23: aload_2
/*     */     //   24: getfield key : Ljava/lang/String;
/*     */     //   27: invokestatic equals : (Ljava/lang/Object;Ljava/lang/Object;)Z
/*     */     //   30: ifeq -> 65
/*     */     //   33: aload_0
/*     */     //   34: getfield fallback : Ljava/lang/String;
/*     */     //   37: aload_2
/*     */     //   38: getfield fallback : Ljava/lang/String;
/*     */     //   41: invokestatic equals : (Ljava/lang/Object;Ljava/lang/Object;)Z
/*     */     //   44: ifeq -> 65
/*     */     //   47: aload_0
/*     */     //   48: getfield args : [Ljava/lang/Object;
/*     */     //   51: aload_2
/*     */     //   52: getfield args : [Ljava/lang/Object;
/*     */     //   55: invokestatic equals : ([Ljava/lang/Object;[Ljava/lang/Object;)Z
/*     */     //   58: ifeq -> 65
/*     */     //   61: iconst_1
/*     */     //   62: goto -> 66
/*     */     //   65: iconst_0
/*     */     //   66: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #212	-> 0
/*     */     //   #213	-> 5
/*     */     //   #217	-> 7
/*     */     //   #214	-> 14
/*     */     //   #215	-> 27
/*     */     //   #216	-> 41
/*     */     //   #217	-> 55
/*     */     //   #214	-> 66
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	67	0	this	Lnet/minecraft/text/TranslatableTextContent;
/*     */     //   0	67	1	o	Ljava/lang/Object;
/*     */     //   19	46	2	translatableTextContent	Lnet/minecraft/text/TranslatableTextContent;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 221 */     i = Objects.hashCode(this.key);
/* 222 */     i = 31 * i + Objects.hashCode(this.fallback);
/* 223 */     return 31 * i + Arrays.hashCode(this.args);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 227 */     return "translation{key='" + this.key + "'" + (
/*     */ 
/*     */       
/* 230 */       (this.fallback != null) ? (", fallback='" + this.fallback + "'") : "") + ", args=" + 
/*     */       
/* 232 */       Arrays.toString(this.args) + "}";
/*     */   }
/*     */ 
/*     */   
/*     */   public String getKey() {
/* 237 */     return this.key;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public String getFallback() {
/* 242 */     return this.fallback;
/*     */   }
/*     */   
/*     */   public Object[] getArgs() {
/* 246 */     return this.args;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\TranslatableTextContent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */