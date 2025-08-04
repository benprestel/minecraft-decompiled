/*    */ package net.minecraft.enchantment.effect;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public enum EnchantmentEffectTarget
/*    */   implements StringIdentifiable {
/*    */   ATTACKER("attacker"),
/*    */   DAMAGING_ENTITY("damaging_entity"),
/*    */   VICTIM("victim");
/*    */   public static final Codec<EnchantmentEffectTarget> CODEC;
/*    */   private final String id;
/*    */   
/*    */   EnchantmentEffectTarget(String id) {
/* 15 */     this.id = id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 20 */     return this.id;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = (Codec<EnchantmentEffectTarget>)StringIdentifiable.createCodec(EnchantmentEffectTarget::values);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\EnchantmentEffectTarget.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */