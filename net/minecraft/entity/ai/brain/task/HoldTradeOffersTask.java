/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.EntityLookTarget;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.passive.VillagerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.village.TradeOffer;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class HoldTradeOffersTask
/*     */   extends MultiTickTask<VillagerEntity>
/*     */ {
/*     */   private static final int RUN_INTERVAL = 900;
/*     */   private static final int OFFER_SHOWING_INTERVAL = 40;
/*     */   @Nullable
/*     */   private ItemStack customerHeldStack;
/*     */   
/*     */   public HoldTradeOffersTask(int minRunTime, int maxRunTime) {
/*  30 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.INTERACTION_TARGET, MemoryModuleState.VALUE_PRESENT), minRunTime, maxRunTime); this.offers = Lists.newArrayList();
/*     */   }
/*     */   private final List<ItemStack> offers; private int offerShownTicks; private int offerIndex; private int ticksLeft;
/*     */   public boolean shouldRun(ServerWorld serverWorld, VillagerEntity villagerEntity) {
/*  34 */     Brain<?> brain = villagerEntity.getBrain();
/*  35 */     if (brain.getOptionalRegisteredMemory(MemoryModuleType.INTERACTION_TARGET).isEmpty()) {
/*  36 */       return false;
/*     */     }
/*  38 */     LivingEntity livingEntity = brain.getOptionalRegisteredMemory(MemoryModuleType.INTERACTION_TARGET).get();
/*  39 */     return (livingEntity.getType() == EntityType.PLAYER && villagerEntity
/*  40 */       .isAlive() && livingEntity
/*  41 */       .isAlive() && 
/*  42 */       !villagerEntity.isBaby() && villagerEntity
/*  43 */       .squaredDistanceTo((Entity)livingEntity) <= 17.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldKeepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  48 */     return (shouldRun(serverWorld, villagerEntity) && this.ticksLeft > 0 && villagerEntity
/*     */       
/*  50 */       .getBrain().getOptionalRegisteredMemory(MemoryModuleType.INTERACTION_TARGET).isPresent());
/*     */   }
/*     */   
/*     */   public void run(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  54 */     super.run(serverWorld, villagerEntity, l);
/*  55 */     findPotentialCustomer(villagerEntity);
/*  56 */     this.offerShownTicks = 0;
/*  57 */     this.offerIndex = 0;
/*  58 */     this.ticksLeft = 40;
/*     */   }
/*     */   
/*     */   public void keepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  62 */     LivingEntity livingEntity = findPotentialCustomer(villagerEntity);
/*  63 */     setupOffers(livingEntity, villagerEntity);
/*  64 */     if (!this.offers.isEmpty()) {
/*  65 */       refreshShownOffer(villagerEntity);
/*     */     } else {
/*  67 */       holdNothing(villagerEntity);
/*  68 */       this.ticksLeft = Math.min(this.ticksLeft, 40);
/*     */     } 
/*     */     
/*  71 */     this.ticksLeft--;
/*     */   }
/*     */   
/*     */   public void finishRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  75 */     super.finishRunning(serverWorld, villagerEntity, l);
/*  76 */     villagerEntity.getBrain().forget(MemoryModuleType.INTERACTION_TARGET);
/*  77 */     holdNothing(villagerEntity);
/*  78 */     this.customerHeldStack = null;
/*     */   }
/*     */   
/*     */   private void setupOffers(LivingEntity customer, VillagerEntity villager) {
/*  82 */     boolean bl = false;
/*  83 */     ItemStack itemStack = customer.getMainHandStack();
/*  84 */     if (this.customerHeldStack == null || !ItemStack.areItemsEqual(this.customerHeldStack, itemStack)) {
/*  85 */       this.customerHeldStack = itemStack;
/*  86 */       bl = true;
/*  87 */       this.offers.clear();
/*     */     } 
/*     */     
/*  90 */     if (bl && !this.customerHeldStack.isEmpty()) {
/*  91 */       loadPossibleOffers(villager);
/*  92 */       if (!this.offers.isEmpty()) {
/*  93 */         this.ticksLeft = 900;
/*  94 */         holdOffer(villager);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void holdOffer(VillagerEntity villager) {
/* 100 */     holdOffer(villager, this.offers.get(0));
/*     */   }
/*     */   
/*     */   private void loadPossibleOffers(VillagerEntity villager) {
/* 104 */     for (TradeOffer tradeOffer : villager.getOffers()) {
/* 105 */       if (!tradeOffer.isDisabled() && isPossible(tradeOffer)) {
/* 106 */         this.offers.add(tradeOffer.copySellItem());
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean isPossible(TradeOffer offer) {
/* 112 */     return (ItemStack.areItemsEqual(this.customerHeldStack, offer.getDisplayedFirstBuyItem()) || ItemStack.areItemsEqual(this.customerHeldStack, offer.getDisplayedSecondBuyItem()));
/*     */   }
/*     */ 
/*     */   
/*     */   private static void holdNothing(VillagerEntity villager) {
/* 117 */     villager.equipStack(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
/* 118 */     villager.setEquipmentDropChance(EquipmentSlot.MAINHAND, 0.085F);
/*     */   }
/*     */   
/*     */   private static void holdOffer(VillagerEntity villager, ItemStack stack) {
/* 122 */     villager.equipStack(EquipmentSlot.MAINHAND, stack);
/* 123 */     villager.setEquipmentDropChance(EquipmentSlot.MAINHAND, 0.0F);
/*     */   }
/*     */   
/*     */   private LivingEntity findPotentialCustomer(VillagerEntity villager) {
/* 127 */     Brain<?> brain = villager.getBrain();
/* 128 */     LivingEntity livingEntity = brain.getOptionalRegisteredMemory(MemoryModuleType.INTERACTION_TARGET).get();
/* 129 */     brain.remember(MemoryModuleType.LOOK_TARGET, new EntityLookTarget((Entity)livingEntity, true));
/* 130 */     return livingEntity;
/*     */   }
/*     */   
/*     */   private void refreshShownOffer(VillagerEntity villager) {
/* 134 */     if (this.offers.size() >= 2 && ++this.offerShownTicks >= 40) {
/* 135 */       this.offerIndex++;
/* 136 */       this.offerShownTicks = 0;
/* 137 */       if (this.offerIndex > this.offers.size() - 1) {
/* 138 */         this.offerIndex = 0;
/*     */       }
/*     */       
/* 141 */       holdOffer(villager, this.offers.get(this.offerIndex));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\HoldTradeOffersTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */