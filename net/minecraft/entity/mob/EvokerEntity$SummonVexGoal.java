/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.scoreboard.Team;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class SummonVexGoal
/*     */   extends SpellcastingIllagerEntity.CastSpellGoal
/*     */ {
/*     */   private final TargetPredicate closeVexPredicate = TargetPredicate.createNonAttackable().setBaseMaxDistance(16.0D).ignoreVisibility().ignoreDistanceScalingFactor();
/*     */   
/*     */   SummonVexGoal(EvokerEntity evokerEntity) {
/*     */     super(evokerEntity);
/*     */   }
/*     */   
/*     */   public boolean canStart() {
/* 220 */     if (!super.canStart()) {
/* 221 */       return false;
/*     */     }
/* 223 */     int i = castToServerWorld(this.field_7267.getWorld()).getTargets(VexEntity.class, this.closeVexPredicate, (LivingEntity)this.field_7267, this.field_7267.getBoundingBox().expand(16.0D)).size();
/*     */ 
/*     */     
/* 226 */     return (EvokerEntity.method_7038(this.field_7267).nextInt(8) + 1 > i);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getSpellTicks() {
/* 232 */     return 100;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int startTimeDelay() {
/* 237 */     return 340;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void castSpell() {
/* 242 */     ServerWorld serverWorld = (ServerWorld)this.field_7267.getWorld();
/* 243 */     Team team = this.field_7267.getScoreboardTeam();
/*     */     
/* 245 */     for (int i = 0; i < 3; i++) {
/* 246 */       BlockPos blockPos = this.field_7267.getBlockPos().add(-2 + EvokerEntity.method_7037(this.field_7267).nextInt(5), 1, -2 + EvokerEntity.method_7043(this.field_7267).nextInt(5));
/* 247 */       VexEntity vexEntity = (VexEntity)EntityType.VEX.create(this.field_7267.getWorld(), SpawnReason.MOB_SUMMONED);
/* 248 */       if (vexEntity != null) {
/* 249 */         vexEntity.refreshPositionAndAngles(blockPos, 0.0F, 0.0F);
/* 250 */         vexEntity.initialize((ServerWorldAccess)serverWorld, this.field_7267.getWorld().getLocalDifficulty(blockPos), SpawnReason.MOB_SUMMONED, (EntityData)null);
/* 251 */         vexEntity.setOwner((MobEntity)this.field_7267);
/* 252 */         vexEntity.setBounds(blockPos);
/* 253 */         vexEntity.setLifeTicks(20 * (30 + EvokerEntity.method_7041(this.field_7267).nextInt(90)));
/* 254 */         if (team != null) {
/* 255 */           serverWorld.getScoreboard().addScoreHolderToTeam(vexEntity.getNameForScoreboard(), team);
/*     */         }
/*     */         
/* 258 */         serverWorld.spawnEntityAndPassengers((Entity)vexEntity);
/* 259 */         serverWorld.emitGameEvent((RegistryEntry)GameEvent.ENTITY_PLACE, blockPos, GameEvent.Emitter.of((Entity)this.field_7267));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getSoundPrepare() {
/* 266 */     return SoundEvents.ENTITY_EVOKER_PREPARE_SUMMON;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SpellcastingIllagerEntity.Spell getSpell() {
/* 271 */     return SpellcastingIllagerEntity.Spell.SUMMON_VEX;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\EvokerEntity$SummonVexGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */