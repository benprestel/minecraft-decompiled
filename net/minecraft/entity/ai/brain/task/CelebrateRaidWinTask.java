/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import it.unimi.dsi.fastutil.ints.IntList;
/*    */ import java.util.Map;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.FireworkExplosionComponent;
/*    */ import net.minecraft.component.type.FireworksComponent;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.passive.VillagerEntity;
/*    */ import net.minecraft.entity.projectile.FireworkRocketEntity;
/*    */ import net.minecraft.entity.projectile.ProjectileEntity;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.DyeColor;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.village.raid.Raid;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class CelebrateRaidWinTask extends MultiTickTask<VillagerEntity> {
/*    */   public CelebrateRaidWinTask(int minRunTime, int maxRunTime) {
/* 27 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(), minRunTime, maxRunTime);
/*    */   } @Nullable
/*    */   private Raid raid;
/*    */   protected boolean shouldRun(ServerWorld serverWorld, VillagerEntity villagerEntity) {
/* 31 */     BlockPos blockPos = villagerEntity.getBlockPos();
/* 32 */     this.raid = serverWorld.getRaidAt(blockPos);
/* 33 */     return (this.raid != null && this.raid.hasWon() && SeekSkyTask.isSkyVisible(serverWorld, (LivingEntity)villagerEntity, blockPos));
/*    */   }
/*    */   
/*    */   protected boolean shouldKeepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/* 37 */     return (this.raid != null && !this.raid.hasStopped());
/*    */   }
/*    */   
/*    */   protected void finishRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/* 41 */     this.raid = null;
/* 42 */     villagerEntity.getBrain().refreshActivities(serverWorld.getTimeOfDay(), serverWorld.getTime());
/*    */   }
/*    */   
/*    */   protected void keepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/* 46 */     Random random = villagerEntity.getRandom();
/* 47 */     if (random.nextInt(100) == 0) {
/* 48 */       villagerEntity.playCelebrateSound();
/*    */     }
/*    */     
/* 51 */     if (random.nextInt(200) == 0 && SeekSkyTask.isSkyVisible(serverWorld, (LivingEntity)villagerEntity, villagerEntity.getBlockPos())) {
/* 52 */       DyeColor dyeColor = (DyeColor)Util.getRandom((Object[])DyeColor.values(), random);
/* 53 */       int i = random.nextInt(3);
/* 54 */       ItemStack itemStack = createFirework(dyeColor, i);
/*    */       
/* 56 */       ProjectileEntity.spawn((ProjectileEntity)new FireworkRocketEntity(villagerEntity.getWorld(), (Entity)villagerEntity, villagerEntity.getX(), villagerEntity.getEyeY(), villagerEntity.getZ(), itemStack), serverWorld, itemStack);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private ItemStack createFirework(DyeColor color, int flight) {
/* 64 */     ItemStack itemStack = new ItemStack((ItemConvertible)Items.FIREWORK_ROCKET);
/* 65 */     itemStack.set(DataComponentTypes.FIREWORKS, new FireworksComponent((byte)flight, 
/*    */ 
/*    */ 
/*    */           
/* 69 */           List.of(new FireworkExplosionComponent(FireworkExplosionComponent.Type.BURST, IntList.of(color.getFireworkColor()), IntList.of(), false, false))));
/*    */ 
/*    */     
/* 72 */     return itemStack;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\CelebrateRaidWinTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */