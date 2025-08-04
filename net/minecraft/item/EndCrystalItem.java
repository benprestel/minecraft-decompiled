/*    */ package net.minecraft.item;
/*    */ import java.util.List;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.boss.dragon.EnderDragonFight;
/*    */ import net.minecraft.entity.decoration.EndCrystalEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Box;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public class EndCrystalItem extends Item {
/*    */   public EndCrystalItem(Item.Settings settings) {
/* 18 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult useOnBlock(ItemUsageContext context) {
/* 23 */     World world = context.getWorld();
/* 24 */     BlockPos blockPos = context.getBlockPos();
/* 25 */     BlockState blockState = world.getBlockState(blockPos);
/* 26 */     if (!blockState.isOf(Blocks.OBSIDIAN) && !blockState.isOf(Blocks.BEDROCK)) {
/* 27 */       return (ActionResult)ActionResult.FAIL;
/*    */     }
/* 29 */     BlockPos blockPos2 = blockPos.up();
/* 30 */     if (!world.isAir(blockPos2)) {
/* 31 */       return (ActionResult)ActionResult.FAIL;
/*    */     }
/* 33 */     double d = blockPos2.getX();
/* 34 */     double e = blockPos2.getY();
/* 35 */     double f = blockPos2.getZ();
/* 36 */     List<Entity> list = world.getOtherEntities(null, new Box(d, e, f, d + 1.0D, e + 2.0D, f + 1.0D));
/* 37 */     if (!list.isEmpty()) {
/* 38 */       return (ActionResult)ActionResult.FAIL;
/*    */     }
/* 40 */     if (world instanceof ServerWorld) {
/* 41 */       EndCrystalEntity endCrystalEntity = new EndCrystalEntity(world, d + 0.5D, e, f + 0.5D);
/* 42 */       endCrystalEntity.setShowBottom(false);
/* 43 */       world.spawnEntity((Entity)endCrystalEntity);
/* 44 */       world.emitGameEvent((Entity)context.getPlayer(), (RegistryEntry)GameEvent.ENTITY_PLACE, blockPos2);
/* 45 */       EnderDragonFight enderDragonFight = ((ServerWorld)world).getEnderDragonFight();
/* 46 */       if (enderDragonFight != null) {
/* 47 */         enderDragonFight.respawnDragon();
/*    */       }
/*    */     } 
/*    */     
/* 51 */     context.getStack().decrement(1);
/* 52 */     return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\EndCrystalItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */