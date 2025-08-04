/*     */ package net.minecraft.block.entity;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.VaultBlock;
/*     */ import net.minecraft.block.enums.VaultState;
/*     */ import net.minecraft.block.vault.VaultClientData;
/*     */ import net.minecraft.block.vault.VaultConfig;
/*     */ import net.minecraft.block.vault.VaultServerData;
/*     */ import net.minecraft.block.vault.VaultSharedData;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.loot.context.LootContextTypes;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtOps;
/*     */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class VaultBlockEntity extends BlockEntity {
/*     */   private final VaultServerData serverData;
/*     */   private final VaultSharedData sharedData;
/*     */   
/*     */   public VaultBlockEntity(BlockPos pos, BlockState state) {
/*  53 */     super(BlockEntityType.VAULT, pos, state); this.serverData = new VaultServerData(); this.sharedData = new VaultSharedData(); this.clientData = new VaultClientData(); this.config = VaultConfig.DEFAULT;
/*     */   }
/*     */   private final VaultClientData clientData; private VaultConfig config;
/*     */   
/*     */   @Nullable
/*     */   public Packet<ClientPlayPacketListener> toUpdatePacket() {
/*  59 */     return (Packet<ClientPlayPacketListener>)BlockEntityUpdateS2CPacket.create(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
/*  64 */     return (NbtCompound)Util.make(new NbtCompound(), nbt -> nbt.put("shared_data", VaultSharedData.codec, (DynamicOps)wrapperLookup.getOps((DynamicOps)NbtOps.INSTANCE), this.sharedData));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/*  69 */     super.writeData(view);
/*  70 */     view.put("config", VaultConfig.codec, this.config);
/*  71 */     view.put("shared_data", VaultSharedData.codec, this.sharedData);
/*  72 */     view.put("server_data", VaultServerData.codec, this.serverData);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/*  77 */     super.readData(view);
/*  78 */     Objects.requireNonNull(this.serverData); view.read("server_data", VaultServerData.codec).ifPresent(this.serverData::copyFrom);
/*  79 */     this.config = view.read("config", VaultConfig.codec).orElse(VaultConfig.DEFAULT);
/*  80 */     Objects.requireNonNull(this.sharedData); view.read("shared_data", VaultSharedData.codec).ifPresent(this.sharedData::copyFrom);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public VaultServerData getServerData() {
/*  85 */     return (this.world == null || this.world.isClient) ? null : this.serverData;
/*     */   }
/*     */   
/*     */   public VaultSharedData getSharedData() {
/*  89 */     return this.sharedData;
/*     */   }
/*     */   
/*     */   public VaultClientData getClientData() {
/*  93 */     return this.clientData;
/*     */   }
/*     */   
/*     */   public VaultConfig getConfig() {
/*  97 */     return this.config;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public void setConfig(VaultConfig config) {
/* 102 */     this.config = config;
/*     */   }
/*     */   
/*     */   public static final class Client {
/*     */     private static final int field_48870 = 20;
/*     */     private static final float field_48871 = 0.5F;
/*     */     private static final float field_48872 = 0.02F;
/*     */     private static final int field_48873 = 20;
/*     */     private static final int field_48874 = 20;
/*     */     
/*     */     public static void tick(World world, BlockPos pos, BlockState state, VaultClientData clientData, VaultSharedData sharedData) {
/* 113 */       clientData.rotateDisplay();
/* 114 */       if (world.getTime() % 20L == 0L) {
/* 115 */         spawnConnectedParticles(world, pos, state, sharedData);
/*     */       }
/*     */       
/* 118 */       spawnAmbientParticles(world, pos, sharedData, ((Boolean)state.get((Property)VaultBlock.OMINOUS)).booleanValue() ? (ParticleEffect)ParticleTypes.SOUL_FIRE_FLAME : (ParticleEffect)ParticleTypes.SMALL_FLAME);
/* 119 */       playAmbientSound(world, pos, sharedData);
/*     */     }
/*     */     
/*     */     public static void spawnActivateParticles(World world, BlockPos pos, BlockState state, VaultSharedData sharedData, ParticleEffect particle) {
/* 123 */       spawnConnectedParticles(world, pos, state, sharedData);
/* 124 */       Random random = world.random;
/*     */       
/* 126 */       for (int i = 0; i < 20; i++) {
/* 127 */         Vec3d vec3d = getRegularParticlesPos(pos, random);
/* 128 */         world.addParticleClient((ParticleEffect)ParticleTypes.SMOKE, vec3d.getX(), vec3d.getY(), vec3d.getZ(), 0.0D, 0.0D, 0.0D);
/* 129 */         world.addParticleClient(particle, vec3d.getX(), vec3d.getY(), vec3d.getZ(), 0.0D, 0.0D, 0.0D);
/*     */       } 
/*     */     }
/*     */     
/*     */     public static void spawnDeactivateParticles(World world, BlockPos pos, ParticleEffect particle) {
/* 134 */       Random random = world.random;
/*     */       
/* 136 */       for (int i = 0; i < 20; i++) {
/* 137 */         Vec3d vec3d = getDeactivateParticlesPos(pos, random);
/* 138 */         Vec3d vec3d2 = new Vec3d(random.nextGaussian() * 0.02D, random.nextGaussian() * 0.02D, random.nextGaussian() * 0.02D);
/* 139 */         world.addParticleClient(particle, vec3d.getX(), vec3d.getY(), vec3d.getZ(), vec3d2.getX(), vec3d2.getY(), vec3d2.getZ());
/*     */       } 
/*     */     }
/*     */     
/*     */     private static void spawnAmbientParticles(World world, BlockPos pos, VaultSharedData sharedData, ParticleEffect particle) {
/* 144 */       Random random = world.getRandom();
/* 145 */       if (random.nextFloat() <= 0.5F) {
/* 146 */         Vec3d vec3d = getRegularParticlesPos(pos, random);
/* 147 */         world.addParticleClient((ParticleEffect)ParticleTypes.SMOKE, vec3d.getX(), vec3d.getY(), vec3d.getZ(), 0.0D, 0.0D, 0.0D);
/* 148 */         if (hasDisplayItem(sharedData)) {
/* 149 */           world.addParticleClient(particle, vec3d.getX(), vec3d.getY(), vec3d.getZ(), 0.0D, 0.0D, 0.0D);
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/*     */     private static void spawnConnectedParticlesFor(World world, Vec3d pos, PlayerEntity player) {
/* 155 */       Random random = world.random;
/* 156 */       Vec3d vec3d = pos.relativize(player.getPos().add(0.0D, (player.getHeight() / 2.0F), 0.0D));
/* 157 */       int i = MathHelper.nextInt(random, 2, 5);
/*     */       
/* 159 */       for (int j = 0; j < i; j++) {
/* 160 */         Vec3d vec3d2 = vec3d.addRandom(random, 1.0F);
/* 161 */         world.addParticleClient((ParticleEffect)ParticleTypes.VAULT_CONNECTION, pos.getX(), pos.getY(), pos.getZ(), vec3d2.getX(), vec3d2.getY(), vec3d2.getZ());
/*     */       } 
/*     */     }
/*     */     
/*     */     private static void spawnConnectedParticles(World world, BlockPos pos, BlockState state, VaultSharedData sharedData) {
/* 166 */       Set<UUID> set = sharedData.getConnectedPlayers();
/* 167 */       if (set.isEmpty())
/* 168 */         return;  Vec3d vec3d = getConnectedParticlesOrigin(pos, (Direction)state.get((Property)VaultBlock.FACING));
/*     */       
/* 170 */       for (UUID uUID : set) {
/* 171 */         PlayerEntity playerEntity = world.getPlayerByUuid(uUID);
/* 172 */         if (playerEntity == null || !isPlayerWithinConnectedParticlesRange(pos, sharedData, playerEntity))
/* 173 */           continue;  spawnConnectedParticlesFor(world, vec3d, playerEntity);
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private static boolean isPlayerWithinConnectedParticlesRange(BlockPos pos, VaultSharedData sharedData, PlayerEntity player) {
/* 180 */       return (player.getBlockPos().getSquaredDistance((Vec3i)pos) <= MathHelper.square(sharedData.getConnectedParticlesRange()));
/*     */     }
/*     */     
/*     */     private static void playAmbientSound(World world, BlockPos pos, VaultSharedData sharedData) {
/* 184 */       if (!hasDisplayItem(sharedData))
/* 185 */         return;  Random random = world.getRandom();
/* 186 */       if (random.nextFloat() <= 0.02F) {
/* 187 */         world.playSoundAtBlockCenterClient(pos, SoundEvents.BLOCK_VAULT_AMBIENT, SoundCategory.BLOCKS, random.nextFloat() * 0.25F + 0.75F, random.nextFloat() + 0.5F, false);
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static boolean hasDisplayItem(VaultSharedData sharedData) {
/* 195 */       return sharedData.hasDisplayItem();
/*     */     }
/*     */     
/*     */     private static Vec3d getDeactivateParticlesPos(BlockPos pos, Random random) {
/* 199 */       return Vec3d.of((Vec3i)pos).add(MathHelper.nextDouble(random, 0.4D, 0.6D), MathHelper.nextDouble(random, 0.4D, 0.6D), MathHelper.nextDouble(random, 0.4D, 0.6D));
/*     */     }
/*     */     
/*     */     private static Vec3d getRegularParticlesPos(BlockPos pos, Random random) {
/* 203 */       return Vec3d.of((Vec3i)pos).add(MathHelper.nextDouble(random, 0.1D, 0.9D), MathHelper.nextDouble(random, 0.25D, 0.75D), MathHelper.nextDouble(random, 0.1D, 0.9D));
/*     */     }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private static Vec3d getConnectedParticlesOrigin(BlockPos pos, Direction direction) {
/* 330 */       return Vec3d.ofBottomCenter((Vec3i)pos).add(direction.getOffsetX() * 0.5D, 1.75D, direction.getOffsetZ() * 0.5D);
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class Server {
/*     */     private static final int UNLOCK_TIME = 14;
/*     */     private static final int DISPLAY_UPDATE_INTERVAL = 20;
/*     */     private static final int FAILED_UNLOCK_COOLDOWN = 15;
/*     */     
/*     */     public static void tick(ServerWorld world, BlockPos pos, BlockState state, VaultConfig config, VaultServerData serverData, VaultSharedData sharedData) {
/*     */       VaultState vaultState = (VaultState)state.get(VaultBlock.VAULT_STATE);
/*     */       if (shouldUpdateDisplayItem(world.getTime(), vaultState))
/*     */         updateDisplayItem(world, vaultState, config, sharedData, pos); 
/*     */       BlockState blockState = state;
/*     */       if (world.getTime() >= serverData.getStateUpdatingResumeTime()) {
/*     */         blockState = (BlockState)blockState.with(VaultBlock.VAULT_STATE, (Comparable)vaultState.update(world, pos, config, serverData, sharedData));
/*     */         if (state != blockState)
/*     */           changeVaultState(world, pos, state, blockState, config, sharedData); 
/*     */       } 
/*     */       if (serverData.dirty || sharedData.dirty) {
/*     */         VaultBlockEntity.method_56732((World)world, pos, state);
/*     */         if (sharedData.dirty)
/*     */           world.updateListeners(pos, state, blockState, 2); 
/*     */         serverData.dirty = false;
/*     */         sharedData.dirty = false;
/*     */       } 
/*     */     }
/*     */     
/*     */     public static void tryUnlock(ServerWorld world, BlockPos pos, BlockState state, VaultConfig config, VaultServerData serverData, VaultSharedData sharedData, PlayerEntity player, ItemStack stack) {
/*     */       VaultState vaultState = (VaultState)state.get(VaultBlock.VAULT_STATE);
/*     */       if (!canBeUnlocked(config, vaultState))
/*     */         return; 
/*     */       if (!isValidKey(config, stack)) {
/*     */         playFailedUnlockSound(world, serverData, pos, SoundEvents.BLOCK_VAULT_INSERT_ITEM_FAIL);
/*     */         return;
/*     */       } 
/*     */       if (serverData.hasRewardedPlayer(player)) {
/*     */         playFailedUnlockSound(world, serverData, pos, SoundEvents.BLOCK_VAULT_REJECT_REWARDED_PLAYER);
/*     */         return;
/*     */       } 
/*     */       List<ItemStack> list = generateLoot(world, config, pos, player, stack);
/*     */       if (list.isEmpty())
/*     */         return; 
/*     */       player.incrementStat(Stats.USED.getOrCreateStat(stack.getItem()));
/*     */       stack.decrementUnlessCreative(config.keyItem().getCount(), (LivingEntity)player);
/*     */       unlock(world, state, pos, config, serverData, sharedData, list);
/*     */       serverData.markPlayerAsRewarded(player);
/*     */       sharedData.updateConnectedPlayers(world, pos, serverData, config, config.deactivationRange());
/*     */     }
/*     */     
/*     */     static void changeVaultState(ServerWorld world, BlockPos pos, BlockState oldState, BlockState newState, VaultConfig config, VaultSharedData sharedData) {
/*     */       VaultState vaultState = (VaultState)oldState.get(VaultBlock.VAULT_STATE);
/*     */       VaultState vaultState2 = (VaultState)newState.get(VaultBlock.VAULT_STATE);
/*     */       world.setBlockState(pos, newState, 3);
/*     */       vaultState.onStateChange(world, pos, vaultState2, config, sharedData, ((Boolean)newState.get((Property)VaultBlock.OMINOUS)).booleanValue());
/*     */     }
/*     */     
/*     */     static void updateDisplayItem(ServerWorld world, VaultState state, VaultConfig config, VaultSharedData sharedData, BlockPos pos) {
/*     */       if (!canBeUnlocked(config, state)) {
/*     */         sharedData.setDisplayItem(ItemStack.EMPTY);
/*     */         return;
/*     */       } 
/*     */       ItemStack itemStack = generateDisplayItem(world, pos, config.overrideLootTableToDisplay().orElse(config.lootTable()));
/*     */       sharedData.setDisplayItem(itemStack);
/*     */     }
/*     */     
/*     */     private static ItemStack generateDisplayItem(ServerWorld world, BlockPos pos, RegistryKey<LootTable> lootTable) {
/*     */       LootTable lootTable2 = world.getServer().getReloadableRegistries().getLootTable(lootTable);
/*     */       LootWorldContext lootWorldContext = (new LootWorldContext.Builder(world)).add(LootContextParameters.ORIGIN, Vec3d.ofCenter((Vec3i)pos)).build(LootContextTypes.VAULT);
/*     */       ObjectArrayList objectArrayList = lootTable2.generateLoot(lootWorldContext, world.getRandom());
/*     */       return objectArrayList.isEmpty() ? ItemStack.EMPTY : (ItemStack)Util.getRandom((List)objectArrayList, world.getRandom());
/*     */     }
/*     */     
/*     */     private static void unlock(ServerWorld world, BlockState state, BlockPos pos, VaultConfig config, VaultServerData serverData, VaultSharedData sharedData, List<ItemStack> itemsToEject) {
/*     */       serverData.setItemsToEject(itemsToEject);
/*     */       sharedData.setDisplayItem(serverData.getItemToDisplay());
/*     */       serverData.setStateUpdatingResumeTime(world.getTime() + 14L);
/*     */       changeVaultState(world, pos, state, (BlockState)state.with(VaultBlock.VAULT_STATE, (Comparable)VaultState.UNLOCKING), config, sharedData);
/*     */     }
/*     */     
/*     */     private static List<ItemStack> generateLoot(ServerWorld world, VaultConfig config, BlockPos pos, PlayerEntity player, ItemStack key) {
/*     */       LootTable lootTable = world.getServer().getReloadableRegistries().getLootTable(config.lootTable());
/*     */       LootWorldContext lootWorldContext = (new LootWorldContext.Builder(world)).add(LootContextParameters.ORIGIN, Vec3d.ofCenter((Vec3i)pos)).luck(player.getLuck()).add(LootContextParameters.THIS_ENTITY, player).add(LootContextParameters.TOOL, key).build(LootContextTypes.VAULT);
/*     */       return (List<ItemStack>)lootTable.generateLoot(lootWorldContext);
/*     */     }
/*     */     
/*     */     private static boolean canBeUnlocked(VaultConfig config, VaultState state) {
/*     */       return (!config.keyItem().isEmpty() && state != VaultState.INACTIVE);
/*     */     }
/*     */     
/*     */     private static boolean isValidKey(VaultConfig config, ItemStack stack) {
/*     */       return (ItemStack.areItemsAndComponentsEqual(stack, config.keyItem()) && stack.getCount() >= config.keyItem().getCount());
/*     */     }
/*     */     
/*     */     private static boolean shouldUpdateDisplayItem(long time, VaultState state) {
/*     */       return (time % 20L == 0L && state == VaultState.ACTIVE);
/*     */     }
/*     */     
/*     */     private static void playFailedUnlockSound(ServerWorld world, VaultServerData serverData, BlockPos pos, SoundEvent sound) {
/*     */       if (world.getTime() >= serverData.getLastFailedUnlockTime() + 15L) {
/*     */         world.playSound(null, pos, sound, SoundCategory.BLOCKS);
/*     */         serverData.setLastFailedUnlockTime(world.getTime());
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\VaultBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */