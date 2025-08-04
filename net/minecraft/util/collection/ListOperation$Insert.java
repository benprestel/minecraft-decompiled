/*    */ package net.minecraft.util.collection;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Insert
/*    */   extends Record
/*    */   implements ListOperation
/*    */ {
/*    */   private final int offset;
/* 69 */   private static final Logger LOGGER = LogUtils.getLogger(); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codecs.NON_NEGATIVE_INT.optionalFieldOf("offset", Integer.valueOf(0)).forGetter(Insert::offset)).apply((Applicative)instance, Insert::new)); }
/*    */ 
/*    */   
/*    */   public static final MapCodec<Insert> CODEC;
/*    */   
/*    */   public ListOperation.Mode getMode() {
/* 75 */     return ListOperation.Mode.INSERT;
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> List<T> apply(List<T> current, List<T> values, int maxSize) {
/* 80 */     int i = current.size();
/* 81 */     if (this.offset > i) {
/* 82 */       LOGGER.error("Cannot insert when offset is out of bounds");
/* 83 */       return current;
/* 84 */     }  if (i + values.size() > maxSize) {
/* 85 */       LOGGER.error("Contents overflow in section insertion");
/* 86 */       return current;
/*    */     } 
/* 88 */     ImmutableList.Builder<T> builder = ImmutableList.builder();
/* 89 */     builder.addAll(current.subList(0, this.offset));
/* 90 */     builder.addAll(values);
/* 91 */     builder.addAll(current.subList(this.offset, i));
/* 92 */     return (List<T>)builder.build();
/*    */   }
/*    */   
/*    */   public Insert(int i) {
/*    */     this.offset = i;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/collection/ListOperation$Insert;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/collection/ListOperation$Insert;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/collection/ListOperation$Insert;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/collection/ListOperation$Insert;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/collection/ListOperation$Insert;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/collection/ListOperation$Insert;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int offset() {
/*    */     return this.offset;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\ListOperation$Insert.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */