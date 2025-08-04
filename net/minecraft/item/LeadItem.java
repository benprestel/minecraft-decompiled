/*    */ package net.minecraft.item;
/*    */ import java.util.List;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.Leashable;
/*    */ import net.minecraft.entity.decoration.LeashKnotEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public class LeadItem extends Item {
/*    */   public LeadItem(Item.Settings settings) {
/* 17 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult useOnBlock(ItemUsageContext context) {
/* 22 */     World world = context.getWorld();
/* 23 */     BlockPos blockPos = context.getBlockPos();
/* 24 */     BlockState blockState = world.getBlockState(blockPos);
/* 25 */     if (blockState.isIn(BlockTags.FENCES)) {
/* 26 */       PlayerEntity playerEntity = context.getPlayer();
/* 27 */       if (!world.isClient && playerEntity != null) {
/* 28 */         return attachHeldMobsToBlock(playerEntity, world, blockPos);
/*    */       }
/*    */     } 
/*    */     
/* 32 */     return (ActionResult)ActionResult.PASS;
/*    */   }
/*    */   
/*    */   public static ActionResult attachHeldMobsToBlock(PlayerEntity player, World world, BlockPos pos) {
/* 36 */     LeashKnotEntity leashKnotEntity = null;
/* 37 */     List<Leashable> list = Leashable.collectLeashablesAround(world, Vec3d.ofCenter((Vec3i)pos), entity -> (entity.getLeashHolder() == playerEntity));
/* 38 */     boolean bl = false;
/*    */     
/* 40 */     for (Leashable leashable : list) {
/* 41 */       if (leashKnotEntity == null) {
/* 42 */         leashKnotEntity = LeashKnotEntity.getOrCreate(world, pos);
/* 43 */         leashKnotEntity.onPlace();
/*    */       } 
/*    */       
/* 46 */       if (leashable.canBeLeashedTo((Entity)leashKnotEntity)) {
/* 47 */         leashable.attachLeash((Entity)leashKnotEntity, true);
/* 48 */         bl = true;
/*    */       } 
/*    */     } 
/*    */     
/* 52 */     if (bl) {
/* 53 */       world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_ATTACH, pos, GameEvent.Emitter.of((Entity)player));
/* 54 */       return (ActionResult)ActionResult.SUCCESS_SERVER;
/*    */     } 
/* 56 */     return (ActionResult)ActionResult.PASS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\LeadItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */