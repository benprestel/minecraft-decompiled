/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.entity.ai.brain.WalkTarget;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class SeekSkyTask {
/*    */   public static SingleTickTask<LivingEntity> create(float speed) {
/* 17 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryAbsent(MemoryModuleType.WALK_TARGET)).apply(context, ()));
/*    */   }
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
/*    */   @Nullable
/*    */   private static Vec3d findNearbySky(ServerWorld world, LivingEntity entity) {
/* 31 */     Random random = entity.getRandom();
/* 32 */     BlockPos blockPos = entity.getBlockPos();
/*    */     
/* 34 */     for (int i = 0; i < 10; i++) {
/* 35 */       BlockPos blockPos2 = blockPos.add(random.nextInt(20) - 10, random.nextInt(6) - 3, random.nextInt(20) - 10);
/* 36 */       if (isSkyVisible(world, entity, blockPos2)) {
/* 37 */         return Vec3d.ofBottomCenter((Vec3i)blockPos2);
/*    */       }
/*    */     } 
/*    */     
/* 41 */     return null;
/*    */   }
/*    */   
/*    */   public static boolean isSkyVisible(ServerWorld world, LivingEntity entity, BlockPos pos) {
/* 45 */     return (world.isSkyVisible(pos) && world.getTopPosition(Heightmap.Type.MOTION_BLOCKING, pos).getY() <= entity.getY());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\SeekSkyTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */