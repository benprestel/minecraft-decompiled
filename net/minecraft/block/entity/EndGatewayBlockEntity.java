/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.chunk.WorldChunk;
/*     */ import net.minecraft.world.gen.feature.ConfiguredFeature;
/*     */ import net.minecraft.world.gen.feature.EndConfiguredFeatures;
/*     */ import net.minecraft.world.gen.feature.EndGatewayFeatureConfig;
/*     */ import net.minecraft.world.gen.feature.Feature;
/*     */ import net.minecraft.world.gen.feature.FeatureConfig;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class EndGatewayBlockEntity
/*     */   extends EndPortalBlockEntity {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int field_31368 = 200;
/*     */   private static final int field_31369 = 40;
/*     */   private static final int field_31370 = 2400;
/*     */   private static final int field_31371 = 1;
/*     */   private static final int field_31372 = 10;
/*     */   
/*     */   public EndGatewayBlockEntity(BlockPos blockPos, BlockState blockState) {
/*  46 */     super(BlockEntityType.END_GATEWAY, blockPos, blockState); this.age = 0L; this.exactTeleport = false;
/*     */   }
/*     */   private static final long DEFAULT_AGE = 0L; private static final boolean DEFAULT_EXACT_TELEPORT = false; private long age; private int teleportCooldown; @Nullable
/*     */   private BlockPos exitPortalPos; private boolean exactTeleport;
/*     */   protected void writeData(WriteView view) {
/*  51 */     super.writeData(view);
/*  52 */     view.putLong("Age", this.age);
/*  53 */     view.putNullable("exit_portal", BlockPos.CODEC, this.exitPortalPos);
/*  54 */     if (this.exactTeleport) {
/*  55 */       view.putBoolean("ExactTeleport", true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/*  61 */     super.readData(view);
/*  62 */     this.age = view.getLong("Age", 0L);
/*  63 */     this.exitPortalPos = view.read("exit_portal", BlockPos.CODEC).filter(World::isValid).orElse(null);
/*  64 */     this.exactTeleport = view.getBoolean("ExactTeleport", false);
/*     */   }
/*     */   
/*     */   public static void clientTick(World world, BlockPos pos, BlockState state, EndGatewayBlockEntity blockEntity) {
/*  68 */     blockEntity.age++;
/*  69 */     if (blockEntity.needsCooldownBeforeTeleporting()) {
/*  70 */       blockEntity.teleportCooldown--;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void serverTick(World world, BlockPos pos, BlockState state, EndGatewayBlockEntity blockEntity) {
/*  75 */     boolean bl = blockEntity.isRecentlyGenerated();
/*  76 */     boolean bl2 = blockEntity.needsCooldownBeforeTeleporting();
/*  77 */     blockEntity.age++;
/*  78 */     if (bl2) {
/*  79 */       blockEntity.teleportCooldown--;
/*  80 */     } else if (blockEntity.age % 2400L == 0L) {
/*  81 */       startTeleportCooldown(world, pos, state, blockEntity);
/*     */     } 
/*     */     
/*  84 */     if (bl != blockEntity.isRecentlyGenerated() || bl2 != blockEntity.needsCooldownBeforeTeleporting()) {
/*  85 */       markDirty(world, pos, state);
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean isRecentlyGenerated() {
/*  90 */     return (this.age < 200L);
/*     */   }
/*     */   
/*     */   public boolean needsCooldownBeforeTeleporting() {
/*  94 */     return (this.teleportCooldown > 0);
/*     */   }
/*     */   
/*     */   public float getRecentlyGeneratedBeamHeight(float tickProgress) {
/*  98 */     return MathHelper.clamp(((float)this.age + tickProgress) / 200.0F, 0.0F, 1.0F);
/*     */   }
/*     */   
/*     */   public float getCooldownBeamHeight(float tickProgress) {
/* 102 */     return 1.0F - MathHelper.clamp((this.teleportCooldown - tickProgress) / 40.0F, 0.0F, 1.0F);
/*     */   }
/*     */   
/*     */   public BlockEntityUpdateS2CPacket toUpdatePacket() {
/* 106 */     return BlockEntityUpdateS2CPacket.create(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
/* 111 */     return createComponentlessNbt(registries);
/*     */   }
/*     */   
/*     */   public static void startTeleportCooldown(World world, BlockPos pos, BlockState state, EndGatewayBlockEntity blockEntity) {
/* 115 */     if (!world.isClient) {
/* 116 */       blockEntity.teleportCooldown = 40;
/* 117 */       world.addSyncedBlockEvent(pos, state.getBlock(), 1, 0);
/* 118 */       markDirty(world, pos, state);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean onSyncedBlockEvent(int type, int data) {
/* 124 */     if (type == 1) {
/* 125 */       this.teleportCooldown = 40;
/* 126 */       return true;
/*     */     } 
/* 128 */     return super.onSyncedBlockEvent(type, data);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Vec3d getOrCreateExitPortalPos(ServerWorld world, BlockPos pos) {
/* 134 */     if (this.exitPortalPos == null && world.getRegistryKey() == World.END) {
/* 135 */       BlockPos blockPos = setupExitPortalLocation(world, pos);
/* 136 */       blockPos = blockPos.up(10);
/* 137 */       LOGGER.debug("Creating portal at {}", blockPos);
/* 138 */       createPortal(world, blockPos, EndGatewayFeatureConfig.createConfig(pos, false));
/* 139 */       setExitPortalPos(blockPos, this.exactTeleport);
/*     */     } 
/*     */     
/* 142 */     if (this.exitPortalPos != null) {
/* 143 */       BlockPos blockPos = this.exactTeleport ? this.exitPortalPos : findBestPortalExitPos((World)world, this.exitPortalPos);
/* 144 */       return blockPos.toBottomCenterPos();
/*     */     } 
/* 146 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   private static BlockPos findBestPortalExitPos(World world, BlockPos pos) {
/* 151 */     BlockPos blockPos = findExitPortalPos((BlockView)world, pos.add(0, 2, 0), 5, false);
/* 152 */     LOGGER.debug("Best exit position for portal at {} is {}", pos, blockPos);
/* 153 */     return blockPos.up();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static BlockPos setupExitPortalLocation(ServerWorld world, BlockPos pos) {
/* 164 */     Vec3d vec3d = findTeleportLocation(world, pos);
/* 165 */     WorldChunk worldChunk = getChunk((World)world, vec3d);
/* 166 */     BlockPos blockPos = findPortalPosition(worldChunk);
/* 167 */     if (blockPos == null) {
/* 168 */       BlockPos blockPos2 = BlockPos.ofFloored(vec3d.x + 0.5D, 75.0D, vec3d.z + 0.5D);
/* 169 */       LOGGER.debug("Failed to find a suitable block to teleport to, spawning an island on {}", blockPos2);
/* 170 */       world.getRegistryManager().getOptional(RegistryKeys.CONFIGURED_FEATURE)
/*     */         
/* 172 */         .flatMap(registry -> registry.getOptional(EndConfiguredFeatures.END_ISLAND))
/*     */         
/* 174 */         .ifPresent(reference -> ((ConfiguredFeature)reference.value()).generate((StructureWorldAccess)serverWorld, serverWorld.getChunkManager().getChunkGenerator(), Random.create(blockPos.asLong()), blockPos));
/*     */ 
/*     */       
/* 177 */       blockPos = blockPos2;
/*     */     } else {
/* 179 */       LOGGER.debug("Found suitable block to teleport to: {}", blockPos);
/*     */     } 
/*     */     
/* 182 */     return findExitPortalPos((BlockView)world, blockPos, 16, true);
/*     */   }
/*     */   
/*     */   private static Vec3d findTeleportLocation(ServerWorld world, BlockPos pos) {
/* 186 */     Vec3d vec3d = (new Vec3d(pos.getX(), 0.0D, pos.getZ())).normalize();
/* 187 */     int i = 1024;
/* 188 */     Vec3d vec3d2 = vec3d.multiply(1024.0D);
/*     */     int j;
/* 190 */     for (j = 16; !isChunkEmpty(world, vec3d2) && j-- > 0; vec3d2 = vec3d2.add(vec3d.multiply(-16.0D))) {
/* 191 */       LOGGER.debug("Skipping backwards past nonempty chunk at {}", vec3d2);
/*     */     }
/*     */     
/* 194 */     for (j = 16; isChunkEmpty(world, vec3d2) && j-- > 0; vec3d2 = vec3d2.add(vec3d.multiply(16.0D))) {
/* 195 */       LOGGER.debug("Skipping forward past empty chunk at {}", vec3d2);
/*     */     }
/*     */     
/* 198 */     LOGGER.debug("Found chunk at {}", vec3d2);
/* 199 */     return vec3d2;
/*     */   }
/*     */   
/*     */   private static boolean isChunkEmpty(ServerWorld world, Vec3d pos) {
/* 203 */     return (getChunk((World)world, pos).getHighestNonEmptySection() == -1);
/*     */   }
/*     */   
/*     */   private static BlockPos findExitPortalPos(BlockView world, BlockPos pos, int searchRadius, boolean force) {
/* 207 */     BlockPos blockPos = null;
/*     */     
/* 209 */     for (int i = -searchRadius; i <= searchRadius; i++) {
/* 210 */       for (int j = -searchRadius; j <= searchRadius; j++) {
/* 211 */         if (i != 0 || j != 0 || force) {
/* 212 */           for (int k = world.getTopYInclusive(); k > ((blockPos == null) ? world.getBottomY() : blockPos.getY()); k--) {
/* 213 */             BlockPos blockPos2 = new BlockPos(pos.getX() + i, k, pos.getZ() + j);
/* 214 */             BlockState blockState = world.getBlockState(blockPos2);
/* 215 */             if (blockState.isFullCube(world, blockPos2) && (force || !blockState.isOf(Blocks.BEDROCK))) {
/* 216 */               blockPos = blockPos2;
/*     */               
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/* 224 */     return (blockPos == null) ? pos : blockPos;
/*     */   }
/*     */   
/*     */   private static WorldChunk getChunk(World world, Vec3d pos) {
/* 228 */     return world.getChunk(MathHelper.floor(pos.x / 16.0D), MathHelper.floor(pos.z / 16.0D));
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static BlockPos findPortalPosition(WorldChunk chunk) {
/* 233 */     ChunkPos chunkPos = chunk.getPos();
/* 234 */     BlockPos blockPos = new BlockPos(chunkPos.getStartX(), 30, chunkPos.getStartZ());
/* 235 */     int i = chunk.getHighestNonEmptySectionYOffset() + 16 - 1;
/* 236 */     BlockPos blockPos2 = new BlockPos(chunkPos.getEndX(), i, chunkPos.getEndZ());
/* 237 */     BlockPos blockPos3 = null;
/* 238 */     double d = 0.0D;
/*     */     
/* 240 */     for (BlockPos blockPos4 : BlockPos.iterate(blockPos, blockPos2)) {
/* 241 */       BlockState blockState = chunk.getBlockState(blockPos4);
/* 242 */       BlockPos blockPos5 = blockPos4.up();
/* 243 */       BlockPos blockPos6 = blockPos4.up(2);
/* 244 */       if (blockState.isOf(Blocks.END_STONE) && !chunk.getBlockState(blockPos5).isFullCube((BlockView)chunk, blockPos5) && !chunk.getBlockState(blockPos6).isFullCube((BlockView)chunk, blockPos6)) {
/*     */ 
/*     */         
/* 247 */         double e = blockPos4.getSquaredDistanceFromCenter(0.0D, 0.0D, 0.0D);
/* 248 */         if (blockPos3 == null || e < d) {
/* 249 */           blockPos3 = blockPos4;
/* 250 */           d = e;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 255 */     return blockPos3;
/*     */   }
/*     */   
/*     */   private static void createPortal(ServerWorld world, BlockPos pos, EndGatewayFeatureConfig config) {
/* 259 */     Feature.END_GATEWAY.generateIfValid((FeatureConfig)config, (StructureWorldAccess)world, world.getChunkManager().getChunkGenerator(), Random.create(), pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldDrawSide(Direction direction) {
/* 264 */     return Block.shouldDrawSide(getCachedState(), this.world.getBlockState(getPos().offset(direction)), direction);
/*     */   }
/*     */   
/*     */   public int getDrawnSidesCount() {
/* 268 */     int i = 0;
/*     */     
/* 270 */     for (Direction direction : Direction.values()) {
/* 271 */       i += shouldDrawSide(direction) ? 1 : 0;
/*     */     }
/*     */     
/* 274 */     return i;
/*     */   }
/*     */   
/*     */   public void setExitPortalPos(BlockPos pos, boolean exactTeleport) {
/* 278 */     this.exactTeleport = exactTeleport;
/* 279 */     this.exitPortalPos = pos;
/* 280 */     markDirty();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\EndGatewayBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */