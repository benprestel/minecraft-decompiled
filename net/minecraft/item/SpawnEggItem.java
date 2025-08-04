/*     */ package net.minecraft.item;
/*     */ import com.google.common.collect.Iterables;
/*     */ import com.google.common.collect.Maps;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.Spawner;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.NbtComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.passive.PassiveEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SpawnEggItem extends Item {
/*     */   private static final Map<EntityType<? extends MobEntity>, SpawnEggItem> SPAWN_EGGS = Maps.newIdentityHashMap();
/*     */   private final EntityType<?> type;
/*     */   
/*     */   public SpawnEggItem(EntityType<? extends MobEntity> type, Item.Settings settings) {
/*  42 */     super(settings);
/*  43 */     this.type = type;
/*  44 */     SPAWN_EGGS.put(type, this);
/*     */   }
/*     */   
/*     */   public ActionResult useOnBlock(ItemUsageContext context) {
/*     */     BlockPos blockPos2;
/*  49 */     World world = context.getWorld();
/*  50 */     if (world.isClient) {
/*  51 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     }
/*  53 */     ItemStack itemStack = context.getStack();
/*  54 */     BlockPos blockPos = context.getBlockPos();
/*  55 */     Direction direction = context.getSide();
/*  56 */     BlockState blockState = world.getBlockState(blockPos);
/*  57 */     BlockEntity blockEntity = world.getBlockEntity(blockPos); if (blockEntity instanceof Spawner) { Spawner spawner = (Spawner)blockEntity;
/*  58 */       EntityType<?> entityType1 = getEntityType((RegistryWrapper.WrapperLookup)world.getRegistryManager(), itemStack);
/*  59 */       spawner.setEntityType(entityType1, world.getRandom());
/*  60 */       world.updateListeners(blockPos, blockState, blockState, 3);
/*  61 */       world.emitGameEvent((Entity)context.getPlayer(), (RegistryEntry)GameEvent.BLOCK_CHANGE, blockPos);
/*  62 */       itemStack.decrement(1);
/*  63 */       return (ActionResult)ActionResult.SUCCESS; }
/*     */ 
/*     */     
/*  66 */     if (blockState.getCollisionShape((BlockView)world, blockPos).isEmpty()) {
/*  67 */       blockPos2 = blockPos;
/*     */     } else {
/*  69 */       blockPos2 = blockPos.offset(direction);
/*     */     } 
/*     */     
/*  72 */     EntityType<?> entityType = getEntityType((RegistryWrapper.WrapperLookup)world.getRegistryManager(), itemStack);
/*  73 */     if (entityType.spawnFromItemStack((ServerWorld)world, itemStack, (LivingEntity)context.getPlayer(), blockPos2, SpawnReason.SPAWN_ITEM_USE, true, (!Objects.equals(blockPos, blockPos2) && direction == Direction.UP)) != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  83 */       itemStack.decrement(1);
/*  84 */       world.emitGameEvent((Entity)context.getPlayer(), (RegistryEntry)GameEvent.ENTITY_PLACE, blockPos);
/*     */     } 
/*     */     
/*  87 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/*     */     ServerWorld serverWorld;
/*  94 */     ItemStack itemStack = user.getStackInHand(hand);
/*  95 */     BlockHitResult blockHitResult = raycast(world, user, RaycastContext.FluidHandling.SOURCE_ONLY);
/*  96 */     if (blockHitResult.getType() != HitResult.Type.BLOCK)
/*  97 */       return (ActionResult)ActionResult.PASS; 
/*  98 */     if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */        }
/*     */     
/*     */     else
/*     */     
/*     */     { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 117 */       return (ActionResult)ActionResult.SUCCESS; }
/*     */      BlockHitResult blockHitResult2 = blockHitResult; BlockPos blockPos = blockHitResult2.getBlockPos(); if (!(world.getBlockState(blockPos).getBlock() instanceof net.minecraft.block.FluidBlock))
/*     */       return (ActionResult)ActionResult.PASS;  if (!world.canEntityModifyAt((Entity)user, blockPos) || !user.canPlaceOn(blockPos, blockHitResult2.getSide(), itemStack))
/*     */       return (ActionResult)ActionResult.FAIL;  EntityType<?> entityType = getEntityType((RegistryWrapper.WrapperLookup)serverWorld.getRegistryManager(), itemStack); Entity entity = entityType.spawnFromItemStack(serverWorld, itemStack, (LivingEntity)user, blockPos, SpawnReason.SPAWN_ITEM_USE, false, false); if (entity == null)
/*     */       return (ActionResult)ActionResult.PASS;  itemStack.decrementUnlessCreative(1, (LivingEntity)user); user.incrementStat(Stats.USED.getOrCreateStat(this)); world.emitGameEvent((Entity)user, (RegistryEntry)GameEvent.ENTITY_PLACE, entity.getPos());
/* 122 */     return (ActionResult)ActionResult.SUCCESS; } public boolean isOfSameEntityType(RegistryWrapper.WrapperLookup registries, ItemStack stack, EntityType<?> type) { return Objects.equals(getEntityType(registries, stack), type); }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static SpawnEggItem forEntity(@Nullable EntityType<?> type) {
/* 127 */     return SPAWN_EGGS.get(type);
/*     */   }
/*     */   
/*     */   public static Iterable<SpawnEggItem> getAll() {
/* 131 */     return Iterables.unmodifiableIterable(SPAWN_EGGS.values());
/*     */   }
/*     */   
/*     */   public EntityType<?> getEntityType(RegistryWrapper.WrapperLookup registries, ItemStack stack) {
/* 135 */     NbtComponent nbtComponent = (NbtComponent)stack.getOrDefault(DataComponentTypes.ENTITY_DATA, NbtComponent.DEFAULT);
/* 136 */     if (!nbtComponent.isEmpty()) {
/* 137 */       EntityType<?> entityType = (EntityType)nbtComponent.getRegistryValueOfId(registries, RegistryKeys.ENTITY_TYPE);
/* 138 */       if (entityType != null) {
/* 139 */         return entityType;
/*     */       }
/*     */     } 
/*     */     
/* 143 */     return this.type;
/*     */   }
/*     */ 
/*     */   
/*     */   public FeatureSet getRequiredFeatures() {
/* 148 */     return this.type.getRequiredFeatures();
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<MobEntity> spawnBaby(PlayerEntity user, MobEntity entity, EntityType<? extends MobEntity> entityType, ServerWorld world, Vec3d pos, ItemStack stack) {
/*     */     MobEntity mobEntity;
/* 154 */     if (!isOfSameEntityType((RegistryWrapper.WrapperLookup)world.getRegistryManager(), stack, entityType)) {
/* 155 */       return Optional.empty();
/*     */     }
/*     */     
/* 158 */     if (entity instanceof PassiveEntity) {
/* 159 */       PassiveEntity passiveEntity = ((PassiveEntity)entity).createChild(world, (PassiveEntity)entity);
/*     */     } else {
/* 161 */       mobEntity = (MobEntity)entityType.create((World)world, SpawnReason.SPAWN_ITEM_USE);
/*     */     } 
/*     */     
/* 164 */     if (mobEntity == null) {
/* 165 */       return Optional.empty();
/*     */     }
/* 167 */     mobEntity.setBaby(true);
/* 168 */     if (!mobEntity.isBaby()) {
/* 169 */       return Optional.empty();
/*     */     }
/* 171 */     mobEntity.refreshPositionAndAngles(pos.getX(), pos.getY(), pos.getZ(), 0.0F, 0.0F);
/* 172 */     mobEntity.copyComponentsFrom(stack);
/* 173 */     world.spawnEntityAndPassengers((Entity)mobEntity);
/* 174 */     stack.decrementUnlessCreative(1, (LivingEntity)user);
/* 175 */     return Optional.of(mobEntity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean shouldShowOperatorBlockWarnings(ItemStack stack, @Nullable PlayerEntity player) {
/* 183 */     if (player != null && player.getPermissionLevel() >= 2) {
/* 184 */       NbtComponent nbtComponent = (NbtComponent)stack.get(DataComponentTypes.ENTITY_DATA);
/* 185 */       if (nbtComponent != null) {
/* 186 */         EntityType<?> entityType = (EntityType)nbtComponent.getRegistryValueOfId((RegistryWrapper.WrapperLookup)player.getWorld().getRegistryManager(), RegistryKeys.ENTITY_TYPE);
/* 187 */         return (entityType != null && entityType.canPotentiallyExecuteCommands());
/*     */       } 
/*     */     } 
/*     */     
/* 191 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\SpawnEggItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */