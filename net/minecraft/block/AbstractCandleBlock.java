/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.BiConsumer;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class AbstractCandleBlock extends Block {
/*     */   public static final int field_30987 = 3;
/*     */   
/*     */   protected AbstractCandleBlock(AbstractBlock.Settings settings) {
/*  33 */     super(settings);
/*     */   }
/*     */   
/*     */   public static final BooleanProperty LIT = Properties.LIT;
/*     */   
/*     */   public static boolean isLitCandle(BlockState state) {
/*  39 */     return (state.contains((Property)LIT) && (state.isIn(BlockTags.CANDLES) || state.isIn(BlockTags.CANDLE_CAKES)) && ((Boolean)state.get((Property)LIT)).booleanValue());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onProjectileHit(World world, BlockState state, BlockHitResult hit, ProjectileEntity projectile) {
/*  44 */     if (!world.isClient && projectile.isOnFire() && isNotLit(state)) {
/*  45 */       setLit((WorldAccess)world, state, hit.getBlockPos(), true);
/*     */     }
/*     */   }
/*     */   
/*     */   protected boolean isNotLit(BlockState state) {
/*  50 */     return !((Boolean)state.get((Property)LIT)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/*  55 */     if (!((Boolean)state.get((Property)LIT)).booleanValue())
/*  56 */       return;  getParticleOffsets(state).forEach(offset -> spawnCandleParticles(world, offset.add(blockPos.getX(), blockPos.getY(), blockPos.getZ()), random));
/*     */   }
/*     */ 
/*     */   
/*     */   private static void spawnCandleParticles(World world, Vec3d vec3d, Random random) {
/*  61 */     float f = random.nextFloat();
/*  62 */     if (f < 0.3F) {
/*  63 */       world.addParticleClient((ParticleEffect)ParticleTypes.SMOKE, vec3d.x, vec3d.y, vec3d.z, 0.0D, 0.0D, 0.0D);
/*  64 */       if (f < 0.17F) {
/*  65 */         world.playSoundClient(vec3d.x + 0.5D, vec3d.y + 0.5D, vec3d.z + 0.5D, SoundEvents.BLOCK_CANDLE_AMBIENT, SoundCategory.BLOCKS, 1.0F + random.nextFloat(), random.nextFloat() * 0.7F + 0.3F, false);
/*     */       }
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
/*  78 */     world.addParticleClient((ParticleEffect)ParticleTypes.SMALL_FLAME, vec3d.x, vec3d.y, vec3d.z, 0.0D, 0.0D, 0.0D);
/*     */   }
/*     */   
/*     */   public static void extinguish(@Nullable PlayerEntity player, BlockState state, WorldAccess world, BlockPos pos) {
/*  82 */     setLit(world, state, pos, false);
/*  83 */     if (state.getBlock() instanceof AbstractCandleBlock)
/*     */     {
/*     */ 
/*     */       
/*  87 */       ((AbstractCandleBlock)state.getBlock()).getParticleOffsets(state).forEach(offset -> worldAccess.addParticleClient((ParticleEffect)ParticleTypes.SMOKE, blockPos.getX() + offset.getX(), blockPos.getY() + offset.getY(), blockPos.getZ() + offset.getZ(), 0.0D, 0.10000000149011612D, 0.0D));
/*     */     }
/*     */ 
/*     */     
/*  91 */     world.playSound(null, pos, SoundEvents.BLOCK_CANDLE_EXTINGUISH, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*  92 */     world.emitGameEvent((Entity)player, (RegistryEntry)GameEvent.BLOCK_CHANGE, pos);
/*     */   }
/*     */   
/*     */   private static void setLit(WorldAccess world, BlockState state, BlockPos pos, boolean lit) {
/*  96 */     world.setBlockState(pos, (BlockState)state.with((Property)LIT, Boolean.valueOf(lit)), 11);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onExploded(BlockState state, ServerWorld world, BlockPos pos, Explosion explosion, BiConsumer<ItemStack, BlockPos> stackMerger) {
/* 101 */     if (explosion.canTriggerBlocks() && ((Boolean)state.get((Property)LIT)).booleanValue()) {
/* 102 */       extinguish(null, state, (WorldAccess)world, pos);
/*     */     }
/*     */     
/* 105 */     super.onExploded(state, world, pos, explosion, stackMerger);
/*     */   }
/*     */   
/*     */   protected abstract MapCodec<? extends AbstractCandleBlock> getCodec();
/*     */   
/*     */   protected abstract Iterable<Vec3d> getParticleOffsets(BlockState paramBlockState);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AbstractCandleBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */