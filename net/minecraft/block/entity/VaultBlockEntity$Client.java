/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.VaultBlock;
/*     */ import net.minecraft.block.vault.VaultClientData;
/*     */ import net.minecraft.block.vault.VaultSharedData;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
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
/*     */ public final class Client
/*     */ {
/*     */   private static final int field_48870 = 20;
/*     */   private static final float field_48871 = 0.5F;
/*     */   private static final float field_48872 = 0.02F;
/*     */   private static final int field_48873 = 20;
/*     */   private static final int field_48874 = 20;
/*     */   
/*     */   public static void tick(World world, BlockPos pos, BlockState state, VaultClientData clientData, VaultSharedData sharedData) {
/* 113 */     clientData.rotateDisplay();
/* 114 */     if (world.getTime() % 20L == 0L) {
/* 115 */       spawnConnectedParticles(world, pos, state, sharedData);
/*     */     }
/*     */     
/* 118 */     spawnAmbientParticles(world, pos, sharedData, ((Boolean)state.get((Property)VaultBlock.OMINOUS)).booleanValue() ? (ParticleEffect)ParticleTypes.SOUL_FIRE_FLAME : (ParticleEffect)ParticleTypes.SMALL_FLAME);
/* 119 */     playAmbientSound(world, pos, sharedData);
/*     */   }
/*     */   
/*     */   public static void spawnActivateParticles(World world, BlockPos pos, BlockState state, VaultSharedData sharedData, ParticleEffect particle) {
/* 123 */     spawnConnectedParticles(world, pos, state, sharedData);
/* 124 */     Random random = world.random;
/*     */     
/* 126 */     for (int i = 0; i < 20; i++) {
/* 127 */       Vec3d vec3d = getRegularParticlesPos(pos, random);
/* 128 */       world.addParticleClient((ParticleEffect)ParticleTypes.SMOKE, vec3d.getX(), vec3d.getY(), vec3d.getZ(), 0.0D, 0.0D, 0.0D);
/* 129 */       world.addParticleClient(particle, vec3d.getX(), vec3d.getY(), vec3d.getZ(), 0.0D, 0.0D, 0.0D);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void spawnDeactivateParticles(World world, BlockPos pos, ParticleEffect particle) {
/* 134 */     Random random = world.random;
/*     */     
/* 136 */     for (int i = 0; i < 20; i++) {
/* 137 */       Vec3d vec3d = getDeactivateParticlesPos(pos, random);
/* 138 */       Vec3d vec3d2 = new Vec3d(random.nextGaussian() * 0.02D, random.nextGaussian() * 0.02D, random.nextGaussian() * 0.02D);
/* 139 */       world.addParticleClient(particle, vec3d.getX(), vec3d.getY(), vec3d.getZ(), vec3d2.getX(), vec3d2.getY(), vec3d2.getZ());
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void spawnAmbientParticles(World world, BlockPos pos, VaultSharedData sharedData, ParticleEffect particle) {
/* 144 */     Random random = world.getRandom();
/* 145 */     if (random.nextFloat() <= 0.5F) {
/* 146 */       Vec3d vec3d = getRegularParticlesPos(pos, random);
/* 147 */       world.addParticleClient((ParticleEffect)ParticleTypes.SMOKE, vec3d.getX(), vec3d.getY(), vec3d.getZ(), 0.0D, 0.0D, 0.0D);
/* 148 */       if (hasDisplayItem(sharedData)) {
/* 149 */         world.addParticleClient(particle, vec3d.getX(), vec3d.getY(), vec3d.getZ(), 0.0D, 0.0D, 0.0D);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void spawnConnectedParticlesFor(World world, Vec3d pos, PlayerEntity player) {
/* 155 */     Random random = world.random;
/* 156 */     Vec3d vec3d = pos.relativize(player.getPos().add(0.0D, (player.getHeight() / 2.0F), 0.0D));
/* 157 */     int i = MathHelper.nextInt(random, 2, 5);
/*     */     
/* 159 */     for (int j = 0; j < i; j++) {
/* 160 */       Vec3d vec3d2 = vec3d.addRandom(random, 1.0F);
/* 161 */       world.addParticleClient((ParticleEffect)ParticleTypes.VAULT_CONNECTION, pos.getX(), pos.getY(), pos.getZ(), vec3d2.getX(), vec3d2.getY(), vec3d2.getZ());
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void spawnConnectedParticles(World world, BlockPos pos, BlockState state, VaultSharedData sharedData) {
/* 166 */     Set<UUID> set = sharedData.getConnectedPlayers();
/* 167 */     if (set.isEmpty())
/* 168 */       return;  Vec3d vec3d = getConnectedParticlesOrigin(pos, (Direction)state.get((Property)VaultBlock.FACING));
/*     */     
/* 170 */     for (UUID uUID : set) {
/* 171 */       PlayerEntity playerEntity = world.getPlayerByUuid(uUID);
/* 172 */       if (playerEntity == null || !isPlayerWithinConnectedParticlesRange(pos, sharedData, playerEntity))
/* 173 */         continue;  spawnConnectedParticlesFor(world, vec3d, playerEntity);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean isPlayerWithinConnectedParticlesRange(BlockPos pos, VaultSharedData sharedData, PlayerEntity player) {
/* 180 */     return (player.getBlockPos().getSquaredDistance((Vec3i)pos) <= MathHelper.square(sharedData.getConnectedParticlesRange()));
/*     */   }
/*     */   
/*     */   private static void playAmbientSound(World world, BlockPos pos, VaultSharedData sharedData) {
/* 184 */     if (!hasDisplayItem(sharedData))
/* 185 */       return;  Random random = world.getRandom();
/* 186 */     if (random.nextFloat() <= 0.02F) {
/* 187 */       world.playSoundAtBlockCenterClient(pos, SoundEvents.BLOCK_VAULT_AMBIENT, SoundCategory.BLOCKS, random.nextFloat() * 0.25F + 0.75F, random.nextFloat() + 0.5F, false);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean hasDisplayItem(VaultSharedData sharedData) {
/* 195 */     return sharedData.hasDisplayItem();
/*     */   }
/*     */   
/*     */   private static Vec3d getDeactivateParticlesPos(BlockPos pos, Random random) {
/* 199 */     return Vec3d.of((Vec3i)pos).add(MathHelper.nextDouble(random, 0.4D, 0.6D), MathHelper.nextDouble(random, 0.4D, 0.6D), MathHelper.nextDouble(random, 0.4D, 0.6D));
/*     */   }
/*     */   
/*     */   private static Vec3d getRegularParticlesPos(BlockPos pos, Random random) {
/* 203 */     return Vec3d.of((Vec3i)pos).add(MathHelper.nextDouble(random, 0.1D, 0.9D), MathHelper.nextDouble(random, 0.25D, 0.75D), MathHelper.nextDouble(random, 0.1D, 0.9D));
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
/*     */   private static Vec3d getConnectedParticlesOrigin(BlockPos pos, Direction direction) {
/* 330 */     return Vec3d.ofBottomCenter((Vec3i)pos).add(direction.getOffsetX() * 0.5D, 1.75D, direction.getOffsetZ() * 0.5D);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\VaultBlockEntity$Client.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */