/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*    */ import it.unimi.dsi.fastutil.ints.IntListIterator;
/*    */ import java.util.stream.IntStream;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.inventory.LootableInventory;
/*    */ import net.minecraft.loot.LootTables;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class BonusChestFeature extends Feature<DefaultFeatureConfig> {
/*    */   public BonusChestFeature(Codec<DefaultFeatureConfig> codec) {
/* 22 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
/* 27 */     Random random = context.getRandom();
/* 28 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 29 */     ChunkPos chunkPos = new ChunkPos(context.getOrigin());
/* 30 */     IntArrayList intArrayList = Util.shuffle(IntStream.rangeClosed(chunkPos.getStartX(), chunkPos.getEndX()), random);
/* 31 */     IntArrayList intArrayList2 = Util.shuffle(IntStream.rangeClosed(chunkPos.getStartZ(), chunkPos.getEndZ()), random);
/* 32 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*    */     
/* 34 */     for (IntListIterator<Integer> intListIterator = intArrayList.iterator(); intListIterator.hasNext(); ) { Integer integer = intListIterator.next();
/* 35 */       for (IntListIterator<Integer> intListIterator1 = intArrayList2.iterator(); intListIterator1.hasNext(); ) { Integer integer2 = intListIterator1.next();
/* 36 */         mutable.set(integer.intValue(), 0, integer2.intValue());
/* 37 */         BlockPos blockPos = structureWorldAccess.getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, (BlockPos)mutable);
/* 38 */         if (structureWorldAccess.isAir(blockPos) || structureWorldAccess.getBlockState(blockPos).getCollisionShape((BlockView)structureWorldAccess, blockPos).isEmpty()) {
/* 39 */           structureWorldAccess.setBlockState(blockPos, Blocks.CHEST.getDefaultState(), 2);
/* 40 */           LootableInventory.setLootTable((BlockView)structureWorldAccess, random, blockPos, LootTables.SPAWN_BONUS_CHEST);
/* 41 */           BlockState blockState = Blocks.TORCH.getDefaultState();
/*    */           
/* 43 */           for (Direction direction : Direction.Type.HORIZONTAL) {
/* 44 */             BlockPos blockPos2 = blockPos.offset(direction);
/* 45 */             if (blockState.canPlaceAt((WorldView)structureWorldAccess, blockPos2)) {
/* 46 */               structureWorldAccess.setBlockState(blockPos2, blockState, 2);
/*    */             }
/*    */           } 
/*    */           
/* 50 */           return true;
/*    */         }  }
/*    */        }
/*    */ 
/*    */     
/* 55 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\BonusChestFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */