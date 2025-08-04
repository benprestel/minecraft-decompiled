/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import net.minecraft.block.BedBlock;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.Activity;
/*    */ import net.minecraft.entity.ai.brain.Brain;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.GlobalPos;
/*    */ import net.minecraft.util.math.Position;
/*    */ 
/*    */ public class SleepTask extends MultiTickTask<LivingEntity> {
/*    */   public static final int RUN_TIME = 100;
/*    */   
/*    */   public SleepTask() {
/* 24 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.HOME, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.LAST_WOKEN, MemoryModuleState.REGISTERED));
/*    */   }
/*    */   private long startTime;
/*    */   
/*    */   protected boolean shouldRun(ServerWorld world, LivingEntity entity) {
/* 29 */     if (entity.hasVehicle()) {
/* 30 */       return false;
/*    */     }
/* 32 */     Brain<?> brain = entity.getBrain();
/* 33 */     GlobalPos globalPos = brain.getOptionalRegisteredMemory(MemoryModuleType.HOME).get();
/* 34 */     if (world.getRegistryKey() != globalPos.dimension()) {
/* 35 */       return false;
/*    */     }
/* 37 */     Optional<Long> optional = brain.getOptionalRegisteredMemory(MemoryModuleType.LAST_WOKEN);
/* 38 */     if (optional.isPresent()) {
/* 39 */       long l = world.getTime() - ((Long)optional.get()).longValue();
/* 40 */       if (l > 0L && l < 100L) {
/* 41 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 45 */     BlockState blockState = world.getBlockState(globalPos.pos());
/* 46 */     return (globalPos.pos().isWithinDistance((Position)entity.getPos(), 2.0D) && blockState.isIn(BlockTags.BEDS) && !((Boolean)blockState.get((Property)BedBlock.OCCUPIED)).booleanValue());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected boolean shouldKeepRunning(ServerWorld world, LivingEntity entity, long time) {
/* 53 */     Optional<GlobalPos> optional = entity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.HOME);
/* 54 */     if (optional.isEmpty()) {
/* 55 */       return false;
/*    */     }
/* 57 */     BlockPos blockPos = ((GlobalPos)optional.get()).pos();
/* 58 */     return (entity.getBrain().hasActivity(Activity.REST) && entity.getY() > blockPos.getY() + 0.4D && blockPos.isWithinDistance((Position)entity.getPos(), 1.14D));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void run(ServerWorld world, LivingEntity entity, long time) {
/* 64 */     if (time > this.startTime) {
/* 65 */       Brain<?> brain = entity.getBrain();
/* 66 */       if (brain.hasMemoryModule(MemoryModuleType.DOORS_TO_CLOSE)) {
/* 67 */         Optional<List<LivingEntity>> optional; Set<GlobalPos> set = brain.getOptionalRegisteredMemory(MemoryModuleType.DOORS_TO_CLOSE).get();
/*    */         
/* 69 */         if (brain.hasMemoryModule(MemoryModuleType.MOBS)) {
/* 70 */           optional = brain.getOptionalRegisteredMemory(MemoryModuleType.MOBS);
/*    */         } else {
/* 72 */           optional = Optional.empty();
/*    */         } 
/*    */         
/* 75 */         OpenDoorsTask.pathToDoor(world, entity, null, null, set, optional);
/*    */       } 
/*    */       
/* 78 */       entity.sleep(((GlobalPos)entity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.HOME).get()).pos());
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isTimeLimitExceeded(long time) {
/* 84 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void finishRunning(ServerWorld world, LivingEntity entity, long time) {
/* 89 */     if (entity.isSleeping()) {
/* 90 */       entity.wakeUp();
/* 91 */       this.startTime = time + 40L;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\SleepTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */