/*    */ package net.minecraft.item;
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.SpawnReason;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.vehicle.AbstractBoatEntity;
/*    */ import net.minecraft.predicate.entity.EntityPredicates;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.hit.HitResult;
/*    */ import net.minecraft.util.math.Box;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.RaycastContext;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class BoatItem extends Item {
/*    */   public BoatItem(EntityType<? extends AbstractBoatEntity> boatEntityType, Item.Settings settings) {
/* 26 */     super(settings);
/* 27 */     this.boatEntityType = boatEntityType;
/*    */   }
/*    */   private final EntityType<? extends AbstractBoatEntity> boatEntityType;
/*    */   
/*    */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/* 32 */     ItemStack itemStack = user.getStackInHand(hand);
/* 33 */     BlockHitResult blockHitResult = raycast(world, user, RaycastContext.FluidHandling.ANY);
/* 34 */     if (blockHitResult.getType() == HitResult.Type.MISS) {
/* 35 */       return (ActionResult)ActionResult.PASS;
/*    */     }
/* 37 */     Vec3d vec3d = user.getRotationVec(1.0F);
/* 38 */     double d = 5.0D;
/* 39 */     List<Entity> list = world.getOtherEntities((Entity)user, user.getBoundingBox().stretch(vec3d.multiply(5.0D)).expand(1.0D), EntityPredicates.CAN_HIT);
/* 40 */     if (!list.isEmpty()) {
/* 41 */       Vec3d vec3d2 = user.getEyePos();
/*    */       
/* 43 */       for (Entity entity : list) {
/* 44 */         Box box = entity.getBoundingBox().expand(entity.getTargetingMargin());
/* 45 */         if (box.contains(vec3d2)) {
/* 46 */           return (ActionResult)ActionResult.PASS;
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 51 */     if (blockHitResult.getType() == HitResult.Type.BLOCK) {
/* 52 */       AbstractBoatEntity abstractBoatEntity = createEntity(world, (HitResult)blockHitResult, itemStack, user);
/* 53 */       if (abstractBoatEntity == null) {
/* 54 */         return (ActionResult)ActionResult.FAIL;
/*    */       }
/* 56 */       abstractBoatEntity.setYaw(user.getYaw());
/* 57 */       if (!world.isSpaceEmpty((Entity)abstractBoatEntity, abstractBoatEntity.getBoundingBox())) {
/* 58 */         return (ActionResult)ActionResult.FAIL;
/*    */       }
/* 60 */       if (!world.isClient) {
/* 61 */         world.spawnEntity((Entity)abstractBoatEntity);
/* 62 */         world.emitGameEvent((Entity)user, (RegistryEntry)GameEvent.ENTITY_PLACE, blockHitResult.getPos());
/* 63 */         itemStack.decrementUnlessCreative(1, (LivingEntity)user);
/*    */       } 
/*    */       
/* 66 */       user.incrementStat(Stats.USED.getOrCreateStat(this));
/* 67 */       return (ActionResult)ActionResult.SUCCESS;
/*    */     } 
/*    */ 
/*    */     
/* 71 */     return (ActionResult)ActionResult.PASS;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   private AbstractBoatEntity createEntity(World world, HitResult hitResult, ItemStack stack, PlayerEntity player) {
/* 78 */     AbstractBoatEntity abstractBoatEntity = (AbstractBoatEntity)this.boatEntityType.create(world, SpawnReason.SPAWN_ITEM_USE);
/* 79 */     if (abstractBoatEntity != null) {
/* 80 */       Vec3d vec3d = hitResult.getPos();
/* 81 */       abstractBoatEntity.initPosition(vec3d.x, vec3d.y, vec3d.z);
/* 82 */       if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 83 */         EntityType.copier((World)serverWorld, stack, (LivingEntity)player).accept(abstractBoatEntity); }
/*    */     
/*    */     } 
/*    */     
/* 87 */     return abstractBoatEntity;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\BoatItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */