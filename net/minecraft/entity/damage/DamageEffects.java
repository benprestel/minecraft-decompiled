/*    */ package net.minecraft.entity.damage;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public enum DamageEffects
/*    */   implements StringIdentifiable {
/*    */   HURT("hurt", SoundEvents.ENTITY_PLAYER_HURT),
/*    */   THORNS("thorns", SoundEvents.ENTITY_PLAYER_HURT),
/*    */   DROWNING("drowning", SoundEvents.ENTITY_PLAYER_HURT_DROWN),
/*    */   BURNING("burning", SoundEvents.ENTITY_PLAYER_HURT_ON_FIRE),
/*    */   POKING("poking", SoundEvents.ENTITY_PLAYER_HURT_SWEET_BERRY_BUSH),
/*    */   FREEZING("freezing", SoundEvents.ENTITY_PLAYER_HURT_FREEZE);
/*    */   public static final Codec<DamageEffects> CODEC;
/*    */   private final String id;
/*    */   private final SoundEvent sound;
/*    */   
/*    */   DamageEffects(String id, SoundEvent sound) {
/* 21 */     this.id = id;
/* 22 */     this.sound = sound;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 27 */     return this.id;
/*    */   }
/*    */   
/*    */   public SoundEvent getSound() {
/* 31 */     return this.sound;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = (Codec<DamageEffects>)StringIdentifiable.createCodec(DamageEffects::values);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\damage\DamageEffects.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */