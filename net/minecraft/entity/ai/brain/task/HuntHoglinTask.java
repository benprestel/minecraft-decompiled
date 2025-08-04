/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.entity.mob.AbstractPiglinEntity;
/*    */ import net.minecraft.entity.mob.HoglinEntity;
/*    */ import net.minecraft.entity.mob.PiglinBrain;
/*    */ import net.minecraft.entity.mob.PiglinEntity;
/*    */ 
/*    */ public class HuntHoglinTask {
/*    */   public static SingleTickTask<PiglinEntity> create() {
/* 12 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryValue(MemoryModuleType.NEAREST_VISIBLE_HUNTABLE_HOGLIN), context.queryMemoryAbsent(MemoryModuleType.ANGRY_AT), context.queryMemoryAbsent(MemoryModuleType.HUNTED_RECENTLY), context.queryMemoryOptional(MemoryModuleType.NEAREST_VISIBLE_ADULT_PIGLINS)).apply(context, ()));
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
/*    */ 
/*    */ 
/*    */   
/*    */   private static boolean hasHuntedRecently(AbstractPiglinEntity piglin) {
/* 38 */     return piglin.getBrain().hasMemoryModule(MemoryModuleType.HUNTED_RECENTLY);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\HuntHoglinTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */