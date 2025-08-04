/*    */ package net.minecraft.predicate;
/*    */ 
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public final class LightPredicate extends Record {
/*    */   private final NumberRange.IntRange range;
/*    */   public static final Codec<LightPredicate> CODEC;
/*    */   
/* 10 */   static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)NumberRange.IntRange.CODEC.optionalFieldOf("light", NumberRange.IntRange.ANY).forGetter(LightPredicate::range)).apply((Applicative)instance, LightPredicate::new)); }
/*    */   public NumberRange.IntRange range() {
/*    */     return this.range;
/*    */   } public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/LightPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/LightPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/* 15 */   } public boolean test(ServerWorld world, BlockPos pos) { return !world.isPosLoaded(pos) ? false : (!!this.range.test(world.getLightLevel(pos))); } public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/LightPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/LightPredicate;
/*    */   } public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/LightPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/LightPredicate;
/*    */   } public LightPredicate(NumberRange.IntRange range) {
/*    */     this.range = range;
/*    */   } public static class Builder { private NumberRange.IntRange light = NumberRange.IntRange.ANY; public static Builder create() {
/* 22 */       return new Builder();
/*    */     }
/*    */     
/*    */     public Builder light(NumberRange.IntRange light) {
/* 26 */       this.light = light;
/* 27 */       return this;
/*    */     }
/*    */     
/*    */     public LightPredicate build() {
/* 31 */       return new LightPredicate(this.light);
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\LightPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */