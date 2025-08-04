/*     */ package net.minecraft.util.collection;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ReplaceSection
/*     */   extends Record
/*     */   implements ListOperation
/*     */ {
/*     */   private final int offset;
/*     */   private final Optional<Integer> size;
/* 143 */   private static final Logger LOGGER = LogUtils.getLogger(); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codecs.NON_NEGATIVE_INT.optionalFieldOf("offset", Integer.valueOf(0)).forGetter(ReplaceSection::offset), (App)Codecs.NON_NEGATIVE_INT.optionalFieldOf("size").forGetter(ReplaceSection::size)).apply((Applicative)instance, ReplaceSection::new)); }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final MapCodec<ReplaceSection> CODEC;
/*     */ 
/*     */   
/*     */   public ReplaceSection(int offset) {
/* 151 */     this(offset, Optional.empty());
/*     */   }
/*     */ 
/*     */   
/*     */   public ListOperation.Mode getMode() {
/* 156 */     return ListOperation.Mode.REPLACE_SECTION;
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> List<T> apply(List<T> current, List<T> values, int maxSize) {
/* 161 */     int i = current.size();
/* 162 */     if (this.offset > i) {
/* 163 */       LOGGER.error("Cannot replace when offset is out of bounds");
/* 164 */       return current;
/*     */     } 
/* 166 */     ImmutableList.Builder<T> builder = ImmutableList.builder();
/* 167 */     builder.addAll(current.subList(0, this.offset));
/* 168 */     builder.addAll(values);
/* 169 */     int j = this.offset + ((Integer)this.size.orElse(Integer.valueOf(values.size()))).intValue();
/* 170 */     if (j < i) {
/* 171 */       builder.addAll(current.subList(j, i));
/*     */     }
/*     */     
/* 174 */     ImmutableList immutableList = builder.build();
/* 175 */     if (immutableList.size() > maxSize) {
/* 176 */       LOGGER.error("Contents overflow in section replacement");
/* 177 */       return current;
/*     */     } 
/* 179 */     return (List<T>)immutableList;
/*     */   }
/*     */   
/*     */   public ReplaceSection(int i, Optional<Integer> optional) {
/*     */     this.offset = i;
/*     */     this.size = optional;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/collection/ListOperation$ReplaceSection;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/util/collection/ListOperation$ReplaceSection;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/collection/ListOperation$ReplaceSection;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/util/collection/ListOperation$ReplaceSection;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/collection/ListOperation$ReplaceSection;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/util/collection/ListOperation$ReplaceSection;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public int offset() {
/*     */     return this.offset;
/*     */   }
/*     */   
/*     */   public Optional<Integer> size() {
/*     */     return this.size;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\ListOperation$ReplaceSection.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */