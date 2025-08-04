/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.passive.SheepEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.DyeColor;
/*     */ import net.minecraft.world.GameRules;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WololoGoal
/*     */   extends SpellcastingIllagerEntity.CastSpellGoal
/*     */ {
/*     */   private final TargetPredicate convertibleSheepPredicate;
/*     */   
/*     */   public WololoGoal(EvokerEntity evokerEntity) {
/* 278 */     super(evokerEntity); this.convertibleSheepPredicate = TargetPredicate.createNonAttackable().setBaseMaxDistance(16.0D).setPredicate((sheep, world) -> (((SheepEntity)sheep).getColor() == DyeColor.BLUE));
/*     */   }
/*     */   
/*     */   public boolean canStart() {
/* 282 */     if (this.field_7268.getTarget() != null)
/* 283 */       return false; 
/* 284 */     if (this.field_7268.isSpellcasting())
/* 285 */       return false; 
/* 286 */     if (this.field_7268.age < this.startTime) {
/* 287 */       return false;
/*     */     }
/* 289 */     ServerWorld serverWorld = castToServerWorld(this.field_7268.getWorld());
/* 290 */     if (!serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) {
/* 291 */       return false;
/*     */     }
/* 293 */     List<SheepEntity> list = serverWorld.getTargets(SheepEntity.class, this.convertibleSheepPredicate, (LivingEntity)this.field_7268, this.field_7268.getBoundingBox().expand(16.0D, 4.0D, 16.0D));
/*     */ 
/*     */     
/* 296 */     if (list.isEmpty()) {
/* 297 */       return false;
/*     */     }
/* 299 */     this.field_7268.setWololoTarget(list.get(EvokerEntity.method_7040(this.field_7268).nextInt(list.size())));
/* 300 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/* 308 */     return (this.field_7268.getWololoTarget() != null && this.spellCooldown > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/* 313 */     super.stop();
/* 314 */     this.field_7268.setWololoTarget((SheepEntity)null);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void castSpell() {
/* 319 */     SheepEntity sheepEntity = this.field_7268.getWololoTarget();
/* 320 */     if (sheepEntity != null && sheepEntity.isAlive()) {
/* 321 */       sheepEntity.setColor(DyeColor.RED);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getInitialCooldown() {
/* 327 */     return 40;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getSpellTicks() {
/* 332 */     return 60;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int startTimeDelay() {
/* 337 */     return 140;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getSoundPrepare() {
/* 342 */     return SoundEvents.ENTITY_EVOKER_PREPARE_WOLOLO;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SpellcastingIllagerEntity.Spell getSpell() {
/* 347 */     return SpellcastingIllagerEntity.Spell.WOLOLO;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\EvokerEntity$WololoGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */