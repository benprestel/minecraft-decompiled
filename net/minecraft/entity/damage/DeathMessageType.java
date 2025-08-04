/*    */ package net.minecraft.entity.damage;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public enum DeathMessageType
/*    */   implements StringIdentifiable {
/*    */   DEFAULT("default"),
/*    */   FALL_VARIANTS("fall_variants"),
/*    */   INTENTIONAL_GAME_DESIGN("intentional_game_design");
/*    */   public static final Codec<DeathMessageType> CODEC;
/*    */   private final String id;
/*    */   
/*    */   DeathMessageType(String id) {
/* 15 */     this.id = id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 20 */     return this.id;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = (Codec<DeathMessageType>)StringIdentifiable.createCodec(DeathMessageType::values);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\damage\DeathMessageType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */