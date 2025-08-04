/*     */ package net.minecraft.entity.mob;
/*     */ import java.util.EnumSet;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.particle.TintedParticleEffect;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class SpellcastingIllagerEntity extends IllagerEntity {
/*     */   private static final TrackedData<Byte> SPELL = DataTracker.registerData(SpellcastingIllagerEntity.class, TrackedDataHandlerRegistry.BYTE);
/*     */   private static final int DEFAULT_SPELL_TICKS = 0;
/*     */   
/*     */   protected SpellcastingIllagerEntity(EntityType<? extends SpellcastingIllagerEntity> entityType, World world) {
/*  29 */     super((EntityType)entityType, world); this.spellTicks = 0; this.spell = Spell.NONE;
/*     */   }
/*     */   protected int spellTicks; private Spell spell;
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  34 */     super.initDataTracker(builder);
/*  35 */     builder.add(SPELL, Byte.valueOf((byte)0));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  40 */     super.readCustomData(view);
/*  41 */     this.spellTicks = view.getInt("SpellTicks", 0);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  46 */     super.writeCustomData(view);
/*  47 */     view.putInt("SpellTicks", this.spellTicks);
/*     */   }
/*     */ 
/*     */   
/*     */   public IllagerEntity.State getState() {
/*  52 */     if (isSpellcasting()) {
/*  53 */       return IllagerEntity.State.SPELLCASTING;
/*     */     }
/*  55 */     return isCelebrating() ? IllagerEntity.State.CELEBRATING : IllagerEntity.State.CROSSED;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isSpellcasting() {
/*  60 */     return (getWorld()).isClient ? ((((Byte)this.dataTracker.get(SPELL)).byteValue() > 0)) : ((this.spellTicks > 0));
/*     */   }
/*     */   
/*     */   public void setSpell(Spell spell) {
/*  64 */     this.spell = spell;
/*  65 */     this.dataTracker.set(SPELL, Byte.valueOf((byte)spell.id));
/*     */   }
/*     */   
/*     */   protected Spell getSpell() {
/*  69 */     return !(getWorld()).isClient ? this.spell : Spell.byId(((Byte)this.dataTracker.get(SPELL)).byteValue());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/*  74 */     super.mobTick(world);
/*  75 */     if (this.spellTicks > 0) {
/*  76 */       this.spellTicks--;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  82 */     super.tick();
/*  83 */     if ((getWorld()).isClient && isSpellcasting()) {
/*  84 */       Spell spell = getSpell();
/*  85 */       float f = (float)spell.particleVelocity[0];
/*  86 */       float g = (float)spell.particleVelocity[1];
/*  87 */       float h = (float)spell.particleVelocity[2];
/*  88 */       float i = this.bodyYaw * 0.017453292F + MathHelper.cos(this.age * 0.6662F) * 0.25F;
/*  89 */       float j = MathHelper.cos(i);
/*  90 */       float k = MathHelper.sin(i);
/*  91 */       double d = 0.6D * getScale();
/*  92 */       double e = 1.8D * getScale();
/*  93 */       getWorld().addParticleClient((ParticleEffect)TintedParticleEffect.create(ParticleTypes.ENTITY_EFFECT, f, g, h), getX() + j * d, getY() + e, getZ() + k * d, 0.0D, 0.0D, 0.0D);
/*     */ 
/*     */ 
/*     */       
/*  97 */       getWorld().addParticleClient((ParticleEffect)TintedParticleEffect.create(ParticleTypes.ENTITY_EFFECT, f, g, h), getX() - j * d, getY() + e, getZ() - k * d, 0.0D, 0.0D, 0.0D);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getSpellTicks() {
/* 105 */     return this.spellTicks;
/*     */   }
/*     */   
/*     */   protected abstract SoundEvent getCastSpellSound();
/*     */   
/*     */   protected abstract class CastSpellGoal extends Goal { protected int spellCooldown;
/*     */     protected int startTime;
/*     */     
/*     */     protected CastSpellGoal(SpellcastingIllagerEntity spellcastingIllagerEntity) {}
/*     */     
/*     */     public boolean canStart() {
/* 116 */       LivingEntity livingEntity = this.field_7386.getTarget();
/* 117 */       if (livingEntity == null || !livingEntity.isAlive()) {
/* 118 */         return false;
/*     */       }
/* 120 */       return this.field_7386.isSpellcasting() ? false : (!(this.field_7386.age < this.startTime));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 126 */       LivingEntity livingEntity = this.field_7386.getTarget();
/* 127 */       return (livingEntity != null && livingEntity.isAlive() && this.spellCooldown > 0);
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 132 */       this.spellCooldown = getTickCount(getInitialCooldown());
/* 133 */       this.field_7386.spellTicks = getSpellTicks();
/* 134 */       this.startTime = this.field_7386.age + startTimeDelay();
/* 135 */       SoundEvent soundEvent = getSoundPrepare();
/* 136 */       if (soundEvent != null) {
/* 137 */         this.field_7386.playSound(soundEvent, 1.0F, 1.0F);
/*     */       }
/*     */       
/* 140 */       this.field_7386.setSpell(getSpell());
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 145 */       this.spellCooldown--;
/* 146 */       if (this.spellCooldown == 0) {
/* 147 */         castSpell();
/* 148 */         this.field_7386.playSound(this.field_7386.getCastSpellSound(), 1.0F, 1.0F);
/*     */       } 
/*     */     }
/*     */     
/*     */     protected abstract void castSpell();
/*     */     
/*     */     protected int getInitialCooldown() {
/* 155 */       return 20;
/*     */     }
/*     */     
/*     */     protected abstract int getSpellTicks();
/*     */     
/*     */     protected abstract int startTimeDelay();
/*     */     
/*     */     @Nullable
/*     */     protected abstract SoundEvent getSoundPrepare();
/*     */     
/*     */     protected abstract SpellcastingIllagerEntity.Spell getSpell(); }
/*     */ 
/*     */   
/*     */   protected class LookAtTargetGoal extends Goal {
/*     */     public LookAtTargetGoal(SpellcastingIllagerEntity spellcastingIllagerEntity) {
/* 170 */       setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 175 */       return (this.field_7383.getSpellTicks() > 0);
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 180 */       super.start();
/* 181 */       SpellcastingIllagerEntity.method_7141(this.field_7383).stop();
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 186 */       super.stop();
/* 187 */       this.field_7383.setSpell(SpellcastingIllagerEntity.Spell.NONE);
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 192 */       if (this.field_7383.getTarget() != null) {
/* 193 */         this.field_7383.getLookControl().lookAt((Entity)this.field_7383.getTarget(), this.field_7383.getMaxHeadRotation(), this.field_7383.getMaxLookPitchChange());
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected enum Spell
/*     */   {
/*     */     private static final IntFunction<Spell> BY_ID;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 210 */     NONE(0, 0.0D, 0.0D, 0.0D), SUMMON_VEX(1, 0.7D, 0.7D, 0.8D), FANGS(2, 0.4D, 0.3D, 0.35D), WOLOLO(3, 0.7D, 0.5D, 0.2D), DISAPPEAR(4, 0.3D, 0.3D, 0.8D), BLINDNESS(5, 0.1D, 0.1D, 0.2D); static { BY_ID = ValueLists.createIndexToValueFunction(spell -> spell.id, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO); }
/*     */     
/*     */     final int id;
/*     */     final double[] particleVelocity;
/*     */     
/*     */     Spell(int id, double particleVelocityX, double particleVelocityY, double particleVelocityZ) {
/* 216 */       this.id = id;
/* 217 */       this.particleVelocity = new double[] { particleVelocityX, particleVelocityY, particleVelocityZ };
/*     */     }
/*     */     
/*     */     public static Spell byId(int id) {
/* 221 */       return BY_ID.apply(id);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\SpellcastingIllagerEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */