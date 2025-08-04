/*    */ package net.minecraft.item;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.decoration.ArmorStandEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Box;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public class ArmorStandItem extends Item {
/*    */   public ArmorStandItem(Item.Settings settings) {
/* 21 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult useOnBlock(ItemUsageContext context) {
/* 26 */     Direction direction = context.getSide();
/* 27 */     if (direction == Direction.DOWN) {
/* 28 */       return (ActionResult)ActionResult.FAIL;
/*    */     }
/* 30 */     World world = context.getWorld();
/* 31 */     ItemPlacementContext itemPlacementContext = new ItemPlacementContext(context);
/* 32 */     BlockPos blockPos = itemPlacementContext.getBlockPos();
/* 33 */     ItemStack itemStack = context.getStack();
/* 34 */     Vec3d vec3d = Vec3d.ofBottomCenter((Vec3i)blockPos);
/* 35 */     Box box = EntityType.ARMOR_STAND.getDimensions().getBoxAt(vec3d.getX(), vec3d.getY(), vec3d.getZ());
/* 36 */     if (!world.isSpaceEmpty(null, box) || !world.getOtherEntities(null, box).isEmpty())
/*    */     {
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 56 */       return (ActionResult)ActionResult.FAIL; }  if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; Consumer<ArmorStandEntity> consumer = EntityType.copier((World)serverWorld, itemStack, (LivingEntity)context.getPlayer()); ArmorStandEntity armorStandEntity = (ArmorStandEntity)EntityType.ARMOR_STAND.create(serverWorld, consumer, blockPos, SpawnReason.SPAWN_ITEM_USE, true, true); if (armorStandEntity == null) return (ActionResult)ActionResult.FAIL;  float f = MathHelper.floor((MathHelper.wrapDegrees(context.getPlayerYaw() - 180.0F) + 22.5F) / 45.0F) * 45.0F; armorStandEntity.refreshPositionAndAngles(armorStandEntity.getX(), armorStandEntity.getY(), armorStandEntity.getZ(), f, 0.0F); serverWorld.spawnEntityAndPassengers((Entity)armorStandEntity); world.playSound(null, armorStandEntity.getX(), armorStandEntity.getY(), armorStandEntity.getZ(), SoundEvents.ENTITY_ARMOR_STAND_PLACE, SoundCategory.BLOCKS, 0.75F, 0.8F); armorStandEntity.emitGameEvent((RegistryEntry)GameEvent.ENTITY_PLACE, (Entity)context.getPlayer()); }  itemStack.decrement(1); return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ArmorStandItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */