/*     */ package net.minecraft.util.collection;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public interface ListOperation {
/*     */   public static final MapCodec<ListOperation> UNLIMITED_SIZE_CODEC = createCodec(2147483647);
/*     */   
/*     */   static MapCodec<ListOperation> createCodec(int maxSize) {
/*  22 */     return Mode.CODEC.dispatchMap("mode", ListOperation::getMode, mode -> mode.codec).validate(operation -> {
/*     */           if (operation instanceof ReplaceSection) {
/*     */             ReplaceSection replaceSection = (ReplaceSection)operation;
/*     */             if (replaceSection.size().isPresent()) {
/*     */               int j = ((Integer)replaceSection.size().get()).intValue();
/*     */               if (j > i) {
/*     */                 return DataResult.error(());
/*     */               }
/*     */             } 
/*     */           } 
/*     */           return DataResult.success(operation);
/*     */         });
/*     */   }
/*     */   
/*     */   default <T> List<T> apply(List<T> current, List<T> values) {
/*  37 */     return apply(current, values, 2147483647);
/*     */   }
/*     */   
/*     */   Mode getMode();
/*     */   
/*     */   <T> List<T> apply(List<T> paramList1, List<T> paramList2, int paramInt);
/*     */   
/*     */   public static class Append implements ListOperation {
/*  45 */     private static final Logger LOGGER = LogUtils.getLogger(); public static final Append INSTANCE = new Append(); public static final MapCodec<Append> CODEC = MapCodec.unit(() -> INSTANCE);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public ListOperation.Mode getMode() {
/*  52 */       return ListOperation.Mode.APPEND;
/*     */     }
/*     */ 
/*     */     
/*     */     public <T> List<T> apply(List<T> current, List<T> values, int maxSize) {
/*  57 */       if (current.size() + values.size() > maxSize) {
/*  58 */         LOGGER.error("Contents overflow in section append");
/*  59 */         return current;
/*     */       } 
/*  61 */       return Stream.<T>concat(current.stream(), values.stream()).toList();
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class Insert
/*     */     extends Record
/*     */     implements ListOperation {
/*     */     private final int offset;
/*  69 */     private static final Logger LOGGER = LogUtils.getLogger(); public static final MapCodec<Insert> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codecs.NON_NEGATIVE_INT.optionalFieldOf("offset", Integer.valueOf(0)).forGetter(Insert::offset)).apply((Applicative)instance, Insert::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public ListOperation.Mode getMode() {
/*  75 */       return ListOperation.Mode.INSERT;
/*     */     }
/*     */ 
/*     */     
/*     */     public <T> List<T> apply(List<T> current, List<T> values, int maxSize) {
/*  80 */       int i = current.size();
/*  81 */       if (this.offset > i) {
/*  82 */         LOGGER.error("Cannot insert when offset is out of bounds");
/*  83 */         return current;
/*  84 */       }  if (i + values.size() > maxSize) {
/*  85 */         LOGGER.error("Contents overflow in section insertion");
/*  86 */         return current;
/*     */       } 
/*  88 */       ImmutableList.Builder<T> builder = ImmutableList.builder();
/*  89 */       builder.addAll(current.subList(0, this.offset));
/*  90 */       builder.addAll(values);
/*  91 */       builder.addAll(current.subList(this.offset, i));
/*  92 */       return (List<T>)builder.build();
/*     */     } public Insert(int i) {
/*     */       this.offset = i;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/collection/ListOperation$Insert;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/collection/ListOperation$Insert;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/collection/ListOperation$Insert;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/collection/ListOperation$Insert;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/collection/ListOperation$Insert;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/collection/ListOperation$Insert;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public int offset() {
/*     */       return this.offset;
/*     */     } } public enum Mode implements StringIdentifiable { REPLACE_ALL("replace_all", ListOperation.ReplaceAll.CODEC),
/*     */     REPLACE_SECTION("replace_section", ListOperation.ReplaceSection.CODEC),
/*     */     INSERT("insert", ListOperation.Insert.CODEC),
/*     */     APPEND("append", ListOperation.Append.CODEC); public static final Codec<Mode> CODEC = (Codec<Mode>)StringIdentifiable.createCodec(Mode::values);
/*     */     Mode(String id, MapCodec<? extends ListOperation> codec) {
/* 108 */       this.id = id;
/* 109 */       this.codec = codec;
/*     */     }
/*     */     private final String id; final MapCodec<? extends ListOperation> codec;
/*     */     public MapCodec<? extends ListOperation> getCodec() {
/* 113 */       return this.codec;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 118 */       return this.id;
/*     */     }
/*     */     static {
/*     */     
/*     */     } }
/*     */   
/* 124 */   public static class ReplaceAll implements ListOperation { public static final ReplaceAll INSTANCE = new ReplaceAll(); public static final MapCodec<ReplaceAll> CODEC = MapCodec.unit(() -> INSTANCE);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public ListOperation.Mode getMode() {
/* 131 */       return ListOperation.Mode.REPLACE_ALL;
/*     */     }
/*     */ 
/*     */     
/*     */     public <T> List<T> apply(List<T> current, List<T> values, int maxSize) {
/* 136 */       return values;
/*     */     } }
/*     */ 
/*     */   
/*     */   public static final class ReplaceSection extends Record implements ListOperation {
/*     */     private final int offset;
/*     */     private final Optional<Integer> size;
/* 143 */     private static final Logger LOGGER = LogUtils.getLogger(); public static final MapCodec<ReplaceSection> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codecs.NON_NEGATIVE_INT.optionalFieldOf("offset", Integer.valueOf(0)).forGetter(ReplaceSection::offset), (App)Codecs.NON_NEGATIVE_INT.optionalFieldOf("size").forGetter(ReplaceSection::size)).apply((Applicative)instance, ReplaceSection::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public ReplaceSection(int offset) {
/* 151 */       this(offset, Optional.empty());
/*     */     }
/*     */     
/*     */     public ListOperation.Mode getMode()
/*     */     {
/* 156 */       return ListOperation.Mode.REPLACE_SECTION;
/*     */     } public ReplaceSection(int i, Optional<Integer> optional) { this.offset = i;
/*     */       this.size = optional; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/collection/ListOperation$ReplaceSection;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/collection/ListOperation$ReplaceSection; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/collection/ListOperation$ReplaceSection;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/collection/ListOperation$ReplaceSection; }
/*     */     public <T> List<T> apply(List<T> current, List<T> values, int maxSize) {
/* 161 */       int i = current.size();
/* 162 */       if (this.offset > i) {
/* 163 */         LOGGER.error("Cannot replace when offset is out of bounds");
/* 164 */         return current;
/*     */       } 
/* 166 */       ImmutableList.Builder<T> builder = ImmutableList.builder();
/* 167 */       builder.addAll(current.subList(0, this.offset));
/* 168 */       builder.addAll(values);
/* 169 */       int j = this.offset + ((Integer)this.size.orElse(Integer.valueOf(values.size()))).intValue();
/* 170 */       if (j < i) {
/* 171 */         builder.addAll(current.subList(j, i));
/*     */       }
/*     */       
/* 174 */       ImmutableList immutableList = builder.build();
/* 175 */       if (immutableList.size() > maxSize) {
/* 176 */         LOGGER.error("Contents overflow in section replacement");
/* 177 */         return current;
/*     */       } 
/* 179 */       return (List<T>)immutableList;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/collection/ListOperation$ReplaceSection;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/collection/ListOperation$ReplaceSection;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public int offset() {
/*     */       return this.offset;
/*     */     } public Optional<Integer> size() {
/*     */       return this.size;
/*     */     } }
/*     */   public static final class Values<T> extends Record { public static <T> Codec<Values<T>> createCodec(Codec<T> codec, int maxSize) {
/* 188 */       return RecordCodecBuilder.create(instance -> instance.group((App)codec.sizeLimitedListOf(i).fieldOf("values").forGetter(()), (App)ListOperation.createCodec(i).forGetter(())).apply((Applicative)instance, Values::new));
/*     */     }
/*     */ 
/*     */     
/*     */     private final List<T> value;
/*     */     
/*     */     private final ListOperation operation;
/*     */     
/*     */     public List<T> apply(List<T> current) {
/* 197 */       return this.operation.apply(current, this.value);
/*     */     }
/*     */     
/*     */     public Values(List<T> list, ListOperation listOperation) {
/*     */       this.value = list;
/*     */       this.operation = listOperation;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/collection/ListOperation$Values;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/collection/ListOperation$Values;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/collection/ListOperation$Values<TT;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/collection/ListOperation$Values;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/collection/ListOperation$Values;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/collection/ListOperation$Values<TT;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/collection/ListOperation$Values;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/collection/ListOperation$Values;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/util/collection/ListOperation$Values<TT;>;
/*     */     }
/*     */     
/*     */     public List<T> value() {
/*     */       return this.value;
/*     */     }
/*     */     
/*     */     public ListOperation operation() {
/*     */       return this.operation;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\ListOperation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */