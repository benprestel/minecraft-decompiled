/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import it.unimi.dsi.fastutil.longs.Long2LongMap;
/*    */ import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import java.util.function.Predicate;
/*    */ import java.util.stream.Collectors;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.entity.ai.brain.WalkTarget;
/*    */ import net.minecraft.entity.ai.pathing.Path;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.network.DebugInfoSender;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.poi.PointOfInterestStorage;
/*    */ import net.minecraft.world.poi.PointOfInterestType;
/*    */ import net.minecraft.world.poi.PointOfInterestTypes;
/*    */ import org.apache.commons.lang3.mutable.MutableInt;
/*    */ import org.apache.commons.lang3.mutable.MutableLong;
/*    */ 
/*    */ public class GoToHomeTask
/*    */ {
/*    */   private static final int POI_EXPIRY = 40;
/*    */   private static final int MAX_TRIES = 5;
/*    */   
/*    */   public static Task<PathAwareEntity> create(float speed) {
/* 34 */     Long2LongOpenHashMap long2LongOpenHashMap = new Long2LongOpenHashMap();
/* 35 */     MutableLong mutableLong = new MutableLong(0L);
/*    */     
/* 37 */     return TaskTriggerer.task(taskContext -> taskContext.group(taskContext.queryMemoryAbsent(MemoryModuleType.WALK_TARGET), taskContext.queryMemoryAbsent(MemoryModuleType.HOME)).apply(taskContext, ()));
/*    */   }
/*    */   
/*    */   private static final int RUN_TIME = 20;
/*    */   private static final int MAX_DISTANCE = 4;
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\GoToHomeTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */