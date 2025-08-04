/*    */ package net.minecraft.util.collection;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.SharedConstants;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public final class Weighted<T>
/*    */   extends Record {
/*    */   private final T value;
/*    */   
/*    */   public Weighted(T value, int weight) {
/* 21 */     if (weight < 0) {
/* 22 */       throw (IllegalArgumentException)Util.getFatalOrPause(new IllegalArgumentException("Weight should be >= 0"));
/*    */     }
/* 24 */     if (weight == 0 && SharedConstants.isDevelopment) {
/* 25 */       LOGGER.warn("Found 0 weight, make sure this is intentional!");
/*    */     }
/*    */     
/* 28 */     this.value = value; this.weight = weight;
/*    */   }
/*    */   private final int weight;
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   
/*    */   public static <E> Codec<Weighted<E>> createCodec(Codec<E> dataCodec) {
/* 34 */     return createCodec(dataCodec.fieldOf("data"));
/*    */   }
/*    */ 
/*    */   
/*    */   public static <E> Codec<Weighted<E>> createCodec(MapCodec<E> dataCodec) {
/* 39 */     return RecordCodecBuilder.create(instance -> instance.group((App)mapCodec.forGetter(Weighted::value), (App)Codecs.NON_NEGATIVE_INT.fieldOf("weight").forGetter(Weighted::weight)).apply((Applicative)instance, Weighted::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public <U> Weighted<U> transform(Function<T, U> function) {
/* 45 */     return new Weighted((T)function.apply(value()), this.weight);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/collection/Weighted;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/collection/Weighted;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/util/collection/Weighted<TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/collection/Weighted;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/collection/Weighted;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/util/collection/Weighted<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/collection/Weighted;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/collection/Weighted;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/util/collection/Weighted<TT;>;
/*    */   }
/*    */   
/*    */   public T value() {
/*    */     return this.value;
/*    */   }
/*    */   
/*    */   public int weight() {
/*    */     return this.weight;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\Weighted.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */