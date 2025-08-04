/*    */ package net.minecraft.entity.mob;
/*    */ 
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*    */ import net.minecraft.entity.attribute.EntityAttributes;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class GiantEntity extends HostileEntity {
/*    */   public GiantEntity(EntityType<? extends GiantEntity> entityType, World world) {
/* 12 */     super((EntityType)entityType, world);
/*    */   }
/*    */   
/*    */   public static DefaultAttributeContainer.Builder createGiantAttributes() {
/* 16 */     return HostileEntity.createHostileAttributes()
/* 17 */       .add(EntityAttributes.MAX_HEALTH, 100.0D)
/* 18 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.5D)
/* 19 */       .add(EntityAttributes.ATTACK_DAMAGE, 50.0D)
/* 20 */       .add(EntityAttributes.CAMERA_DISTANCE, 16.0D);
/*    */   }
/*    */ 
/*    */   
/*    */   public float getPathfindingFavor(BlockPos pos, WorldView world) {
/* 25 */     return world.getPhototaxisFavor(pos);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\GiantEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */