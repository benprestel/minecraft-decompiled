/*     */ package net.minecraft.entity.passive;
/*     */ import com.mojang.serialization.Codec;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.SuspiciousStewIngredient;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.SuspiciousStewEffectsComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LightningEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.Shearable;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.conversion.EntityConversionContext;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.ItemUsage;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.BlockRenderView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class MooshroomEntity extends AbstractCowEntity implements Shearable {
/*     */   private static final TrackedData<Integer> VARIANT = DataTracker.registerData(MooshroomEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final int MUTATION_CHANCE = 1024;
/*     */   
/*     */   public MooshroomEntity(EntityType<? extends MooshroomEntity> entityType, World world) {
/*  61 */     super((EntityType)entityType, world);
/*     */   } private static final String STEW_EFFECTS_NBT_KEY = "stew_effects"; @Nullable
/*     */   private SuspiciousStewEffectsComponent stewEffects; @Nullable
/*     */   private UUID lightningId;
/*     */   public float getPathfindingFavor(BlockPos pos, WorldView world) {
/*  66 */     return world.getBlockState(pos.down()).isOf(Blocks.MYCELIUM) ? 10.0F : world.getPhototaxisFavor(pos);
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<MooshroomEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/*  70 */     return (world.getBlockState(pos.down()).isIn(BlockTags.MOOSHROOMS_SPAWNABLE_ON) && isLightLevelValidForNaturalSpawn((BlockRenderView)world, pos));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onStruckByLightning(ServerWorld world, LightningEntity lightning) {
/*  75 */     UUID uUID = lightning.getUuid();
/*  76 */     if (!uUID.equals(this.lightningId)) {
/*  77 */       setVariant((getVariant() == Variant.RED) ? Variant.BROWN : Variant.RED);
/*  78 */       this.lightningId = uUID;
/*  79 */       playSound(SoundEvents.ENTITY_MOOSHROOM_CONVERT, 2.0F, 1.0F);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  85 */     super.initDataTracker(builder);
/*  86 */     builder.add(VARIANT, Integer.valueOf(Variant.DEFAULT.index));
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/*  91 */     ItemStack itemStack = player.getStackInHand(hand);
/*  92 */     if (itemStack.isOf(Items.BOWL) && !isBaby()) {
/*  93 */       ItemStack itemStack2; SoundEvent soundEvent; boolean bl = false;
/*     */       
/*  95 */       if (this.stewEffects != null) {
/*  96 */         bl = true;
/*  97 */         itemStack2 = new ItemStack((ItemConvertible)Items.SUSPICIOUS_STEW);
/*  98 */         itemStack2.set(DataComponentTypes.SUSPICIOUS_STEW_EFFECTS, this.stewEffects);
/*  99 */         this.stewEffects = null;
/*     */       } else {
/* 101 */         itemStack2 = new ItemStack((ItemConvertible)Items.MUSHROOM_STEW);
/*     */       } 
/*     */       
/* 104 */       ItemStack itemStack3 = ItemUsage.exchangeStack(itemStack, player, itemStack2, false);
/* 105 */       player.setStackInHand(hand, itemStack3);
/*     */       
/* 107 */       if (bl) {
/* 108 */         soundEvent = SoundEvents.ENTITY_MOOSHROOM_SUSPICIOUS_MILK;
/*     */       } else {
/* 110 */         soundEvent = SoundEvents.ENTITY_MOOSHROOM_MILK;
/*     */       } 
/*     */       
/* 113 */       playSound(soundEvent, 1.0F, 1.0F);
/* 114 */       return (ActionResult)ActionResult.SUCCESS;
/* 115 */     }  if (itemStack.isOf(Items.SHEARS) && isShearable()) {
/* 116 */       World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 117 */         sheared(serverWorld, SoundCategory.PLAYERS, itemStack);
/* 118 */         emitGameEvent((RegistryEntry)GameEvent.SHEAR, (Entity)player);
/* 119 */         itemStack.damage(1, (LivingEntity)player, getSlotForHand(hand)); }
/*     */ 
/*     */       
/* 122 */       return (ActionResult)ActionResult.SUCCESS;
/* 123 */     }  if (getVariant() == Variant.BROWN) {
/* 124 */       Optional<SuspiciousStewEffectsComponent> optional = getStewEffectFrom(itemStack);
/* 125 */       if (optional.isEmpty()) {
/* 126 */         return super.interactMob(player, hand);
/*     */       }
/* 128 */       if (this.stewEffects != null) {
/* 129 */         for (int i = 0; i < 2; i++) {
/* 130 */           getWorld().addParticleClient((ParticleEffect)ParticleTypes.SMOKE, getX() + this.random.nextDouble() / 2.0D, getBodyY(0.5D), getZ() + this.random.nextDouble() / 2.0D, 0.0D, this.random.nextDouble() / 5.0D, 0.0D);
/*     */ 
/*     */ 
/*     */         
/*     */         }
/*     */ 
/*     */       
/*     */       }
/*     */       else {
/*     */ 
/*     */ 
/*     */         
/* 142 */         itemStack.decrementUnlessCreative(1, (LivingEntity)player);
/*     */         
/* 144 */         for (int i = 0; i < 4; i++) {
/* 145 */           getWorld().addParticleClient((ParticleEffect)ParticleTypes.EFFECT, getX() + this.random.nextDouble() / 2.0D, getBodyY(0.5D), getZ() + this.random.nextDouble() / 2.0D, 0.0D, this.random.nextDouble() / 5.0D, 0.0D);
/*     */         }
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
/* 157 */         this.stewEffects = optional.get();
/* 158 */         playSound(SoundEvents.ENTITY_MOOSHROOM_EAT, 2.0F, 1.0F);
/*     */       } 
/*     */       
/* 161 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/*     */     
/* 164 */     return super.interactMob(player, hand);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void sheared(ServerWorld world, SoundCategory shearedSoundCategory, ItemStack shears) {
/* 170 */     world.playSoundFromEntity(null, (Entity)this, SoundEvents.ENTITY_MOOSHROOM_SHEAR, shearedSoundCategory, 1.0F, 1.0F);
/* 171 */     convertTo(EntityType.COW, EntityConversionContext.create((MobEntity)this, false, false), cow -> {
/*     */           serverWorld.spawnParticles((ParticleEffect)ParticleTypes.EXPLOSION, getX(), getBodyY(0.5D), getZ(), 1, 0.0D, 0.0D, 0.0D, 0.0D);
/*     */           forEachShearedItem(serverWorld, LootTables.MOOSHROOM_SHEARING, itemStack, ());
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isShearable() {
/* 183 */     return (isAlive() && !isBaby());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 188 */     super.writeCustomData(view);
/* 189 */     view.put("Type", Variant.CODEC, getVariant());
/* 190 */     view.putNullable("stew_effects", SuspiciousStewEffectsComponent.CODEC, this.stewEffects);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 195 */     super.readCustomData(view);
/* 196 */     setVariant(view.read("Type", Variant.CODEC).orElse(Variant.DEFAULT));
/* 197 */     this.stewEffects = view.read("stew_effects", SuspiciousStewEffectsComponent.CODEC).orElse(null);
/*     */   }
/*     */   
/*     */   private Optional<SuspiciousStewEffectsComponent> getStewEffectFrom(ItemStack flower) {
/* 201 */     SuspiciousStewIngredient suspiciousStewIngredient = SuspiciousStewIngredient.of((ItemConvertible)flower.getItem());
/* 202 */     return (suspiciousStewIngredient != null) ? Optional.of(suspiciousStewIngredient.getStewEffects()) : Optional.empty();
/*     */   }
/*     */   
/*     */   private void setVariant(Variant variant) {
/* 206 */     this.dataTracker.set(VARIANT, Integer.valueOf(variant.index));
/*     */   }
/*     */   
/*     */   public Variant getVariant() {
/* 210 */     return Variant.fromIndex(((Integer)this.dataTracker.get(VARIANT)).intValue());
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ComponentType<? extends T> type) {
/* 216 */     return (T)((type == DataComponentTypes.MOOSHROOM_VARIANT) ? castComponentValue(type, getVariant()) : super.get(type));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void copyComponentsFrom(ComponentsAccess from) {
/* 221 */     copyComponentFrom(from, DataComponentTypes.MOOSHROOM_VARIANT);
/* 222 */     super.copyComponentsFrom(from);
/*     */   }
/*     */ 
/*     */   
/*     */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/* 227 */     if (type == DataComponentTypes.MOOSHROOM_VARIANT) {
/* 228 */       setVariant((Variant)castComponentValue(DataComponentTypes.MOOSHROOM_VARIANT, value));
/* 229 */       return true;
/*     */     } 
/* 231 */     return super.setApplicableComponent(type, value);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public MooshroomEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) {
/* 237 */     MooshroomEntity mooshroomEntity = (MooshroomEntity)EntityType.MOOSHROOM.create((World)serverWorld, SpawnReason.BREEDING);
/* 238 */     if (mooshroomEntity != null) {
/* 239 */       mooshroomEntity.setVariant(chooseBabyVariant((MooshroomEntity)passiveEntity));
/*     */     }
/*     */     
/* 242 */     return mooshroomEntity;
/*     */   }
/*     */   
/*     */   private Variant chooseBabyVariant(MooshroomEntity mooshroom) {
/* 246 */     Variant variant3, variant = getVariant();
/* 247 */     Variant variant2 = mooshroom.getVariant();
/*     */     
/* 249 */     if (variant == variant2 && this.random.nextInt(1024) == 0) {
/* 250 */       variant3 = (variant == Variant.BROWN) ? Variant.RED : Variant.BROWN;
/*     */     } else {
/* 252 */       variant3 = this.random.nextBoolean() ? variant : variant2;
/*     */     } 
/*     */     
/* 255 */     return variant3;
/*     */   }
/*     */ 
/*     */   
/*     */   public enum Variant
/*     */     implements StringIdentifiable
/*     */   {
/*     */     RED("red", 0, (String)Blocks.RED_MUSHROOM.getDefaultState()),
/*     */     BROWN("brown", 1, (String)Blocks.BROWN_MUSHROOM.getDefaultState());
/*     */     public static final Variant DEFAULT = RED;
/*     */     public static final Codec<Variant> CODEC = (Codec<Variant>)StringIdentifiable.createCodec(Variant::values);
/*     */     private static final IntFunction<Variant> INDEX_MAPPER = ValueLists.createIndexToValueFunction(Variant::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.CLAMP);
/*     */     public static final PacketCodec<ByteBuf, Variant> PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, Variant::getIndex);
/*     */     private final String name;
/*     */     final int index;
/*     */     private final BlockState mushroom;
/*     */     
/*     */     Variant(String name, int index, BlockState mushroom) {
/* 273 */       this.name = name;
/* 274 */       this.index = index;
/* 275 */       this.mushroom = mushroom;
/*     */     }
/*     */     
/*     */     public BlockState getMushroomState() {
/* 279 */       return this.mushroom;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 284 */       return this.name;
/*     */     }
/*     */     
/*     */     private int getIndex() {
/* 288 */       return this.index;
/*     */     }
/*     */     
/*     */     static Variant fromIndex(int index) {
/* 292 */       return INDEX_MAPPER.apply(index);
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\MooshroomEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */