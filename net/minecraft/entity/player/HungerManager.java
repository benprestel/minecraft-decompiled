/*     */ package net.minecraft.entity.player;
/*     */ 
/*     */ import net.minecraft.component.type.FoodComponent;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.GameRules;
/*     */ 
/*     */ public class HungerManager {
/*     */   private static final int DEFAULT_FOOD_TICK_TIMER = 0;
/*     */   private static final float DEFAULT_EXHAUSTION = 0.0F;
/*     */   private int foodLevel = 20;
/*     */   private float saturationLevel = 5.0F;
/*     */   private float exhaustion;
/*     */   private int foodTickTimer;
/*     */   
/*     */   private void addInternal(int nutrition, float saturation) {
/*  21 */     this.foodLevel = MathHelper.clamp(nutrition + this.foodLevel, 0, 20);
/*  22 */     this.saturationLevel = MathHelper.clamp(saturation + this.saturationLevel, 0.0F, this.foodLevel);
/*     */   }
/*     */   
/*     */   public void add(int food, float saturationModifier) {
/*  26 */     addInternal(food, HungerConstants.calculateSaturation(food, saturationModifier));
/*     */   }
/*     */   
/*     */   public void eat(FoodComponent foodComponent) {
/*  30 */     addInternal(foodComponent.nutrition(), foodComponent.saturation());
/*     */   }
/*     */   
/*     */   public void update(ServerPlayerEntity player) {
/*  34 */     ServerWorld serverWorld = player.getWorld();
/*  35 */     Difficulty difficulty = serverWorld.getDifficulty();
/*  36 */     if (this.exhaustion > 4.0F) {
/*  37 */       this.exhaustion -= 4.0F;
/*  38 */       if (this.saturationLevel > 0.0F) {
/*  39 */         this.saturationLevel = Math.max(this.saturationLevel - 1.0F, 0.0F);
/*  40 */       } else if (difficulty != Difficulty.PEACEFUL) {
/*  41 */         this.foodLevel = Math.max(this.foodLevel - 1, 0);
/*     */       } 
/*     */     } 
/*     */     
/*  45 */     boolean bl = serverWorld.getGameRules().getBoolean(GameRules.NATURAL_REGENERATION);
/*  46 */     if (bl && this.saturationLevel > 0.0F && player.canFoodHeal() && this.foodLevel >= 20) {
/*  47 */       this.foodTickTimer++;
/*  48 */       if (this.foodTickTimer >= 10) {
/*  49 */         float f = Math.min(this.saturationLevel, 6.0F);
/*  50 */         player.heal(f / 6.0F);
/*  51 */         addExhaustion(f);
/*  52 */         this.foodTickTimer = 0;
/*     */       } 
/*  54 */     } else if (bl && this.foodLevel >= 18 && player.canFoodHeal()) {
/*  55 */       this.foodTickTimer++;
/*  56 */       if (this.foodTickTimer >= 80) {
/*  57 */         player.heal(1.0F);
/*  58 */         addExhaustion(6.0F);
/*  59 */         this.foodTickTimer = 0;
/*     */       } 
/*  61 */     } else if (this.foodLevel <= 0) {
/*  62 */       this.foodTickTimer++;
/*  63 */       if (this.foodTickTimer >= 80) {
/*  64 */         if (player.getHealth() > 10.0F || difficulty == Difficulty.HARD || (player.getHealth() > 1.0F && difficulty == Difficulty.NORMAL)) {
/*  65 */           player.damage(serverWorld, player.getDamageSources().starve(), 1.0F);
/*     */         }
/*     */         
/*  68 */         this.foodTickTimer = 0;
/*     */       } 
/*     */     } else {
/*  71 */       this.foodTickTimer = 0;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void readData(ReadView view) {
/*  76 */     this.foodLevel = view.getInt("foodLevel", 20);
/*  77 */     this.foodTickTimer = view.getInt("foodTickTimer", 0);
/*  78 */     this.saturationLevel = view.getFloat("foodSaturationLevel", 5.0F);
/*  79 */     this.exhaustion = view.getFloat("foodExhaustionLevel", 0.0F);
/*     */   }
/*     */   
/*     */   public void writeData(WriteView view) {
/*  83 */     view.putInt("foodLevel", this.foodLevel);
/*  84 */     view.putInt("foodTickTimer", this.foodTickTimer);
/*  85 */     view.putFloat("foodSaturationLevel", this.saturationLevel);
/*  86 */     view.putFloat("foodExhaustionLevel", this.exhaustion);
/*     */   }
/*     */   
/*     */   public int getFoodLevel() {
/*  90 */     return this.foodLevel;
/*     */   }
/*     */   
/*     */   public boolean isNotFull() {
/*  94 */     return (this.foodLevel < 20);
/*     */   }
/*     */   
/*     */   public void addExhaustion(float exhaustion) {
/*  98 */     this.exhaustion = Math.min(this.exhaustion + exhaustion, 40.0F);
/*     */   }
/*     */   
/*     */   public float getSaturationLevel() {
/* 102 */     return this.saturationLevel;
/*     */   }
/*     */   
/*     */   public void setFoodLevel(int foodLevel) {
/* 106 */     this.foodLevel = foodLevel;
/*     */   }
/*     */   
/*     */   public void setSaturationLevel(float saturationLevel) {
/* 110 */     this.saturationLevel = saturationLevel;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\player\HungerManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */