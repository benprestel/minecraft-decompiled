/*    */ package net.minecraft.entity.damage;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public enum DamageScaling
/*    */   implements StringIdentifiable {
/*    */   NEVER("never"),
/*    */   WHEN_CAUSED_BY_LIVING_NON_PLAYER("when_caused_by_living_non_player"),
/*    */   ALWAYS("always");
/*    */   public static final Codec<DamageScaling> CODEC;
/*    */   private final String id;
/*    */   
/*    */   DamageScaling(String id) {
/* 15 */     this.id = id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 20 */     return this.id;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = (Codec<DamageScaling>)StringIdentifiable.createCodec(DamageScaling::values);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\damage\DamageScaling.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */