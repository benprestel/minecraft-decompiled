/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.GlobalPos;
/*    */ import org.apache.commons.lang3.mutable.MutableInt;
/*    */ 
/*    */ public class ForgetBellRingTask {
/*    */   public static Task<LivingEntity> create(int maxHiddenSeconds, int distance) {
/* 13 */     int i = maxHiddenSeconds * 20;
/* 14 */     MutableInt mutableInt = new MutableInt(0);
/*    */     
/* 16 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryValue(MemoryModuleType.HIDING_PLACE), context.queryMemoryValue(MemoryModuleType.HEARD_BELL_TIME)).apply(context, ()));
/*    */   }
/*    */   
/*    */   private static final int MIN_HEARD_BELL_TIME = 300;
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\ForgetBellRingTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */