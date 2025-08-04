/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.world.Difficulty;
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
/*     */ class BlindTargetGoal
/*     */   extends SpellcastingIllagerEntity.CastSpellGoal
/*     */ {
/*     */   private int targetId;
/*     */   
/*     */   BlindTargetGoal(IllusionerEntity illusionerEntity) {
/*     */     super(illusionerEntity);
/*     */   }
/*     */   
/*     */   public boolean canStart() {
/* 205 */     if (!super.canStart())
/* 206 */       return false; 
/* 207 */     if (this.field_7299.getTarget() == null) {
/* 208 */       return false;
/*     */     }
/* 210 */     if (this.field_7299.getTarget().getId() == this.targetId)
/* 211 */       return false; 
/* 212 */     return !!this.field_7299.getWorld().getLocalDifficulty(this.field_7299.getBlockPos()).isHarderThan(Difficulty.NORMAL.ordinal());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void start() {
/* 218 */     super.start();
/* 219 */     LivingEntity livingEntity = this.field_7299.getTarget();
/* 220 */     if (livingEntity != null) {
/* 221 */       this.targetId = livingEntity.getId();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getSpellTicks() {
/* 227 */     return 20;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int startTimeDelay() {
/* 232 */     return 180;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void castSpell() {
/* 237 */     this.field_7299.getTarget().addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 400), (Entity)this.field_7299);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getSoundPrepare() {
/* 242 */     return SoundEvents.ENTITY_ILLUSIONER_PREPARE_BLINDNESS;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SpellcastingIllagerEntity.Spell getSpell() {
/* 247 */     return SpellcastingIllagerEntity.Spell.BLINDNESS;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\IllusionerEntity$BlindTargetGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */