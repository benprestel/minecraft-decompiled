/*     */ package net.minecraft.block.cauldron;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.LeveledCauldronBlock;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.BannerPatternsComponent;
/*     */ import net.minecraft.component.type.PotionContentsComponent;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.ItemUsage;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.potion.Potions;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.BlockPos;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface CauldronBehavior
/*     */ {
/*     */   public static final Map<String, CauldronBehaviorMap> BEHAVIOR_MAPS = (Map<String, CauldronBehaviorMap>)new Object2ObjectArrayMap();
/*     */   public static final Codec<CauldronBehaviorMap> CODEC = Codec.stringResolver(CauldronBehaviorMap::name, BEHAVIOR_MAPS::get);
/*     */   public static final CauldronBehaviorMap EMPTY_CAULDRON_BEHAVIOR = createMap("empty");
/*     */   public static final CauldronBehaviorMap WATER_CAULDRON_BEHAVIOR = createMap("water");
/*     */   public static final CauldronBehaviorMap LAVA_CAULDRON_BEHAVIOR = createMap("lava");
/*     */   public static final CauldronBehaviorMap POWDER_SNOW_CAULDRON_BEHAVIOR = createMap("powder_snow");
/*     */   
/*     */   static CauldronBehaviorMap createMap(String name) {
/* 110 */     Object2ObjectOpenHashMap<Item, CauldronBehavior> object2ObjectOpenHashMap = new Object2ObjectOpenHashMap();
/* 111 */     object2ObjectOpenHashMap.defaultReturnValue((state, world, pos, player, hand, stack) -> ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION);
/* 112 */     CauldronBehaviorMap cauldronBehaviorMap = new CauldronBehaviorMap(name, (Map<Item, CauldronBehavior>)object2ObjectOpenHashMap);
/* 113 */     BEHAVIOR_MAPS.put(name, cauldronBehaviorMap);
/* 114 */     return cauldronBehaviorMap;
/*     */   }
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
/*     */   static void registerBehavior() {
/* 136 */     Map<Item, CauldronBehavior> map = EMPTY_CAULDRON_BEHAVIOR.map();
/* 137 */     registerBucketBehavior(map);
/* 138 */     map.put(Items.POTION, (state, world, pos, player, hand, stack) -> {
/*     */           PotionContentsComponent potionContentsComponent = (PotionContentsComponent)stack.get(DataComponentTypes.POTION_CONTENTS);
/*     */           
/*     */           if (potionContentsComponent == null || !potionContentsComponent.matches(Potions.WATER)) {
/*     */             return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
/*     */           }
/*     */           
/*     */           if (!world.isClient) {
/*     */             Item item = stack.getItem();
/*     */             player.setStackInHand(hand, ItemUsage.exchangeStack(stack, player, new ItemStack((ItemConvertible)Items.GLASS_BOTTLE)));
/*     */             player.incrementStat(Stats.USE_CAULDRON);
/*     */             player.incrementStat(Stats.USED.getOrCreateStat(item));
/*     */             world.setBlockState(pos, Blocks.WATER_CAULDRON.getDefaultState());
/*     */             world.playSound(null, pos, SoundEvents.ITEM_BOTTLE_EMPTY, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */             world.emitGameEvent(null, (RegistryEntry)GameEvent.FLUID_PLACE, pos);
/*     */           } 
/*     */           return (ActionResult)ActionResult.SUCCESS;
/*     */         });
/* 156 */     Map<Item, CauldronBehavior> map2 = WATER_CAULDRON_BEHAVIOR.map();
/* 157 */     registerBucketBehavior(map2);
/* 158 */     map2.put(Items.BUCKET, (state, world, pos, player, hand, stack) -> emptyCauldron(state, world, pos, player, hand, stack, new ItemStack((ItemConvertible)Items.WATER_BUCKET), (), SoundEvents.ITEM_BUCKET_FILL));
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
/* 172 */     map2.put(Items.GLASS_BOTTLE, (state, world, pos, player, hand, stack) -> {
/*     */           if (!world.isClient) {
/*     */             Item item = stack.getItem();
/*     */             
/*     */             player.setStackInHand(hand, ItemUsage.exchangeStack(stack, player, PotionContentsComponent.createStack(Items.POTION, Potions.WATER)));
/*     */             player.incrementStat(Stats.USE_CAULDRON);
/*     */             player.incrementStat(Stats.USED.getOrCreateStat(item));
/*     */             LeveledCauldronBlock.decrementFluidLevel(state, world, pos);
/*     */             world.playSound(null, pos, SoundEvents.ITEM_BOTTLE_FILL, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */             world.emitGameEvent(null, (RegistryEntry)GameEvent.FLUID_PICKUP, pos);
/*     */           } 
/*     */           return (ActionResult)ActionResult.SUCCESS;
/*     */         });
/* 185 */     map2.put(Items.POTION, (state, world, pos, player, hand, stack) -> {
/*     */           if (((Integer)state.get((Property)LeveledCauldronBlock.LEVEL)).intValue() == 3) {
/*     */             return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
/*     */           }
/*     */           
/*     */           PotionContentsComponent potionContentsComponent = (PotionContentsComponent)stack.get(DataComponentTypes.POTION_CONTENTS);
/*     */           
/*     */           if (potionContentsComponent == null || !potionContentsComponent.matches(Potions.WATER)) {
/*     */             return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
/*     */           }
/*     */           
/*     */           if (!world.isClient) {
/*     */             player.setStackInHand(hand, ItemUsage.exchangeStack(stack, player, new ItemStack((ItemConvertible)Items.GLASS_BOTTLE)));
/*     */             player.incrementStat(Stats.USE_CAULDRON);
/*     */             player.incrementStat(Stats.USED.getOrCreateStat(stack.getItem()));
/*     */             world.setBlockState(pos, (BlockState)state.cycle((Property)LeveledCauldronBlock.LEVEL));
/*     */             world.playSound(null, pos, SoundEvents.ITEM_BOTTLE_EMPTY, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */             world.emitGameEvent(null, (RegistryEntry)GameEvent.FLUID_PLACE, pos);
/*     */           } 
/*     */           return (ActionResult)ActionResult.SUCCESS;
/*     */         });
/* 206 */     map2.put(Items.LEATHER_BOOTS, CauldronBehavior::cleanArmor);
/* 207 */     map2.put(Items.LEATHER_LEGGINGS, CauldronBehavior::cleanArmor);
/* 208 */     map2.put(Items.LEATHER_CHESTPLATE, CauldronBehavior::cleanArmor);
/* 209 */     map2.put(Items.LEATHER_HELMET, CauldronBehavior::cleanArmor);
/* 210 */     map2.put(Items.LEATHER_HORSE_ARMOR, CauldronBehavior::cleanArmor);
/* 211 */     map2.put(Items.WOLF_ARMOR, CauldronBehavior::cleanArmor);
/* 212 */     map2.put(Items.WHITE_BANNER, CauldronBehavior::cleanBanner);
/* 213 */     map2.put(Items.GRAY_BANNER, CauldronBehavior::cleanBanner);
/* 214 */     map2.put(Items.BLACK_BANNER, CauldronBehavior::cleanBanner);
/* 215 */     map2.put(Items.BLUE_BANNER, CauldronBehavior::cleanBanner);
/* 216 */     map2.put(Items.BROWN_BANNER, CauldronBehavior::cleanBanner);
/* 217 */     map2.put(Items.CYAN_BANNER, CauldronBehavior::cleanBanner);
/* 218 */     map2.put(Items.GREEN_BANNER, CauldronBehavior::cleanBanner);
/* 219 */     map2.put(Items.LIGHT_BLUE_BANNER, CauldronBehavior::cleanBanner);
/* 220 */     map2.put(Items.LIGHT_GRAY_BANNER, CauldronBehavior::cleanBanner);
/* 221 */     map2.put(Items.LIME_BANNER, CauldronBehavior::cleanBanner);
/* 222 */     map2.put(Items.MAGENTA_BANNER, CauldronBehavior::cleanBanner);
/* 223 */     map2.put(Items.ORANGE_BANNER, CauldronBehavior::cleanBanner);
/* 224 */     map2.put(Items.PINK_BANNER, CauldronBehavior::cleanBanner);
/* 225 */     map2.put(Items.PURPLE_BANNER, CauldronBehavior::cleanBanner);
/* 226 */     map2.put(Items.RED_BANNER, CauldronBehavior::cleanBanner);
/* 227 */     map2.put(Items.YELLOW_BANNER, CauldronBehavior::cleanBanner);
/* 228 */     map2.put(Items.WHITE_SHULKER_BOX, CauldronBehavior::cleanShulkerBox);
/* 229 */     map2.put(Items.GRAY_SHULKER_BOX, CauldronBehavior::cleanShulkerBox);
/* 230 */     map2.put(Items.BLACK_SHULKER_BOX, CauldronBehavior::cleanShulkerBox);
/* 231 */     map2.put(Items.BLUE_SHULKER_BOX, CauldronBehavior::cleanShulkerBox);
/* 232 */     map2.put(Items.BROWN_SHULKER_BOX, CauldronBehavior::cleanShulkerBox);
/* 233 */     map2.put(Items.CYAN_SHULKER_BOX, CauldronBehavior::cleanShulkerBox);
/* 234 */     map2.put(Items.GREEN_SHULKER_BOX, CauldronBehavior::cleanShulkerBox);
/* 235 */     map2.put(Items.LIGHT_BLUE_SHULKER_BOX, CauldronBehavior::cleanShulkerBox);
/* 236 */     map2.put(Items.LIGHT_GRAY_SHULKER_BOX, CauldronBehavior::cleanShulkerBox);
/* 237 */     map2.put(Items.LIME_SHULKER_BOX, CauldronBehavior::cleanShulkerBox);
/* 238 */     map2.put(Items.MAGENTA_SHULKER_BOX, CauldronBehavior::cleanShulkerBox);
/* 239 */     map2.put(Items.ORANGE_SHULKER_BOX, CauldronBehavior::cleanShulkerBox);
/* 240 */     map2.put(Items.PINK_SHULKER_BOX, CauldronBehavior::cleanShulkerBox);
/* 241 */     map2.put(Items.PURPLE_SHULKER_BOX, CauldronBehavior::cleanShulkerBox);
/* 242 */     map2.put(Items.RED_SHULKER_BOX, CauldronBehavior::cleanShulkerBox);
/* 243 */     map2.put(Items.YELLOW_SHULKER_BOX, CauldronBehavior::cleanShulkerBox);
/* 244 */     Map<Item, CauldronBehavior> map3 = LAVA_CAULDRON_BEHAVIOR.map();
/* 245 */     map3.put(Items.BUCKET, (state, world, pos, player, hand, stack) -> emptyCauldron(state, world, pos, player, hand, stack, new ItemStack((ItemConvertible)Items.LAVA_BUCKET), (), SoundEvents.ITEM_BUCKET_FILL_LAVA));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 251 */     registerBucketBehavior(map3);
/* 252 */     Map<Item, CauldronBehavior> map4 = POWDER_SNOW_CAULDRON_BEHAVIOR.map();
/* 253 */     map4.put(Items.BUCKET, (state, world, pos, player, hand, stack) -> emptyCauldron(state, world, pos, player, hand, stack, new ItemStack((ItemConvertible)Items.POWDER_SNOW_BUCKET), (), SoundEvents.ITEM_BUCKET_FILL_POWDER_SNOW));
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
/* 267 */     registerBucketBehavior(map4);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static void registerBucketBehavior(Map<Item, CauldronBehavior> behavior) {
/* 274 */     behavior.put(Items.LAVA_BUCKET, CauldronBehavior::tryFillWithLava);
/* 275 */     behavior.put(Items.WATER_BUCKET, CauldronBehavior::tryFillWithWater);
/* 276 */     behavior.put(Items.POWDER_SNOW_BUCKET, CauldronBehavior::tryFillWithPowderSnow);
/*     */   }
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static ActionResult emptyCauldron(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, ItemStack stack, ItemStack output, Predicate<BlockState> fullPredicate, SoundEvent soundEvent) {
/* 305 */     if (!fullPredicate.test(state)) {
/* 306 */       return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
/*     */     }
/* 308 */     if (!world.isClient) {
/* 309 */       Item item = stack.getItem();
/* 310 */       player.setStackInHand(hand, ItemUsage.exchangeStack(stack, player, output));
/* 311 */       player.incrementStat(Stats.USE_CAULDRON);
/* 312 */       player.incrementStat(Stats.USED.getOrCreateStat(item));
/* 313 */       world.setBlockState(pos, Blocks.CAULDRON.getDefaultState());
/* 314 */       world.playSound(null, pos, soundEvent, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 315 */       world.emitGameEvent(null, (RegistryEntry)GameEvent.FLUID_PICKUP, pos);
/*     */     } 
/*     */     
/* 318 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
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
/*     */   static ActionResult fillCauldron(World world, BlockPos pos, PlayerEntity player, Hand hand, ItemStack stack, BlockState state, SoundEvent soundEvent) {
/* 339 */     if (!world.isClient) {
/* 340 */       Item item = stack.getItem();
/* 341 */       player.setStackInHand(hand, ItemUsage.exchangeStack(stack, player, new ItemStack((ItemConvertible)Items.BUCKET)));
/* 342 */       player.incrementStat(Stats.FILL_CAULDRON);
/* 343 */       player.incrementStat(Stats.USED.getOrCreateStat(item));
/* 344 */       world.setBlockState(pos, state);
/* 345 */       world.playSound(null, pos, soundEvent, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 346 */       world.emitGameEvent(null, (RegistryEntry)GameEvent.FLUID_PLACE, pos);
/*     */     } 
/*     */     
/* 349 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */   
/*     */   private static ActionResult tryFillWithWater(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, ItemStack stack) {
/* 354 */     return fillCauldron(world, pos, player, hand, stack, (BlockState)Blocks.WATER_CAULDRON.getDefaultState().with((Property)LeveledCauldronBlock.LEVEL, Integer.valueOf(3)), SoundEvents.ITEM_BUCKET_EMPTY);
/*     */   }
/*     */ 
/*     */   
/*     */   private static ActionResult tryFillWithLava(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, ItemStack stack) {
/* 359 */     return isUnderwater(world, pos) ? (ActionResult)ActionResult.CONSUME : fillCauldron(world, pos, player, hand, stack, Blocks.LAVA_CAULDRON.getDefaultState(), SoundEvents.ITEM_BUCKET_EMPTY_LAVA);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static ActionResult tryFillWithPowderSnow(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, ItemStack stack) {
/* 365 */     return isUnderwater(world, pos) ? (ActionResult)ActionResult.CONSUME : fillCauldron(world, pos, player, hand, stack, (BlockState)Blocks.POWDER_SNOW_CAULDRON.getDefaultState().with((Property)LeveledCauldronBlock.LEVEL, Integer.valueOf(3)), SoundEvents.ITEM_BUCKET_EMPTY_POWDER_SNOW);
/*     */   }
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
/*     */   private static ActionResult cleanShulkerBox(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, ItemStack stack) {
/* 379 */     Block block = Block.getBlockFromItem(stack.getItem());
/* 380 */     if (!(block instanceof net.minecraft.block.ShulkerBoxBlock)) {
/* 381 */       return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
/*     */     }
/* 383 */     if (!world.isClient) {
/* 384 */       ItemStack itemStack = stack.copyComponentsToNewStack((ItemConvertible)Blocks.SHULKER_BOX, 1);
/* 385 */       player.setStackInHand(hand, ItemUsage.exchangeStack(stack, player, itemStack, false));
/* 386 */       player.incrementStat(Stats.CLEAN_SHULKER_BOX);
/* 387 */       LeveledCauldronBlock.decrementFluidLevel(state, world, pos);
/*     */     } 
/*     */     
/* 390 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */   
/*     */   private static ActionResult cleanBanner(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, ItemStack stack) {
/* 395 */     BannerPatternsComponent bannerPatternsComponent = (BannerPatternsComponent)stack.getOrDefault(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT);
/* 396 */     if (bannerPatternsComponent.layers().isEmpty()) {
/* 397 */       return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
/*     */     }
/* 399 */     if (!world.isClient) {
/* 400 */       ItemStack itemStack = stack.copyWithCount(1);
/* 401 */       itemStack.set(DataComponentTypes.BANNER_PATTERNS, bannerPatternsComponent.withoutTopLayer());
/* 402 */       player.setStackInHand(hand, ItemUsage.exchangeStack(stack, player, itemStack, false));
/* 403 */       player.incrementStat(Stats.CLEAN_BANNER);
/* 404 */       LeveledCauldronBlock.decrementFluidLevel(state, world, pos);
/*     */     } 
/*     */     
/* 407 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */   
/*     */   private static ActionResult cleanArmor(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, ItemStack stack) {
/* 412 */     if (!stack.isIn(ItemTags.DYEABLE))
/* 413 */       return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION; 
/* 414 */     if (!stack.contains(DataComponentTypes.DYED_COLOR)) {
/* 415 */       return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
/*     */     }
/* 417 */     if (!world.isClient) {
/* 418 */       stack.remove(DataComponentTypes.DYED_COLOR);
/* 419 */       player.incrementStat(Stats.CLEAN_ARMOR);
/* 420 */       LeveledCauldronBlock.decrementFluidLevel(state, world, pos);
/*     */     } 
/*     */     
/* 423 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isUnderwater(World world, BlockPos pos) {
/* 428 */     FluidState fluidState = world.getFluidState(pos.up());
/* 429 */     return fluidState.isIn(FluidTags.WATER);
/*     */   }
/*     */   
/*     */   ActionResult interact(BlockState paramBlockState, World paramWorld, BlockPos paramBlockPos, PlayerEntity paramPlayerEntity, Hand paramHand, ItemStack paramItemStack);
/*     */   
/*     */   static {
/*     */     Objects.requireNonNull(BEHAVIOR_MAPS);
/*     */   }
/*     */   
/*     */   public static final class CauldronBehaviorMap extends Record {
/*     */     private final String name;
/*     */     private final Map<Item, CauldronBehavior> map;
/*     */     
/*     */     public CauldronBehaviorMap(String string, Map<Item, CauldronBehavior> map) {
/*     */       this.name = string;
/*     */       this.map = map;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/block/cauldron/CauldronBehavior$CauldronBehaviorMap;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/block/cauldron/CauldronBehavior$CauldronBehaviorMap;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/cauldron/CauldronBehavior$CauldronBehaviorMap;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/block/cauldron/CauldronBehavior$CauldronBehaviorMap;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/block/cauldron/CauldronBehavior$CauldronBehaviorMap;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/block/cauldron/CauldronBehavior$CauldronBehaviorMap;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public String name() {
/*     */       return this.name;
/*     */     }
/*     */     
/*     */     public Map<Item, CauldronBehavior> map() {
/*     */       return this.map;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\cauldron\CauldronBehavior.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */