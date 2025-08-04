/*    */ package net.minecraft.entity.decoration;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ 
/*    */ public final class Brightness extends Record {
/*    */   private final int block;
/* 10 */   public static final Codec<Integer> LIGHT_LEVEL_CODEC = Codecs.rangedInt(0, 15); private final int sky; public static final Codec<Brightness> CODEC; public static final Brightness FULL = new Brightness(15, 15); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)LIGHT_LEVEL_CODEC.fieldOf("block").forGetter(Brightness::block), (App)LIGHT_LEVEL_CODEC.fieldOf("sky").forGetter(Brightness::sky)).apply((Applicative)instance, Brightness::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static int pack(int block, int sky) {
/* 16 */     return block << 4 | sky << 20;
/*    */   }
/*    */   
/*    */   public int pack() {
/* 20 */     return pack(this.block, this.sky);
/*    */   }
/*    */   
/*    */   public static int unpackBlock(int packed) {
/* 24 */     return packed >> 4 & 0xFFFF;
/*    */   }
/*    */   
/*    */   public static int unpackSky(int packed) {
/* 28 */     return packed >> 20 & 0xFFFF;
/*    */   }
/*    */   
/*    */   public static Brightness unpack(int packed) {
/* 32 */     return new Brightness(unpackBlock(packed), unpackSky(packed));
/*    */   }
/*    */   
/*    */   public Brightness(int i, int j) {
/*    */     this.block = i;
/*    */     this.sky = j;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/Brightness;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/decoration/Brightness;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/Brightness;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/decoration/Brightness;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/Brightness;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/entity/decoration/Brightness;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int block() {
/*    */     return this.block;
/*    */   }
/*    */   
/*    */   public int sky() {
/*    */     return this.sky;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\decoration\Brightness.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */