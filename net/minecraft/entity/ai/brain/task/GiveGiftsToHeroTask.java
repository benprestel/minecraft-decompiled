/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.passive.VillagerEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.village.VillagerProfession;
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
/*     */ public class GiveGiftsToHeroTask
/*     */   extends MultiTickTask<VillagerEntity>
/*     */ {
/*     */   private static final int MAX_DISTANCE = 5;
/*     */   private static final int DEFAULT_DURATION = 600;
/*     */   private static final int MAX_NEXT_GIFT_DELAY = 6600;
/*     */   private static final int RUN_TIME = 20;
/*     */   private static final Map<RegistryKey<VillagerProfession>, RegistryKey<LootTable>> GIFTS = (Map<RegistryKey<VillagerProfession>, RegistryKey<LootTable>>)ImmutableMap.builder().put(VillagerProfession.ARMORER, LootTables.HERO_OF_THE_VILLAGE_ARMORER_GIFT_GAMEPLAY).put(VillagerProfession.BUTCHER, LootTables.HERO_OF_THE_VILLAGE_BUTCHER_GIFT_GAMEPLAY).put(VillagerProfession.CARTOGRAPHER, LootTables.HERO_OF_THE_VILLAGE_CARTOGRAPHER_GIFT_GAMEPLAY).put(VillagerProfession.CLERIC, LootTables.HERO_OF_THE_VILLAGE_CLERIC_GIFT_GAMEPLAY).put(VillagerProfession.FARMER, LootTables.HERO_OF_THE_VILLAGE_FARMER_GIFT_GAMEPLAY).put(VillagerProfession.FISHERMAN, LootTables.HERO_OF_THE_VILLAGE_FISHERMAN_GIFT_GAMEPLAY).put(VillagerProfession.FLETCHER, LootTables.HERO_OF_THE_VILLAGE_FLETCHER_GIFT_GAMEPLAY).put(VillagerProfession.LEATHERWORKER, LootTables.HERO_OF_THE_VILLAGE_LEATHERWORKER_GIFT_GAMEPLAY).put(VillagerProfession.LIBRARIAN, LootTables.HERO_OF_THE_VILLAGE_LIBRARIAN_GIFT_GAMEPLAY).put(VillagerProfession.MASON, LootTables.HERO_OF_THE_VILLAGE_MASON_GIFT_GAMEPLAY).put(VillagerProfession.SHEPHERD, LootTables.HERO_OF_THE_VILLAGE_SHEPHERD_GIFT_GAMEPLAY).put(VillagerProfession.TOOLSMITH, LootTables.HERO_OF_THE_VILLAGE_TOOLSMITH_GIFT_GAMEPLAY).put(VillagerProfession.WEAPONSMITH, LootTables.HERO_OF_THE_VILLAGE_WEAPONSMITH_GIFT_GAMEPLAY).build();
/*     */   private static final float WALK_SPEED = 0.5F;
/*     */   private int ticksLeft;
/*     */   private boolean done;
/*     */   private long startTime;
/*     */   
/*     */   public GiveGiftsToHeroTask(int delay) {
/*  45 */     super(
/*  46 */         (Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.WALK_TARGET, MemoryModuleState.REGISTERED, MemoryModuleType.LOOK_TARGET, MemoryModuleState.REGISTERED, MemoryModuleType.INTERACTION_TARGET, MemoryModuleState.REGISTERED, MemoryModuleType.NEAREST_VISIBLE_PLAYER, MemoryModuleState.VALUE_PRESENT), delay);
/*     */     this.ticksLeft = 600;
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
/*     */   protected boolean shouldRun(ServerWorld serverWorld, VillagerEntity villagerEntity) {
/*  61 */     if (!isNearestPlayerHero(villagerEntity))
/*  62 */       return false; 
/*  63 */     if (this.ticksLeft > 0) {
/*  64 */       this.ticksLeft--;
/*  65 */       return false;
/*     */     } 
/*  67 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void run(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  72 */     this.done = false;
/*  73 */     this.startTime = l;
/*  74 */     PlayerEntity playerEntity = getNearestPlayerIfHero(villagerEntity).get();
/*  75 */     villagerEntity.getBrain().remember(MemoryModuleType.INTERACTION_TARGET, playerEntity);
/*  76 */     TargetUtil.lookAt((LivingEntity)villagerEntity, (LivingEntity)playerEntity);
/*     */   }
/*     */   
/*     */   protected boolean shouldKeepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  80 */     return (isNearestPlayerHero(villagerEntity) && !this.done);
/*     */   }
/*     */   
/*     */   protected void keepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  84 */     PlayerEntity playerEntity = getNearestPlayerIfHero(villagerEntity).get();
/*  85 */     TargetUtil.lookAt((LivingEntity)villagerEntity, (LivingEntity)playerEntity);
/*  86 */     if (isCloseEnough(villagerEntity, playerEntity)) {
/*  87 */       if (l - this.startTime > 20L) {
/*  88 */         giveGifts(serverWorld, villagerEntity, (LivingEntity)playerEntity);
/*  89 */         this.done = true;
/*     */       } 
/*     */     } else {
/*  92 */       TargetUtil.walkTowards((LivingEntity)villagerEntity, (Entity)playerEntity, 0.5F, 5);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void finishRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  97 */     this.ticksLeft = getNextGiftDelay(serverWorld);
/*  98 */     villagerEntity.getBrain().forget(MemoryModuleType.INTERACTION_TARGET);
/*  99 */     villagerEntity.getBrain().forget(MemoryModuleType.WALK_TARGET);
/* 100 */     villagerEntity.getBrain().forget(MemoryModuleType.LOOK_TARGET);
/*     */   }
/*     */   
/*     */   private void giveGifts(ServerWorld world, VillagerEntity villager, LivingEntity recipient) {
/* 104 */     villager.forEachGiftedItem(world, getGiftLootTable(villager), (world, stack) -> TargetUtil.give((LivingEntity)villagerEntity, stack, livingEntity.getPos()));
/*     */   }
/*     */   
/*     */   private static RegistryKey<LootTable> getGiftLootTable(VillagerEntity villager) {
/* 108 */     if (villager.isBaby()) {
/* 109 */       return LootTables.HERO_OF_THE_VILLAGE_BABY_GIFT_GAMEPLAY;
/*     */     }
/* 111 */     Optional<RegistryKey<VillagerProfession>> optional = villager.getVillagerData().profession().getKey();
/* 112 */     if (optional.isEmpty())
/* 113 */       return LootTables.HERO_OF_THE_VILLAGE_UNEMPLOYED_GIFT_GAMEPLAY; 
/* 114 */     return GIFTS.getOrDefault(optional.get(), LootTables.HERO_OF_THE_VILLAGE_UNEMPLOYED_GIFT_GAMEPLAY);
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean isNearestPlayerHero(VillagerEntity villager) {
/* 119 */     return getNearestPlayerIfHero(villager).isPresent();
/*     */   }
/*     */   
/*     */   private Optional<PlayerEntity> getNearestPlayerIfHero(VillagerEntity villager) {
/* 123 */     return villager.getBrain().getOptionalRegisteredMemory(MemoryModuleType.NEAREST_VISIBLE_PLAYER).filter(this::isHero);
/*     */   }
/*     */   
/*     */   private boolean isHero(PlayerEntity player) {
/* 127 */     return player.hasStatusEffect(StatusEffects.HERO_OF_THE_VILLAGE);
/*     */   }
/*     */   
/*     */   private boolean isCloseEnough(VillagerEntity villager, PlayerEntity player) {
/* 131 */     BlockPos blockPos = player.getBlockPos();
/* 132 */     BlockPos blockPos2 = villager.getBlockPos();
/* 133 */     return blockPos2.isWithinDistance((Vec3i)blockPos, 5.0D);
/*     */   }
/*     */   
/*     */   private static int getNextGiftDelay(ServerWorld world) {
/* 137 */     return 600 + world.random.nextInt(6001);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\GiveGiftsToHeroTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */