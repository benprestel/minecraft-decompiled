/*     */ package net.minecraft.item;
/*     */ 
/*     */ import com.google.common.collect.BiMap;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.Oxidizable;
/*     */ import net.minecraft.block.PillarBlock;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AxeItem
/*     */   extends Item
/*     */ {
/*     */   protected static final Map<Block, Block> STRIPPED_BLOCKS = (Map<Block, Block>)(new ImmutableMap.Builder()).put(Blocks.OAK_WOOD, Blocks.STRIPPED_OAK_WOOD).put(Blocks.OAK_LOG, Blocks.STRIPPED_OAK_LOG).put(Blocks.DARK_OAK_WOOD, Blocks.STRIPPED_DARK_OAK_WOOD).put(Blocks.DARK_OAK_LOG, Blocks.STRIPPED_DARK_OAK_LOG).put(Blocks.PALE_OAK_WOOD, Blocks.STRIPPED_PALE_OAK_WOOD).put(Blocks.PALE_OAK_LOG, Blocks.STRIPPED_PALE_OAK_LOG).put(Blocks.ACACIA_WOOD, Blocks.STRIPPED_ACACIA_WOOD).put(Blocks.ACACIA_LOG, Blocks.STRIPPED_ACACIA_LOG).put(Blocks.CHERRY_WOOD, Blocks.STRIPPED_CHERRY_WOOD).put(Blocks.CHERRY_LOG, Blocks.STRIPPED_CHERRY_LOG).put(Blocks.BIRCH_WOOD, Blocks.STRIPPED_BIRCH_WOOD).put(Blocks.BIRCH_LOG, Blocks.STRIPPED_BIRCH_LOG).put(Blocks.JUNGLE_WOOD, Blocks.STRIPPED_JUNGLE_WOOD).put(Blocks.JUNGLE_LOG, Blocks.STRIPPED_JUNGLE_LOG).put(Blocks.SPRUCE_WOOD, Blocks.STRIPPED_SPRUCE_WOOD).put(Blocks.SPRUCE_LOG, Blocks.STRIPPED_SPRUCE_LOG).put(Blocks.WARPED_STEM, Blocks.STRIPPED_WARPED_STEM).put(Blocks.WARPED_HYPHAE, Blocks.STRIPPED_WARPED_HYPHAE).put(Blocks.CRIMSON_STEM, Blocks.STRIPPED_CRIMSON_STEM).put(Blocks.CRIMSON_HYPHAE, Blocks.STRIPPED_CRIMSON_HYPHAE).put(Blocks.MANGROVE_WOOD, Blocks.STRIPPED_MANGROVE_WOOD).put(Blocks.MANGROVE_LOG, Blocks.STRIPPED_MANGROVE_LOG).put(Blocks.BAMBOO_BLOCK, Blocks.STRIPPED_BAMBOO_BLOCK).build();
/*     */   
/*     */   public AxeItem(ToolMaterial material, float attackDamage, float attackSpeed, Item.Settings settings) {
/*  56 */     super(settings.axe(material, attackDamage, attackSpeed));
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult useOnBlock(ItemUsageContext context) {
/*  61 */     World world = context.getWorld();
/*  62 */     BlockPos blockPos = context.getBlockPos();
/*  63 */     PlayerEntity playerEntity = context.getPlayer();
/*  64 */     if (shouldCancelStripAttempt(context)) {
/*  65 */       return (ActionResult)ActionResult.PASS;
/*     */     }
/*  67 */     Optional<BlockState> optional = tryStrip(world, blockPos, playerEntity, world.getBlockState(blockPos));
/*  68 */     if (optional.isEmpty()) {
/*  69 */       return (ActionResult)ActionResult.PASS;
/*     */     }
/*  71 */     ItemStack itemStack = context.getStack();
/*  72 */     if (playerEntity instanceof ServerPlayerEntity) {
/*  73 */       Criteria.ITEM_USED_ON_BLOCK.trigger((ServerPlayerEntity)playerEntity, blockPos, itemStack);
/*     */     }
/*     */     
/*  76 */     world.setBlockState(blockPos, optional.get(), 11);
/*  77 */     world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, blockPos, GameEvent.Emitter.of((Entity)playerEntity, optional.get()));
/*  78 */     if (playerEntity != null) {
/*  79 */       itemStack.damage(1, (LivingEntity)playerEntity, LivingEntity.getSlotForHand(context.getHand()));
/*     */     }
/*     */     
/*  82 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean shouldCancelStripAttempt(ItemUsageContext context) {
/*  88 */     PlayerEntity playerEntity = context.getPlayer();
/*  89 */     return (context.getHand().equals(Hand.MAIN_HAND) && playerEntity
/*  90 */       .getOffHandStack().contains(DataComponentTypes.BLOCKS_ATTACKS) && 
/*  91 */       !playerEntity.shouldCancelInteraction());
/*     */   }
/*     */   
/*     */   private Optional<BlockState> tryStrip(World world, BlockPos pos, @Nullable PlayerEntity player, BlockState state) {
/*  95 */     Optional<BlockState> optional = getStrippedState(state);
/*  96 */     if (optional.isPresent()) {
/*  97 */       world.playSound((Entity)player, pos, SoundEvents.ITEM_AXE_STRIP, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*  98 */       return optional;
/*     */     } 
/* 100 */     Optional<BlockState> optional2 = Oxidizable.getDecreasedOxidationState(state);
/* 101 */     if (optional2.isPresent()) {
/* 102 */       world.playSound((Entity)player, pos, SoundEvents.ITEM_AXE_SCRAPE, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 103 */       world.syncWorldEvent((Entity)player, 3005, pos, 0);
/* 104 */       return optional2;
/*     */     } 
/*     */     
/* 107 */     Optional<BlockState> optional3 = Optional.<Block>ofNullable((Block)((BiMap)HoneycombItem.WAXED_TO_UNWAXED_BLOCKS.get()).get(state.getBlock())).map(block -> block.getStateWithProperties(blockState));
/* 108 */     if (optional3.isPresent()) {
/* 109 */       world.playSound((Entity)player, pos, SoundEvents.ITEM_AXE_WAX_OFF, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 110 */       world.syncWorldEvent((Entity)player, 3004, pos, 0);
/* 111 */       return optional3;
/*     */     } 
/* 113 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Optional<BlockState> getStrippedState(BlockState state) {
/* 120 */     return Optional.<Block>ofNullable(STRIPPED_BLOCKS.get(state.getBlock())).map(block -> (BlockState)block.getDefaultState().with((Property)PillarBlock.AXIS, blockState.get((Property)PillarBlock.AXIS)));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\AxeItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */