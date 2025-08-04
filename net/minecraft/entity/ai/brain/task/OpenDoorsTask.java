/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.OptionalBox;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.block.AbstractBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.DoorBlock;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.ai.pathing.PathNode;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.GlobalPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.world.World;
/*     */ import org.apache.commons.lang3.mutable.MutableInt;
/*     */ import org.apache.commons.lang3.mutable.MutableObject;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class OpenDoorsTask {
/*     */   public static Task<LivingEntity> create() {
/*  32 */     MutableObject<PathNode> mutableObject = new MutableObject(null);
/*  33 */     MutableInt mutableInt = new MutableInt(0);
/*     */     
/*  35 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryValue(MemoryModuleType.PATH), context.queryMemoryOptional(MemoryModuleType.DOORS_TO_CLOSE), context.queryMemoryOptional(MemoryModuleType.MOBS)).apply(context, ()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final int RUN_TIME = 20;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final double PATHING_DISTANCE = 3.0D;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final double REACH_DISTANCE = 2.0D;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void pathToDoor(ServerWorld world, LivingEntity entity, @Nullable PathNode lastNode, @Nullable PathNode currentNode, Set<GlobalPos> doors, Optional<List<LivingEntity>> otherMobs) {
/*  91 */     Iterator<GlobalPos> iterator = doors.iterator();
/*     */     
/*  93 */     while (iterator.hasNext()) {
/*  94 */       GlobalPos globalPos = iterator.next();
/*  95 */       BlockPos blockPos = globalPos.pos();
/*  96 */       if ((lastNode != null && lastNode.getBlockPos().equals(blockPos)) || (currentNode != null && currentNode.getBlockPos().equals(blockPos)))
/*  97 */         continue;  if (cannotReachDoor(world, entity, globalPos)) {
/*  98 */         iterator.remove(); continue;
/*     */       } 
/* 100 */       BlockState blockState = world.getBlockState(blockPos);
/* 101 */       if (!blockState.isIn(BlockTags.MOB_INTERACTABLE_DOORS, state -> state.getBlock() instanceof DoorBlock)) {
/* 102 */         iterator.remove(); continue;
/*     */       } 
/* 104 */       DoorBlock doorBlock = (DoorBlock)blockState.getBlock();
/* 105 */       if (!doorBlock.isOpen(blockState)) {
/* 106 */         iterator.remove(); continue;
/* 107 */       }  if (hasOtherMobReachedDoor(entity, blockPos, otherMobs)) {
/* 108 */         iterator.remove(); continue;
/*     */       } 
/* 110 */       doorBlock.setOpen((Entity)entity, (World)world, blockState, blockPos, false);
/* 111 */       iterator.remove();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean hasOtherMobReachedDoor(LivingEntity entity, BlockPos pos, Optional<List<LivingEntity>> otherMobs) {
/* 120 */     if (otherMobs.isEmpty())
/* 121 */       return false; 
/* 122 */     return ((List)otherMobs.get()).stream()
/*     */       
/* 124 */       .filter(mob -> (mob.getType() == livingEntity.getType()))
/* 125 */       .filter(mob -> blockPos.isWithinDistance((Position)mob.getPos(), 2.0D))
/* 126 */       .anyMatch(mob -> hasReached(mob.getBrain(), blockPos));
/*     */   }
/*     */   
/*     */   private static boolean hasReached(Brain<?> brain, BlockPos pos) {
/* 130 */     if (!brain.hasMemoryModule(MemoryModuleType.PATH)) {
/* 131 */       return false;
/*     */     }
/* 133 */     Path path = brain.getOptionalRegisteredMemory(MemoryModuleType.PATH).get();
/* 134 */     if (path.isFinished()) {
/* 135 */       return false;
/*     */     }
/* 137 */     PathNode pathNode = path.getLastNode();
/* 138 */     if (pathNode == null) {
/* 139 */       return false;
/*     */     }
/* 141 */     PathNode pathNode2 = path.getCurrentNode();
/* 142 */     return (pos.equals(pathNode.getBlockPos()) || pos.equals(pathNode2.getBlockPos()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean cannotReachDoor(ServerWorld world, LivingEntity entity, GlobalPos doorPos) {
/* 149 */     return (doorPos.dimension() != world.getRegistryKey() || !doorPos.pos().isWithinDistance((Position)entity.getPos(), 3.0D));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static Optional<Set<GlobalPos>> storePos(MemoryQueryResult<OptionalBox.Mu, Set<GlobalPos>> queryResult, Optional<Set<GlobalPos>> doors, ServerWorld world, BlockPos pos) {
/* 155 */     GlobalPos globalPos = GlobalPos.create(world.getRegistryKey(), pos);
/* 156 */     return Optional.of(doors.<Set<GlobalPos>>map(doorSet -> {
/*     */             doorSet.add(globalPos);
/*     */             return doorSet;
/* 159 */           }).orElseGet(() -> {
/*     */             Set<GlobalPos> set = Sets.newHashSet((Object[])new GlobalPos[] { globalPos });
/*     */             memoryQueryResult.remember(set);
/*     */             return set;
/*     */           }));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\OpenDoorsTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */