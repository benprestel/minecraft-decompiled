/*     */ package net.minecraft.entity.effect;
/*     */ 
/*     */ import com.google.common.collect.ComparisonChain;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function6;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import it.unimi.dsi.fastutil.ints.Int2IntFunction;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class StatusEffectInstance
/*     */   implements Comparable<StatusEffectInstance> {
/*  31 */   private static final Logger LOGGER = LogUtils.getLogger(); public static final int INFINITE = -1; public static final int MIN_AMPLIFIER = 0; public static final int MAX_AMPLIFIER = 255; public static final Codec<StatusEffectInstance> CODEC; public static final PacketCodec<RegistryByteBuf, StatusEffectInstance> PACKET_CODEC = PacketCodec.tuple(StatusEffect.ENTRY_PACKET_CODEC, StatusEffectInstance::getEffectType, Parameters.PACKET_CODEC, StatusEffectInstance::asParameters, StatusEffectInstance::new); private final RegistryEntry<StatusEffect> type; private int duration; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)StatusEffect.ENTRY_CODEC.fieldOf("id").forGetter(StatusEffectInstance::getEffectType), (App)Parameters.CODEC.forGetter(StatusEffectInstance::asParameters)).apply((Applicative)instance, StatusEffectInstance::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int amplifier;
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean ambient;
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean showParticles;
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean showIcon;
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private StatusEffectInstance hiddenEffect;
/*     */ 
/*     */   
/*     */   private final Fading fading;
/*     */ 
/*     */ 
/*     */   
/*     */   public StatusEffectInstance(RegistryEntry<StatusEffect> effect) {
/*  62 */     this(effect, 0, 0);
/*     */   }
/*     */   
/*     */   public StatusEffectInstance(RegistryEntry<StatusEffect> effect, int duration) {
/*  66 */     this(effect, duration, 0);
/*     */   }
/*     */   
/*     */   public StatusEffectInstance(RegistryEntry<StatusEffect> effect, int duration, int amplifier) {
/*  70 */     this(effect, duration, amplifier, false, true);
/*     */   }
/*     */   
/*     */   public StatusEffectInstance(RegistryEntry<StatusEffect> effect, int duration, int amplifier, boolean ambient, boolean visible) {
/*  74 */     this(effect, duration, amplifier, ambient, visible, visible);
/*     */   }
/*     */   
/*     */   public StatusEffectInstance(RegistryEntry<StatusEffect> effect, int duration, int amplifier, boolean ambient, boolean showParticles, boolean showIcon) {
/*  78 */     this(effect, duration, amplifier, ambient, showParticles, showIcon, null);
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
/*     */   public StatusEffectInstance(RegistryEntry<StatusEffect> effect, int duration, int amplifier, boolean ambient, boolean showParticles, boolean showIcon, @Nullable StatusEffectInstance hiddenEffect) {
/*  90 */     this.fading = new Fading(); this.type = effect;
/*  91 */     this.duration = duration;
/*  92 */     this.amplifier = MathHelper.clamp(amplifier, 0, 255);
/*  93 */     this.ambient = ambient;
/*  94 */     this.showParticles = showParticles;
/*  95 */     this.showIcon = showIcon;
/*  96 */     this.hiddenEffect = hiddenEffect;
/*     */   }
/*     */   
/*     */   public StatusEffectInstance(StatusEffectInstance instance) {
/* 100 */     this.fading = new Fading(); this.type = instance.type;
/* 101 */     copyFrom(instance);
/*     */   }
/*     */   
/*     */   private StatusEffectInstance(RegistryEntry<StatusEffect> effect, Parameters parameters) {
/* 105 */     this(effect, parameters
/*     */         
/* 107 */         .duration(), parameters
/* 108 */         .amplifier(), parameters
/* 109 */         .ambient(), parameters
/* 110 */         .showParticles(), parameters
/* 111 */         .showIcon(), parameters
/* 112 */         .hiddenEffect().<StatusEffectInstance>map(parametersx -> new StatusEffectInstance(registryEntry, parametersx)).orElse(null));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private Parameters asParameters() {
/* 118 */     return new Parameters(getAmplifier(), getDuration(), isAmbient(), shouldShowParticles(), shouldShowIcon(), Optional.<StatusEffectInstance>ofNullable(this.hiddenEffect).map(StatusEffectInstance::asParameters));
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
/*     */   public float getFadeFactor(LivingEntity entity, float tickProgress) {
/* 135 */     return this.fading.calculate(entity, tickProgress);
/*     */   }
/*     */   
/*     */   public ParticleEffect createParticle() {
/* 139 */     return ((StatusEffect)this.type.value()).createParticle(this);
/*     */   }
/*     */   
/*     */   void copyFrom(StatusEffectInstance that) {
/* 143 */     this.duration = that.duration;
/* 144 */     this.amplifier = that.amplifier;
/* 145 */     this.ambient = that.ambient;
/* 146 */     this.showParticles = that.showParticles;
/* 147 */     this.showIcon = that.showIcon;
/*     */   }
/*     */   
/*     */   public boolean upgrade(StatusEffectInstance that) {
/* 151 */     if (!this.type.equals(that.type)) {
/* 152 */       LOGGER.warn("This method should only be called for matching effects!");
/*     */     }
/*     */     
/* 155 */     boolean bl = false;
/* 156 */     if (that.amplifier > this.amplifier) {
/* 157 */       if (that.lastsShorterThan(this)) {
/* 158 */         StatusEffectInstance statusEffectInstance = this.hiddenEffect;
/* 159 */         this.hiddenEffect = new StatusEffectInstance(this);
/* 160 */         this.hiddenEffect.hiddenEffect = statusEffectInstance;
/*     */       } 
/*     */       
/* 163 */       this.amplifier = that.amplifier;
/* 164 */       this.duration = that.duration;
/* 165 */       bl = true;
/* 166 */     } else if (lastsShorterThan(that)) {
/* 167 */       if (that.amplifier == this.amplifier) {
/* 168 */         this.duration = that.duration;
/* 169 */         bl = true;
/* 170 */       } else if (this.hiddenEffect == null) {
/* 171 */         this.hiddenEffect = new StatusEffectInstance(that);
/*     */       } else {
/* 173 */         this.hiddenEffect.upgrade(that);
/*     */       } 
/*     */     } 
/*     */     
/* 177 */     if ((!that.ambient && this.ambient) || bl) {
/* 178 */       this.ambient = that.ambient;
/* 179 */       bl = true;
/*     */     } 
/*     */     
/* 182 */     if (that.showParticles != this.showParticles) {
/* 183 */       this.showParticles = that.showParticles;
/* 184 */       bl = true;
/*     */     } 
/*     */     
/* 187 */     if (that.showIcon != this.showIcon) {
/* 188 */       this.showIcon = that.showIcon;
/* 189 */       bl = true;
/*     */     } 
/*     */     
/* 192 */     return bl;
/*     */   }
/*     */   
/*     */   private boolean lastsShorterThan(StatusEffectInstance effect) {
/* 196 */     return (!isInfinite() && (this.duration < effect.duration || effect.isInfinite()));
/*     */   }
/*     */   
/*     */   public boolean isInfinite() {
/* 200 */     return (this.duration == -1);
/*     */   }
/*     */   
/*     */   public boolean isDurationBelow(int duration) {
/* 204 */     return (!isInfinite() && this.duration <= duration);
/*     */   }
/*     */   
/*     */   public StatusEffectInstance withScaledDuration(float durationMultiplier) {
/* 208 */     StatusEffectInstance statusEffectInstance = new StatusEffectInstance(this);
/* 209 */     statusEffectInstance.duration = statusEffectInstance.mapDuration(duration -> Math.max(MathHelper.floor(duration * f), 1));
/* 210 */     return statusEffectInstance;
/*     */   }
/*     */   
/*     */   public int mapDuration(Int2IntFunction mapper) {
/* 214 */     return (isInfinite() || this.duration == 0) ? this.duration : mapper.applyAsInt(this.duration);
/*     */   }
/*     */   
/*     */   public RegistryEntry<StatusEffect> getEffectType() {
/* 218 */     return this.type;
/*     */   }
/*     */   
/*     */   public int getDuration() {
/* 222 */     return this.duration;
/*     */   }
/*     */   
/*     */   public int getAmplifier() {
/* 226 */     return this.amplifier;
/*     */   }
/*     */   
/*     */   public boolean isAmbient() {
/* 230 */     return this.ambient;
/*     */   }
/*     */   
/*     */   public boolean shouldShowParticles() {
/* 234 */     return this.showParticles;
/*     */   }
/*     */   
/*     */   public boolean shouldShowIcon() {
/* 238 */     return this.showIcon;
/*     */   }
/*     */   
/*     */   public boolean update(ServerWorld world, LivingEntity entity, Runnable hiddenEffectCallback) {
/* 242 */     if (!isActive()) {
/* 243 */       return false;
/*     */     }
/* 245 */     int i = isInfinite() ? entity.age : this.duration;
/* 246 */     if (((StatusEffect)this.type.value()).canApplyUpdateEffect(i, this.amplifier) && !((StatusEffect)this.type.value()).applyUpdateEffect(world, entity, this.amplifier)) {
/* 247 */       return false;
/*     */     }
/* 249 */     updateDuration();
/* 250 */     if (tickHiddenEffect()) {
/* 251 */       hiddenEffectCallback.run();
/*     */     }
/*     */     
/* 254 */     return isActive();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void tickClient() {
/* 260 */     if (isActive()) {
/* 261 */       updateDuration();
/* 262 */       tickHiddenEffect();
/*     */     } 
/*     */     
/* 265 */     this.fading.update(this);
/*     */   }
/*     */   
/*     */   private boolean isActive() {
/* 269 */     return (isInfinite() || this.duration > 0);
/*     */   }
/*     */   
/*     */   private void updateDuration() {
/* 273 */     if (this.hiddenEffect != null) {
/* 274 */       this.hiddenEffect.updateDuration();
/*     */     }
/*     */     
/* 277 */     this.duration = mapDuration(duration -> duration - 1);
/*     */   }
/*     */   
/*     */   private boolean tickHiddenEffect() {
/* 281 */     if (this.duration == 0 && this.hiddenEffect != null) {
/* 282 */       copyFrom(this.hiddenEffect);
/* 283 */       this.hiddenEffect = this.hiddenEffect.hiddenEffect;
/* 284 */       return true;
/*     */     } 
/* 286 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onApplied(LivingEntity entity) {
/* 291 */     ((StatusEffect)this.type.value()).onApplied(entity, this.amplifier);
/*     */   }
/*     */   
/*     */   public void onEntityRemoval(ServerWorld world, LivingEntity entity, Entity.RemovalReason reason) {
/* 295 */     ((StatusEffect)this.type.value()).onEntityRemoval(world, entity, this.amplifier, reason);
/*     */   }
/*     */   
/*     */   public void onEntityDamage(ServerWorld world, LivingEntity entity, DamageSource source, float amount) {
/* 299 */     ((StatusEffect)this.type.value()).onEntityDamage(world, entity, this.amplifier, source, amount);
/*     */   }
/*     */   
/*     */   public String getTranslationKey() {
/* 303 */     return ((StatusEffect)this.type.value()).getTranslationKey();
/*     */   }
/*     */   
/*     */   public String toString() {
/*     */     String string;
/* 308 */     if (this.amplifier > 0) {
/* 309 */       string = getTranslationKey() + " x " + getTranslationKey() + ", Duration: " + this.amplifier + 1;
/*     */     } else {
/* 311 */       string = getTranslationKey() + ", Duration: " + getTranslationKey();
/*     */     } 
/*     */     
/* 314 */     if (!this.showParticles) {
/* 315 */       string = string + ", Particles: false";
/*     */     }
/*     */     
/* 318 */     if (!this.showIcon) {
/* 319 */       string = string + ", Show Icon: false";
/*     */     }
/*     */     
/* 322 */     return string;
/*     */   }
/*     */   
/*     */   private String getDurationString() {
/* 326 */     return isInfinite() ? "infinite" : Integer.toString(this.duration);
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 330 */     if (this == o) {
/* 331 */       return true;
/*     */     }
/* 333 */     if (o instanceof StatusEffectInstance) { StatusEffectInstance statusEffectInstance = (StatusEffectInstance)o;
/*     */       
/* 335 */       return (this.duration == statusEffectInstance.duration && this.amplifier == statusEffectInstance.amplifier && this.ambient == statusEffectInstance.ambient && this.showParticles == statusEffectInstance.showParticles && this.showIcon == statusEffectInstance.showIcon && this.type.equals(statusEffectInstance.type)); }
/*     */     
/*     */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 345 */     i = this.type.hashCode();
/* 346 */     i = 31 * i + this.duration;
/* 347 */     i = 31 * i + this.amplifier;
/* 348 */     i = 31 * i + (this.ambient ? 1 : 0);
/* 349 */     i = 31 * i + (this.showParticles ? 1 : 0);
/* 350 */     return 31 * i + (this.showIcon ? 1 : 0);
/*     */   }
/*     */   
/*     */   public int compareTo(StatusEffectInstance statusEffectInstance) {
/* 354 */     int i = 32147;
/* 355 */     if ((getDuration() > 32147 && statusEffectInstance.getDuration() > 32147) || (isAmbient() && statusEffectInstance.isAmbient()))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 362 */       return ComparisonChain.start()
/* 363 */         .compare(Boolean.valueOf(isAmbient()), Boolean.valueOf(statusEffectInstance.isAmbient()))
/* 364 */         .compare(((StatusEffect)getEffectType().value()).getColor(), ((StatusEffect)statusEffectInstance.getEffectType().value()).getColor())
/* 365 */         .result(); } 
/*     */     return ComparisonChain.start().compareFalseFirst(isAmbient(), statusEffectInstance.isAmbient()).compareFalseFirst(isInfinite(), statusEffectInstance.isInfinite()).compare(getDuration(), statusEffectInstance.getDuration()).compare(((StatusEffect)getEffectType().value()).getColor(), ((StatusEffect)statusEffectInstance.getEffectType().value()).getColor()).result();
/*     */   }
/*     */   public void playApplySound(LivingEntity entity) {
/* 369 */     ((StatusEffect)this.type.value()).playApplySound(entity, this.amplifier);
/*     */   }
/*     */   
/*     */   public boolean equals(RegistryEntry<StatusEffect> effect) {
/* 373 */     return this.type.equals(effect);
/*     */   }
/*     */   
/*     */   public void copyFadingFrom(StatusEffectInstance effect) {
/* 377 */     this.fading.copyFrom(effect.fading);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void skipFading() {
/* 386 */     this.fading.skipFading(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class Fading
/*     */   {
/*     */     private float factor;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private float lastFactor;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void skipFading(StatusEffectInstance effect) {
/* 408 */       this.factor = shouldFadeIn(effect) ? 1.0F : 0.0F;
/* 409 */       this.lastFactor = this.factor;
/*     */     }
/*     */     
/*     */     public void copyFrom(Fading fading) {
/* 413 */       this.factor = fading.factor;
/* 414 */       this.lastFactor = fading.lastFactor;
/*     */     }
/*     */     
/*     */     public void update(StatusEffectInstance effect) {
/* 418 */       this.lastFactor = this.factor;
/* 419 */       boolean bl = shouldFadeIn(effect);
/* 420 */       float f = bl ? 1.0F : 0.0F;
/* 421 */       if (this.factor == f)
/* 422 */         return;  StatusEffect statusEffect = (StatusEffect)effect.getEffectType().value();
/* 423 */       int i = bl ? statusEffect.getFadeInTicks() : statusEffect.getFadeOutTicks();
/* 424 */       if (i == 0) {
/* 425 */         this.factor = f;
/*     */       } else {
/* 427 */         float g = 1.0F / i;
/* 428 */         this.factor += MathHelper.clamp(f - this.factor, -g, g);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     private static boolean shouldFadeIn(StatusEffectInstance effect) {
/* 434 */       return !effect.isDurationBelow(((StatusEffect)effect.getEffectType().value()).getFadeOutThresholdTicks());
/*     */     }
/*     */     
/*     */     public float calculate(LivingEntity entity, float tickProgress) {
/* 438 */       if (entity.isRemoved()) {
/* 439 */         this.lastFactor = this.factor;
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 484 */       return MathHelper.lerp(tickProgress, this.lastFactor, this.factor); } } private static final class Parameters extends Record { private static Parameters create(int amplifier, int duration, boolean ambient, boolean showParticles, Optional<Boolean> showIcon, Optional<Parameters> hiddenEffect) { return new Parameters(amplifier, duration, ambient, showParticles, ((Boolean)showIcon.orElse(Boolean.valueOf(showParticles))).booleanValue(), hiddenEffect); }
/*     */ 
/*     */     
/*     */     private final int amplifier;
/*     */     private final int duration;
/*     */     private final boolean ambient;
/*     */     private final boolean showParticles;
/*     */     private final boolean showIcon;
/*     */     private final Optional<Parameters> hiddenEffect;
/*     */     public static final MapCodec<Parameters> CODEC = MapCodec.recursive("MobEffectInstance.Details", codec -> RecordCodecBuilder.mapCodec(()));
/*     */     public static final PacketCodec<ByteBuf, Parameters> PACKET_CODEC;
/*     */     
/*     */     static {
/*     */       PACKET_CODEC = PacketCodec.recursive(packetCodec -> PacketCodec.tuple(PacketCodecs.VAR_INT, Parameters::amplifier, PacketCodecs.VAR_INT, Parameters::duration, PacketCodecs.BOOLEAN, Parameters::ambient, PacketCodecs.BOOLEAN, Parameters::showParticles, PacketCodecs.BOOLEAN, Parameters::showIcon, packetCodec.collect(PacketCodecs::optional), Parameters::hiddenEffect, Parameters::new));
/*     */     }
/*     */     
/*     */     Parameters(int i, int j, boolean bl, boolean bl2, boolean bl3, Optional<Parameters> optional) {
/*     */       this.amplifier = i;
/*     */       this.duration = j;
/*     */       this.ambient = bl;
/*     */       this.showParticles = bl2;
/*     */       this.showIcon = bl3;
/*     */       this.hiddenEffect = optional;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/effect/StatusEffectInstance$Parameters;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/effect/StatusEffectInstance$Parameters;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/effect/StatusEffectInstance$Parameters;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/effect/StatusEffectInstance$Parameters;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/effect/StatusEffectInstance$Parameters;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/effect/StatusEffectInstance$Parameters;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public int amplifier() {
/*     */       return this.amplifier;
/*     */     }
/*     */     
/*     */     public int duration() {
/*     */       return this.duration;
/*     */     }
/*     */     
/*     */     public boolean ambient() {
/*     */       return this.ambient;
/*     */     }
/*     */     
/*     */     public boolean showParticles() {
/*     */       return this.showParticles;
/*     */     }
/*     */     
/*     */     public boolean showIcon() {
/*     */       return this.showIcon;
/*     */     }
/*     */     
/*     */     public Optional<Parameters> hiddenEffect() {
/*     */       return this.hiddenEffect;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\effect\StatusEffectInstance.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */