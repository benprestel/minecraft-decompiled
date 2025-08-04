/*     */ package net.minecraft.text;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.command.argument.NbtPathArgumentType;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtOps;
/*     */ import net.minecraft.nbt.NbtString;
/*     */ import net.minecraft.registry.RegistryOps;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class NbtTextContent implements TextContent {
/*  26 */   private static final Logger LOGGER = LogUtils.getLogger(); public static final MapCodec<NbtTextContent> CODEC; public static final TextContent.Type<NbtTextContent> TYPE = new TextContent.Type<>(CODEC, "nbt"); private final boolean interpret; private final Optional<Text> separator; private final String rawPath; private final NbtDataSource dataSource; @Nullable protected final NbtPathArgumentType.NbtPath path; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.STRING.fieldOf("nbt").forGetter(NbtTextContent::getPath), (App)Codec.BOOL.lenientOptionalFieldOf("interpret", Boolean.valueOf(false)).forGetter(NbtTextContent::shouldInterpret), (App)TextCodecs.CODEC.lenientOptionalFieldOf("separator").forGetter(NbtTextContent::getSeparator), (App)NbtDataSource.CODEC.forGetter(NbtTextContent::getDataSource)).apply((Applicative)instance, NbtTextContent::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NbtTextContent(String rawPath, boolean interpret, Optional<Text> separator, NbtDataSource dataSource) {
/*  43 */     this(rawPath, parsePath(rawPath), interpret, separator, dataSource);
/*     */   }
/*     */   
/*     */   private NbtTextContent(String rawPath, @Nullable NbtPathArgumentType.NbtPath path, boolean interpret, Optional<Text> separator, NbtDataSource dataSource) {
/*  47 */     this.rawPath = rawPath;
/*  48 */     this.path = path;
/*  49 */     this.interpret = interpret;
/*  50 */     this.separator = separator;
/*  51 */     this.dataSource = dataSource;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static NbtPathArgumentType.NbtPath parsePath(String rawPath) {
/*     */     try {
/*  57 */       return (new NbtPathArgumentType()).parse(new StringReader(rawPath));
/*  58 */     } catch (CommandSyntaxException commandSyntaxException) {
/*  59 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getPath() {
/*  64 */     return this.rawPath;
/*     */   }
/*     */   
/*     */   public boolean shouldInterpret() {
/*  68 */     return this.interpret;
/*     */   }
/*     */   
/*     */   public Optional<Text> getSeparator() {
/*  72 */     return this.separator;
/*     */   }
/*     */   
/*     */   public NbtDataSource getDataSource() {
/*  76 */     return this.dataSource;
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
/*     */     //   8: instanceof net/minecraft/text/NbtTextContent
/*     */     //   11: ifeq -> 78
/*     */     //   14: aload_1
/*     */     //   15: checkcast net/minecraft/text/NbtTextContent
/*     */     //   18: astore_2
/*     */     //   19: aload_0
/*     */     //   20: getfield dataSource : Lnet/minecraft/text/NbtDataSource;
/*     */     //   23: aload_2
/*     */     //   24: getfield dataSource : Lnet/minecraft/text/NbtDataSource;
/*     */     //   27: invokeinterface equals : (Ljava/lang/Object;)Z
/*     */     //   32: ifeq -> 78
/*     */     //   35: aload_0
/*     */     //   36: getfield separator : Ljava/util/Optional;
/*     */     //   39: aload_2
/*     */     //   40: getfield separator : Ljava/util/Optional;
/*     */     //   43: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   46: ifeq -> 78
/*     */     //   49: aload_0
/*     */     //   50: getfield interpret : Z
/*     */     //   53: aload_2
/*     */     //   54: getfield interpret : Z
/*     */     //   57: if_icmpne -> 78
/*     */     //   60: aload_0
/*     */     //   61: getfield rawPath : Ljava/lang/String;
/*     */     //   64: aload_2
/*     */     //   65: getfield rawPath : Ljava/lang/String;
/*     */     //   68: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   71: ifeq -> 78
/*     */     //   74: iconst_1
/*     */     //   75: goto -> 79
/*     */     //   78: iconst_0
/*     */     //   79: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #80	-> 0
/*     */     //   #81	-> 5
/*     */     //   #86	-> 7
/*     */     //   #82	-> 14
/*     */     //   #83	-> 27
/*     */     //   #84	-> 43
/*     */     //   #86	-> 68
/*     */     //   #82	-> 79
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	80	0	this	Lnet/minecraft/text/NbtTextContent;
/*     */     //   0	80	1	o	Ljava/lang/Object;
/*     */     //   19	59	2	nbtTextContent	Lnet/minecraft/text/NbtTextContent;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  90 */     i = this.interpret ? 1 : 0;
/*  91 */     i = 31 * i + this.separator.hashCode();
/*  92 */     i = 31 * i + this.rawPath.hashCode();
/*  93 */     return 31 * i + this.dataSource.hashCode();
/*     */   }
/*     */   
/*     */   public String toString() {
/*  97 */     return "nbt{" + String.valueOf(this.dataSource) + ", interpreting=" + this.interpret + ", separator=" + String.valueOf(this.separator) + "}";
/*     */   }
/*     */ 
/*     */   
/*     */   public MutableText parse(@Nullable ServerCommandSource source, @Nullable Entity sender, int depth) throws CommandSyntaxException {
/* 102 */     if (source == null || this.path == null)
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 129 */       return Text.empty(); }  Stream<NbtElement> stream = this.dataSource.get(source).flatMap(nbt -> { try { return this.path.get((NbtElement)nbt).stream(); } catch (CommandSyntaxException commandSyntaxException) { return Stream.empty(); } 
/*     */         }); if (this.interpret) { RegistryOps<NbtElement> registryOps = source.getRegistryManager().getOps((DynamicOps)NbtOps.INSTANCE); Text text = (Text)DataFixUtils.orElse(Texts.parse(source, this.separator, sender, depth), Texts.DEFAULT_SEPARATOR_TEXT); return stream.<MutableText>flatMap(nbt -> { try { Text text = (Text)TextCodecs.CODEC.parse((DynamicOps)registryOps, nbt).getOrThrow(); return Stream.of(Texts.parse(serverCommandSource, text, entity, i)); }
/*     */             catch (Exception exception) { LOGGER.warn("Failed to parse component: {}", nbt, exception); return Stream.of(new MutableText[0]); }
/*     */           
/*     */           }).reduce((accumulator, current) -> accumulator.append(text).append(current)).orElseGet(Text::empty); }
/* 134 */      Stream<String> stream2 = stream.map(NbtTextContent::asString); return Texts.parse(source, this.separator, sender, depth).<MutableText>map(text -> (MutableText)stream.map(Text::literal).reduce(()).orElseGet(Text::empty)).orElseGet(() -> Text.literal(stream.collect(Collectors.joining(", ")))); } private static String asString(NbtElement nbt) { if (nbt instanceof NbtString) { NbtString nbtString = (NbtString)nbt; try { String str; return str = nbtString.value(); } catch (Throwable throwable) { throw new MatchException(throwable.toString(), throwable); }  }  return nbt.toString(); }
/*     */ 
/*     */ 
/*     */   
/*     */   public TextContent.Type<?> getType() {
/* 139 */     return TYPE;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\NbtTextContent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */