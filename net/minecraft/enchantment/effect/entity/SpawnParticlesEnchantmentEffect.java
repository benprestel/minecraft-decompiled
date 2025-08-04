/*     */ package net.minecraft.enchantment.effect.entity;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.datafixers.util.Function6;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.floatprovider.ConstantFloatProvider;
/*     */ import net.minecraft.util.math.floatprovider.FloatProvider;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ 
/*     */ public final class SpawnParticlesEnchantmentEffect extends Record implements EnchantmentEntityEffect {
/*     */   private final ParticleEffect particle;
/*     */   private final PositionSource horizontalPosition;
/*     */   private final PositionSource verticalPosition;
/*     */   private final VelocitySource horizontalVelocity;
/*     */   private final VelocitySource verticalVelocity;
/*     */   private final FloatProvider speed;
/*     */   public static final MapCodec<SpawnParticlesEnchantmentEffect> CODEC;
/*     */   
/*     */   static {
/*  29 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)ParticleTypes.TYPE_CODEC.fieldOf("particle").forGetter(SpawnParticlesEnchantmentEffect::particle), (App)PositionSource.CODEC.fieldOf("horizontal_position").forGetter(SpawnParticlesEnchantmentEffect::horizontalPosition), (App)PositionSource.CODEC.fieldOf("vertical_position").forGetter(SpawnParticlesEnchantmentEffect::verticalPosition), (App)VelocitySource.CODEC.fieldOf("horizontal_velocity").forGetter(SpawnParticlesEnchantmentEffect::horizontalVelocity), (App)VelocitySource.CODEC.fieldOf("vertical_velocity").forGetter(SpawnParticlesEnchantmentEffect::verticalVelocity), (App)FloatProvider.VALUE_CODEC.optionalFieldOf("speed", ConstantFloatProvider.ZERO).forGetter(SpawnParticlesEnchantmentEffect::speed)).apply((Applicative)instance, SpawnParticlesEnchantmentEffect::new));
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
/*     */   public static PositionSource entityPosition(float offset) {
/*  41 */     return new PositionSource(PositionSourceType.ENTITY_POSITION, offset, 1.0F);
/*     */   }
/*     */   
/*     */   public static PositionSource withinBoundingBox() {
/*  45 */     return new PositionSource(PositionSourceType.BOUNDING_BOX, 0.0F, 1.0F);
/*     */   }
/*     */   
/*     */   public static VelocitySource scaledVelocity(float movementScale) {
/*  49 */     return new VelocitySource(movementScale, (FloatProvider)ConstantFloatProvider.ZERO);
/*     */   }
/*     */   
/*     */   public static VelocitySource fixedVelocity(FloatProvider base) {
/*  53 */     return new VelocitySource(0.0F, base);
/*     */   }
/*     */ 
/*     */   
/*     */   public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
/*  58 */     Random random = user.getRandom();
/*  59 */     Vec3d vec3d = user.getMovement();
/*  60 */     float f = user.getWidth();
/*  61 */     float g = user.getHeight();
/*  62 */     world.spawnParticles(this.particle, this.horizontalPosition
/*     */         
/*  64 */         .getPosition(pos.getX(), pos.getX(), f, random), this.verticalPosition
/*  65 */         .getPosition(pos.getY(), pos.getY() + (g / 2.0F), g, random), this.horizontalPosition
/*  66 */         .getPosition(pos.getZ(), pos.getZ(), f, random), 0, this.horizontalVelocity
/*     */         
/*  68 */         .getVelocity(vec3d.getX(), random), this.verticalVelocity
/*  69 */         .getVelocity(vec3d.getY(), random), this.horizontalVelocity
/*  70 */         .getVelocity(vec3d.getZ(), random), this.speed
/*  71 */         .get(random));
/*     */   }
/*     */ 
/*     */   
/*     */   public static final class PositionSource
/*     */     extends Record
/*     */   {
/*     */     private final SpawnParticlesEnchantmentEffect.PositionSourceType type;
/*     */     
/*     */     private final float offset;
/*     */     
/*     */     private final float scale;
/*     */     
/*     */     public static final MapCodec<PositionSource> CODEC;
/*     */     
/*     */     static {
/*  87 */       CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)SpawnParticlesEnchantmentEffect.PositionSourceType.CODEC.fieldOf("type").forGetter(PositionSource::type), (App)Codec.FLOAT.optionalFieldOf("offset", Float.valueOf(0.0F)).forGetter(PositionSource::offset), (App)Codecs.POSITIVE_FLOAT.optionalFieldOf("scale", Float.valueOf(1.0F)).forGetter(PositionSource::scale)).apply((Applicative)instance, PositionSource::new)).validate(source -> 
/*     */ 
/*     */           
/*  90 */           (source.type() == SpawnParticlesEnchantmentEffect.PositionSourceType.ENTITY_POSITION && source.scale() != 1.0F) ? DataResult.error(()) : DataResult.success(source));
/*     */     } public PositionSource(SpawnParticlesEnchantmentEffect.PositionSourceType positionSourceType, float f, float g) { this.type = positionSourceType;
/*     */       this.offset = f;
/*     */       this.scale = g; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect$PositionSource;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect$PositionSource; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect$PositionSource;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect$PositionSource; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect$PositionSource;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect$PositionSource;
/*     */       //   0	8	1	object	Ljava/lang/Object; }
/*  96 */     public double getPosition(double entityPosition, double boundingBoxCenter, float boundingBoxSize, Random random) { return this.type.getCoordinate(entityPosition, boundingBoxCenter, boundingBoxSize * this.scale, random) + this.offset; } public SpawnParticlesEnchantmentEffect.PositionSourceType type() { return this.type; } public float offset() { return this.offset; } public float scale() {
/*     */       return this.scale;
/*     */     } }
/*     */   public enum PositionSourceType implements StringIdentifiable { ENTITY_POSITION, BOUNDING_BOX; public static final Codec<PositionSourceType> CODEC; private final String id; private final CoordinateSource coordinateSource;
/*     */     static {
/* 101 */       ENTITY_POSITION = new PositionSourceType("ENTITY_POSITION", 0, "entity_position", (entityPosition, boundingBoxCenter, boundingBoxSize, random) -> entityPosition);
/*     */       
/* 103 */       BOUNDING_BOX = new PositionSourceType("BOUNDING_BOX", 1, "in_bounding_box", (entityPosition, boundingBoxCenter, boundingBoxSize, random) -> boundingBoxCenter + (random.nextDouble() - 0.5D) * boundingBoxSize); } static { CODEC = (Codec<PositionSourceType>)StringIdentifiable.createCodec(PositionSourceType::values); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     PositionSourceType(String id, CoordinateSource coordinateSource) {
/* 113 */       this.id = id;
/* 114 */       this.coordinateSource = coordinateSource;
/*     */     }
/*     */     
/*     */     public double getCoordinate(double entityPosition, double boundingBoxCenter, float boundingBoxSize, Random random) {
/* 118 */       return this.coordinateSource.getCoordinate(entityPosition, boundingBoxCenter, boundingBoxSize, random);
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 123 */       return this.id; }
/*     */     @FunctionalInterface
/*     */     private static interface CoordinateSource {
/*     */       double getCoordinate(double param2Double1, double param2Double2, float param2Float, Random param2Random); } }
/*     */   
/*     */   public SpawnParticlesEnchantmentEffect(ParticleEffect particleEffect, PositionSource positionSource, PositionSource positionSource2, VelocitySource velocitySource, VelocitySource velocitySource2, FloatProvider floatProvider) { this.particle = particleEffect;
/*     */     this.horizontalPosition = positionSource;
/*     */     this.verticalPosition = positionSource2;
/*     */     this.horizontalVelocity = velocitySource;
/*     */     this.verticalVelocity = velocitySource2;
/*     */     this.speed = floatProvider; }
/*     */   public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect; }
/*     */   public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect; }
/*     */   public final boolean equals(Object object) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect;
/*     */     //   0	8	1	object	Ljava/lang/Object; } public ParticleEffect particle() { return this.particle; } public PositionSource horizontalPosition() {
/*     */     return this.horizontalPosition;
/*     */   } public PositionSource verticalPosition() {
/*     */     return this.verticalPosition;
/*     */   } public VelocitySource horizontalVelocity() {
/*     */     return this.horizontalVelocity;
/* 142 */   } public MapCodec<SpawnParticlesEnchantmentEffect> getCodec() { return CODEC; } public VelocitySource verticalVelocity() { return this.verticalVelocity; } public FloatProvider speed() { return this.speed; } public static final class VelocitySource extends Record { public double getVelocity(double entityVelocity, Random random) { return entityVelocity * this.movementScale + this.base.get(random); }
/*     */ 
/*     */     
/*     */     private final float movementScale;
/*     */     private final FloatProvider base;
/*     */     public static final MapCodec<VelocitySource> CODEC;
/*     */     
/*     */     static {
/*     */       CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.FLOAT.optionalFieldOf("movement_scale", Float.valueOf(0.0F)).forGetter(VelocitySource::movementScale), (App)FloatProvider.VALUE_CODEC.optionalFieldOf("base", ConstantFloatProvider.ZERO).forGetter(VelocitySource::base)).apply((Applicative)instance, VelocitySource::new));
/*     */     }
/*     */     
/*     */     public FloatProvider base() {
/*     */       return this.base;
/*     */     }
/*     */     
/*     */     public float movementScale() {
/*     */       return this.movementScale;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect$VelocitySource;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect$VelocitySource;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect$VelocitySource;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect$VelocitySource;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect$VelocitySource;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect$VelocitySource;
/*     */     }
/*     */     
/*     */     public VelocitySource(float f, FloatProvider floatProvider) {
/*     */       this.movementScale = f;
/*     */       this.base = floatProvider;
/*     */     } }
/*     */ 
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface CoordinateSource {
/*     */     double getCoordinate(double param1Double1, double param1Double2, float param1Float, Random param1Random);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\entity\SpawnParticlesEnchantmentEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */