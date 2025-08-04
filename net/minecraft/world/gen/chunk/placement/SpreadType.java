/*    */ package net.minecraft.world.gen.chunk.placement;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public enum SpreadType
/*    */   implements StringIdentifiable {
/*    */   LINEAR("linear"),
/*    */   TRIANGULAR("triangular");
/*    */   public static final Codec<SpreadType> CODEC;
/*    */   private final String name;
/*    */   
/*    */   SpreadType(String name) {
/* 15 */     this.name = name;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 20 */     return this.name;
/*    */   }
/*    */   
/*    */   public int get(Random random, int bound) {
/* 24 */     switch (ordinal()) { default: throw new MatchException(null, null);case 0: case 1: break; }  return (
/*    */       
/* 26 */       random.nextInt(bound) + random.nextInt(bound)) / 2;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = (Codec<SpreadType>)StringIdentifiable.createCodec(SpreadType::values);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\placement\SpreadType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */