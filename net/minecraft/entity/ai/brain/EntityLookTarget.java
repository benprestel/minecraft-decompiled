/*    */ package net.minecraft.entity.ai.brain;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public class EntityLookTarget implements LookTarget {
/*    */   private final Entity entity;
/*    */   private final boolean useEyeHeight;
/*    */   private final boolean blockPosAtEye;
/*    */   
/*    */   public EntityLookTarget(Entity entity, boolean useEyeHeight) {
/* 15 */     this(entity, useEyeHeight, false);
/*    */   }
/*    */   
/*    */   public EntityLookTarget(Entity entity, boolean useEyeHeight, boolean blockPosAtEye) {
/* 19 */     this.entity = entity;
/* 20 */     this.useEyeHeight = useEyeHeight;
/* 21 */     this.blockPosAtEye = blockPosAtEye;
/*    */   }
/*    */ 
/*    */   
/*    */   public Vec3d getPos() {
/* 26 */     return this.useEyeHeight ? this.entity.getPos().add(0.0D, this.entity.getStandingEyeHeight(), 0.0D) : this.entity.getPos();
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockPos getBlockPos() {
/* 31 */     return this.blockPosAtEye ? BlockPos.ofFloored((Position)this.entity.getEyePos()) : this.entity.getBlockPos();
/*    */   }
/*    */   
/*    */   public boolean isSeenBy(LivingEntity entity) {
/*    */     LivingEntity livingEntity;
/* 36 */     Entity entity1 = this.entity; if (entity1 instanceof LivingEntity) { livingEntity = (LivingEntity)entity1;
/*    */       
/*    */        }
/*    */     
/*    */     else
/*    */     
/*    */     { 
/*    */       
/* 44 */       return true; }
/*    */     
/*    */     if (!livingEntity.isAlive())
/*    */       return false; 
/*    */     Optional<LivingTargetCache> optional = entity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.VISIBLE_MOBS);
/* 49 */     return (optional.isPresent() && ((LivingTargetCache)optional.get()).contains(livingEntity)); } public Entity getEntity() { return this.entity; }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 53 */     return "EntityTracker for " + String.valueOf(this.entity);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\EntityLookTarget.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */