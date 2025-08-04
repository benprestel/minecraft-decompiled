/*    */ package net.minecraft.entity.spawn;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ 
/*    */ public final class MoonBrightnessSpawnCondition extends Record implements SpawnCondition {
/*    */   private final NumberRange.DoubleRange range;
/*    */   
/*    */   static {
/*  9 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)NumberRange.DoubleRange.CODEC.fieldOf("range").forGetter(MoonBrightnessSpawnCondition::range)).apply((Applicative)instance, MoonBrightnessSpawnCondition::new));
/*    */   }
/*    */   public static final MapCodec<MoonBrightnessSpawnCondition> CODEC;
/*    */   
/*    */   public boolean test(SpawnContext spawnContext) {
/* 14 */     return this.range.test(spawnContext.world().toServerWorld().getMoonSize());
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<MoonBrightnessSpawnCondition> getCodec() {
/* 19 */     return CODEC;
/*    */   }
/*    */   
/*    */   public MoonBrightnessSpawnCondition(NumberRange.DoubleRange doubleRange) {
/*    */     this.range = doubleRange;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/spawn/MoonBrightnessSpawnCondition;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/spawn/MoonBrightnessSpawnCondition;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/spawn/MoonBrightnessSpawnCondition;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/spawn/MoonBrightnessSpawnCondition;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/spawn/MoonBrightnessSpawnCondition;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/entity/spawn/MoonBrightnessSpawnCondition;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public NumberRange.DoubleRange range() {
/*    */     return this.range;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\spawn\MoonBrightnessSpawnCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */