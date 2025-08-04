/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LazyEntityReference;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.entity.EntityQueriable;
/*     */ import net.minecraft.world.entity.UniquelyIdentifiable;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ConduitBlockEntity
/*     */   extends BlockEntity
/*     */ {
/*     */   private static final int field_31333 = 2;
/*     */   private static final int field_31334 = 13;
/*     */   private static final float field_31335 = -0.0375F;
/*     */   private static final int field_31336 = 16;
/*     */   private static final int MIN_BLOCKS_TO_ACTIVATE = 42;
/*     */   private static final int field_31338 = 8;
/*     */   private static final Block[] ACTIVATING_BLOCKS = new Block[] { Blocks.PRISMARINE, Blocks.PRISMARINE_BRICKS, Blocks.SEA_LANTERN, Blocks.DARK_PRISMARINE };
/*     */   
/*     */   public ConduitBlockEntity(BlockPos pos, BlockState state) {
/*  53 */     super(BlockEntityType.CONDUIT, pos, state); this.activatingBlocks = Lists.newArrayList();
/*     */   }
/*     */   public int ticks; private float ticksActive; private boolean active; private boolean eyeOpen; private final List<BlockPos> activatingBlocks; @Nullable
/*     */   private LazyEntityReference<LivingEntity> targetEntity; private long nextAmbientSoundTime;
/*     */   protected void readData(ReadView view) {
/*  58 */     super.readData(view);
/*  59 */     this.targetEntity = LazyEntityReference.fromData(view, "Target");
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/*  64 */     super.writeData(view);
/*  65 */     LazyEntityReference.writeData(this.targetEntity, view, "Target");
/*     */   }
/*     */   
/*     */   public BlockEntityUpdateS2CPacket toUpdatePacket() {
/*  69 */     return BlockEntityUpdateS2CPacket.create(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
/*  74 */     return createComponentlessNbt(registries);
/*     */   }
/*     */   
/*     */   public static void clientTick(World world, BlockPos pos, BlockState state, ConduitBlockEntity blockEntity) {
/*  78 */     blockEntity.ticks++;
/*  79 */     long l = world.getTime();
/*  80 */     List<BlockPos> list = blockEntity.activatingBlocks;
/*  81 */     if (l % 40L == 0L) {
/*  82 */       blockEntity.active = updateActivatingBlocks(world, pos, list);
/*  83 */       openEye(blockEntity, list);
/*     */     } 
/*     */     
/*  86 */     LivingEntity livingEntity = (LivingEntity)LazyEntityReference.resolve(blockEntity.targetEntity, (EntityQueriable)world, LivingEntity.class);
/*  87 */     spawnNautilusParticles(world, pos, list, (Entity)livingEntity, blockEntity.ticks);
/*  88 */     if (blockEntity.isActive()) {
/*  89 */       blockEntity.ticksActive++;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void serverTick(World world, BlockPos pos, BlockState state, ConduitBlockEntity blockEntity) {
/*  94 */     blockEntity.ticks++;
/*  95 */     long l = world.getTime();
/*  96 */     List<BlockPos> list = blockEntity.activatingBlocks;
/*  97 */     if (l % 40L == 0L) {
/*  98 */       boolean bl = updateActivatingBlocks(world, pos, list);
/*  99 */       if (bl != blockEntity.active) {
/* 100 */         SoundEvent soundEvent = bl ? SoundEvents.BLOCK_CONDUIT_ACTIVATE : SoundEvents.BLOCK_CONDUIT_DEACTIVATE;
/* 101 */         world.playSound(null, pos, soundEvent, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */       } 
/*     */       
/* 104 */       blockEntity.active = bl;
/* 105 */       openEye(blockEntity, list);
/* 106 */       if (bl) {
/* 107 */         givePlayersEffects(world, pos, list);
/* 108 */         tryAttack((ServerWorld)world, pos, state, blockEntity, (list.size() >= 42));
/*     */       } 
/*     */     } 
/*     */     
/* 112 */     if (blockEntity.isActive()) {
/* 113 */       if (l % 80L == 0L) {
/* 114 */         world.playSound(null, pos, SoundEvents.BLOCK_CONDUIT_AMBIENT, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */       }
/*     */       
/* 117 */       if (l > blockEntity.nextAmbientSoundTime) {
/* 118 */         blockEntity.nextAmbientSoundTime = l + 60L + world.getRandom().nextInt(40);
/* 119 */         world.playSound(null, pos, SoundEvents.BLOCK_CONDUIT_AMBIENT_SHORT, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void openEye(ConduitBlockEntity blockEntity, List<BlockPos> activatingBlocks) {
/* 125 */     blockEntity.setEyeOpen((activatingBlocks.size() >= 42));
/*     */   }
/*     */   
/*     */   private static boolean updateActivatingBlocks(World world, BlockPos pos, List<BlockPos> activatingBlocks) {
/* 129 */     activatingBlocks.clear();
/*     */     int i;
/* 131 */     for (i = -1; i <= 1; i++) {
/* 132 */       for (int j = -1; j <= 1; j++) {
/* 133 */         for (int k = -1; k <= 1; k++) {
/* 134 */           BlockPos blockPos = pos.add(i, j, k);
/* 135 */           if (!world.isWater(blockPos)) {
/* 136 */             return false;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 142 */     for (i = -2; i <= 2; i++) {
/* 143 */       for (int j = -2; j <= 2; j++) {
/* 144 */         for (int k = -2; k <= 2; k++) {
/* 145 */           int l = Math.abs(i);
/* 146 */           int m = Math.abs(j);
/* 147 */           int n = Math.abs(k);
/* 148 */           if ((l > 1 || m > 1 || n > 1) && ((i == 0 && (m == 2 || n == 2)) || (j == 0 && (l == 2 || n == 2)) || (k == 0 && (l == 2 || m == 2)))) {
/* 149 */             BlockPos blockPos2 = pos.add(i, j, k);
/* 150 */             BlockState blockState = world.getBlockState(blockPos2);
/*     */             
/* 152 */             for (Block block : ACTIVATING_BLOCKS) {
/* 153 */               if (blockState.isOf(block)) {
/* 154 */                 activatingBlocks.add(blockPos2);
/*     */               }
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 162 */     return (activatingBlocks.size() >= 16);
/*     */   }
/*     */   
/*     */   private static void givePlayersEffects(World world, BlockPos pos, List<BlockPos> activatingBlocks) {
/* 166 */     int i = activatingBlocks.size();
/* 167 */     int j = i / 7 * 16;
/* 168 */     int k = pos.getX();
/* 169 */     int l = pos.getY();
/* 170 */     int m = pos.getZ();
/* 171 */     Box box = (new Box(k, l, m, (k + 1), (l + 1), (m + 1))).expand(j).stretch(0.0D, world.getHeight(), 0.0D);
/* 172 */     List<PlayerEntity> list = world.getNonSpectatingEntities(PlayerEntity.class, box);
/* 173 */     if (list.isEmpty())
/* 174 */       return;  for (PlayerEntity playerEntity : list) {
/* 175 */       if (pos.isWithinDistance((Vec3i)playerEntity.getBlockPos(), j) && playerEntity.isTouchingWaterOrRain()) {
/* 176 */         playerEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.CONDUIT_POWER, 260, 0, true, true));
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void tryAttack(ServerWorld world, BlockPos pos, BlockState state, ConduitBlockEntity blockEntity, boolean canAttack) {
/* 183 */     LazyEntityReference<LivingEntity> lazyEntityReference = getValidTarget(blockEntity.targetEntity, world, pos, canAttack);
/* 184 */     LivingEntity livingEntity = (LivingEntity)LazyEntityReference.resolve(lazyEntityReference, (EntityQueriable)world, LivingEntity.class);
/* 185 */     if (livingEntity != null) {
/* 186 */       world.playSound(null, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), SoundEvents.BLOCK_CONDUIT_ATTACK_TARGET, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */ 
/*     */       
/* 189 */       livingEntity.damage(world, world.getDamageSources().magic(), 4.0F);
/*     */     } 
/*     */     
/* 192 */     if (!Objects.equals(lazyEntityReference, blockEntity.targetEntity)) {
/* 193 */       blockEntity.targetEntity = lazyEntityReference;
/* 194 */       world.updateListeners(pos, state, state, 2);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static LazyEntityReference<LivingEntity> getValidTarget(@Nullable LazyEntityReference<LivingEntity> currentTarget, ServerWorld world, BlockPos pos, boolean canAttack) {
/* 202 */     if (!canAttack)
/* 203 */       return null; 
/* 204 */     if (currentTarget == null) {
/* 205 */       return findAttackTarget(world, pos);
/*     */     }
/* 207 */     LivingEntity livingEntity = (LivingEntity)LazyEntityReference.resolve(currentTarget, (EntityQueriable)world, LivingEntity.class);
/* 208 */     return (livingEntity == null || !livingEntity.isAlive() || !pos.isWithinDistance((Vec3i)livingEntity.getBlockPos(), 8.0D)) ? null : currentTarget;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static LazyEntityReference<LivingEntity> findAttackTarget(ServerWorld world, BlockPos pos) {
/* 215 */     List<LivingEntity> list = world.getEntitiesByClass(LivingEntity.class, getAttackZone(pos), entity -> (entity instanceof net.minecraft.entity.mob.Monster && entity.isTouchingWaterOrRain()));
/*     */     
/* 217 */     return list.isEmpty() ? null : new LazyEntityReference((UniquelyIdentifiable)Util.getRandom(list, world.random));
/*     */   }
/*     */   
/*     */   private static Box getAttackZone(BlockPos pos) {
/* 221 */     return (new Box(pos)).expand(8.0D);
/*     */   }
/*     */   
/*     */   private static void spawnNautilusParticles(World world, BlockPos pos, List<BlockPos> activatingBlocks, @Nullable Entity entity, int ticks) {
/* 225 */     Random random = world.random;
/* 226 */     double d = (MathHelper.sin((ticks + 35) * 0.1F) / 2.0F + 0.5F);
/* 227 */     d = (d * d + d) * 0.30000001192092896D;
/* 228 */     Vec3d vec3d = new Vec3d(pos.getX() + 0.5D, pos.getY() + 1.5D + d, pos.getZ() + 0.5D);
/*     */     
/* 230 */     for (BlockPos blockPos : activatingBlocks) {
/* 231 */       if (random.nextInt(50) != 0)
/* 232 */         continue;  BlockPos blockPos2 = blockPos.subtract((Vec3i)pos);
/* 233 */       float f = -0.5F + random.nextFloat() + blockPos2.getX();
/* 234 */       float g = -2.0F + random.nextFloat() + blockPos2.getY();
/* 235 */       float h = -0.5F + random.nextFloat() + blockPos2.getZ();
/* 236 */       world.addParticleClient((ParticleEffect)ParticleTypes.NAUTILUS, vec3d.x, vec3d.y, vec3d.z, f, g, h);
/*     */     } 
/*     */ 
/*     */     
/* 240 */     if (entity != null) {
/* 241 */       Vec3d vec3d2 = new Vec3d(entity.getX(), entity.getEyeY(), entity.getZ());
/* 242 */       float i = (-0.5F + random.nextFloat()) * (3.0F + entity.getWidth());
/* 243 */       float j = -1.0F + random.nextFloat() * entity.getHeight();
/* 244 */       float f = (-0.5F + random.nextFloat()) * (3.0F + entity.getWidth());
/* 245 */       Vec3d vec3d3 = new Vec3d(i, j, f);
/* 246 */       world.addParticleClient((ParticleEffect)ParticleTypes.NAUTILUS, vec3d2.x, vec3d2.y, vec3d2.z, vec3d3.x, vec3d3.y, vec3d3.z);
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean isActive() {
/* 251 */     return this.active;
/*     */   }
/*     */   
/*     */   public boolean isEyeOpen() {
/* 255 */     return this.eyeOpen;
/*     */   }
/*     */   
/*     */   private void setEyeOpen(boolean eyeOpen) {
/* 259 */     this.eyeOpen = eyeOpen;
/*     */   }
/*     */   
/*     */   public float getRotation(float tickProgress) {
/* 263 */     return (this.ticksActive + tickProgress) * -0.0375F;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\ConduitBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */