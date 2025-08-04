/*     */ package net.minecraft.text;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.JsonOps;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.MapDecoder;
/*     */ import com.mojang.serialization.MapEncoder;
/*     */ import com.mojang.serialization.MapLike;
/*     */ import com.mojang.serialization.RecordBuilder;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.RegistryOps;
/*     */ import net.minecraft.util.JsonHelper;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ 
/*     */ public class TextCodecs {
/*     */   public static final Codec<Text> CODEC = Codec.recursive("Component", TextCodecs::createCodec);
/*     */   public static final PacketCodec<RegistryByteBuf, Text> REGISTRY_PACKET_CODEC = PacketCodecs.registryCodec(CODEC);
/*     */   public static final PacketCodec<RegistryByteBuf, Optional<Text>> OPTIONAL_PACKET_CODEC = REGISTRY_PACKET_CODEC.collect(PacketCodecs::optional);
/*     */   public static final PacketCodec<RegistryByteBuf, Text> UNLIMITED_REGISTRY_PACKET_CODEC = PacketCodecs.unlimitedRegistryCodec(CODEC);
/*     */   public static final PacketCodec<RegistryByteBuf, Optional<Text>> OPTIONAL_UNLIMITED_REGISTRY_PACKET_CODEC = UNLIMITED_REGISTRY_PACKET_CODEC.collect(PacketCodecs::optional);
/*     */   public static final PacketCodec<ByteBuf, Text> PACKET_CODEC = PacketCodecs.unlimitedCodec(CODEC);
/*     */   
/*     */   public static Codec<Text> withJsonLengthLimit(int maxLength) {
/*  40 */     return new Codec<Text>(maxLength)
/*     */       {
/*     */         public <T> DataResult<Pair<Text, T>> decode(DynamicOps<T> ops, T value) {
/*  43 */           return TextCodecs.CODEC.decode(ops, value).flatMap(pair -> isTooLarge(dynamicOps, (Text)pair.getFirst()) ? DataResult.error(()) : DataResult.success(pair));
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         public <T> DataResult<T> encode(Text text, DynamicOps<T> dynamicOps, T object) {
/*  53 */           return TextCodecs.CODEC.encodeStart(dynamicOps, text);
/*     */         }
/*     */         
/*     */         private <T> boolean isTooLarge(DynamicOps<T> ops, Text text) {
/*  57 */           DataResult<JsonElement> dataResult = TextCodecs.CODEC.encodeStart(toJsonOps(ops), text);
/*  58 */           return (dataResult.isSuccess() && JsonHelper.isTooLarge((JsonElement)dataResult.getOrThrow(), this.field_55909));
/*     */         }
/*     */         
/*     */         private static <T> DynamicOps<JsonElement> toJsonOps(DynamicOps<T> ops) {
/*  62 */           if (ops instanceof RegistryOps) { RegistryOps<T> registryOps = (RegistryOps<T>)ops; return (DynamicOps<JsonElement>)registryOps.withDelegate((DynamicOps)JsonOps.INSTANCE); }  return (DynamicOps<JsonElement>)JsonOps.INSTANCE;
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   private static MutableText combine(List<Text> texts) {
/*  68 */     MutableText mutableText = ((Text)texts.get(0)).copy();
/*     */     
/*  70 */     for (int i = 1; i < texts.size(); i++) {
/*  71 */       mutableText.append(texts.get(i));
/*     */     }
/*     */     
/*  74 */     return mutableText;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T extends StringIdentifiable, E> MapCodec<E> dispatchingCodec(T[] types, Function<T, MapCodec<? extends E>> typeToCodec, Function<E, T> valueToType, String dispatchingKey) {
/*  81 */     MapCodec<E> mapCodec = new FuzzyCodec<>(Stream.<T>of(types).<MapCodec<? extends E>>map(typeToCodec).toList(), object -> (MapEncoder)function.apply(function2.apply(object)));
/*     */     
/*  83 */     Codec<T> codec = StringIdentifiable.createBasicCodec(() -> stringIdentifiables);
/*  84 */     MapCodec<E> mapCodec2 = codec.dispatchMap(dispatchingKey, valueToType, typeToCodec);
/*  85 */     MapCodec<E> mapCodec3 = new DispatchingCodec<>(dispatchingKey, mapCodec2, mapCodec);
/*  86 */     return Codecs.orCompressed(mapCodec3, mapCodec2);
/*     */   }
/*     */ 
/*     */   
/*     */   private static Codec<Text> createCodec(Codec<Text> selfCodec) {
/*  91 */     TextContent.Type[] arrayOfType = { PlainTextContent.TYPE, TranslatableTextContent.TYPE, KeybindTextContent.TYPE, ScoreTextContent.TYPE, SelectorTextContent.TYPE, NbtTextContent.TYPE };
/*     */     
/*  93 */     MapCodec<TextContent> mapCodec = dispatchingCodec(arrayOfType, TextContent.Type::codec, TextContent::getType, "type");
/*     */     
/*  95 */     Codec<Text> codec = RecordCodecBuilder.create(instance -> instance.group((App)mapCodec.forGetter(Text::getContent), (App)Codecs.nonEmptyList(codec.listOf()).optionalFieldOf("extra", List.of()).forGetter(Text::getSiblings), (App)Style.Codecs.MAP_CODEC.forGetter(Text::getStyle)).apply((Applicative)instance, MutableText::new));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 102 */     return Codec.either(Codec.either((Codec)Codec.STRING, Codecs.nonEmptyList(selfCodec.listOf())), codec)
/* 103 */       .xmap(either -> (Text)either.map((), ()), text -> {
/*     */           String string = text.getLiteralString();
/*     */           return (string != null) ? Either.left(Either.left(string)) : Either.right(text);
/*     */         });
/*     */   }
/*     */   
/*     */   private static class DispatchingCodec<T> extends MapCodec<T> {
/*     */     private final String dispatchingKey;
/*     */     private final MapCodec<T> withKeyCodec;
/*     */     private final MapCodec<T> withoutKeyCodec;
/*     */     
/*     */     public DispatchingCodec(String dispatchingKey, MapCodec<T> withKeyCodec, MapCodec<T> withoutKeyCodec) {
/* 115 */       this.dispatchingKey = dispatchingKey;
/* 116 */       this.withKeyCodec = withKeyCodec;
/* 117 */       this.withoutKeyCodec = withoutKeyCodec;
/*     */     }
/*     */ 
/*     */     
/*     */     public <O> DataResult<T> decode(DynamicOps<O> ops, MapLike<O> input) {
/* 122 */       return (input.get(this.dispatchingKey) != null) ? this.withKeyCodec.decode(ops, input) : this.withoutKeyCodec.decode(ops, input);
/*     */     }
/*     */ 
/*     */     
/*     */     public <O> RecordBuilder<O> encode(T input, DynamicOps<O> ops, RecordBuilder<O> prefix) {
/* 127 */       return this.withoutKeyCodec.encode(input, ops, prefix);
/*     */     }
/*     */ 
/*     */     
/*     */     public <T1> Stream<T1> keys(DynamicOps<T1> ops) {
/* 132 */       return Stream.<T1>concat(this.withKeyCodec.keys(ops), this.withoutKeyCodec.keys(ops)).distinct();
/*     */     }
/*     */   }
/*     */   
/*     */   private static class FuzzyCodec<T> extends MapCodec<T> {
/*     */     private final List<MapCodec<? extends T>> codecs;
/*     */     private final Function<T, MapEncoder<? extends T>> codecGetter;
/*     */     
/*     */     public FuzzyCodec(List<MapCodec<? extends T>> codecs, Function<T, MapEncoder<? extends T>> codecGetter) {
/* 141 */       this.codecs = codecs;
/* 142 */       this.codecGetter = codecGetter;
/*     */     }
/*     */ 
/*     */     
/*     */     public <S> DataResult<T> decode(DynamicOps<S> ops, MapLike<S> input) {
/* 147 */       for (MapDecoder<? extends T> mapDecoder : this.codecs) {
/* 148 */         DataResult<? extends T> dataResult = mapDecoder.decode(ops, input);
/* 149 */         if (dataResult.result().isPresent()) {
/* 150 */           return (DataResult)dataResult;
/*     */         }
/*     */       } 
/*     */       
/* 154 */       return DataResult.error(() -> "No matching codec found");
/*     */     }
/*     */ 
/*     */     
/*     */     public <S> RecordBuilder<S> encode(T input, DynamicOps<S> ops, RecordBuilder<S> prefix) {
/* 159 */       MapEncoder<T> mapEncoder = (MapEncoder<T>)this.codecGetter.apply(input);
/* 160 */       return mapEncoder.encode(input, ops, prefix);
/*     */     }
/*     */ 
/*     */     
/*     */     public <S> Stream<S> keys(DynamicOps<S> ops) {
/* 165 */       return this.codecs.stream().flatMap(codec -> codec.keys(dynamicOps)).distinct();
/*     */     }
/*     */     
/*     */     public String toString() {
/* 169 */       return "FuzzyCodec[" + String.valueOf(this.codecs) + "]";
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\TextCodecs.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */