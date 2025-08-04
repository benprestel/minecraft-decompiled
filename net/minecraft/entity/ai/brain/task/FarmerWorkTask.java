/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.ComposterBlock;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.passive.VillagerEntity;
/*    */ import net.minecraft.inventory.SimpleInventory;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.GlobalPos;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class FarmerWorkTask extends VillagerWorkTask {
/*    */   protected void performAdditionalWork(ServerWorld world, VillagerEntity entity) {
/* 25 */     Optional<GlobalPos> optional = entity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.JOB_SITE);
/* 26 */     if (optional.isEmpty())
/* 27 */       return;  GlobalPos globalPos = optional.get();
/* 28 */     BlockState blockState = world.getBlockState(globalPos.pos());
/* 29 */     if (blockState.isOf(Blocks.COMPOSTER)) {
/* 30 */       craftAndDropBread(world, entity);
/* 31 */       compostSeeds(world, entity, globalPos, blockState);
/*    */     } 
/*    */   }
/*    */   private static final List<Item> COMPOSTABLES = (List<Item>)ImmutableList.of(Items.WHEAT_SEEDS, Items.BEETROOT_SEEDS);
/*    */   
/*    */   private void compostSeeds(ServerWorld world, VillagerEntity entity, GlobalPos pos, BlockState composterState) {
/* 37 */     BlockPos blockPos = pos.pos();
/* 38 */     if (((Integer)composterState.get((Property)ComposterBlock.LEVEL)).intValue() == 8) {
/* 39 */       composterState = ComposterBlock.emptyFullComposter((Entity)entity, composterState, (World)world, blockPos);
/*    */     }
/*    */     
/* 42 */     int i = 20;
/* 43 */     int j = 10;
/* 44 */     int[] is = new int[COMPOSTABLES.size()];
/* 45 */     SimpleInventory simpleInventory = entity.getInventory();
/* 46 */     int k = simpleInventory.size();
/* 47 */     BlockState blockState = composterState;
/*    */     
/* 49 */     for (int l = k - 1; l >= 0 && i > 0; l--) {
/* 50 */       ItemStack itemStack = simpleInventory.getStack(l);
/* 51 */       int m = COMPOSTABLES.indexOf(itemStack.getItem());
/* 52 */       if (m != -1) {
/* 53 */         int n = itemStack.getCount();
/* 54 */         int o = is[m] + n;
/* 55 */         is[m] = o;
/* 56 */         int p = Math.min(Math.min(o - 10, i), n);
/* 57 */         if (p > 0) {
/* 58 */           i -= p;
/*    */           
/* 60 */           for (int q = 0; q < p; q++) {
/* 61 */             blockState = ComposterBlock.compost((Entity)entity, blockState, world, itemStack, blockPos);
/* 62 */             if (((Integer)blockState.get((Property)ComposterBlock.LEVEL)).intValue() == 7) {
/* 63 */               syncComposterEvent(world, composterState, blockPos, blockState);
/*    */               
/*    */               return;
/*    */             } 
/*    */           } 
/*    */         } 
/*    */       } 
/*    */     } 
/* 71 */     syncComposterEvent(world, composterState, blockPos, blockState);
/*    */   }
/*    */   
/*    */   private void syncComposterEvent(ServerWorld world, BlockState oldState, BlockPos pos, BlockState newState) {
/* 75 */     world.syncWorldEvent(1500, pos, (newState != oldState) ? 1 : 0);
/*    */   }
/*    */   
/*    */   private void craftAndDropBread(ServerWorld world, VillagerEntity villager) {
/* 79 */     SimpleInventory simpleInventory = villager.getInventory();
/* 80 */     if (simpleInventory.count(Items.BREAD) > 36)
/* 81 */       return;  int i = simpleInventory.count(Items.WHEAT);
/* 82 */     int j = 3;
/* 83 */     int k = 3;
/* 84 */     int l = Math.min(3, i / 3);
/* 85 */     if (l == 0)
/* 86 */       return;  int m = l * 3;
/* 87 */     simpleInventory.removeItem(Items.WHEAT, m);
/* 88 */     ItemStack itemStack = simpleInventory.addStack(new ItemStack((ItemConvertible)Items.BREAD, l));
/* 89 */     if (!itemStack.isEmpty())
/* 90 */       villager.dropStack(world, itemStack, 0.5F); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\FarmerWorkTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */