/*     */ package net.minecraft.entity.damage;
/*     */ 
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.AbstractFireballEntity;
/*     */ import net.minecraft.entity.projectile.FireworkRocketEntity;
/*     */ import net.minecraft.entity.projectile.PersistentProjectileEntity;
/*     */ import net.minecraft.entity.projectile.WitherSkullEntity;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DamageSources
/*     */ {
/*     */   public final Registry<DamageType> registry;
/*     */   private final DamageSource inFire;
/*     */   private final DamageSource campfire;
/*     */   private final DamageSource lightningBolt;
/*     */   private final DamageSource onFire;
/*     */   private final DamageSource lava;
/*     */   private final DamageSource hotFloor;
/*     */   private final DamageSource inWall;
/*     */   private final DamageSource cramming;
/*     */   private final DamageSource drown;
/*     */   private final DamageSource starve;
/*     */   private final DamageSource cactus;
/*     */   private final DamageSource fall;
/*     */   
/*     */   public DamageSources(DynamicRegistryManager registryManager) {
/*  47 */     this.registry = registryManager.getOrThrow(RegistryKeys.DAMAGE_TYPE);
/*  48 */     this.inFire = create(DamageTypes.IN_FIRE);
/*  49 */     this.campfire = create(DamageTypes.CAMPFIRE);
/*  50 */     this.lightningBolt = create(DamageTypes.LIGHTNING_BOLT);
/*  51 */     this.onFire = create(DamageTypes.ON_FIRE);
/*  52 */     this.lava = create(DamageTypes.LAVA);
/*  53 */     this.hotFloor = create(DamageTypes.HOT_FLOOR);
/*  54 */     this.inWall = create(DamageTypes.IN_WALL);
/*  55 */     this.cramming = create(DamageTypes.CRAMMING);
/*  56 */     this.drown = create(DamageTypes.DROWN);
/*  57 */     this.starve = create(DamageTypes.STARVE);
/*  58 */     this.cactus = create(DamageTypes.CACTUS);
/*  59 */     this.fall = create(DamageTypes.FALL);
/*  60 */     this.enderPearl = create(DamageTypes.ENDER_PEARL);
/*  61 */     this.flyIntoWall = create(DamageTypes.FLY_INTO_WALL);
/*  62 */     this.outOfWorld = create(DamageTypes.OUT_OF_WORLD);
/*  63 */     this.generic = create(DamageTypes.GENERIC);
/*  64 */     this.magic = create(DamageTypes.MAGIC);
/*  65 */     this.wither = create(DamageTypes.WITHER);
/*  66 */     this.dragonBreath = create(DamageTypes.DRAGON_BREATH);
/*  67 */     this.dryOut = create(DamageTypes.DRY_OUT);
/*  68 */     this.sweetBerryBush = create(DamageTypes.SWEET_BERRY_BUSH);
/*  69 */     this.freeze = create(DamageTypes.FREEZE);
/*  70 */     this.stalagmite = create(DamageTypes.STALAGMITE);
/*  71 */     this.outsideBorder = create(DamageTypes.OUTSIDE_BORDER);
/*  72 */     this.genericKill = create(DamageTypes.GENERIC_KILL);
/*     */   }
/*     */   private final DamageSource enderPearl; private final DamageSource flyIntoWall; private final DamageSource outOfWorld; private final DamageSource generic; private final DamageSource magic; private final DamageSource wither; private final DamageSource dragonBreath; private final DamageSource dryOut; private final DamageSource sweetBerryBush; private final DamageSource freeze; private final DamageSource stalagmite; private final DamageSource outsideBorder; private final DamageSource genericKill;
/*     */   public final DamageSource create(RegistryKey<DamageType> key) {
/*  76 */     return new DamageSource((RegistryEntry<DamageType>)this.registry.getOrThrow(key));
/*     */   }
/*     */   
/*     */   public final DamageSource create(RegistryKey<DamageType> key, @Nullable Entity attacker) {
/*  80 */     return new DamageSource((RegistryEntry<DamageType>)this.registry.getOrThrow(key), attacker);
/*     */   }
/*     */   
/*     */   public final DamageSource create(RegistryKey<DamageType> key, @Nullable Entity source, @Nullable Entity attacker) {
/*  84 */     return new DamageSource((RegistryEntry<DamageType>)this.registry.getOrThrow(key), source, attacker);
/*     */   }
/*     */   
/*     */   public DamageSource inFire() {
/*  88 */     return this.inFire;
/*     */   }
/*     */   
/*     */   public DamageSource campfire() {
/*  92 */     return this.campfire;
/*     */   }
/*     */   
/*     */   public DamageSource lightningBolt() {
/*  96 */     return this.lightningBolt;
/*     */   }
/*     */   
/*     */   public DamageSource onFire() {
/* 100 */     return this.onFire;
/*     */   }
/*     */   
/*     */   public DamageSource lava() {
/* 104 */     return this.lava;
/*     */   }
/*     */   
/*     */   public DamageSource hotFloor() {
/* 108 */     return this.hotFloor;
/*     */   }
/*     */   
/*     */   public DamageSource inWall() {
/* 112 */     return this.inWall;
/*     */   }
/*     */   
/*     */   public DamageSource cramming() {
/* 116 */     return this.cramming;
/*     */   }
/*     */   
/*     */   public DamageSource drown() {
/* 120 */     return this.drown;
/*     */   }
/*     */   
/*     */   public DamageSource starve() {
/* 124 */     return this.starve;
/*     */   }
/*     */   
/*     */   public DamageSource cactus() {
/* 128 */     return this.cactus;
/*     */   }
/*     */   
/*     */   public DamageSource fall() {
/* 132 */     return this.fall;
/*     */   }
/*     */   
/*     */   public DamageSource enderPearl() {
/* 136 */     return this.enderPearl;
/*     */   }
/*     */   
/*     */   public DamageSource flyIntoWall() {
/* 140 */     return this.flyIntoWall;
/*     */   }
/*     */   
/*     */   public DamageSource outOfWorld() {
/* 144 */     return this.outOfWorld;
/*     */   }
/*     */   
/*     */   public DamageSource generic() {
/* 148 */     return this.generic;
/*     */   }
/*     */   
/*     */   public DamageSource magic() {
/* 152 */     return this.magic;
/*     */   }
/*     */   
/*     */   public DamageSource wither() {
/* 156 */     return this.wither;
/*     */   }
/*     */   
/*     */   public DamageSource dragonBreath() {
/* 160 */     return this.dragonBreath;
/*     */   }
/*     */   
/*     */   public DamageSource dryOut() {
/* 164 */     return this.dryOut;
/*     */   }
/*     */   
/*     */   public DamageSource sweetBerryBush() {
/* 168 */     return this.sweetBerryBush;
/*     */   }
/*     */   
/*     */   public DamageSource freeze() {
/* 172 */     return this.freeze;
/*     */   }
/*     */   
/*     */   public DamageSource stalagmite() {
/* 176 */     return this.stalagmite;
/*     */   }
/*     */   
/*     */   public DamageSource fallingBlock(Entity attacker) {
/* 180 */     return create(DamageTypes.FALLING_BLOCK, attacker);
/*     */   }
/*     */   
/*     */   public DamageSource fallingAnvil(Entity attacker) {
/* 184 */     return create(DamageTypes.FALLING_ANVIL, attacker);
/*     */   }
/*     */   
/*     */   public DamageSource fallingStalactite(Entity attacker) {
/* 188 */     return create(DamageTypes.FALLING_STALACTITE, attacker);
/*     */   }
/*     */   
/*     */   public DamageSource sting(LivingEntity attacker) {
/* 192 */     return create(DamageTypes.STING, (Entity)attacker);
/*     */   }
/*     */   
/*     */   public DamageSource mobAttack(LivingEntity attacker) {
/* 196 */     return create(DamageTypes.MOB_ATTACK, (Entity)attacker);
/*     */   }
/*     */   
/*     */   public DamageSource mobAttackNoAggro(LivingEntity attacker) {
/* 200 */     return create(DamageTypes.MOB_ATTACK_NO_AGGRO, (Entity)attacker);
/*     */   }
/*     */   
/*     */   public DamageSource playerAttack(PlayerEntity attacker) {
/* 204 */     return create(DamageTypes.PLAYER_ATTACK, (Entity)attacker);
/*     */   }
/*     */   
/*     */   public DamageSource arrow(PersistentProjectileEntity source, @Nullable Entity attacker) {
/* 208 */     return create(DamageTypes.ARROW, (Entity)source, attacker);
/*     */   }
/*     */   
/*     */   public DamageSource trident(Entity source, @Nullable Entity attacker) {
/* 212 */     return create(DamageTypes.TRIDENT, source, attacker);
/*     */   }
/*     */   
/*     */   public DamageSource mobProjectile(Entity source, @Nullable LivingEntity attacker) {
/* 216 */     return create(DamageTypes.MOB_PROJECTILE, source, (Entity)attacker);
/*     */   }
/*     */   
/*     */   public DamageSource spit(Entity source, @Nullable LivingEntity attacker) {
/* 220 */     return create(DamageTypes.SPIT, source, (Entity)attacker);
/*     */   }
/*     */   
/*     */   public DamageSource windCharge(Entity source, @Nullable LivingEntity attacker) {
/* 224 */     return create(DamageTypes.WIND_CHARGE, source, (Entity)attacker);
/*     */   }
/*     */   
/*     */   public DamageSource fireworks(FireworkRocketEntity source, @Nullable Entity attacker) {
/* 228 */     return create(DamageTypes.FIREWORKS, (Entity)source, attacker);
/*     */   }
/*     */   
/*     */   public DamageSource fireball(AbstractFireballEntity source, @Nullable Entity attacker) {
/* 232 */     return (attacker == null) ? create(DamageTypes.UNATTRIBUTED_FIREBALL, (Entity)source) : create(DamageTypes.FIREBALL, (Entity)source, attacker);
/*     */   }
/*     */   
/*     */   public DamageSource witherSkull(WitherSkullEntity source, Entity attacker) {
/* 236 */     return create(DamageTypes.WITHER_SKULL, (Entity)source, attacker);
/*     */   }
/*     */   
/*     */   public DamageSource thrown(Entity source, @Nullable Entity attacker) {
/* 240 */     return create(DamageTypes.THROWN, source, attacker);
/*     */   }
/*     */   
/*     */   public DamageSource indirectMagic(Entity source, @Nullable Entity attacker) {
/* 244 */     return create(DamageTypes.INDIRECT_MAGIC, source, attacker);
/*     */   }
/*     */   
/*     */   public DamageSource thorns(Entity attacker) {
/* 248 */     return create(DamageTypes.THORNS, attacker);
/*     */   }
/*     */   
/*     */   public DamageSource explosion(@Nullable Explosion explosion) {
/* 252 */     return (explosion != null) ? explosion(explosion.getEntity(), (Entity)explosion.getCausingEntity()) : explosion(null, null);
/*     */   }
/*     */   
/*     */   public DamageSource explosion(@Nullable Entity source, @Nullable Entity attacker) {
/* 256 */     return create((attacker != null && source != null) ? DamageTypes.PLAYER_EXPLOSION : DamageTypes.EXPLOSION, source, attacker);
/*     */   }
/*     */   
/*     */   public DamageSource sonicBoom(Entity attacker) {
/* 260 */     return create(DamageTypes.SONIC_BOOM, attacker);
/*     */   }
/*     */   
/*     */   public DamageSource badRespawnPoint(Vec3d position) {
/* 264 */     return new DamageSource((RegistryEntry<DamageType>)this.registry.getOrThrow(DamageTypes.BAD_RESPAWN_POINT), position);
/*     */   }
/*     */   
/*     */   public DamageSource outsideBorder() {
/* 268 */     return this.outsideBorder;
/*     */   }
/*     */   
/*     */   public DamageSource genericKill() {
/* 272 */     return this.genericKill;
/*     */   }
/*     */   
/*     */   public DamageSource maceSmash(Entity attacker) {
/* 276 */     return create(DamageTypes.MACE_SMASH, attacker);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\damage\DamageSources.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */