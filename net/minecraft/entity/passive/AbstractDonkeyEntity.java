/*     */ package net.minecraft.entity.passive;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityAttachmentType;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.Leashable;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.StackReference;
/*     */ import net.minecraft.inventory.StackWithSlot;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public abstract class AbstractDonkeyEntity extends AbstractHorseEntity {
/*     */   private static final TrackedData<Boolean> CHEST = DataTracker.registerData(AbstractDonkeyEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final boolean DEFAULT_HAS_CHEST = false;
/*     */   private final EntityDimensions babyBaseDimensions;
/*     */   
/*     */   protected AbstractDonkeyEntity(EntityType<? extends AbstractDonkeyEntity> entityType, World world) {
/*  36 */     super((EntityType)entityType, world);
/*  37 */     this.playExtraHorseSounds = false;
/*  38 */     this
/*     */       
/*  40 */       .babyBaseDimensions = entityType.getDimensions().withAttachments(EntityAttachments.builder().add(EntityAttachmentType.PASSENGER, 0.0F, entityType.getHeight() - 0.15625F, 0.0F)).scaled(0.5F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initAttributes(Random random) {
/*  45 */     Objects.requireNonNull(random); getAttributeInstance(EntityAttributes.MAX_HEALTH).setBaseValue(getChildHealthBonus(random::nextInt));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  50 */     super.initDataTracker(builder);
/*  51 */     builder.add(CHEST, Boolean.valueOf(false));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createAbstractDonkeyAttributes() {
/*  55 */     return createBaseHorseAttributes().add(EntityAttributes.MOVEMENT_SPEED, 0.17499999701976776D).add(EntityAttributes.JUMP_STRENGTH, 0.5D);
/*     */   }
/*     */   
/*     */   public boolean hasChest() {
/*  59 */     return ((Boolean)this.dataTracker.get(CHEST)).booleanValue();
/*     */   }
/*     */   
/*     */   public void setHasChest(boolean hasChest) {
/*  63 */     this.dataTracker.set(CHEST, Boolean.valueOf(hasChest));
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/*  68 */     return isBaby() ? this.babyBaseDimensions : super.getBaseDimensions(pose);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void dropInventory(ServerWorld world) {
/*  73 */     super.dropInventory(world);
/*  74 */     if (hasChest()) {
/*  75 */       dropItem(world, (ItemConvertible)Blocks.CHEST);
/*  76 */       setHasChest(false);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  82 */     super.writeCustomData(view);
/*  83 */     view.putBoolean("ChestedHorse", hasChest());
/*  84 */     if (hasChest()) {
/*  85 */       WriteView.ListAppender<StackWithSlot> listAppender = view.getListAppender("Items", StackWithSlot.CODEC);
/*     */       
/*  87 */       for (int i = 0; i < this.items.size(); i++) {
/*  88 */         ItemStack itemStack = this.items.getStack(i);
/*  89 */         if (!itemStack.isEmpty()) {
/*  90 */           listAppender.add(new StackWithSlot(i, itemStack));
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  98 */     super.readCustomData(view);
/*  99 */     setHasChest(view.getBoolean("ChestedHorse", false));
/* 100 */     onChestedStatusChanged();
/* 101 */     if (hasChest()) {
/* 102 */       for (StackWithSlot stackWithSlot : view.getTypedListView("Items", StackWithSlot.CODEC)) {
/* 103 */         if (stackWithSlot.isValidSlot(this.items.size())) {
/* 104 */           this.items.setStack(stackWithSlot.slot(), stackWithSlot.stack());
/*     */         }
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public StackReference getStackReference(int mappedIndex) {
/* 112 */     if (mappedIndex == 499) return new StackReference(this)
/*     */         {
/*     */           public ItemStack get() {
/* 115 */             return this.field_27867.hasChest() ? new ItemStack((ItemConvertible)Items.CHEST) : ItemStack.EMPTY;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean set(ItemStack stack) {
/* 120 */             if (stack.isEmpty()) {
/* 121 */               if (this.field_27867.hasChest()) {
/* 122 */                 this.field_27867.setHasChest(false);
/* 123 */                 this.field_27867.onChestedStatusChanged();
/*     */               } 
/*     */               
/* 126 */               return true;
/* 127 */             }  if (stack.isOf(Items.CHEST)) {
/* 128 */               if (!this.field_27867.hasChest()) {
/* 129 */                 this.field_27867.setHasChest(true);
/* 130 */                 this.field_27867.onChestedStatusChanged();
/*     */               } 
/*     */               
/* 133 */               return true;
/*     */             } 
/* 135 */             return false;
/*     */           }
/*     */         }; 
/* 138 */     return super.getStackReference(mappedIndex);
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 143 */     boolean bl = (!isBaby() && isTame() && player.shouldCancelInteraction());
/* 144 */     if (hasPassengers() || bl)
/*     */     {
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
/* 164 */       return super.interactMob(player, hand); }  ItemStack itemStack = player.getStackInHand(hand); if (!itemStack.isEmpty()) { if (isBreedingItem(itemStack))
/*     */         return interactHorse(player, itemStack);  if (!isTame()) { playAngrySound(); return (ActionResult)ActionResult.SUCCESS; }
/*     */        if (!hasChest() && itemStack.isOf(Items.CHEST)) {
/*     */         addChest(player, itemStack); return (ActionResult)ActionResult.SUCCESS;
/*     */       }  }
/* 169 */      return super.interactMob(player, hand); } private void addChest(PlayerEntity player, ItemStack chest) { setHasChest(true);
/* 170 */     playAddChestSound();
/* 171 */     chest.decrementUnlessCreative(1, (LivingEntity)player);
/* 172 */     onChestedStatusChanged(); }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d[] getQuadLeashOffsets() {
/* 177 */     return Leashable.createQuadLeashOffsets((Entity)this, 0.04D, 0.41D, 0.18D, 0.73D);
/*     */   }
/*     */   
/*     */   protected void playAddChestSound() {
/* 181 */     playSound(SoundEvents.ENTITY_DONKEY_CHEST, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getInventoryColumns() {
/* 186 */     return hasChest() ? 5 : 0;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\AbstractDonkeyEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */