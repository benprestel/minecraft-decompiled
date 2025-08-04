/*    */ package net.minecraft.entity.boss.dragon.phase;
/*    */ 
/*    */ import net.minecraft.entity.boss.dragon.EnderDragonEntity;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ 
/*    */ public abstract class AbstractSittingPhase
/*    */   extends AbstractPhase
/*    */ {
/*    */   public AbstractSittingPhase(EnderDragonEntity enderDragonEntity) {
/* 10 */     super(enderDragonEntity);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isSittingOrHovering() {
/* 15 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public float modifyDamageTaken(DamageSource damageSource, float damage) {
/* 20 */     if (damageSource.getSource() instanceof net.minecraft.entity.projectile.PersistentProjectileEntity || damageSource.getSource() instanceof net.minecraft.entity.projectile.WindChargeEntity)
/*    */     
/*    */     { 
/* 23 */       damageSource.getSource().setOnFireFor(1.0F);
/* 24 */       return 0.0F; }  return super.modifyDamageTaken(damageSource, damage);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\phase\AbstractSittingPhase.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */