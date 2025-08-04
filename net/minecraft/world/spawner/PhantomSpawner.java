/*    */ package net.minecraft.world.spawner;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityData;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.SpawnReason;
/*    */ import net.minecraft.entity.mob.PhantomEntity;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.stat.ServerStatHandler;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.GameRules;
/*    */ import net.minecraft.world.LocalDifficulty;
/*    */ import net.minecraft.world.ServerWorldAccess;
/*    */ import net.minecraft.world.SpawnHelper;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class PhantomSpawner implements SpecialSpawner {
/*    */   public void spawn(ServerWorld world, boolean spawnMonsters, boolean spawnAnimals) {
/* 25 */     if (!spawnMonsters)
/* 26 */       return;  if (!world.getGameRules().getBoolean(GameRules.DO_INSOMNIA))
/* 27 */       return;  Random random = world.random;
/* 28 */     this.cooldown--;
/* 29 */     if (this.cooldown > 0)
/* 30 */       return;  this.cooldown += (60 + random.nextInt(60)) * 20;
/* 31 */     if (world.getAmbientDarkness() < 5 && world.getDimension().hasSkyLight())
/* 32 */       return;  for (ServerPlayerEntity serverPlayerEntity : world.getPlayers()) {
/* 33 */       if (serverPlayerEntity.isSpectator())
/* 34 */         continue;  BlockPos blockPos = serverPlayerEntity.getBlockPos();
/* 35 */       if (world.getDimension().hasSkyLight() && (blockPos.getY() < world.getSeaLevel() || !world.isSkyVisible(blockPos)))
/* 36 */         continue;  LocalDifficulty localDifficulty = world.getLocalDifficulty(blockPos);
/* 37 */       if (!localDifficulty.isHarderThan(random.nextFloat() * 3.0F))
/* 38 */         continue;  ServerStatHandler serverStatHandler = serverPlayerEntity.getStatHandler();
/* 39 */       int i = MathHelper.clamp(serverStatHandler.getStat(Stats.CUSTOM.getOrCreateStat(Stats.TIME_SINCE_REST)), 1, 2147483647);
/* 40 */       int j = 24000;
/* 41 */       if (random.nextInt(i) < 72000)
/* 42 */         continue;  BlockPos blockPos2 = blockPos.up(20 + random.nextInt(15)).east(-10 + random.nextInt(21)).south(-10 + random.nextInt(21));
/* 43 */       BlockState blockState = world.getBlockState(blockPos2);
/* 44 */       FluidState fluidState = world.getFluidState(blockPos2);
/* 45 */       if (!SpawnHelper.isClearForSpawn((BlockView)world, blockPos2, blockState, fluidState, EntityType.PHANTOM))
/* 46 */         continue;  EntityData entityData = null;
/* 47 */       int k = 1 + random.nextInt(localDifficulty.getGlobalDifficulty().getId() + 1);
/*    */       
/* 49 */       for (int l = 0; l < k; l++) {
/* 50 */         PhantomEntity phantomEntity = (PhantomEntity)EntityType.PHANTOM.create((World)world, SpawnReason.NATURAL);
/* 51 */         if (phantomEntity != null) {
/* 52 */           phantomEntity.refreshPositionAndAngles(blockPos2, 0.0F, 0.0F);
/* 53 */           entityData = phantomEntity.initialize((ServerWorldAccess)world, localDifficulty, SpawnReason.NATURAL, entityData);
/* 54 */           world.spawnEntityAndPassengers((Entity)phantomEntity);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   private int cooldown;
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\spawner\PhantomSpawner.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */