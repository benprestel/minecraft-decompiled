/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.CropBlock;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.BlockPosLookTarget;
/*     */ import net.minecraft.entity.ai.brain.LookTarget;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.WalkTarget;
/*     */ import net.minecraft.entity.passive.VillagerEntity;
/*     */ import net.minecraft.inventory.SimpleInventory;
/*     */ import net.minecraft.item.BlockItem;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.village.VillagerProfession;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class FarmerVillagerTask
/*     */   extends MultiTickTask<VillagerEntity> {
/*     */   private static final int MAX_RUN_TIME = 200;
/*     */   
/*     */   public FarmerVillagerTask() {
/*  40 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.LOOK_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.SECONDARY_JOB_SITE, MemoryModuleState.VALUE_PRESENT)); this.targetPositions = Lists.newArrayList();
/*     */   }
/*     */   
/*     */   public static final float WALK_SPEED = 0.5F;
/*     */   @Nullable
/*     */   private BlockPos currentTarget;
/*     */   private long nextResponseTime;
/*     */   private int ticksRan;
/*     */   private final List<BlockPos> targetPositions;
/*     */   
/*     */   protected boolean shouldRun(ServerWorld serverWorld, VillagerEntity villagerEntity) {
/*  51 */     if (!serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING))
/*  52 */       return false; 
/*  53 */     if (!villagerEntity.getVillagerData().profession().matchesKey(VillagerProfession.FARMER)) {
/*  54 */       return false;
/*     */     }
/*  56 */     BlockPos.Mutable mutable = villagerEntity.getBlockPos().mutableCopy();
/*  57 */     this.targetPositions.clear();
/*     */     
/*  59 */     for (int i = -1; i <= 1; i++) {
/*  60 */       for (int j = -1; j <= 1; j++) {
/*  61 */         for (int k = -1; k <= 1; k++) {
/*  62 */           mutable.set(villagerEntity.getX() + i, villagerEntity.getY() + j, villagerEntity.getZ() + k);
/*  63 */           if (isSuitableTarget((BlockPos)mutable, serverWorld)) {
/*  64 */             this.targetPositions.add(new BlockPos((Vec3i)mutable));
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  70 */     this.currentTarget = chooseRandomTarget(serverWorld);
/*  71 */     return (this.currentTarget != null);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private BlockPos chooseRandomTarget(ServerWorld world) {
/*  77 */     return this.targetPositions.isEmpty() ? null : this.targetPositions.get(world.getRandom().nextInt(this.targetPositions.size()));
/*     */   }
/*     */   
/*     */   private boolean isSuitableTarget(BlockPos pos, ServerWorld world) {
/*  81 */     BlockState blockState = world.getBlockState(pos);
/*  82 */     Block block = blockState.getBlock();
/*  83 */     Block block2 = world.getBlockState(pos.down()).getBlock();
/*  84 */     return ((block instanceof CropBlock && ((CropBlock)block).isMature(blockState)) || (blockState.isAir() && block2 instanceof net.minecraft.block.FarmlandBlock));
/*     */   }
/*     */   
/*     */   protected void run(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  88 */     if (l > this.nextResponseTime && this.currentTarget != null) {
/*  89 */       villagerEntity.getBrain().remember(MemoryModuleType.LOOK_TARGET, new BlockPosLookTarget(this.currentTarget));
/*  90 */       villagerEntity.getBrain().remember(MemoryModuleType.WALK_TARGET, new WalkTarget((LookTarget)new BlockPosLookTarget(this.currentTarget), 0.5F, 1));
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void finishRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  95 */     villagerEntity.getBrain().forget(MemoryModuleType.LOOK_TARGET);
/*  96 */     villagerEntity.getBrain().forget(MemoryModuleType.WALK_TARGET);
/*  97 */     this.ticksRan = 0;
/*  98 */     this.nextResponseTime = l + 40L;
/*     */   }
/*     */   
/*     */   protected void keepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/* 102 */     if (this.currentTarget != null && !this.currentTarget.isWithinDistance((Position)villagerEntity.getPos(), 1.0D))
/* 103 */       return;  if (this.currentTarget != null && l > this.nextResponseTime) {
/* 104 */       BlockState blockState = serverWorld.getBlockState(this.currentTarget);
/* 105 */       Block block = blockState.getBlock();
/* 106 */       Block block2 = serverWorld.getBlockState(this.currentTarget.down()).getBlock();
/* 107 */       if (block instanceof CropBlock && ((CropBlock)block).isMature(blockState)) {
/* 108 */         serverWorld.breakBlock(this.currentTarget, true, (Entity)villagerEntity);
/*     */       }
/*     */       
/* 111 */       if (blockState.isAir() && block2 instanceof net.minecraft.block.FarmlandBlock && villagerEntity.hasSeedToPlant()) {
/* 112 */         SimpleInventory simpleInventory = villagerEntity.getInventory();
/*     */         
/* 114 */         for (int i = 0; i < simpleInventory.size(); i++) {
/* 115 */           ItemStack itemStack = simpleInventory.getStack(i);
/* 116 */           boolean bl = false;
/* 117 */           if (!itemStack.isEmpty() && itemStack.isIn(ItemTags.VILLAGER_PLANTABLE_SEEDS)) { Item item = itemStack.getItem(); if (item instanceof BlockItem) { BlockItem blockItem = (BlockItem)item;
/* 118 */               BlockState blockState2 = blockItem.getBlock().getDefaultState();
/* 119 */               serverWorld.setBlockState(this.currentTarget, blockState2);
/* 120 */               serverWorld.emitGameEvent((RegistryEntry)GameEvent.BLOCK_PLACE, this.currentTarget, GameEvent.Emitter.of((Entity)villagerEntity, blockState2));
/* 121 */               bl = true; }
/*     */              }
/*     */           
/* 124 */           if (bl) {
/* 125 */             serverWorld.playSound(null, this.currentTarget.getX(), this.currentTarget.getY(), this.currentTarget.getZ(), SoundEvents.ITEM_CROP_PLANT, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */ 
/*     */             
/* 128 */             itemStack.decrement(1);
/* 129 */             if (itemStack.isEmpty()) {
/* 130 */               simpleInventory.setStack(i, ItemStack.EMPTY);
/*     */             }
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } 
/* 137 */       if (block instanceof CropBlock && !((CropBlock)block).isMature(blockState)) {
/* 138 */         this.targetPositions.remove(this.currentTarget);
/* 139 */         this.currentTarget = chooseRandomTarget(serverWorld);
/* 140 */         if (this.currentTarget != null) {
/* 141 */           this.nextResponseTime = l + 20L;
/* 142 */           villagerEntity.getBrain().remember(MemoryModuleType.WALK_TARGET, new WalkTarget((LookTarget)new BlockPosLookTarget(this.currentTarget), 0.5F, 1));
/* 143 */           villagerEntity.getBrain().remember(MemoryModuleType.LOOK_TARGET, new BlockPosLookTarget(this.currentTarget));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 148 */     this.ticksRan++;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean shouldKeepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/* 153 */     return (this.ticksRan < 200);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\FarmerVillagerTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */