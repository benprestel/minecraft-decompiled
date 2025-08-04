/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.Arrays;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.block.AbstractBlock;
/*     */ import net.minecraft.block.BeehiveBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.CampfireBlock;
/*     */ import net.minecraft.component.ComponentMap;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.BeesComponent;
/*     */ import net.minecraft.component.type.NbtComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.passive.BeeEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.EntityTypeTags;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.NbtWriteView;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.annotation.Debug;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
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
/*     */ public class BeehiveBlockEntity
/*     */   extends BlockEntity
/*     */ {
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final String FLOWER_POS_KEY = "flower_pos";
/*     */   private static final String BEES_KEY = "bees";
/*     */   static final List<String> IRRELEVANT_BEE_NBT_KEYS = Arrays.asList(new String[] { 
/*     */         "Air", "drop_chances", "equipment", "Brain", "CanPickUpLoot", "DeathTime", "fall_distance", "FallFlying", "Fire", "HurtByTimestamp", 
/*     */         "HurtTime", "LeftHanded", "Motion", "NoGravity", "OnGround", "PortalCooldown", "Pos", "Rotation", "sleeping_pos", "CannotEnterHiveTicks", 
/*     */         "TicksSincePollination", "CropsGrownSincePollination", "hive_pos", "Passengers", "leash", "UUID" });
/*     */   public static final int MAX_BEE_COUNT = 3;
/*     */   private static final int ANGERED_CANNOT_ENTER_HIVE_TICKS = 400;
/*     */   private static final int MIN_OCCUPATION_TICKS_WITH_NECTAR = 2400;
/*     */   public static final int MIN_OCCUPATION_TICKS_WITHOUT_NECTAR = 600;
/*     */   private final List<Bee> bees;
/*     */   @Nullable
/*     */   private BlockPos flowerPos;
/*     */   
/*     */   public BeehiveBlockEntity(BlockPos pos, BlockState state) {
/*  87 */     super(BlockEntityType.BEEHIVE, pos, state); this.bees = Lists.newArrayList();
/*     */   }
/*     */ 
/*     */   
/*     */   public void markDirty() {
/*  92 */     if (isNearFire()) {
/*  93 */       angerBees((PlayerEntity)null, this.world.getBlockState(getPos()), BeeState.EMERGENCY);
/*     */     }
/*     */     
/*  96 */     super.markDirty();
/*     */   }
/*     */   
/*     */   public boolean isNearFire() {
/* 100 */     if (this.world == null) {
/* 101 */       return false;
/*     */     }
/* 103 */     for (BlockPos blockPos : BlockPos.iterate(this.pos.add(-1, -1, -1), this.pos.add(1, 1, 1))) {
/* 104 */       if (this.world.getBlockState(blockPos).getBlock() instanceof net.minecraft.block.FireBlock) {
/* 105 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 109 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasNoBees() {
/* 114 */     return this.bees.isEmpty();
/*     */   }
/*     */   
/*     */   public boolean isFullOfBees() {
/* 118 */     return (this.bees.size() == 3);
/*     */   }
/*     */   
/*     */   public void angerBees(@Nullable PlayerEntity player, BlockState state, BeeState beeState) {
/* 122 */     List<Entity> list = tryReleaseBee(state, beeState);
/* 123 */     if (player != null) {
/* 124 */       for (Entity entity : list) {
/* 125 */         if (entity instanceof BeeEntity) { BeeEntity beeEntity = (BeeEntity)entity; if (player.getPos().squaredDistanceTo(entity.getPos()) <= 16.0D) {
/* 126 */             if (!isSmoked()) {
/* 127 */               beeEntity.setTarget((LivingEntity)player); continue;
/*     */             } 
/* 129 */             beeEntity.setCannotEnterHiveTicks(400);
/*     */           }  }
/*     */       
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private List<Entity> tryReleaseBee(BlockState state, BeeState beeState) {
/* 137 */     List<Entity> list = Lists.newArrayList();
/* 138 */     this.bees.removeIf(bee -> releaseBee(this.world, this.pos, blockState, bee.createData(), list, beeState, this.flowerPos));
/* 139 */     if (!list.isEmpty()) {
/* 140 */       super.markDirty();
/*     */     }
/*     */     
/* 143 */     return list;
/*     */   }
/*     */   
/*     */   @Debug
/*     */   public int getBeeCount() {
/* 148 */     return this.bees.size();
/*     */   }
/*     */   
/*     */   public static int getHoneyLevel(BlockState state) {
/* 152 */     return ((Integer)state.get((Property)BeehiveBlock.HONEY_LEVEL)).intValue();
/*     */   }
/*     */   
/*     */   @Debug
/*     */   public boolean isSmoked() {
/* 157 */     return CampfireBlock.isLitCampfireInRange(this.world, getPos());
/*     */   }
/*     */   
/*     */   public void tryEnterHive(BeeEntity entity) {
/* 161 */     if (this.bees.size() >= 3)
/* 162 */       return;  entity.stopRiding();
/* 163 */     entity.removeAllPassengers();
/* 164 */     entity.detachLeash();
/* 165 */     addBee(BeeData.of((Entity)entity));
/* 166 */     if (this.world != null) {
/* 167 */       if (entity.hasFlower() && (!hasFlowerPos() || this.world.random.nextBoolean())) {
/* 168 */         this.flowerPos = entity.getFlowerPos();
/*     */       }
/*     */       
/* 171 */       BlockPos blockPos = getPos();
/* 172 */       this.world.playSound(null, blockPos.getX(), blockPos.getY(), blockPos.getZ(), SoundEvents.BLOCK_BEEHIVE_ENTER, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */ 
/*     */ 
/*     */       
/* 176 */       this.world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, blockPos, GameEvent.Emitter.of((Entity)entity, getCachedState()));
/*     */     } 
/*     */     
/* 179 */     entity.discard();
/* 180 */     super.markDirty();
/*     */   }
/*     */ 
/*     */   
/*     */   public void addBee(BeeData bee) {
/* 185 */     this.bees.add(new Bee(bee));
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
/*     */   private static boolean releaseBee(World world, BlockPos pos, BlockState state, BeeData bee, @Nullable List<Entity> entities, BeeState beeState, @Nullable BlockPos flowerPos) {
/* 197 */     if (BeeEntity.isNightOrRaining(world) && beeState != BeeState.EMERGENCY) {
/* 198 */       return false;
/*     */     }
/* 200 */     Direction direction = (Direction)state.get((Property)BeehiveBlock.FACING);
/* 201 */     BlockPos blockPos = pos.offset(direction);
/* 202 */     boolean bl = !world.getBlockState(blockPos).getCollisionShape((BlockView)world, blockPos).isEmpty();
/* 203 */     if (bl && beeState != BeeState.EMERGENCY) {
/* 204 */       return false;
/*     */     }
/* 206 */     Entity entity = bee.loadEntity(world, pos);
/* 207 */     if (entity != null) {
/* 208 */       if (entity instanceof BeeEntity) { BeeEntity beeEntity = (BeeEntity)entity;
/* 209 */         if (flowerPos != null && !beeEntity.hasFlower() && world.random.nextFloat() < 0.9F) {
/* 210 */           beeEntity.setFlowerPos(flowerPos);
/*     */         }
/*     */         
/* 213 */         if (beeState == BeeState.HONEY_DELIVERED) {
/* 214 */           beeEntity.onHoneyDelivered();
/* 215 */           if (state.isIn(BlockTags.BEEHIVES, statex -> statex.contains((Property)BeehiveBlock.HONEY_LEVEL))) {
/* 216 */             int i = getHoneyLevel(state);
/* 217 */             if (i < 5) {
/* 218 */               int j = (world.random.nextInt(100) == 0) ? 2 : 1;
/* 219 */               if (i + j > 5) {
/* 220 */                 j--;
/*     */               }
/*     */               
/* 223 */               world.setBlockState(pos, (BlockState)state.with((Property)BeehiveBlock.HONEY_LEVEL, Integer.valueOf(i + j)));
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 228 */         if (entities != null) {
/* 229 */           entities.add(beeEntity);
/*     */         }
/*     */         
/* 232 */         float f = entity.getWidth();
/* 233 */         double d = bl ? 0.0D : (0.55D + (f / 2.0F));
/* 234 */         double e = pos.getX() + 0.5D + d * direction.getOffsetX();
/* 235 */         double g = pos.getY() + 0.5D - (entity.getHeight() / 2.0F);
/* 236 */         double h = pos.getZ() + 0.5D + d * direction.getOffsetZ();
/* 237 */         entity.refreshPositionAndAngles(e, g, h, entity.getYaw(), entity.getPitch()); }
/*     */ 
/*     */       
/* 240 */       world.playSound(null, pos, SoundEvents.BLOCK_BEEHIVE_EXIT, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 241 */       world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(entity, world.getBlockState(pos)));
/* 242 */       return world.spawnEntity(entity);
/*     */     } 
/* 244 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean hasFlowerPos() {
/* 251 */     return (this.flowerPos != null);
/*     */   }
/*     */   
/*     */   private static void tickBees(World world, BlockPos pos, BlockState state, List<Bee> bees, @Nullable BlockPos flowerPos) {
/* 255 */     boolean bl = false;
/* 256 */     Iterator<Bee> iterator = bees.iterator();
/*     */     
/* 258 */     while (iterator.hasNext()) {
/* 259 */       Bee bee = iterator.next();
/* 260 */       if (bee.canExitHive()) {
/* 261 */         BeeState beeState = bee.hasNectar() ? BeeState.HONEY_DELIVERED : BeeState.BEE_RELEASED;
/* 262 */         if (releaseBee(world, pos, state, bee.createData(), (List<Entity>)null, beeState, flowerPos)) {
/* 263 */           bl = true;
/* 264 */           iterator.remove();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 269 */     if (bl) {
/* 270 */       markDirty(world, pos, state);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void serverTick(World world, BlockPos pos, BlockState state, BeehiveBlockEntity blockEntity) {
/* 275 */     tickBees(world, pos, state, blockEntity.bees, blockEntity.flowerPos);
/* 276 */     if (!blockEntity.bees.isEmpty() && world.getRandom().nextDouble() < 0.005D) {
/* 277 */       double d = pos.getX() + 0.5D;
/* 278 */       double e = pos.getY();
/* 279 */       double f = pos.getZ() + 0.5D;
/* 280 */       world.playSound(null, d, e, f, SoundEvents.BLOCK_BEEHIVE_WORK, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */     } 
/*     */     
/* 283 */     DebugInfoSender.sendBeehiveDebugData(world, pos, state, blockEntity);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/* 288 */     super.readData(view);
/* 289 */     this.bees.clear();
/* 290 */     ((List)view.read("bees", BeeData.LIST_CODEC).orElse(List.of())).forEach(this::addBee);
/* 291 */     this.flowerPos = view.read("flower_pos", BlockPos.CODEC).orElse(null);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/* 296 */     super.writeData(view);
/* 297 */     view.put("bees", BeeData.LIST_CODEC, createBeesData());
/* 298 */     view.putNullable("flower_pos", BlockPos.CODEC, this.flowerPos);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readComponents(ComponentsAccess components) {
/* 303 */     super.readComponents(components);
/* 304 */     this.bees.clear();
/* 305 */     List<BeeData> list = ((BeesComponent)components.getOrDefault(DataComponentTypes.BEES, BeesComponent.DEFAULT)).bees();
/* 306 */     list.forEach(this::addBee);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addComponents(ComponentMap.Builder builder) {
/* 311 */     super.addComponents(builder);
/* 312 */     builder.add(DataComponentTypes.BEES, new BeesComponent(createBeesData()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeFromCopiedStackData(WriteView view) {
/* 317 */     super.removeFromCopiedStackData(view);
/* 318 */     view.remove("bees");
/*     */   }
/*     */   
/*     */   private List<BeeData> createBeesData() {
/* 322 */     return this.bees.stream().map(Bee::createData).toList();
/*     */   }
/*     */   
/*     */   private static class Bee {
/*     */     private final BeehiveBlockEntity.BeeData data;
/*     */     private int ticksInHive;
/*     */     
/*     */     Bee(BeehiveBlockEntity.BeeData data) {
/* 330 */       this.data = data;
/* 331 */       this.ticksInHive = data.ticksInHive();
/*     */     }
/*     */     
/*     */     public boolean canExitHive() {
/* 335 */       return (this.ticksInHive++ > this.data.minTicksInHive);
/*     */     }
/*     */     
/*     */     public BeehiveBlockEntity.BeeData createData() {
/* 339 */       return new BeehiveBlockEntity.BeeData(this.data.entityData, this.ticksInHive, this.data.minTicksInHive);
/*     */     }
/*     */     
/*     */     public boolean hasNectar() {
/* 343 */       return this.data.entityData.getNbt().getBoolean("HasNectar", false);
/*     */     } }
/*     */   public static final class BeeData extends Record { final NbtComponent entityData;
/*     */     private final int ticksInHive;
/*     */     final int minTicksInHive;
/*     */     public static final Codec<BeeData> CODEC;
/* 349 */     public static final Codec<List<BeeData>> LIST_CODEC = CODEC.listOf(); public static final PacketCodec<ByteBuf, BeeData> PACKET_CODEC = PacketCodec.tuple(NbtComponent.PACKET_CODEC, BeeData::entityData, PacketCodecs.VAR_INT, BeeData::ticksInHive, PacketCodecs.VAR_INT, BeeData::minTicksInHive, BeeData::new); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)NbtComponent.CODEC.optionalFieldOf("entity_data", NbtComponent.DEFAULT).forGetter(BeeData::entityData), (App)Codec.INT.fieldOf("ticks_in_hive").forGetter(BeeData::ticksInHive), (App)Codec.INT.fieldOf("min_ticks_in_hive").forGetter(BeeData::minTicksInHive)).apply((Applicative)instance, BeeData::new)); }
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
/*     */     public static BeeData of(Entity entity) {
/* 369 */       ErrorReporter.Logging logging = new ErrorReporter.Logging(entity.getErrorReporterContext(), BeehiveBlockEntity.LOGGER); 
/* 370 */       try { NbtWriteView nbtWriteView = NbtWriteView.create((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)entity.getRegistryManager());
/* 371 */         entity.saveData((WriteView)nbtWriteView);
/* 372 */         Objects.requireNonNull(nbtWriteView); BeehiveBlockEntity.IRRELEVANT_BEE_NBT_KEYS.forEach(nbtWriteView::remove);
/* 373 */         NbtCompound nbtCompound = nbtWriteView.getNbt();
/* 374 */         boolean bl = nbtCompound.getBoolean("HasNectar", false);
/*     */ 
/*     */ 
/*     */         
/* 378 */         BeeData beeData = new BeeData(NbtComponent.of(nbtCompound), 0, bl ? 2400 : 600); logging.close(); return beeData; }
/*     */       catch (Throwable throwable) { try { logging.close(); }
/*     */         catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */          throw throwable; }
/* 382 */        } public static BeeData create(int ticksInHive) { NbtCompound nbtCompound = new NbtCompound();
/* 383 */       nbtCompound.putString("id", Registries.ENTITY_TYPE.getId(EntityType.BEE).toString());
/* 384 */       return new BeeData(NbtComponent.of(nbtCompound), ticksInHive, 600); }
/*     */ 
/*     */     
/*     */     @Nullable
/*     */     public Entity loadEntity(World world, BlockPos pos) {
/* 389 */       NbtCompound nbtCompound = this.entityData.copyNbt();
/* 390 */       Objects.requireNonNull(nbtCompound); BeehiveBlockEntity.IRRELEVANT_BEE_NBT_KEYS.forEach(nbtCompound::remove);
/* 391 */       Entity entity = EntityType.loadEntityWithPassengers(nbtCompound, world, SpawnReason.LOAD, entity -> entity);
/* 392 */       if (entity == null || !entity.getType().isIn(EntityTypeTags.BEEHIVE_INHABITORS))
/*     */       {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 401 */         return null; }  entity.setNoGravity(true); if (entity instanceof BeeEntity) {
/*     */         BeeEntity beeEntity = (BeeEntity)entity;
/*     */         beeEntity.setHivePos(pos);
/*     */         tickEntity(this.ticksInHive, beeEntity);
/*     */       } 
/* 406 */       return entity; } private static void tickEntity(int ticksInHive, BeeEntity beeEntity) { int i = beeEntity.getBreedingAge();
/* 407 */       if (i < 0) {
/* 408 */         beeEntity.setBreedingAge(Math.min(0, i + ticksInHive));
/* 409 */       } else if (i > 0) {
/* 410 */         beeEntity.setBreedingAge(Math.max(0, i - ticksInHive));
/*     */       } 
/*     */       
/* 413 */       beeEntity.setLoveTicks(Math.max(0, beeEntity.getLoveTicks() - ticksInHive)); }
/*     */ 
/*     */     
/*     */     public BeeData(NbtComponent nbtComponent, int i, int j) {
/*     */       this.entityData = nbtComponent;
/*     */       this.ticksInHive = i;
/*     */       this.minTicksInHive = j;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/block/entity/BeehiveBlockEntity$BeeData;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/block/entity/BeehiveBlockEntity$BeeData;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/entity/BeehiveBlockEntity$BeeData;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/block/entity/BeehiveBlockEntity$BeeData;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/block/entity/BeehiveBlockEntity$BeeData;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/block/entity/BeehiveBlockEntity$BeeData;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public NbtComponent entityData() {
/*     */       return this.entityData;
/*     */     }
/*     */     
/*     */     public int ticksInHive() {
/*     */       return this.ticksInHive;
/*     */     }
/*     */     
/*     */     public int minTicksInHive() {
/*     */       return this.minTicksInHive;
/*     */     } }
/*     */ 
/*     */   
/*     */   public enum BeeState {
/*     */     HONEY_DELIVERED, BEE_RELEASED, EMERGENCY;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\BeehiveBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */