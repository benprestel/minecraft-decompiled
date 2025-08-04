/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*     */ import java.util.OptionalInt;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.SculkShriekerBlock;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LargeEntitySpawnHelper;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.mob.WardenEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.GameEventTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.BlockPositionSource;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.event.PositionSource;
/*     */ import net.minecraft.world.event.Vibrations;
/*     */ import net.minecraft.world.event.listener.GameEventListener;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SculkShriekerBlockEntity
/*     */   extends BlockEntity
/*     */   implements GameEventListener.Holder<Vibrations.VibrationListener>, Vibrations
/*     */ {
/*     */   private static final int field_38750 = 10;
/*     */   private static final int WARDEN_SPAWN_TRIES = 20;
/*     */   private static final int WARDEN_SPAWN_HORIZONTAL_RANGE = 5;
/*     */   private static final int WARDEN_SPAWN_VERTICAL_RANGE = 6;
/*     */   private static final int DARKNESS_RANGE = 40;
/*     */   private static final int SHRIEK_DELAY = 90;
/*     */   private static final Int2ObjectMap<SoundEvent> WARNING_SOUNDS;
/*     */   private static final int DEFAULT_WARNING_LEVEL = 0;
/*     */   private int warningLevel;
/*     */   private final Vibrations.Callback vibrationCallback;
/*     */   private Vibrations.ListenerData vibrationListenerData;
/*     */   private final Vibrations.VibrationListener vibrationListener;
/*     */   
/*     */   public SculkShriekerBlockEntity(BlockPos pos, BlockState state) {
/*  61 */     super(BlockEntityType.SCULK_SHRIEKER, pos, state); this.warningLevel = 0; this.vibrationCallback = new VibrationCallback(this); this.vibrationListenerData = new Vibrations.ListenerData(); this.vibrationListener = new Vibrations.VibrationListener(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vibrations.ListenerData getVibrationListenerData() {
/*  66 */     return this.vibrationListenerData;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vibrations.Callback getVibrationCallback() {
/*  71 */     return this.vibrationCallback;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/*  76 */     super.readData(view);
/*  77 */     this.warningLevel = view.getInt("warning_level", 0);
/*  78 */     this.vibrationListenerData = view.read("listener", Vibrations.ListenerData.CODEC).orElseGet(net.minecraft.world.event.Vibrations.ListenerData::new);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/*  83 */     super.writeData(view);
/*  84 */     view.putInt("warning_level", this.warningLevel);
/*  85 */     view.put("listener", Vibrations.ListenerData.CODEC, this.vibrationListenerData);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static ServerPlayerEntity findResponsiblePlayerFromEntity(@Nullable Entity entity) {
/*  90 */     if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/*  91 */       return serverPlayerEntity; }
/*  92 */      if (entity != null) { LivingEntity livingEntity = entity.getControllingPassenger(); if (livingEntity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)livingEntity;
/*  93 */         return serverPlayerEntity; }  }
/*  94 */      if (entity instanceof ProjectileEntity) { ProjectileEntity projectileEntity = (ProjectileEntity)entity; Entity entity1 = projectileEntity.getOwner(); if (entity1 instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity2 = (ServerPlayerEntity)entity1;
/*  95 */         return serverPlayerEntity2; }
/*     */        }
/*  97 */      if (entity instanceof ItemEntity) { ItemEntity itemEntity = (ItemEntity)entity; Entity entity1 = itemEntity.getOwner(); if (entity1 instanceof ServerPlayerEntity) return (ServerPlayerEntity)entity1;  }  return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void shriek(ServerWorld world, @Nullable ServerPlayerEntity player) {
/* 102 */     if (player == null)
/* 103 */       return;  BlockState blockState = getCachedState();
/* 104 */     if (((Boolean)blockState.get((Property)SculkShriekerBlock.SHRIEKING)).booleanValue())
/* 105 */       return;  this.warningLevel = 0;
/* 106 */     if (canWarn(world) && !trySyncWarningLevel(world, player))
/* 107 */       return;  shriek(world, (Entity)player);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean trySyncWarningLevel(ServerWorld world, ServerPlayerEntity player) {
/* 114 */     OptionalInt optionalInt = SculkShriekerWarningManager.warnNearbyPlayers(world, getPos(), player);
/* 115 */     optionalInt.ifPresent(warningLevel -> this.warningLevel = warningLevel);
/* 116 */     return optionalInt.isPresent();
/*     */   }
/*     */   
/*     */   private void shriek(ServerWorld world, @Nullable Entity entity) {
/* 120 */     BlockPos blockPos = getPos();
/* 121 */     BlockState blockState = getCachedState();
/* 122 */     world.setBlockState(blockPos, (BlockState)blockState.with((Property)SculkShriekerBlock.SHRIEKING, Boolean.valueOf(true)), 2);
/* 123 */     world.scheduleBlockTick(blockPos, blockState.getBlock(), 90);
/* 124 */     world.syncWorldEvent(3007, blockPos, 0);
/* 125 */     world.emitGameEvent((RegistryEntry)GameEvent.SHRIEK, blockPos, GameEvent.Emitter.of(entity));
/*     */   }
/*     */   
/*     */   private boolean canWarn(ServerWorld world) {
/* 129 */     return (((Boolean)getCachedState().get((Property)SculkShriekerBlock.CAN_SUMMON)).booleanValue() && world
/* 130 */       .getDifficulty() != Difficulty.PEACEFUL && world
/* 131 */       .getGameRules().getBoolean(GameRules.DO_WARDEN_SPAWNING));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onBlockReplaced(BlockPos pos, BlockState oldState) {
/* 136 */     if (((Boolean)oldState.get((Property)SculkShriekerBlock.SHRIEKING)).booleanValue()) { World world = this.world; if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 137 */         warn(serverWorld); }
/*     */        }
/*     */   
/*     */   }
/*     */   public void warn(ServerWorld world) {
/* 142 */     if (canWarn(world) && this.warningLevel > 0) {
/* 143 */       if (!trySpawnWarden(world)) {
/* 144 */         playWarningSound((World)world);
/*     */       }
/*     */       
/* 147 */       WardenEntity.addDarknessToClosePlayers(world, Vec3d.ofCenter((Vec3i)getPos()), null, 40);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void playWarningSound(World world) {
/* 152 */     SoundEvent soundEvent = (SoundEvent)WARNING_SOUNDS.get(this.warningLevel);
/* 153 */     if (soundEvent != null) {
/* 154 */       BlockPos blockPos = getPos();
/* 155 */       int i = blockPos.getX() + MathHelper.nextBetween(world.random, -10, 10);
/* 156 */       int j = blockPos.getY() + MathHelper.nextBetween(world.random, -10, 10);
/* 157 */       int k = blockPos.getZ() + MathHelper.nextBetween(world.random, -10, 10);
/* 158 */       world.playSound(null, i, j, k, soundEvent, SoundCategory.HOSTILE, 5.0F, 1.0F);
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean trySpawnWarden(ServerWorld world) {
/* 163 */     if (this.warningLevel < 4) {
/* 164 */       return false;
/*     */     }
/* 166 */     return LargeEntitySpawnHelper.trySpawnAt(EntityType.WARDEN, SpawnReason.TRIGGERED, world, getPos(), 20, 5, 6, LargeEntitySpawnHelper.Requirements.WARDEN, false).isPresent();
/*     */   }
/*     */ 
/*     */   
/*     */   public Vibrations.VibrationListener getEventListener()
/*     */   {
/* 172 */     return this.vibrationListener; } static {
/*     */     WARNING_SOUNDS = (Int2ObjectMap<SoundEvent>)Util.make(new Int2ObjectOpenHashMap(), warningSounds -> {
/*     */           warningSounds.put(1, SoundEvents.ENTITY_WARDEN_NEARBY_CLOSE);
/*     */           warningSounds.put(2, SoundEvents.ENTITY_WARDEN_NEARBY_CLOSER);
/*     */           warningSounds.put(3, SoundEvents.ENTITY_WARDEN_NEARBY_CLOSEST);
/*     */           warningSounds.put(4, SoundEvents.ENTITY_WARDEN_LISTENING_ANGRY);
/*     */         });
/*     */   } private class VibrationCallback implements Vibrations.Callback { private static final int RANGE = 8; public VibrationCallback(SculkShriekerBlockEntity sculkShriekerBlockEntity) {
/* 180 */       this.positionSource = (PositionSource)new BlockPositionSource(sculkShriekerBlockEntity.pos);
/*     */     }
/*     */     private final PositionSource positionSource;
/*     */     public int getRange() {
/* 184 */       return 8;
/*     */     }
/*     */ 
/*     */     
/*     */     public PositionSource getPositionSource() {
/* 189 */       return this.positionSource;
/*     */     }
/*     */ 
/*     */     
/*     */     public TagKey<GameEvent> getTag() {
/* 194 */       return GameEventTags.SHRIEKER_CAN_LISTEN;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean accepts(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter) {
/* 199 */       return (!((Boolean)this.field_44621.getCachedState().get((Property)SculkShriekerBlock.SHRIEKING)).booleanValue() && SculkShriekerBlockEntity.findResponsiblePlayerFromEntity(emitter.sourceEntity()) != null);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void accept(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, @Nullable Entity sourceEntity, @Nullable Entity entity, float distance) {
/* 205 */       this.field_44621.shriek(world, SculkShriekerBlockEntity.findResponsiblePlayerFromEntity((entity != null) ? entity : sourceEntity));
/*     */     }
/*     */ 
/*     */     
/*     */     public void onListen() {
/* 210 */       this.field_44621.markDirty();
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean requiresTickingChunksAround() {
/* 215 */       return true;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\SculkShriekerBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */