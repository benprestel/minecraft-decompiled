/*    */ package net.minecraft.enchantment.effect.entity;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function11;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.enchantment.EnchantmentEffectContext;
/*    */ import net.minecraft.enchantment.EnchantmentLevelBasedValue;
/*    */ import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.entity.damage.DamageType;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.explosion.AdvancedExplosionBehavior;
/*    */ import net.minecraft.world.explosion.ExplosionBehavior;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class ExplodeEnchantmentEffect
/*    */   extends Record implements EnchantmentEntityEffect {
/*    */   private final boolean attributeToUser;
/*    */   private final Optional<RegistryEntry<DamageType>> damageType;
/*    */   private final Optional<EnchantmentLevelBasedValue> knockbackMultiplier;
/*    */   private final Optional<RegistryEntryList<Block>> immuneBlocks;
/*    */   private final Vec3d offset;
/*    */   private final EnchantmentLevelBasedValue radius;
/*    */   
/*    */   static {
/* 41 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.BOOL.optionalFieldOf("attribute_to_user", Boolean.valueOf(false)).forGetter(ExplodeEnchantmentEffect::attributeToUser), (App)DamageType.ENTRY_CODEC.optionalFieldOf("damage_type").forGetter(ExplodeEnchantmentEffect::damageType), (App)EnchantmentLevelBasedValue.CODEC.optionalFieldOf("knockback_multiplier").forGetter(ExplodeEnchantmentEffect::knockbackMultiplier), (App)RegistryCodecs.entryList(RegistryKeys.BLOCK).optionalFieldOf("immune_blocks").forGetter(ExplodeEnchantmentEffect::immuneBlocks), (App)Vec3d.CODEC.optionalFieldOf("offset", Vec3d.ZERO).forGetter(ExplodeEnchantmentEffect::offset), (App)EnchantmentLevelBasedValue.CODEC.fieldOf("radius").forGetter(ExplodeEnchantmentEffect::radius), (App)Codec.BOOL.optionalFieldOf("create_fire", Boolean.valueOf(false)).forGetter(ExplodeEnchantmentEffect::createFire), (App)World.ExplosionSourceType.CODEC.fieldOf("block_interaction").forGetter(ExplodeEnchantmentEffect::blockInteraction), (App)ParticleTypes.TYPE_CODEC.fieldOf("small_particle").forGetter(ExplodeEnchantmentEffect::smallParticle), (App)ParticleTypes.TYPE_CODEC.fieldOf("large_particle").forGetter(ExplodeEnchantmentEffect::largeParticle), (App)SoundEvent.ENTRY_CODEC.fieldOf("sound").forGetter(ExplodeEnchantmentEffect::sound)).apply((Applicative)instance, ExplodeEnchantmentEffect::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final boolean createFire;
/*    */   
/*    */   private final World.ExplosionSourceType blockInteraction;
/*    */   
/*    */   private final ParticleEffect smallParticle;
/*    */   
/*    */   private final ParticleEffect largeParticle;
/*    */   
/*    */   private final RegistryEntry<SoundEvent> sound;
/*    */   
/*    */   public static final MapCodec<ExplodeEnchantmentEffect> CODEC;
/*    */ 
/*    */   
/*    */   public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
/* 59 */     Vec3d vec3d = pos.add(this.offset);
/* 60 */     world.createExplosion(
/* 61 */         this.attributeToUser ? user : null, 
/* 62 */         getDamageSource(user, vec3d), (ExplosionBehavior)new AdvancedExplosionBehavior((this.blockInteraction != World.ExplosionSourceType.NONE), this.damageType
/*    */ 
/*    */           
/* 65 */           .isPresent(), this.knockbackMultiplier
/* 66 */           .map(knockbackMultiplier -> Float.valueOf(knockbackMultiplier.getValue(i))), this.immuneBlocks), vec3d
/*    */ 
/*    */         
/* 69 */         .getX(), vec3d
/* 70 */         .getY(), vec3d
/* 71 */         .getZ(), 
/* 72 */         Math.max(this.radius.getValue(level), 0.0F), this.createFire, this.blockInteraction, this.smallParticle, this.largeParticle, this.sound);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   private DamageSource getDamageSource(Entity user, Vec3d pos) {
/* 83 */     if (this.damageType.isEmpty()) {
/* 84 */       return null;
/*    */     }
/* 86 */     if (this.attributeToUser)
/* 87 */       return new DamageSource(this.damageType.get(), user); 
/* 88 */     return new DamageSource(this.damageType.get(), pos);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public MapCodec<ExplodeEnchantmentEffect> getCodec() {
/* 94 */     return CODEC;
/*    */   }
/*    */   
/*    */   public ExplodeEnchantmentEffect(boolean bl, Optional<RegistryEntry<DamageType>> optional, Optional<EnchantmentLevelBasedValue> optional2, Optional<RegistryEntryList<Block>> optional3, Vec3d vec3d, EnchantmentLevelBasedValue enchantmentLevelBasedValue, boolean bl2, World.ExplosionSourceType explosionSourceType, ParticleEffect particleEffect, ParticleEffect particleEffect2, RegistryEntry<SoundEvent> registryEntry) {
/*    */     this.attributeToUser = bl;
/*    */     this.damageType = optional;
/*    */     this.knockbackMultiplier = optional2;
/*    */     this.immuneBlocks = optional3;
/*    */     this.offset = vec3d;
/*    */     this.radius = enchantmentLevelBasedValue;
/*    */     this.createFire = bl2;
/*    */     this.blockInteraction = explosionSourceType;
/*    */     this.smallParticle = particleEffect;
/*    */     this.largeParticle = particleEffect2;
/*    */     this.sound = registryEntry;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/entity/ExplodeEnchantmentEffect;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/ExplodeEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/entity/ExplodeEnchantmentEffect;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/ExplodeEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/entity/ExplodeEnchantmentEffect;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/effect/entity/ExplodeEnchantmentEffect;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public boolean attributeToUser() {
/*    */     return this.attributeToUser;
/*    */   }
/*    */   
/*    */   public Optional<RegistryEntry<DamageType>> damageType() {
/*    */     return this.damageType;
/*    */   }
/*    */   
/*    */   public Optional<EnchantmentLevelBasedValue> knockbackMultiplier() {
/*    */     return this.knockbackMultiplier;
/*    */   }
/*    */   
/*    */   public Optional<RegistryEntryList<Block>> immuneBlocks() {
/*    */     return this.immuneBlocks;
/*    */   }
/*    */   
/*    */   public Vec3d offset() {
/*    */     return this.offset;
/*    */   }
/*    */   
/*    */   public EnchantmentLevelBasedValue radius() {
/*    */     return this.radius;
/*    */   }
/*    */   
/*    */   public boolean createFire() {
/*    */     return this.createFire;
/*    */   }
/*    */   
/*    */   public World.ExplosionSourceType blockInteraction() {
/*    */     return this.blockInteraction;
/*    */   }
/*    */   
/*    */   public ParticleEffect smallParticle() {
/*    */     return this.smallParticle;
/*    */   }
/*    */   
/*    */   public ParticleEffect largeParticle() {
/*    */     return this.largeParticle;
/*    */   }
/*    */   
/*    */   public RegistryEntry<SoundEvent> sound() {
/*    */     return this.sound;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\entity\ExplodeEnchantmentEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */