/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.ai.FuzzyTargeting;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.entity.ai.brain.WalkTarget;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.GlobalPos;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import org.apache.commons.lang3.mutable.MutableLong;
/*    */ 
/*    */ public class GoAroundTask {
/*    */   public static SingleTickTask<PathAwareEntity> create(MemoryModuleType<GlobalPos> posModule, float walkSpeed, int maxDistance) {
/* 18 */     MutableLong mutableLong = new MutableLong(0L);
/*    */     
/* 20 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryOptional(MemoryModuleType.WALK_TARGET), context.queryMemoryValue(memoryModuleType)).apply(context, ()));
/*    */   }
/*    */   
/*    */   private static final int UPDATE_INTERVAL = 180;
/*    */   private static final int HORIZONTAL_RANGE = 8;
/*    */   private static final int VERTICAL_RANGE = 6;
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\GoAroundTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */