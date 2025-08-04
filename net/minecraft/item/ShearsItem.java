/*    */ package net.minecraft.item;
/*    */ import net.minecraft.block.AbstractPlantStemBlock;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.ToolComponent;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EquipmentSlot;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public class ShearsItem extends Item {
/*    */   public ShearsItem(Item.Settings settings) {
/* 28 */     super(settings);
/*    */   }
/*    */   
/*    */   public static ToolComponent createToolComponent() {
/* 32 */     RegistryEntryLookup<Block> registryEntryLookup = Registries.createEntryLookup((Registry)Registries.BLOCK);
/* 33 */     return new ToolComponent(
/* 34 */         List.of(
/* 35 */           ToolComponent.Rule.ofAlwaysDropping((RegistryEntryList)RegistryEntryList.of(new RegistryEntry[] { (RegistryEntry)Blocks.COBWEB.getRegistryEntry() }, ), 15.0F), 
/* 36 */           ToolComponent.Rule.of((RegistryEntryList)registryEntryLookup.getOrThrow(BlockTags.LEAVES), 15.0F), 
/* 37 */           ToolComponent.Rule.of((RegistryEntryList)registryEntryLookup.getOrThrow(BlockTags.WOOL), 5.0F), 
/* 38 */           ToolComponent.Rule.of((RegistryEntryList)RegistryEntryList.of(new RegistryEntry[] { (RegistryEntry)Blocks.VINE.getRegistryEntry(), (RegistryEntry)Blocks.GLOW_LICHEN.getRegistryEntry() }, ), 2.0F)), 1.0F, 1, true);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean postMine(ItemStack stack, World world, BlockState state, BlockPos pos, LivingEntity miner) {
/* 48 */     ToolComponent toolComponent = (ToolComponent)stack.get(DataComponentTypes.TOOL);
/* 49 */     if (toolComponent == null) {
/* 50 */       return false;
/*    */     }
/* 52 */     if (!world.isClient() && !state.isIn(BlockTags.FIRE) && toolComponent.damagePerBlock() > 0) {
/* 53 */       stack.damage(toolComponent.damagePerBlock(), miner, EquipmentSlot.MAINHAND);
/*    */     }
/*    */     
/* 56 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ActionResult useOnBlock(ItemUsageContext context) {
/* 62 */     World world = context.getWorld();
/* 63 */     BlockPos blockPos = context.getBlockPos();
/* 64 */     BlockState blockState = world.getBlockState(blockPos);
/* 65 */     Block block = blockState.getBlock(); if (block instanceof AbstractPlantStemBlock) { AbstractPlantStemBlock abstractPlantStemBlock = (AbstractPlantStemBlock)block; if (!abstractPlantStemBlock.hasMaxAge(blockState)) {
/* 66 */         PlayerEntity playerEntity = context.getPlayer();
/* 67 */         ItemStack itemStack = context.getStack();
/* 68 */         if (playerEntity instanceof ServerPlayerEntity) {
/* 69 */           Criteria.ITEM_USED_ON_BLOCK.trigger((ServerPlayerEntity)playerEntity, blockPos, itemStack);
/*    */         }
/*    */         
/* 72 */         world.playSound((Entity)playerEntity, blockPos, SoundEvents.BLOCK_GROWING_PLANT_CROP, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 73 */         BlockState blockState2 = abstractPlantStemBlock.withMaxAge(blockState);
/* 74 */         world.setBlockState(blockPos, blockState2);
/* 75 */         world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, blockPos, GameEvent.Emitter.of((Entity)context.getPlayer(), blockState2));
/* 76 */         if (playerEntity != null) {
/* 77 */           itemStack.damage(1, (LivingEntity)playerEntity, LivingEntity.getSlotForHand(context.getHand()));
/*    */         }
/*    */         
/* 80 */         return (ActionResult)ActionResult.SUCCESS;
/*    */       }  }
/* 82 */      return super.useOnBlock(context);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ShearsItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */