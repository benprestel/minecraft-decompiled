/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.passive.VillagerEntity;
/*     */ import net.minecraft.inventory.SimpleInventory;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.village.VillagerProfession;
/*     */ 
/*     */ public class GatherItemsVillagerTask extends MultiTickTask<VillagerEntity> {
/*     */   public GatherItemsVillagerTask() {
/*  23 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.INTERACTION_TARGET, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.VISIBLE_MOBS, MemoryModuleState.VALUE_PRESENT)); this.items = (Set<Item>)ImmutableSet.of();
/*     */   }
/*     */   private Set<Item> items;
/*     */   protected boolean shouldRun(ServerWorld serverWorld, VillagerEntity villagerEntity) {
/*  27 */     return TargetUtil.canSee(villagerEntity.getBrain(), MemoryModuleType.INTERACTION_TARGET, EntityType.VILLAGER);
/*     */   }
/*     */   
/*     */   protected boolean shouldKeepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  31 */     return shouldRun(serverWorld, villagerEntity);
/*     */   }
/*     */   
/*     */   protected void run(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  35 */     VillagerEntity villagerEntity2 = villagerEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.INTERACTION_TARGET).get();
/*  36 */     TargetUtil.lookAtAndWalkTowardsEachOther((LivingEntity)villagerEntity, (LivingEntity)villagerEntity2, 0.5F, 2);
/*  37 */     this.items = getGatherableItems(villagerEntity, villagerEntity2);
/*     */   }
/*     */   
/*     */   protected void keepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  41 */     VillagerEntity villagerEntity2 = villagerEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.INTERACTION_TARGET).get();
/*  42 */     if (villagerEntity.squaredDistanceTo((Entity)villagerEntity2) > 5.0D)
/*  43 */       return;  TargetUtil.lookAtAndWalkTowardsEachOther((LivingEntity)villagerEntity, (LivingEntity)villagerEntity2, 0.5F, 2);
/*  44 */     villagerEntity.talkWithVillager(serverWorld, villagerEntity2, l);
/*  45 */     boolean bl = villagerEntity.getVillagerData().profession().matchesKey(VillagerProfession.FARMER);
/*  46 */     if (villagerEntity.canShareFoodForBreeding() && (bl || villagerEntity2.needsFoodForBreeding())) {
/*  47 */       giveHalfOfStack(villagerEntity, VillagerEntity.ITEM_FOOD_VALUES.keySet(), (LivingEntity)villagerEntity2);
/*     */     }
/*     */     
/*  50 */     if (bl && villagerEntity.getInventory().count(Items.WHEAT) > Items.WHEAT.getMaxCount() / 2) {
/*  51 */       giveHalfOfStack(villagerEntity, (Set<Item>)ImmutableSet.of(Items.WHEAT), (LivingEntity)villagerEntity2);
/*     */     }
/*     */     
/*  54 */     if (!this.items.isEmpty() && villagerEntity.getInventory().containsAny(this.items)) {
/*  55 */       giveHalfOfStack(villagerEntity, this.items, (LivingEntity)villagerEntity2);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void finishRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  61 */     villagerEntity.getBrain().forget(MemoryModuleType.INTERACTION_TARGET);
/*     */   }
/*     */   
/*     */   private static Set<Item> getGatherableItems(VillagerEntity entity, VillagerEntity target) {
/*  65 */     ImmutableSet<Item> immutableSet = ((VillagerProfession)target.getVillagerData().profession().value()).gatherableItems();
/*  66 */     ImmutableSet<Item> immutableSet2 = ((VillagerProfession)entity.getVillagerData().profession().value()).gatherableItems();
/*  67 */     return (Set<Item>)immutableSet.stream().filter(item -> !immutableSet.contains(item)).collect(Collectors.toSet());
/*     */   }
/*     */   
/*     */   private static void giveHalfOfStack(VillagerEntity villager, Set<Item> validItems, LivingEntity target) {
/*  71 */     SimpleInventory simpleInventory = villager.getInventory();
/*  72 */     ItemStack itemStack = ItemStack.EMPTY;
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
/*  96 */     for (int i = 0; i < simpleInventory.size(); ) {
/*     */       continue;
/*     */ 
/*     */ 
/*     */       
/*     */       itemStack2 = simpleInventory.getStack(i);
/*     */     } 
/*     */ 
/*     */     
/* 105 */     if (!itemStack.isEmpty())
/* 106 */       TargetUtil.give((LivingEntity)villager, itemStack, target.getPos()); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\GatherItemsVillagerTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */