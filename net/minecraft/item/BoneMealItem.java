/*     */ package net.minecraft.item;
/*     */ import net.minecraft.block.AbstractBlock;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.DeadCoralWallFanBlock;
/*     */ import net.minecraft.block.Fertilizable;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.particle.ParticleUtil;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ 
/*     */ public class BoneMealItem extends Item {
/*     */   public static final int field_30851 = 3;
/*     */   public static final int field_30852 = 1;
/*     */   public static final int field_30853 = 3;
/*     */   
/*     */   public BoneMealItem(Item.Settings settings) {
/*  32 */     super(settings);
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult useOnBlock(ItemUsageContext context) {
/*  37 */     World world = context.getWorld();
/*  38 */     BlockPos blockPos = context.getBlockPos();
/*  39 */     BlockPos blockPos2 = blockPos.offset(context.getSide());
/*  40 */     if (useOnFertilizable(context.getStack(), world, blockPos)) {
/*  41 */       if (!world.isClient) {
/*  42 */         context.getPlayer().emitGameEvent((RegistryEntry)GameEvent.ITEM_INTERACT_FINISH);
/*  43 */         world.syncWorldEvent(1505, blockPos, 15);
/*     */       } 
/*     */       
/*  46 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/*  48 */     BlockState blockState = world.getBlockState(blockPos);
/*  49 */     boolean bl = blockState.isSideSolidFullSquare((BlockView)world, blockPos, context.getSide());
/*  50 */     if (bl && useOnGround(context.getStack(), world, blockPos2, context.getSide())) {
/*  51 */       if (!world.isClient) {
/*  52 */         context.getPlayer().emitGameEvent((RegistryEntry)GameEvent.ITEM_INTERACT_FINISH);
/*  53 */         world.syncWorldEvent(1505, blockPos2, 15);
/*     */       } 
/*     */       
/*  56 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/*  58 */     return (ActionResult)ActionResult.PASS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean useOnFertilizable(ItemStack stack, World world, BlockPos pos) {
/*  64 */     BlockState blockState = world.getBlockState(pos);
/*  65 */     Block block = blockState.getBlock(); if (block instanceof Fertilizable) { Fertilizable fertilizable = (Fertilizable)block; if (fertilizable.isFertilizable((WorldView)world, pos, blockState)) {
/*  66 */         if (world instanceof ServerWorld) {
/*  67 */           if (fertilizable.canGrow(world, world.random, pos, blockState)) {
/*  68 */             fertilizable.grow((ServerWorld)world, world.random, pos, blockState);
/*     */           }
/*     */           
/*  71 */           stack.decrement(1);
/*     */         } 
/*     */         
/*  74 */         return true;
/*     */       }  }
/*  76 */      return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean useOnGround(ItemStack stack, World world, BlockPos blockPos, @Nullable Direction facing) {
/*  81 */     if (!world.getBlockState(blockPos).isOf(Blocks.WATER) || world.getFluidState(blockPos).getLevel() != 8)
/*     */     {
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
/* 137 */       return false; }  if (!(world instanceof ServerWorld)) return true;  Random random = world.getRandom(); int i; label50: for (i = 0; i < 128; i++) { BlockPos blockPos2 = blockPos; BlockState blockState = Blocks.SEAGRASS.getDefaultState(); for (int j = 0; j < i / 16; j++) { blockPos2 = blockPos2.add(random.nextInt(3) - 1, (random.nextInt(3) - 1) * random.nextInt(3) / 2, random.nextInt(3) - 1); if (world.getBlockState(blockPos2).isFullCube((BlockView)world, blockPos2))
/*     */           continue label50;  }  RegistryEntry<Biome> registryEntry = world.getBiome(blockPos2); if (registryEntry.isIn(BiomeTags.PRODUCES_CORALS_FROM_BONEMEAL))
/*     */         if (i == 0 && facing != null && facing.getAxis().isHorizontal()) { blockState = Registries.BLOCK.getRandomEntry(BlockTags.WALL_CORALS, world.random).map(blockEntry -> ((Block)blockEntry.value()).getDefaultState()).orElse(blockState); if (blockState.contains((Property)DeadCoralWallFanBlock.FACING))
/*     */             blockState = (BlockState)blockState.with((Property)DeadCoralWallFanBlock.FACING, (Comparable)facing);  } else if (random.nextInt(4) == 0) { blockState = Registries.BLOCK.getRandomEntry(BlockTags.UNDERWATER_BONEMEALS, world.random).map(blockEntry -> ((Block)blockEntry.value()).getDefaultState()).orElse(blockState); }   if (blockState.isIn(BlockTags.WALL_CORALS, state -> state.contains((Property)DeadCoralWallFanBlock.FACING)))
/*     */         for (int k = 0; !blockState.canPlaceAt((WorldView)world, blockPos2) && k < 4; k++)
/* 142 */           blockState = (BlockState)blockState.with((Property)DeadCoralWallFanBlock.FACING, (Comparable)Direction.Type.HORIZONTAL.random(random));   if (blockState.canPlaceAt((WorldView)world, blockPos2)) { BlockState blockState2 = world.getBlockState(blockPos2); if (blockState2.isOf(Blocks.WATER) && world.getFluidState(blockPos2).getLevel() == 8) { world.setBlockState(blockPos2, blockState, 3); } else if (blockState2.isOf(Blocks.SEAGRASS) && ((Fertilizable)Blocks.SEAGRASS).isFertilizable((WorldView)world, blockPos2, blockState2) && random.nextInt(10) == 0) { ((Fertilizable)Blocks.SEAGRASS).grow((ServerWorld)world, random, blockPos2, blockState2); }  }  }  stack.decrement(1); return true; } public static void createParticles(WorldAccess world, BlockPos pos, int count) { BlockState blockState = world.getBlockState(pos);
/* 143 */     Block block = blockState.getBlock(); if (block instanceof Fertilizable) { Fertilizable fertilizable = (Fertilizable)block;
/* 144 */       BlockPos blockPos = fertilizable.getFertilizeParticlePos(pos);
/* 145 */       switch (null.field_47829[fertilizable.getFertilizableType().ordinal()]) {
/*     */         case 1:
/* 147 */           ParticleUtil.spawnParticlesAround(world, blockPos, count * 3, 3.0D, 1.0D, false, (ParticleEffect)ParticleTypes.HAPPY_VILLAGER);
/*     */           break;
/*     */         case 2:
/* 150 */           ParticleUtil.spawnParticlesAround(world, blockPos, count, (ParticleEffect)ParticleTypes.HAPPY_VILLAGER); break;
/*     */       }  }
/* 152 */     else if (blockState.isOf(Blocks.WATER))
/* 153 */     { ParticleUtil.spawnParticlesAround(world, pos, count * 3, 3.0D, 1.0D, false, (ParticleEffect)ParticleTypes.HAPPY_VILLAGER); }
/*     */      }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\BoneMealItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */