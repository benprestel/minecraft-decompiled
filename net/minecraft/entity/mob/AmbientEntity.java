/*    */ package net.minecraft.entity.mob;
/*    */ 
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public abstract class AmbientEntity extends MobEntity {
/*    */   protected AmbientEntity(EntityType<? extends AmbientEntity> entityType, World world) {
/*  8 */     super((EntityType)entityType, world);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canBeLeashed() {
/* 13 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\AmbientEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */