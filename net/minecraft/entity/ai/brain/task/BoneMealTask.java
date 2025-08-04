/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.CropBlock;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.BlockPosLookTarget;
/*     */ import net.minecraft.entity.ai.brain.LookTarget;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.WalkTarget;
/*     */ import net.minecraft.entity.passive.VillagerEntity;
/*     */ import net.minecraft.inventory.SimpleInventory;
/*     */ import net.minecraft.item.BoneMealItem;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class BoneMealTask extends MultiTickTask<VillagerEntity> {
/*     */   private static final int MAX_DURATION = 80;
/*     */   private long startTime;
/*     */   
/*     */   public BoneMealTask() {
/*  30 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.LOOK_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT)); this.pos = Optional.empty();
/*     */   }
/*     */   private long lastEndEntityAge; private int duration; private Optional<BlockPos> pos;
/*     */   protected boolean shouldRun(ServerWorld serverWorld, VillagerEntity villagerEntity) {
/*  34 */     if (villagerEntity.age % 10 != 0 || (this.lastEndEntityAge != 0L && this.lastEndEntityAge + 160L > villagerEntity.age))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  42 */       return false; } 
/*     */     if (villagerEntity.getInventory().count(Items.BONE_MEAL) <= 0)
/*     */       return false; 
/*     */     this.pos = findBoneMealPos(serverWorld, villagerEntity);
/*     */     return this.pos.isPresent(); } protected boolean shouldKeepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  47 */     return (this.duration < 80 && this.pos.isPresent());
/*     */   }
/*     */   
/*     */   private Optional<BlockPos> findBoneMealPos(ServerWorld world, VillagerEntity entity) {
/*  51 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*  52 */     Optional<BlockPos> optional = Optional.empty();
/*  53 */     int i = 0;
/*     */     
/*  55 */     for (int j = -1; j <= 1; j++) {
/*  56 */       for (int k = -1; k <= 1; k++) {
/*  57 */         for (int l = -1; l <= 1; l++) {
/*  58 */           mutable.set((Vec3i)entity.getBlockPos(), j, k, l);
/*  59 */           if (canBoneMeal((BlockPos)mutable, world) && 
/*  60 */             world.random.nextInt(++i) == 0) {
/*  61 */             optional = Optional.of(mutable.toImmutable());
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  68 */     return optional;
/*     */   }
/*     */   
/*     */   private boolean canBoneMeal(BlockPos pos, ServerWorld world) {
/*  72 */     BlockState blockState = world.getBlockState(pos);
/*  73 */     Block block = blockState.getBlock();
/*  74 */     return (block instanceof CropBlock && !((CropBlock)block).isMature(blockState));
/*     */   }
/*     */   
/*     */   protected void run(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  78 */     addLookWalkTargets(villagerEntity);
/*  79 */     villagerEntity.equipStack(EquipmentSlot.MAINHAND, new ItemStack((ItemConvertible)Items.BONE_MEAL));
/*  80 */     this.startTime = l;
/*  81 */     this.duration = 0;
/*     */   }
/*     */   
/*     */   private void addLookWalkTargets(VillagerEntity villager) {
/*  85 */     this.pos.ifPresent(pos -> {
/*     */           BlockPosLookTarget blockPosLookTarget = new BlockPosLookTarget(pos);
/*     */           villagerEntity.getBrain().remember(MemoryModuleType.LOOK_TARGET, blockPosLookTarget);
/*     */           villagerEntity.getBrain().remember(MemoryModuleType.WALK_TARGET, new WalkTarget((LookTarget)blockPosLookTarget, 0.5F, 1));
/*     */         });
/*     */   }
/*     */   
/*     */   protected void finishRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  93 */     villagerEntity.equipStack(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
/*  94 */     this.lastEndEntityAge = villagerEntity.age;
/*     */   }
/*     */   
/*     */   protected void keepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  98 */     BlockPos blockPos = this.pos.get();
/*  99 */     if (l < this.startTime || !blockPos.isWithinDistance((Position)villagerEntity.getPos(), 1.0D))
/* 100 */       return;  ItemStack itemStack = ItemStack.EMPTY;
/* 101 */     SimpleInventory simpleInventory = villagerEntity.getInventory();
/* 102 */     int i = simpleInventory.size();
/*     */     
/* 104 */     for (int j = 0; j < i; j++) {
/* 105 */       ItemStack itemStack2 = simpleInventory.getStack(j);
/* 106 */       if (itemStack2.isOf(Items.BONE_MEAL)) {
/* 107 */         itemStack = itemStack2;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 112 */     if (!itemStack.isEmpty() && BoneMealItem.useOnFertilizable(itemStack, (World)serverWorld, blockPos)) {
/* 113 */       serverWorld.syncWorldEvent(1505, blockPos, 15);
/* 114 */       this.pos = findBoneMealPos(serverWorld, villagerEntity);
/* 115 */       addLookWalkTargets(villagerEntity);
/* 116 */       this.startTime = l + 40L;
/*     */     } 
/*     */     
/* 119 */     this.duration++;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\BoneMealTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */