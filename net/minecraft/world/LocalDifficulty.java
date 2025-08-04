/*    */ package net.minecraft.world;
/*    */ 
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import org.jetbrains.annotations.Unmodifiable;
/*    */ 
/*    */ @Unmodifiable
/*    */ public class LocalDifficulty {
/*    */   private static final float field_29953 = -72000.0F;
/*    */   private static final float field_29954 = 1440000.0F;
/*    */   private static final float field_29955 = 3600000.0F;
/*    */   private final Difficulty globalDifficulty;
/*    */   private final float localDifficulty;
/*    */   
/*    */   public LocalDifficulty(Difficulty difficulty, long timeOfDay, long inhabitedTime, float moonSize) {
/* 15 */     this.globalDifficulty = difficulty;
/* 16 */     this.localDifficulty = setLocalDifficulty(difficulty, timeOfDay, inhabitedTime, moonSize);
/*    */   }
/*    */   
/*    */   public Difficulty getGlobalDifficulty() {
/* 20 */     return this.globalDifficulty;
/*    */   }
/*    */   
/*    */   public float getLocalDifficulty() {
/* 24 */     return this.localDifficulty;
/*    */   }
/*    */   
/*    */   public boolean isAtLeastHard() {
/* 28 */     return (this.localDifficulty >= Difficulty.HARD.ordinal());
/*    */   }
/*    */   
/*    */   public boolean isHarderThan(float difficulty) {
/* 32 */     return (this.localDifficulty > difficulty);
/*    */   }
/*    */   
/*    */   public float getClampedLocalDifficulty() {
/* 36 */     if (this.localDifficulty < 2.0F) {
/* 37 */       return 0.0F;
/*    */     }
/* 39 */     return (this.localDifficulty > 4.0F) ? 1.0F : ((this.localDifficulty - 2.0F) / 2.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   private float setLocalDifficulty(Difficulty difficulty, long timeOfDay, long inhabitedTime, float moonSize) {
/* 44 */     if (difficulty == Difficulty.PEACEFUL) {
/* 45 */       return 0.0F;
/*    */     }
/* 47 */     boolean bl = (difficulty == Difficulty.HARD);
/* 48 */     float f = 0.75F;
/* 49 */     float g = MathHelper.clamp(((float)timeOfDay + -72000.0F) / 1440000.0F, 0.0F, 1.0F) * 0.25F;
/* 50 */     f += g;
/* 51 */     float h = 0.0F;
/* 52 */     h += MathHelper.clamp((float)inhabitedTime / 3600000.0F, 0.0F, 1.0F) * (bl ? 1.0F : 0.75F);
/* 53 */     h += MathHelper.clamp(moonSize * 0.25F, 0.0F, g);
/* 54 */     if (difficulty == Difficulty.EASY) {
/* 55 */       h *= 0.5F;
/*    */     }
/*    */     
/* 58 */     f += h;
/* 59 */     return difficulty.getId() * f;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\LocalDifficulty.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */