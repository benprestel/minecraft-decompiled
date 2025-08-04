/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.entity.ai.brain.WalkTarget;
/*    */ import net.minecraft.entity.passive.VillagerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.GlobalPos;
/*    */ import net.minecraft.util.math.Position;
/*    */ import org.apache.commons.lang3.mutable.MutableLong;
/*    */ 
/*    */ 
/*    */ public class GoToSecondaryPositionTask
/*    */ {
/*    */   public static Task<VillagerEntity> create(MemoryModuleType<List<GlobalPos>> secondaryPositions, float speed, int completionRange, int primaryPositionActivationDistance, MemoryModuleType<GlobalPos> primaryPosition) {
/* 18 */     MutableLong mutableLong = new MutableLong(0L);
/*    */     
/* 20 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryOptional(MemoryModuleType.WALK_TARGET), context.queryMemoryValue(memoryModuleType), context.queryMemoryValue(memoryModuleType2)).apply(context, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\GoToSecondaryPositionTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */