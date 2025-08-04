/*    */ package net.minecraft.item;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.google.common.collect.Maps;
/*    */ import java.util.Map;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.CampfireBlock;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ShovelItem
/*    */   extends Item
/*    */ {
/*    */   protected static final Map<Block, BlockState> PATH_STATES = Maps.newHashMap((Map)(new ImmutableMap.Builder()).put(Blocks.GRASS_BLOCK, Blocks.DIRT_PATH.getDefaultState()).put(Blocks.DIRT, Blocks.DIRT_PATH.getDefaultState()).put(Blocks.PODZOL, Blocks.DIRT_PATH.getDefaultState()).put(Blocks.COARSE_DIRT, Blocks.DIRT_PATH.getDefaultState()).put(Blocks.MYCELIUM, Blocks.DIRT_PATH.getDefaultState()).put(Blocks.ROOTED_DIRT, Blocks.DIRT_PATH.getDefaultState()).build());
/*    */   
/*    */   public ShovelItem(ToolMaterial material, float attackDamage, float attackSpeed, Item.Settings settings) {
/* 34 */     super(settings.shovel(material, attackDamage, attackSpeed));
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult useOnBlock(ItemUsageContext context) {
/* 39 */     World world = context.getWorld();
/* 40 */     BlockPos blockPos = context.getBlockPos();
/* 41 */     BlockState blockState = world.getBlockState(blockPos);
/* 42 */     if (context.getSide() != Direction.DOWN)
/*    */     
/*    */     { 
/* 45 */       PlayerEntity playerEntity = context.getPlayer();
/* 46 */       BlockState blockState2 = PATH_STATES.get(blockState.getBlock());
/* 47 */       BlockState blockState3 = null;
/* 48 */       if (blockState2 != null && world.getBlockState(blockPos.up()).isAir()) {
/* 49 */         world.playSound((Entity)playerEntity, blockPos, SoundEvents.ITEM_SHOVEL_FLATTEN, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 50 */         blockState3 = blockState2;
/* 51 */       } else if (blockState.getBlock() instanceof CampfireBlock && ((Boolean)blockState.get((Property)CampfireBlock.LIT)).booleanValue()) {
/* 52 */         if (!world.isClient()) {
/* 53 */           world.syncWorldEvent(null, 1009, blockPos, 0);
/*    */         }
/*    */         
/* 56 */         CampfireBlock.extinguish((Entity)context.getPlayer(), (WorldAccess)world, blockPos, blockState);
/* 57 */         blockState3 = (BlockState)blockState.with((Property)CampfireBlock.LIT, Boolean.valueOf(false));
/*    */       } 
/*    */       
/* 60 */       if (blockState3 != null) {
/* 61 */         if (!world.isClient) {
/* 62 */           world.setBlockState(blockPos, blockState3, 11);
/* 63 */           world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, blockPos, GameEvent.Emitter.of((Entity)playerEntity, blockState3));
/* 64 */           if (playerEntity != null) {
/* 65 */             context.getStack().damage(1, (LivingEntity)playerEntity, LivingEntity.getSlotForHand(context.getHand()));
/*    */           }
/*    */         } 
/*    */         
/* 69 */         return (ActionResult)ActionResult.SUCCESS;
/*    */       } 
/* 71 */       return (ActionResult)ActionResult.PASS; }  return (ActionResult)ActionResult.PASS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ShovelItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */