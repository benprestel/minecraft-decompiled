/*    */ package net.minecraft.entity.vehicle;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class MinecartEntity extends AbstractMinecartEntity {
/*    */   private float field_52518;
/*    */   
/*    */   public MinecartEntity(EntityType<?> entityType, World world) {
/* 20 */     super(entityType, world);
/*    */   }
/*    */   private float field_52519;
/*    */   
/*    */   public ActionResult interact(PlayerEntity player, Hand hand) {
/* 25 */     if (!player.shouldCancelInteraction() && !hasPassengers() && ((getWorld()).isClient || player.startRiding(this))) {
/* 26 */       this.field_52519 = this.field_52518;
/* 27 */       if (!(getWorld()).isClient) {
/* 28 */         return player.startRiding(this) ? (ActionResult)ActionResult.CONSUME : (ActionResult)ActionResult.PASS;
/*    */       }
/* 30 */       return (ActionResult)ActionResult.SUCCESS;
/*    */     } 
/*    */     
/* 33 */     return (ActionResult)ActionResult.PASS;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected Item asItem() {
/* 39 */     return Items.MINECART;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack getPickBlockStack() {
/* 44 */     return new ItemStack((ItemConvertible)Items.MINECART);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onActivatorRail(int x, int y, int z, boolean powered) {
/* 49 */     if (powered) {
/* 50 */       if (hasPassengers()) {
/* 51 */         removeAllPassengers();
/*    */       }
/*    */       
/* 54 */       if (getDamageWobbleTicks() == 0) {
/* 55 */         setDamageWobbleSide(-getDamageWobbleSide());
/* 56 */         setDamageWobbleTicks(10);
/* 57 */         setDamageWobbleStrength(50.0F);
/* 58 */         scheduleVelocityUpdate();
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isRideable() {
/* 65 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 70 */     double d = getYaw();
/* 71 */     Vec3d vec3d = getPos();
/* 72 */     super.tick();
/* 73 */     double e = (getYaw() - d) % 360.0D;
/* 74 */     if ((getWorld()).isClient && vec3d.distanceTo(getPos()) > 0.01D) {
/* 75 */       this.field_52518 += (float)e;
/* 76 */       this.field_52518 %= 360.0F;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected void updatePassengerPosition(Entity passenger, Entity.PositionUpdater positionUpdater) {
/* 82 */     super.updatePassengerPosition(passenger, positionUpdater);
/* 83 */     if ((getWorld()).isClient && passenger instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)passenger; if (playerEntity.shouldRotateWithMinecart() && areMinecartImprovementsEnabled(getWorld())) {
/*    */ 
/*    */ 
/*    */         
/* 87 */         float f = (float)MathHelper.lerpAngleDegrees(0.5D, this.field_52519, this.field_52518);
/* 88 */         playerEntity.setYaw(playerEntity.getYaw() - f - this.field_52519);
/* 89 */         this.field_52519 = f;
/*    */       }  }
/*    */   
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\MinecartEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */