/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.effect.StatusEffect;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.passive.BeeEntity;
/*     */ import net.minecraft.particle.TrailParticleEffect;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ 
/*     */ public class EyeblossomBlock extends FlowerBlock {
/*     */   static {
/*  27 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.BOOL.fieldOf("open").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, EyeblossomBlock::new));
/*     */   }
/*     */   public static final MapCodec<EyeblossomBlock> CODEC;
/*     */   private static final int NOTIFY_RANGE_XZ = 3;
/*     */   private static final int NOTIFY_RANGE_Y = 2;
/*     */   private final EyeblossomState state;
/*     */   
/*     */   public MapCodec<? extends EyeblossomBlock> getCodec() {
/*  35 */     return CODEC;
/*     */   }
/*     */   
/*     */   public EyeblossomBlock(EyeblossomState state, AbstractBlock.Settings settings) {
/*  39 */     super(state.stewEffect, state.effectLengthInSeconds, settings);
/*  40 */     this.state = state;
/*     */   }
/*     */   
/*     */   public EyeblossomBlock(boolean open, AbstractBlock.Settings settings) {
/*  44 */     super((EyeblossomState.of(open)).stewEffect, (EyeblossomState.of(open)).effectLengthInSeconds, settings);
/*  45 */     this.state = EyeblossomState.of(open);
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/*  50 */     if (this.state.isOpen() && random.nextInt(700) == 0) {
/*  51 */       BlockState blockState = world.getBlockState(pos.down());
/*  52 */       if (blockState.isOf(Blocks.PALE_MOSS_BLOCK)) {
/*  53 */         world.playSoundClient(pos.getX(), pos.getY(), pos.getZ(), SoundEvents.BLOCK_EYEBLOSSOM_IDLE, SoundCategory.AMBIENT, 1.0F, 1.0F, false);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  60 */     if (updateStateAndNotifyOthers(state, world, pos, random)) {
/*  61 */       world.playSound(null, pos, (this.state.getOpposite()).longSound, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */     }
/*     */     
/*  64 */     super.randomTick(state, world, pos, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  69 */     if (updateStateAndNotifyOthers(state, world, pos, random)) {
/*  70 */       world.playSound(null, pos, (this.state.getOpposite()).sound, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */     }
/*     */     
/*  73 */     super.scheduledTick(state, world, pos, random);
/*     */   }
/*     */   
/*     */   private boolean updateStateAndNotifyOthers(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  77 */     if (!world.getDimension().natural())
/*  78 */       return false; 
/*  79 */     if (CreakingHeartBlock.isNightAndNatural((World)world) == this.state.open) {
/*  80 */       return false;
/*     */     }
/*  82 */     EyeblossomState eyeblossomState = this.state.getOpposite();
/*  83 */     world.setBlockState(pos, eyeblossomState.getBlockState(), 3);
/*  84 */     world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(state));
/*  85 */     eyeblossomState.spawnTrailParticle(world, pos, random);
/*  86 */     BlockPos.iterate(pos.add(-3, -2, -3), pos.add(3, 2, 3)).forEach(otherPos -> {
/*     */           BlockState blockState2 = serverWorld.getBlockState(otherPos);
/*     */           if (blockState2 == blockState) {
/*     */             double d = Math.sqrt(blockPos.getSquaredDistance((Vec3i)otherPos));
/*     */             int i = random.nextBetween((int)(d * 5.0D), (int)(d * 10.0D));
/*     */             serverWorld.scheduleBlockTick(otherPos, blockState.getBlock(), i);
/*     */           } 
/*     */         });
/*  94 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/* 100 */     if (!world.isClient() && world
/* 101 */       .getDifficulty() != Difficulty.PEACEFUL && entity instanceof BeeEntity) {
/* 102 */       BeeEntity beeEntity = (BeeEntity)entity;
/* 103 */       if (BeeEntity.isAttractive(state) && 
/* 104 */         !beeEntity.hasStatusEffect(StatusEffects.POISON)) {
/* 105 */         beeEntity.addStatusEffect(getContactEffect());
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public enum EyeblossomState
/*     */   {
/*     */     OPEN(true, StatusEffects.BLINDNESS, 11.0F, (RegistryEntry<StatusEffect>)SoundEvents.BLOCK_EYEBLOSSOM_OPEN_LONG, SoundEvents.BLOCK_EYEBLOSSOM_OPEN, 16545810),
/*     */     CLOSED(false, StatusEffects.NAUSEA, 7.0F, (RegistryEntry<StatusEffect>)SoundEvents.BLOCK_EYEBLOSSOM_CLOSE_LONG, SoundEvents.BLOCK_EYEBLOSSOM_CLOSE, 6250335);
/*     */ 
/*     */     
/*     */     final boolean open;
/*     */ 
/*     */     
/*     */     final RegistryEntry<StatusEffect> stewEffect;
/*     */     
/*     */     final float effectLengthInSeconds;
/*     */     
/*     */     final SoundEvent longSound;
/*     */     
/*     */     final SoundEvent sound;
/*     */     
/*     */     private final int particleColor;
/*     */ 
/*     */     
/*     */     EyeblossomState(boolean open, RegistryEntry<StatusEffect> stewEffect, float effectLengthInSeconds, SoundEvent longSound, SoundEvent sound, int particleColor) {
/* 133 */       this.open = open;
/* 134 */       this.stewEffect = stewEffect;
/* 135 */       this.effectLengthInSeconds = effectLengthInSeconds;
/* 136 */       this.longSound = longSound;
/* 137 */       this.sound = sound;
/* 138 */       this.particleColor = particleColor;
/*     */     }
/*     */     
/*     */     public Block getBlock() {
/* 142 */       return this.open ? Blocks.OPEN_EYEBLOSSOM : Blocks.CLOSED_EYEBLOSSOM;
/*     */     }
/*     */     
/*     */     public BlockState getBlockState() {
/* 146 */       return getBlock().getDefaultState();
/*     */     }
/*     */     
/*     */     public EyeblossomState getOpposite() {
/* 150 */       return of(!this.open);
/*     */     }
/*     */     
/*     */     public boolean isOpen() {
/* 154 */       return this.open;
/*     */     }
/*     */     
/*     */     public static EyeblossomState of(boolean open) {
/* 158 */       return open ? OPEN : CLOSED;
/*     */     }
/*     */     
/*     */     public void spawnTrailParticle(ServerWorld world, BlockPos pos, Random random) {
/* 162 */       Vec3d vec3d = pos.toCenterPos();
/* 163 */       double d = 0.5D + random.nextDouble();
/* 164 */       Vec3d vec3d2 = new Vec3d(random.nextDouble() - 0.5D, random.nextDouble() + 1.0D, random.nextDouble() - 0.5D);
/* 165 */       Vec3d vec3d3 = vec3d.add(vec3d2.multiply(d));
/* 166 */       TrailParticleEffect trailParticleEffect = new TrailParticleEffect(vec3d3, this.particleColor, (int)(20.0D * d));
/* 167 */       world.spawnParticles((ParticleEffect)trailParticleEffect, vec3d.x, vec3d.y, vec3d.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
/*     */     }
/*     */     
/*     */     public SoundEvent getLongSound() {
/* 171 */       return this.longSound; } } public StatusEffectInstance getContactEffect() { return new StatusEffectInstance(StatusEffects.POISON, 25); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\EyeblossomBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */