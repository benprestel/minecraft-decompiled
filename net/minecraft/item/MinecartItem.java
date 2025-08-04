/*    */ package net.minecraft.item;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.block.AbstractRailBlock;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.enums.RailShape;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.SpawnReason;
/*    */ import net.minecraft.entity.vehicle.AbstractMinecartEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public class MinecartItem extends Item {
/*    */   public MinecartItem(EntityType<? extends AbstractMinecartEntity> type, Item.Settings settings) {
/* 22 */     super(settings);
/* 23 */     this.type = type;
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult useOnBlock(ItemUsageContext context) {
/* 28 */     World world = context.getWorld();
/* 29 */     BlockPos blockPos = context.getBlockPos();
/* 30 */     BlockState blockState = world.getBlockState(blockPos);
/* 31 */     if (!blockState.isIn(BlockTags.RAILS)) {
/* 32 */       return (ActionResult)ActionResult.FAIL;
/*    */     }
/* 34 */     ItemStack itemStack = context.getStack();
/* 35 */     RailShape railShape = (blockState.getBlock() instanceof AbstractRailBlock) ? (RailShape)blockState.get(((AbstractRailBlock)blockState.getBlock()).getShapeProperty()) : RailShape.NORTH_SOUTH;
/*    */ 
/*    */     
/* 38 */     double d = 0.0D;
/* 39 */     if (railShape.isAscending()) {
/* 40 */       d = 0.5D;
/*    */     }
/*    */     
/* 43 */     Vec3d vec3d = new Vec3d(blockPos.getX() + 0.5D, blockPos.getY() + 0.0625D + d, blockPos.getZ() + 0.5D);
/*    */     
/* 45 */     AbstractMinecartEntity abstractMinecartEntity = AbstractMinecartEntity.create(world, vec3d.x, vec3d.y, vec3d.z, this.type, SpawnReason.DISPENSER, itemStack, context.getPlayer());
/*    */     
/* 47 */     if (abstractMinecartEntity == null) {
/* 48 */       return (ActionResult)ActionResult.FAIL;
/*    */     }
/* 50 */     if (AbstractMinecartEntity.areMinecartImprovementsEnabled(world)) {
/* 51 */       List<Entity> list = world.getOtherEntities(null, abstractMinecartEntity.getBoundingBox()); for (Entity entity : list) {
/* 52 */         if (entity instanceof AbstractMinecartEntity) {
/* 53 */           return (ActionResult)ActionResult.FAIL;
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 58 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 59 */       serverWorld.spawnEntity((Entity)abstractMinecartEntity);
/* 60 */       serverWorld.emitGameEvent((RegistryEntry)GameEvent.ENTITY_PLACE, blockPos, GameEvent.Emitter.of((Entity)context.getPlayer(), serverWorld.getBlockState(blockPos.down()))); }
/*    */ 
/*    */     
/* 63 */     itemStack.decrement(1);
/* 64 */     return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */   
/*    */   private final EntityType<? extends AbstractMinecartEntity> type;
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\MinecartItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */