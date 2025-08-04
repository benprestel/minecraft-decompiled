/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class CastSpellGoal
/*     */   extends Goal
/*     */ {
/*     */   protected int spellCooldown;
/*     */   protected int startTime;
/*     */   
/*     */   protected CastSpellGoal(SpellcastingIllagerEntity spellcastingIllagerEntity) {}
/*     */   
/*     */   public boolean canStart() {
/* 116 */     LivingEntity livingEntity = this.field_7386.getTarget();
/* 117 */     if (livingEntity == null || !livingEntity.isAlive()) {
/* 118 */       return false;
/*     */     }
/* 120 */     return this.field_7386.isSpellcasting() ? false : (!(this.field_7386.age < this.startTime));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/* 126 */     LivingEntity livingEntity = this.field_7386.getTarget();
/* 127 */     return (livingEntity != null && livingEntity.isAlive() && this.spellCooldown > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/* 132 */     this.spellCooldown = getTickCount(getInitialCooldown());
/* 133 */     this.field_7386.spellTicks = getSpellTicks();
/* 134 */     this.startTime = this.field_7386.age + startTimeDelay();
/* 135 */     SoundEvent soundEvent = getSoundPrepare();
/* 136 */     if (soundEvent != null) {
/* 137 */       this.field_7386.playSound(soundEvent, 1.0F, 1.0F);
/*     */     }
/*     */     
/* 140 */     this.field_7386.setSpell(getSpell());
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 145 */     this.spellCooldown--;
/* 146 */     if (this.spellCooldown == 0) {
/* 147 */       castSpell();
/* 148 */       this.field_7386.playSound(this.field_7386.getCastSpellSound(), 1.0F, 1.0F);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected abstract void castSpell();
/*     */   
/*     */   protected int getInitialCooldown() {
/* 155 */     return 20;
/*     */   }
/*     */   
/*     */   protected abstract int getSpellTicks();
/*     */   
/*     */   protected abstract int startTimeDelay();
/*     */   
/*     */   @Nullable
/*     */   protected abstract SoundEvent getSoundPrepare();
/*     */   
/*     */   protected abstract SpellcastingIllagerEntity.Spell getSpell();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\SpellcastingIllagerEntity$CastSpellGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */