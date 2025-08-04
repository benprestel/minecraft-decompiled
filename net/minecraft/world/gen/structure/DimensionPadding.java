/*    */ package net.minecraft.world.gen.structure;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public final class DimensionPadding extends Record {
/*    */   private final int bottom;
/*    */   private final int top;
/* 11 */   public static final DimensionPadding NONE = new DimensionPadding(0); private static final Codec<DimensionPadding> OBJECT_CODEC; public static final Codec<DimensionPadding> CODEC; static { OBJECT_CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.NON_NEGATIVE_INT.lenientOptionalFieldOf("bottom", Integer.valueOf(0)).forGetter(()), (App)Codecs.NON_NEGATIVE_INT.lenientOptionalFieldOf("top", Integer.valueOf(0)).forGetter(())).apply((Applicative)instance, DimensionPadding::new)); CODEC = Codec.either(Codecs.NON_NEGATIVE_INT, OBJECT_CODEC).xmap(either -> (DimensionPadding)either.map(DimensionPadding::new, Function.identity()), padding -> padding.paddedBySameDistance() ? Either.left(Integer.valueOf(padding.bottom)) : Either.right(padding)); }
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
/*    */   public DimensionPadding(int value) {
/* 25 */     this(value, value);
/*    */   }
/*    */   
/*    */   public boolean paddedBySameDistance() {
/* 29 */     return (this.top == this.bottom);
/*    */   }
/*    */   
/*    */   public DimensionPadding(int i, int j) {
/*    */     this.bottom = i;
/*    */     this.top = j;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/structure/DimensionPadding;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/structure/DimensionPadding;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/structure/DimensionPadding;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/structure/DimensionPadding;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/structure/DimensionPadding;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/gen/structure/DimensionPadding;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int bottom() {
/*    */     return this.bottom;
/*    */   }
/*    */   
/*    */   public int top() {
/*    */     return this.top;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\DimensionPadding.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */