/*    */ package net.minecraft.entity.boss.dragon.phase;
/*    */ 
/*    */ import net.minecraft.entity.boss.dragon.EnderDragonEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ 
/*    */ public class SittingAttackingPhase extends AbstractSittingPhase {
/*    */   private static final int DURATION = 40;
/*    */   private int ticks;
/*    */   
/*    */   public SittingAttackingPhase(EnderDragonEntity enderDragonEntity) {
/* 12 */     super(enderDragonEntity);
/*    */   }
/*    */ 
/*    */   
/*    */   public void clientTick() {
/* 17 */     this.dragon.getWorld().playSoundClient(this.dragon.getX(), this.dragon.getY(), this.dragon.getZ(), SoundEvents.ENTITY_ENDER_DRAGON_GROWL, this.dragon.getSoundCategory(), 2.5F, 0.8F + this.dragon.getRandom().nextFloat() * 0.3F, false);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void serverTick(ServerWorld world) {
/* 33 */     if (this.ticks++ >= 40) {
/* 34 */       this.dragon.getPhaseManager().setPhase(PhaseType.SITTING_FLAMING);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void beginPhase() {
/* 40 */     this.ticks = 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public PhaseType<SittingAttackingPhase> getType() {
/* 45 */     return PhaseType.SITTING_ATTACKING;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\phase\SittingAttackingPhase.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */