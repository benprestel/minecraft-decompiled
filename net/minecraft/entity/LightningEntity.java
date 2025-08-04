/*     */ package net.minecraft.entity;
/*     */ 
/*     */ import com.google.common.collect.Sets;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.AbstractFireBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.LightningRodBlock;
/*     */ import net.minecraft.block.Oxidizable;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class LightningEntity
/*     */   extends Entity
/*     */ {
/*     */   private static final int field_30062 = 2;
/*     */   private static final double field_33906 = 3.0D;
/*     */   private static final double field_33907 = 15.0D;
/*     */   private int ambientTick;
/*     */   public long seed;
/*     */   
/*     */   public LightningEntity(EntityType<? extends LightningEntity> entityType, World world) {
/*  48 */     super(entityType, world); this.struckEntities = Sets.newHashSet();
/*  49 */     this.ambientTick = 2;
/*  50 */     this.seed = this.random.nextLong();
/*  51 */     this.remainingActions = this.random.nextInt(3) + 1;
/*     */   } private int remainingActions; private boolean cosmetic; @Nullable
/*     */   private ServerPlayerEntity channeler; private final Set<Entity> struckEntities; private int blocksSetOnFire;
/*     */   public void setCosmetic(boolean cosmetic) {
/*  55 */     this.cosmetic = cosmetic;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundCategory getSoundCategory() {
/*  60 */     return SoundCategory.WEATHER;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ServerPlayerEntity getChanneler() {
/*  65 */     return this.channeler;
/*     */   }
/*     */   
/*     */   public void setChanneler(@Nullable ServerPlayerEntity channeler) {
/*  69 */     this.channeler = channeler;
/*     */   }
/*     */   
/*     */   private void powerLightningRod() {
/*  73 */     BlockPos blockPos = getAffectedBlockPos();
/*  74 */     BlockState blockState = getWorld().getBlockState(blockPos);
/*  75 */     if (blockState.isOf(Blocks.LIGHTNING_ROD)) {
/*  76 */       ((LightningRodBlock)blockState.getBlock()).setPowered(blockState, getWorld(), blockPos);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  82 */     super.tick();
/*  83 */     if (this.ambientTick == 2) {
/*  84 */       if (getWorld().isClient()) {
/*  85 */         getWorld().playSoundClient(getX(), getY(), getZ(), SoundEvents.ENTITY_LIGHTNING_BOLT_THUNDER, SoundCategory.WEATHER, 10000.0F, 0.8F + this.random.nextFloat() * 0.2F, false);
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
/*  96 */         getWorld().playSoundClient(getX(), getY(), getZ(), SoundEvents.ENTITY_LIGHTNING_BOLT_IMPACT, SoundCategory.WEATHER, 2.0F, 0.5F + this.random.nextFloat() * 0.2F, false);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */       else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 108 */         Difficulty difficulty = getWorld().getDifficulty();
/* 109 */         if (difficulty == Difficulty.NORMAL || difficulty == Difficulty.HARD) {
/* 110 */           spawnFire(4);
/*     */         }
/*     */         
/* 113 */         powerLightningRod();
/* 114 */         cleanOxidation(getWorld(), getAffectedBlockPos());
/* 115 */         emitGameEvent((RegistryEntry<GameEvent>)GameEvent.LIGHTNING_STRIKE);
/*     */       } 
/*     */     }
/*     */     
/* 119 */     this.ambientTick--;
/* 120 */     if (this.ambientTick < 0) {
/* 121 */       if (this.remainingActions == 0) {
/* 122 */         if (getWorld() instanceof ServerWorld) {
/* 123 */           List<Entity> list = getWorld().getOtherEntities(this, new Box(getX() - 15.0D, getY() - 15.0D, getZ() - 15.0D, getX() + 15.0D, getY() + 6.0D + 15.0D, getZ() + 15.0D), entity -> 
/*     */ 
/*     */ 
/*     */               
/* 127 */               (entity.isAlive() && !this.struckEntities.contains(entity)));
/*     */ 
/*     */ 
/*     */           
/* 131 */           for (ServerPlayerEntity serverPlayerEntity : ((ServerWorld)getWorld()).getPlayers(serverPlayerEntity -> (serverPlayerEntity.distanceTo(this) < 256.0F))) {
/* 132 */             Criteria.LIGHTNING_STRIKE.trigger(serverPlayerEntity, this, list);
/*     */           }
/*     */         } 
/*     */         
/* 136 */         discard();
/* 137 */       } else if (this.ambientTick < -this.random.nextInt(10)) {
/* 138 */         this.remainingActions--;
/* 139 */         this.ambientTick = 1;
/* 140 */         this.seed = this.random.nextLong();
/* 141 */         spawnFire(0);
/*     */       } 
/*     */     }
/*     */     
/* 145 */     if (this.ambientTick >= 0) {
/* 146 */       if (!(getWorld() instanceof ServerWorld)) {
/* 147 */         getWorld().setLightningTicksLeft(2);
/* 148 */       } else if (!this.cosmetic) {
/* 149 */         List<Entity> list = getWorld().getOtherEntities(this, new Box(getX() - 3.0D, getY() - 3.0D, getZ() - 3.0D, getX() + 3.0D, getY() + 6.0D + 3.0D, getZ() + 3.0D), Entity::isAlive);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 154 */         for (Entity entity : list) {
/* 155 */           entity.onStruckByLightning((ServerWorld)getWorld(), this);
/*     */         }
/*     */         
/* 158 */         this.struckEntities.addAll(list);
/* 159 */         if (this.channeler != null) {
/* 160 */           Criteria.CHANNELED_LIGHTNING.trigger(this.channeler, list);
/*     */         }
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private BlockPos getAffectedBlockPos() {
/* 167 */     Vec3d vec3d = getPos();
/* 168 */     return BlockPos.ofFloored(vec3d.x, vec3d.y - 1.0E-6D, vec3d.z);
/*     */   }
/*     */   
/*     */   private void spawnFire(int spreadAttempts) {
/* 172 */     if (!this.cosmetic) { World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (serverWorld.getGameRules().getBoolean(GameRules.DO_FIRE_TICK)) {
/* 173 */           BlockPos blockPos = getBlockPos();
/* 174 */           BlockState blockState = AbstractFireBlock.getState((BlockView)getWorld(), blockPos);
/* 175 */           if (getWorld().getBlockState(blockPos).isAir() && blockState.canPlaceAt((WorldView)getWorld(), blockPos)) {
/* 176 */             getWorld().setBlockState(blockPos, blockState);
/* 177 */             this.blocksSetOnFire++;
/*     */           } 
/*     */           
/* 180 */           for (int i = 0; i < spreadAttempts; i++) {
/* 181 */             BlockPos blockPos2 = blockPos.add(this.random.nextInt(3) - 1, this.random.nextInt(3) - 1, this.random.nextInt(3) - 1);
/* 182 */             blockState = AbstractFireBlock.getState((BlockView)getWorld(), blockPos2);
/* 183 */             if (getWorld().getBlockState(blockPos2).isAir() && blockState.canPlaceAt((WorldView)getWorld(), blockPos2)) {
/* 184 */               getWorld().setBlockState(blockPos2, blockState);
/* 185 */               this.blocksSetOnFire++;
/*     */             } 
/*     */           } 
/*     */           return;
/*     */         }  }
/*     */        }
/*     */      } private static void cleanOxidation(World world, BlockPos pos) { BlockPos blockPos;
/* 192 */     BlockState blockState2, blockState = world.getBlockState(pos);
/*     */ 
/*     */     
/* 195 */     if (blockState.isOf(Blocks.LIGHTNING_ROD)) {
/* 196 */       blockPos = pos.offset(((Direction)blockState.get((Property)LightningRodBlock.FACING)).getOpposite());
/* 197 */       blockState2 = world.getBlockState(blockPos);
/*     */     } else {
/* 199 */       blockPos = pos;
/* 200 */       blockState2 = blockState;
/*     */     } 
/*     */     
/* 203 */     if (!(blockState2.getBlock() instanceof Oxidizable))
/* 204 */       return;  world.setBlockState(blockPos, Oxidizable.getUnaffectedOxidationState(world.getBlockState(blockPos)));
/* 205 */     BlockPos.Mutable mutable = pos.mutableCopy();
/* 206 */     int i = world.random.nextInt(3) + 3;
/*     */     
/* 208 */     for (int j = 0; j < i; j++) {
/* 209 */       int k = world.random.nextInt(8) + 1;
/* 210 */       cleanOxidationAround(world, blockPos, mutable, k);
/*     */     }  }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void cleanOxidationAround(World world, BlockPos pos, BlockPos.Mutable mutablePos, int count) {
/* 216 */     mutablePos.set((Vec3i)pos);
/*     */     
/* 218 */     for (int i = 0; i < count; i++) {
/* 219 */       Optional<BlockPos> optional = cleanOxidationAround(world, (BlockPos)mutablePos);
/* 220 */       if (optional.isEmpty()) {
/*     */         break;
/*     */       }
/*     */       
/* 224 */       mutablePos.set((Vec3i)optional.get());
/*     */     } 
/*     */   }
/*     */   
/*     */   private static Optional<BlockPos> cleanOxidationAround(World world, BlockPos pos) {
/* 229 */     for (Iterator<BlockPos> iterator = BlockPos.iterateRandomly(world.random, 10, pos, 1).iterator(); iterator.hasNext(); ) { BlockPos blockPos = iterator.next();
/* 230 */       BlockState blockState = world.getBlockState(blockPos);
/* 231 */       if (blockState.getBlock() instanceof Oxidizable) {
/* 232 */         Oxidizable.getDecreasedOxidationState(blockState).ifPresent(state -> world.setBlockState(blockPos, state));
/* 233 */         world.syncWorldEvent(3002, blockPos, -1);
/* 234 */         return Optional.of(blockPos);
/*     */       }  }
/*     */ 
/*     */     
/* 238 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRender(double distance) {
/* 243 */     double d = 64.0D * getRenderDistanceMultiplier();
/* 244 */     return (distance < d * d);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {}
/*     */ 
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {}
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {}
/*     */ 
/*     */   
/*     */   public int getBlocksSetOnFire() {
/* 260 */     return this.blocksSetOnFire;
/*     */   }
/*     */   
/*     */   public Stream<Entity> getStruckEntities() {
/* 264 */     return this.struckEntities.stream().filter(Entity::isAlive);
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 269 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\LightningEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */