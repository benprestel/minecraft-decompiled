/*     */ package net.minecraft.item;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.Map;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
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
/*     */ public class HoeItem
/*     */   extends Item
/*     */ {
/*  40 */   protected static final Map<Block, Pair<Predicate<ItemUsageContext>, Consumer<ItemUsageContext>>> TILLING_ACTIONS = Maps.newHashMap((Map)ImmutableMap.of(Blocks.GRASS_BLOCK, Pair.of(HoeItem::canTillFarmland, createTillAction(Blocks.FARMLAND.getDefaultState())), Blocks.DIRT_PATH, Pair.of(HoeItem::canTillFarmland, createTillAction(Blocks.FARMLAND.getDefaultState())), Blocks.DIRT, Pair.of(HoeItem::canTillFarmland, createTillAction(Blocks.FARMLAND.getDefaultState())), Blocks.COARSE_DIRT, Pair.of(HoeItem::canTillFarmland, createTillAction(Blocks.DIRT.getDefaultState())), Blocks.ROOTED_DIRT, Pair.of(itemUsageContext -> true, createTillAndDropAction(Blocks.DIRT.getDefaultState(), Items.HANGING_ROOTS))));
/*     */ 
/*     */ 
/*     */   
/*     */   public HoeItem(ToolMaterial material, float attackDamage, float attackSpeed, Item.Settings settings) {
/*  45 */     super(settings.hoe(material, attackDamage, attackSpeed));
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult useOnBlock(ItemUsageContext context) {
/*  50 */     World world = context.getWorld();
/*  51 */     BlockPos blockPos = context.getBlockPos();
/*  52 */     Pair<Predicate<ItemUsageContext>, Consumer<ItemUsageContext>> pair = TILLING_ACTIONS.get(world.getBlockState(blockPos).getBlock());
/*     */ 
/*     */     
/*  55 */     if (pair == null) {
/*  56 */       return (ActionResult)ActionResult.PASS;
/*     */     }
/*  58 */     Predicate<ItemUsageContext> predicate = (Predicate<ItemUsageContext>)pair.getFirst();
/*  59 */     Consumer<ItemUsageContext> consumer = (Consumer<ItemUsageContext>)pair.getSecond();
/*  60 */     if (predicate.test(context)) {
/*  61 */       PlayerEntity playerEntity = context.getPlayer();
/*  62 */       world.playSound((Entity)playerEntity, blockPos, SoundEvents.ITEM_HOE_TILL, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*  63 */       if (!world.isClient) {
/*  64 */         consumer.accept(context);
/*  65 */         if (playerEntity != null) {
/*  66 */           context.getStack().damage(1, (LivingEntity)playerEntity, LivingEntity.getSlotForHand(context.getHand()));
/*     */         }
/*     */       } 
/*     */       
/*  70 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/*  72 */     return (ActionResult)ActionResult.PASS;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Consumer<ItemUsageContext> createTillAction(BlockState result) {
/*  83 */     return context -> {
/*     */         context.getWorld().setBlockState(context.getBlockPos(), blockState, 11);
/*     */         context.getWorld().emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, context.getBlockPos(), GameEvent.Emitter.of((Entity)context.getPlayer(), blockState));
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Consumer<ItemUsageContext> createTillAndDropAction(BlockState result, ItemConvertible droppedItem) {
/*  96 */     return context -> {
/*     */         context.getWorld().setBlockState(context.getBlockPos(), blockState, 11);
/*     */         context.getWorld().emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, context.getBlockPos(), GameEvent.Emitter.of((Entity)context.getPlayer(), blockState));
/*     */         Block.dropStack(context.getWorld(), context.getBlockPos(), context.getSide(), new ItemStack(itemConvertible));
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean canTillFarmland(ItemUsageContext context) {
/* 108 */     return (context.getSide() != Direction.DOWN && context.getWorld().getBlockState(context.getBlockPos().up()).isAir());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\HoeItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */