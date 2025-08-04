/*    */ package net.minecraft.entity.mob;
/*    */ 
/*    */ import java.util.Arrays;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public enum Angriness
/*    */ {
/*    */   CALM(0, SoundEvents.ENTITY_WARDEN_AMBIENT, SoundEvents.ENTITY_WARDEN_LISTENING),
/*    */   AGITATED(40, SoundEvents.ENTITY_WARDEN_AGITATED, SoundEvents.ENTITY_WARDEN_LISTENING_ANGRY),
/*    */   ANGRY(80, SoundEvents.ENTITY_WARDEN_ANGRY, SoundEvents.ENTITY_WARDEN_LISTENING_ANGRY);
/*    */   private static final Angriness[] VALUES;
/*    */   private final int threshold;
/*    */   private final SoundEvent sound;
/*    */   private final SoundEvent listeningSound;
/*    */   
/*    */   Angriness(int threshold, SoundEvent sound, SoundEvent listeningSound) {
/* 19 */     this.threshold = threshold;
/* 20 */     this.sound = sound;
/* 21 */     this.listeningSound = listeningSound;
/*    */   }
/*    */   
/*    */   public int getThreshold() {
/* 25 */     return this.threshold;
/*    */   }
/*    */   
/*    */   public SoundEvent getSound() {
/* 29 */     return this.sound;
/*    */   }
/*    */   
/*    */   public SoundEvent getListeningSound() {
/* 33 */     return this.listeningSound;
/*    */   }
/*    */   
/*    */   public static Angriness getForAnger(int anger) {
/* 37 */     for (Angriness angriness : VALUES) {
/* 38 */       if (anger >= angriness.threshold) {
/* 39 */         return angriness;
/*    */       }
/*    */     } 
/*    */     
/* 43 */     return CALM;
/*    */   }
/*    */   
/*    */   public boolean isAngry() {
/* 47 */     return (this == ANGRY);
/*    */   }
/*    */   
/*    */   static {
/*    */     VALUES = (Angriness[])Util.make(values(), values -> Arrays.sort(values, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\Angriness.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */