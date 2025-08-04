/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import java.util.List;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.block.BedBlock;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.entity.passive.VillagerEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.server.network.DebugInfoSender;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Box;
/*    */ import net.minecraft.util.math.GlobalPos;
/*    */ import net.minecraft.util.math.Position;
/*    */ 
/*    */ public class ForgetCompletedPointOfInterestTask {
/*    */   public static Task<LivingEntity> create(Predicate<RegistryEntry<PointOfInterestType>> poiTypePredicate, MemoryModuleType<GlobalPos> poiPosModule) {
/* 23 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryValue(memoryModuleType)).apply(context, ()));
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
/*    */   private static final int MAX_RANGE = 16;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static boolean isBedOccupiedByOthers(ServerWorld world, BlockPos pos, LivingEntity entity) {
/* 46 */     BlockState blockState = world.getBlockState(pos);
/* 47 */     return (blockState.isIn(BlockTags.BEDS) && ((Boolean)blockState.get((Property)BedBlock.OCCUPIED)).booleanValue() && !entity.isSleeping());
/*    */   }
/*    */   
/*    */   private static boolean isSleepingVillagerAt(ServerWorld world, BlockPos pos) {
/* 51 */     List<VillagerEntity> list = world.getEntitiesByClass(VillagerEntity.class, new Box(pos), LivingEntity::isSleeping);
/* 52 */     return !list.isEmpty();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\ForgetCompletedPointOfInterestTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */