/*     */ package net.minecraft.world.gen.feature;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.MobSpawnerBlockEntity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.inventory.LootableInventory;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.structure.StructurePiece;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class DungeonFeature extends Feature<DefaultFeatureConfig> {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final EntityType<?>[] MOB_SPAWNER_ENTITIES = new EntityType[] { EntityType.SKELETON, EntityType.ZOMBIE, EntityType.ZOMBIE, EntityType.SPIDER };
/*     */   private static final BlockState AIR = Blocks.CAVE_AIR.getDefaultState();
/*     */   
/*     */   public DungeonFeature(Codec<DefaultFeatureConfig> codec) {
/*  29 */     super(codec);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
/*  34 */     Predicate<BlockState> predicate = Feature.notInBlockTagPredicate(BlockTags.FEATURES_CANNOT_REPLACE);
/*  35 */     BlockPos blockPos = context.getOrigin();
/*  36 */     Random random = context.getRandom();
/*  37 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/*  38 */     int i = 3;
/*  39 */     int j = random.nextInt(2) + 2;
/*  40 */     int k = -j - 1;
/*  41 */     int l = j + 1;
/*  42 */     int m = -1;
/*  43 */     int n = 4;
/*  44 */     int o = random.nextInt(2) + 2;
/*  45 */     int p = -o - 1;
/*  46 */     int q = o + 1;
/*  47 */     int r = 0;
/*     */     int s;
/*  49 */     for (s = k; s <= l; s++) {
/*  50 */       for (int t = -1; t <= 4; t++) {
/*  51 */         for (int u = p; u <= q; u++) {
/*  52 */           BlockPos blockPos2 = blockPos.add(s, t, u);
/*  53 */           boolean bl = structureWorldAccess.getBlockState(blockPos2).isSolid();
/*  54 */           if (t == -1 && !bl) {
/*  55 */             return false;
/*     */           }
/*     */           
/*  58 */           if (t == 4 && !bl) {
/*  59 */             return false;
/*     */           }
/*     */           
/*  62 */           if ((s == k || s == l || u == p || u == q) && t == 0 && structureWorldAccess.isAir(blockPos2) && structureWorldAccess.isAir(blockPos2.up())) {
/*  63 */             r++;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  69 */     if (r < 1 || r > 5)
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
/*     */ 
/*     */       
/* 127 */       return false; }  for (s = k; s <= l; s++) { for (int t = 3; t >= -1; t--) { for (int u = p; u <= q; u++) { BlockPos blockPos2 = blockPos.add(s, t, u); BlockState blockState = structureWorldAccess.getBlockState(blockPos2); if (s == k || t == -1 || u == p || s == l || t == 4 || u == q) { if (blockPos2.getY() >= structureWorldAccess.getBottomY() && !structureWorldAccess.getBlockState(blockPos2.down()).isSolid()) { structureWorldAccess.setBlockState(blockPos2, AIR, 2); } else if (blockState.isSolid() && !blockState.isOf(Blocks.CHEST)) { if (t == -1 && random.nextInt(4) != 0) { setBlockStateIf(structureWorldAccess, blockPos2, Blocks.MOSSY_COBBLESTONE.getDefaultState(), predicate); } else { setBlockStateIf(structureWorldAccess, blockPos2, Blocks.COBBLESTONE.getDefaultState(), predicate); }  }  } else if (!blockState.isOf(Blocks.CHEST) && !blockState.isOf(Blocks.SPAWNER)) { setBlockStateIf(structureWorldAccess, blockPos2, AIR, predicate); }  }  }  }  for (s = 0; s < 2; s++) { for (int t = 0; t < 3; t++) { int u = blockPos.getX() + random.nextInt(j * 2 + 1) - j; int v = blockPos.getY(); int w = blockPos.getZ() + random.nextInt(o * 2 + 1) - o; BlockPos blockPos3 = new BlockPos(u, v, w); if (structureWorldAccess.isAir(blockPos3)) { int x = 0; for (Direction direction : Direction.Type.HORIZONTAL) { if (structureWorldAccess.getBlockState(blockPos3.offset(direction)).isSolid())
/*     */               x++;  }  if (x == 1) { setBlockStateIf(structureWorldAccess, blockPos3, StructurePiece.orientateChest((BlockView)structureWorldAccess, blockPos3, Blocks.CHEST.getDefaultState()), predicate); LootableInventory.setLootTable((BlockView)structureWorldAccess, random, blockPos3, LootTables.SIMPLE_DUNGEON_CHEST); break; }  }  }
/*     */        }
/*     */      setBlockStateIf(structureWorldAccess, blockPos, Blocks.SPAWNER.getDefaultState(), predicate); BlockEntity blockEntity = structureWorldAccess.getBlockEntity(blockPos); if (blockEntity instanceof MobSpawnerBlockEntity) { MobSpawnerBlockEntity mobSpawnerBlockEntity = (MobSpawnerBlockEntity)blockEntity; mobSpawnerBlockEntity.setEntityType(getMobSpawnerEntity(random), random); }
/*     */     else { LOGGER.error("Failed to fetch mob spawner entity at ({}, {}, {})", new Object[] { Integer.valueOf(blockPos.getX()), Integer.valueOf(blockPos.getY()), Integer.valueOf(blockPos.getZ()) }); }
/* 132 */      return true; } private EntityType<?> getMobSpawnerEntity(Random random) { return (EntityType)Util.getRandom((Object[])MOB_SPAWNER_ENTITIES, random); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\DungeonFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */