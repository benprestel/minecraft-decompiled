/*     */ package net.minecraft.block;
/*     */ 
/*     */ import net.minecraft.entity.effect.StatusEffect;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.TrailParticleEffect;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public enum EyeblossomState
/*     */ {
/*     */   OPEN(true, StatusEffects.BLINDNESS, 11.0F, SoundEvents.BLOCK_EYEBLOSSOM_OPEN_LONG, SoundEvents.BLOCK_EYEBLOSSOM_OPEN, 16545810),
/*     */   CLOSED(false, StatusEffects.NAUSEA, 7.0F, SoundEvents.BLOCK_EYEBLOSSOM_CLOSE_LONG, SoundEvents.BLOCK_EYEBLOSSOM_CLOSE, 6250335);
/*     */   final boolean open;
/*     */   final RegistryEntry<StatusEffect> stewEffect;
/*     */   final float effectLengthInSeconds;
/*     */   final SoundEvent longSound;
/*     */   final SoundEvent sound;
/*     */   private final int particleColor;
/*     */   
/*     */   EyeblossomState(boolean open, RegistryEntry<StatusEffect> stewEffect, float effectLengthInSeconds, SoundEvent longSound, SoundEvent sound, int particleColor) {
/* 133 */     this.open = open;
/* 134 */     this.stewEffect = stewEffect;
/* 135 */     this.effectLengthInSeconds = effectLengthInSeconds;
/* 136 */     this.longSound = longSound;
/* 137 */     this.sound = sound;
/* 138 */     this.particleColor = particleColor;
/*     */   }
/*     */   
/*     */   public Block getBlock() {
/* 142 */     return this.open ? Blocks.OPEN_EYEBLOSSOM : Blocks.CLOSED_EYEBLOSSOM;
/*     */   }
/*     */   
/*     */   public BlockState getBlockState() {
/* 146 */     return getBlock().getDefaultState();
/*     */   }
/*     */   
/*     */   public EyeblossomState getOpposite() {
/* 150 */     return of(!this.open);
/*     */   }
/*     */   
/*     */   public boolean isOpen() {
/* 154 */     return this.open;
/*     */   }
/*     */   
/*     */   public static EyeblossomState of(boolean open) {
/* 158 */     return open ? OPEN : CLOSED;
/*     */   }
/*     */   
/*     */   public void spawnTrailParticle(ServerWorld world, BlockPos pos, Random random) {
/* 162 */     Vec3d vec3d = pos.toCenterPos();
/* 163 */     double d = 0.5D + random.nextDouble();
/* 164 */     Vec3d vec3d2 = new Vec3d(random.nextDouble() - 0.5D, random.nextDouble() + 1.0D, random.nextDouble() - 0.5D);
/* 165 */     Vec3d vec3d3 = vec3d.add(vec3d2.multiply(d));
/* 166 */     TrailParticleEffect trailParticleEffect = new TrailParticleEffect(vec3d3, this.particleColor, (int)(20.0D * d));
/* 167 */     world.spawnParticles((ParticleEffect)trailParticleEffect, vec3d.x, vec3d.y, vec3d.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
/*     */   }
/*     */   
/*     */   public SoundEvent getLongSound() {
/* 171 */     return this.longSound;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\EyeblossomBlock$EyeblossomState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */