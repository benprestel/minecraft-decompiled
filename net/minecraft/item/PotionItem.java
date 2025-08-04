/*    */ package net.minecraft.item;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.PotionContentsComponent;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.potion.Potions;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public class PotionItem extends Item {
/*    */   public PotionItem(Item.Settings settings) {
/* 24 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack getDefaultStack() {
/* 29 */     ItemStack itemStack = super.getDefaultStack();
/* 30 */     itemStack.set(DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(Potions.WATER));
/* 31 */     return itemStack;
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult useOnBlock(ItemUsageContext context) {
/* 36 */     World world = context.getWorld();
/* 37 */     BlockPos blockPos = context.getBlockPos();
/* 38 */     PlayerEntity playerEntity = context.getPlayer();
/* 39 */     ItemStack itemStack = context.getStack();
/* 40 */     PotionContentsComponent potionContentsComponent = (PotionContentsComponent)itemStack.getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT);
/* 41 */     BlockState blockState = world.getBlockState(blockPos);
/* 42 */     if (context.getSide() != Direction.DOWN && blockState.isIn(BlockTags.CONVERTABLE_TO_MUD) && potionContentsComponent.matches(Potions.WATER)) {
/* 43 */       world.playSound(null, blockPos, SoundEvents.ENTITY_GENERIC_SPLASH, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 44 */       playerEntity.setStackInHand(context.getHand(), ItemUsage.exchangeStack(itemStack, playerEntity, new ItemStack(Items.GLASS_BOTTLE)));
/* 45 */       playerEntity.incrementStat(Stats.USED.getOrCreateStat(itemStack.getItem()));
/* 46 */       if (!world.isClient) {
/* 47 */         ServerWorld serverWorld = (ServerWorld)world;
/*    */         
/* 49 */         for (int i = 0; i < 5; i++) {
/* 50 */           serverWorld.spawnParticles((ParticleEffect)ParticleTypes.SPLASH, blockPos.getX() + world.random.nextDouble(), (blockPos.getY() + 1), blockPos.getZ() + world.random.nextDouble(), 1, 0.0D, 0.0D, 0.0D, 1.0D);
/*    */         }
/*    */       } 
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
/* 64 */       world.playSound(null, blockPos, SoundEvents.ITEM_BOTTLE_EMPTY, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 65 */       world.emitGameEvent(null, (RegistryEntry)GameEvent.FLUID_PLACE, blockPos);
/* 66 */       world.setBlockState(blockPos, Blocks.MUD.getDefaultState());
/* 67 */       return (ActionResult)ActionResult.SUCCESS;
/*    */     } 
/* 69 */     return (ActionResult)ActionResult.PASS;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Text getName(ItemStack stack) {
/* 75 */     PotionContentsComponent potionContentsComponent = (PotionContentsComponent)stack.get(DataComponentTypes.POTION_CONTENTS);
/* 76 */     return (potionContentsComponent != null) ? potionContentsComponent.getName(this.translationKey + ".effect.") : super.getName(stack);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\PotionItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */