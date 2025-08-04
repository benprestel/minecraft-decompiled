/*    */ package net.minecraft.entity.passive;
/*    */ 
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public abstract class GolemEntity extends PathAwareEntity {
/*    */   protected GolemEntity(EntityType<? extends GolemEntity> entityType, World world) {
/* 12 */     super(entityType, world);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected SoundEvent getAmbientSound() {
/* 18 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected SoundEvent getHurtSound(DamageSource source) {
/* 24 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected SoundEvent getDeathSound() {
/* 30 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMinAmbientSoundDelay() {
/* 35 */     return 120;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canImmediatelyDespawn(double distanceSquared) {
/* 40 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\GolemEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */