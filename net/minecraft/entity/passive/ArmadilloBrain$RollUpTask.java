/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import java.util.Map;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.task.MultiTickTask;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.TimeHelper;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RollUpTask
/*     */   extends MultiTickTask<ArmadilloEntity>
/*     */ {
/*     */   static final int RUN_TIME_IN_TICKS = 5 * TimeHelper.MINUTE_IN_SECONDS * 20;
/*     */   static final int field_49088 = 5;
/*     */   static final int field_49089 = 75;
/*     */   int ticksUntilPeek;
/*     */   boolean considerPeeking;
/*     */   
/*     */   public RollUpTask() {
/* 164 */     super(Map.of(), RUN_TIME_IN_TICKS); this.ticksUntilPeek = 0;
/*     */   }
/*     */   
/*     */   protected void keepRunning(ServerWorld serverWorld, ArmadilloEntity armadilloEntity, long l) {
/* 168 */     super.keepRunning(serverWorld, (LivingEntity)armadilloEntity, l);
/* 169 */     if (this.ticksUntilPeek > 0) {
/* 170 */       this.ticksUntilPeek--;
/*     */     }
/*     */     
/* 173 */     if (armadilloEntity.shouldSwitchToScaredState()) {
/* 174 */       armadilloEntity.setState(ArmadilloEntity.State.SCARED);
/* 175 */       if (armadilloEntity.isOnGround())
/* 176 */         armadilloEntity.playSoundIfNotSilent(SoundEvents.ENTITY_ARMADILLO_LAND); 
/*     */       return;
/*     */     } 
/* 179 */     ArmadilloEntity.State state = armadilloEntity.getState();
/* 180 */     long m = armadilloEntity.getBrain().getMemoryExpiry(MemoryModuleType.DANGER_DETECTED_RECENTLY);
/* 181 */     boolean bl = (m > 75L);
/* 182 */     if (bl != this.considerPeeking) {
/* 183 */       this.ticksUntilPeek = calculateTicksUntilPeek(armadilloEntity);
/*     */     }
/*     */     
/* 186 */     this.considerPeeking = bl;
/* 187 */     if (state == ArmadilloEntity.State.SCARED) {
/* 188 */       if (this.ticksUntilPeek == 0 && armadilloEntity.isOnGround() && bl) {
/* 189 */         serverWorld.sendEntityStatus((Entity)armadilloEntity, (byte)64);
/* 190 */         this.ticksUntilPeek = calculateTicksUntilPeek(armadilloEntity);
/*     */       } 
/*     */       
/* 193 */       if (m < ArmadilloEntity.State.UNROLLING.getLengthInTicks()) {
/* 194 */         armadilloEntity.playSoundIfNotSilent(SoundEvents.ENTITY_ARMADILLO_UNROLL_START);
/* 195 */         armadilloEntity.setState(ArmadilloEntity.State.UNROLLING);
/*     */       } 
/* 197 */     } else if (state == ArmadilloEntity.State.UNROLLING && m > ArmadilloEntity.State.UNROLLING.getLengthInTicks()) {
/* 198 */       armadilloEntity.setState(ArmadilloEntity.State.SCARED);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private int calculateTicksUntilPeek(ArmadilloEntity entity) {
/* 204 */     return ArmadilloEntity.State.SCARED.getLengthInTicks() + entity.getRandom().nextBetween(100, 400);
/*     */   }
/*     */   
/*     */   protected boolean shouldRun(ServerWorld serverWorld, ArmadilloEntity armadilloEntity) {
/* 208 */     return armadilloEntity.isOnGround();
/*     */   }
/*     */   
/*     */   protected boolean shouldKeepRunning(ServerWorld serverWorld, ArmadilloEntity armadilloEntity, long l) {
/* 212 */     return armadilloEntity.getState().shouldRunRollUpTask();
/*     */   }
/*     */   
/*     */   protected void run(ServerWorld serverWorld, ArmadilloEntity armadilloEntity, long l) {
/* 216 */     armadilloEntity.startRolling();
/*     */   }
/*     */   
/*     */   protected void finishRunning(ServerWorld serverWorld, ArmadilloEntity armadilloEntity, long l) {
/* 220 */     if (!armadilloEntity.canRollUp())
/* 221 */       armadilloEntity.unroll(); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\ArmadilloBrain$RollUpTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */