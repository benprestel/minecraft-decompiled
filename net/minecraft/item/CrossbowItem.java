/*     */ package net.minecraft.item;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.EnchantmentEffectComponentTypes;
/*     */ import net.minecraft.component.type.ChargedProjectilesComponent;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.FireworkRocketEntity;
/*     */ import net.minecraft.entity.projectile.PersistentProjectileEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.item.consume.UseAction;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Quaternionfc;
/*     */ import org.joml.Vector3f;
/*     */ import org.joml.Vector3fc;
/*     */ 
/*     */ public class CrossbowItem extends RangedWeaponItem {
/*     */   private static final float DEFAULT_PULL_TIME = 1.25F;
/*     */   public static final int RANGE = 8;
/*     */   private boolean charged;
/*     */   private boolean loaded;
/*     */   private static final float CHARGE_PROGRESS = 0.2F;
/*     */   private static final float LOAD_PROGRESS = 0.5F;
/*     */   private static final float DEFAULT_SPEED = 3.15F;
/*     */   private static final float FIREWORK_ROCKET_SPEED = 1.6F;
/*     */   public static final float field_49258 = 1.6F;
/*     */   private static final LoadingSounds DEFAULT_LOADING_SOUNDS = new LoadingSounds(Optional.of(SoundEvents.ITEM_CROSSBOW_LOADING_START), Optional.of(SoundEvents.ITEM_CROSSBOW_LOADING_MIDDLE), Optional.of(SoundEvents.ITEM_CROSSBOW_LOADING_END));
/*     */   
/*     */   public CrossbowItem(Item.Settings settings) {
/*  54 */     super(settings); this.charged = false; this.loaded = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public Predicate<ItemStack> getHeldProjectiles() {
/*  59 */     return CROSSBOW_HELD_PROJECTILES;
/*     */   }
/*     */ 
/*     */   
/*     */   public Predicate<ItemStack> getProjectiles() {
/*  64 */     return BOW_PROJECTILES;
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/*  69 */     ItemStack itemStack = user.getStackInHand(hand);
/*  70 */     ChargedProjectilesComponent chargedProjectilesComponent = (ChargedProjectilesComponent)itemStack.get(DataComponentTypes.CHARGED_PROJECTILES);
/*  71 */     if (chargedProjectilesComponent != null && !chargedProjectilesComponent.isEmpty()) {
/*  72 */       shootAll(world, (LivingEntity)user, hand, itemStack, getSpeed(chargedProjectilesComponent), 1.0F, (LivingEntity)null);
/*  73 */       return (ActionResult)ActionResult.CONSUME;
/*  74 */     }  if (!user.getProjectileType(itemStack).isEmpty()) {
/*  75 */       this.charged = false;
/*  76 */       this.loaded = false;
/*  77 */       user.setCurrentHand(hand);
/*  78 */       return (ActionResult)ActionResult.CONSUME;
/*     */     } 
/*  80 */     return (ActionResult)ActionResult.FAIL;
/*     */   }
/*     */ 
/*     */   
/*     */   private static float getSpeed(ChargedProjectilesComponent stack) {
/*  85 */     return stack.contains(Items.FIREWORK_ROCKET) ? 1.6F : 3.15F;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean onStoppedUsing(ItemStack stack, World world, LivingEntity user, int remainingUseTicks) {
/*  90 */     int i = getMaxUseTime(stack, user) - remainingUseTicks;
/*  91 */     return (getPullProgress(i, stack, user) >= 1.0F && isCharged(stack));
/*     */   }
/*     */   
/*     */   private static boolean loadProjectiles(LivingEntity shooter, ItemStack crossbow) {
/*  95 */     List<ItemStack> list = load(crossbow, shooter.getProjectileType(crossbow), shooter);
/*  96 */     if (!list.isEmpty()) {
/*  97 */       crossbow.set(DataComponentTypes.CHARGED_PROJECTILES, ChargedProjectilesComponent.of(list));
/*  98 */       return true;
/*     */     } 
/* 100 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isCharged(ItemStack stack) {
/* 105 */     ChargedProjectilesComponent chargedProjectilesComponent = (ChargedProjectilesComponent)stack.getOrDefault(DataComponentTypes.CHARGED_PROJECTILES, ChargedProjectilesComponent.DEFAULT);
/* 106 */     return !chargedProjectilesComponent.isEmpty();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void shoot(LivingEntity shooter, ProjectileEntity projectile, int index, float speed, float divergence, float yaw, @Nullable LivingEntity target) {
/*     */     Vector3f vector3f;
/* 112 */     if (target != null) {
/* 113 */       double d = target.getX() - shooter.getX();
/* 114 */       double e = target.getZ() - shooter.getZ();
/* 115 */       double f = Math.sqrt(d * d + e * e);
/* 116 */       double g = target.getBodyY(0.3333333333333333D) - projectile.getY() + f * 0.20000000298023224D;
/* 117 */       vector3f = calcVelocity(shooter, new Vec3d(d, g, e), yaw);
/*     */     } else {
/* 119 */       Vec3d vec3d = shooter.getOppositeRotationVector(1.0F);
/* 120 */       Quaternionf quaternionf = (new Quaternionf()).setAngleAxis((yaw * 0.017453292F), vec3d.x, vec3d.y, vec3d.z);
/* 121 */       Vec3d vec3d2 = shooter.getRotationVec(1.0F);
/* 122 */       vector3f = vec3d2.toVector3f().rotate((Quaternionfc)quaternionf);
/*     */     } 
/*     */     
/* 125 */     projectile.setVelocity(vector3f.x(), vector3f.y(), vector3f.z(), speed, divergence);
/* 126 */     float h = getSoundPitch(shooter.getRandom(), index);
/* 127 */     shooter.getWorld().playSound(null, shooter.getX(), shooter.getY(), shooter.getZ(), SoundEvents.ITEM_CROSSBOW_SHOOT, shooter.getSoundCategory(), 1.0F, h);
/*     */   }
/*     */   
/*     */   private static Vector3f calcVelocity(LivingEntity shooter, Vec3d direction, float yaw) {
/* 131 */     Vector3f vector3f = direction.toVector3f().normalize();
/* 132 */     Vector3f vector3f2 = (new Vector3f((Vector3fc)vector3f)).cross((Vector3fc)new Vector3f(0.0F, 1.0F, 0.0F));
/* 133 */     if (vector3f2.lengthSquared() <= 1.0E-7D) {
/* 134 */       Vec3d vec3d = shooter.getOppositeRotationVector(1.0F);
/* 135 */       vector3f2 = (new Vector3f((Vector3fc)vector3f)).cross((Vector3fc)vec3d.toVector3f());
/*     */     } 
/*     */     
/* 138 */     Vector3f vector3f3 = (new Vector3f((Vector3fc)vector3f)).rotateAxis(1.5707964F, vector3f2.x, vector3f2.y, vector3f2.z);
/* 139 */     return (new Vector3f((Vector3fc)vector3f)).rotateAxis(yaw * 0.017453292F, vector3f3.x, vector3f3.y, vector3f3.z);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ProjectileEntity createArrowEntity(World world, LivingEntity shooter, ItemStack weaponStack, ItemStack projectileStack, boolean critical) {
/* 144 */     if (projectileStack.isOf(Items.FIREWORK_ROCKET)) {
/* 145 */       return (ProjectileEntity)new FireworkRocketEntity(world, projectileStack, (Entity)shooter, shooter.getX(), shooter.getEyeY() - 0.15000000596046448D, shooter.getZ(), true);
/*     */     }
/* 147 */     ProjectileEntity projectileEntity = super.createArrowEntity(world, shooter, weaponStack, projectileStack, critical);
/* 148 */     if (projectileEntity instanceof PersistentProjectileEntity) { PersistentProjectileEntity persistentProjectileEntity = (PersistentProjectileEntity)projectileEntity;
/* 149 */       persistentProjectileEntity.setSound(SoundEvents.ITEM_CROSSBOW_HIT); }
/*     */ 
/*     */     
/* 152 */     return projectileEntity;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getWeaponStackDamage(ItemStack projectile) {
/* 158 */     return projectile.isOf(Items.FIREWORK_ROCKET) ? 3 : 1;
/*     */   }
/*     */   public void shootAll(World world, LivingEntity shooter, Hand hand, ItemStack stack, float speed, float divergence, @Nullable LivingEntity target) {
/*     */     ServerWorld serverWorld;
/* 162 */     if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; } else { return; }
/* 163 */      ChargedProjectilesComponent chargedProjectilesComponent = stack.<ChargedProjectilesComponent>set(DataComponentTypes.CHARGED_PROJECTILES, ChargedProjectilesComponent.DEFAULT);
/* 164 */     if (chargedProjectilesComponent == null || chargedProjectilesComponent.isEmpty())
/* 165 */       return;  shootAll(serverWorld, shooter, hand, stack, chargedProjectilesComponent.getProjectiles(), speed, divergence, shooter instanceof PlayerEntity, target);
/* 166 */     if (shooter instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)shooter;
/* 167 */       Criteria.SHOT_CROSSBOW.trigger(serverPlayerEntity, stack);
/* 168 */       serverPlayerEntity.incrementStat(Stats.USED.getOrCreateStat(stack.getItem())); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static float getSoundPitch(Random random, int index) {
/* 175 */     return (index == 0) ? 1.0F : getSoundPitch(((index & 0x1) == 1), random);
/*     */   }
/*     */   
/*     */   private static float getSoundPitch(boolean flag, Random random) {
/* 179 */     float f = flag ? 0.63F : 0.43F;
/* 180 */     return 1.0F / (random.nextFloat() * 0.5F + 1.8F) + f;
/*     */   }
/*     */ 
/*     */   
/*     */   public void usageTick(World world, LivingEntity user, ItemStack stack, int remainingUseTicks) {
/* 185 */     if (!world.isClient) {
/* 186 */       LoadingSounds loadingSounds = getLoadingSounds(stack);
/* 187 */       float f = (stack.getMaxUseTime(user) - remainingUseTicks) / getPullTime(stack, user);
/* 188 */       if (f < 0.2F) {
/* 189 */         this.charged = false;
/* 190 */         this.loaded = false;
/*     */       } 
/*     */       
/* 193 */       if (f >= 0.2F && !this.charged) {
/* 194 */         this.charged = true;
/*     */         
/* 196 */         loadingSounds.start().ifPresent(sound -> world.playSound(null, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), (SoundEvent)sound.value(), SoundCategory.PLAYERS, 0.5F, 1.0F));
/*     */       } 
/*     */       
/* 199 */       if (f >= 0.5F && !this.loaded) {
/* 200 */         this.loaded = true;
/*     */         
/* 202 */         loadingSounds.mid().ifPresent(sound -> world.playSound(null, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), (SoundEvent)sound.value(), SoundCategory.PLAYERS, 0.5F, 1.0F));
/*     */       } 
/*     */       
/* 205 */       if (f >= 1.0F && !isCharged(stack) && loadProjectiles(user, stack))
/*     */       {
/*     */         
/* 208 */         loadingSounds.end().ifPresent(sound -> world.playSound(null, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), (SoundEvent)sound.value(), livingEntity.getSoundCategory(), 1.0F, 1.0F / (world.getRandom().nextFloat() * 0.5F + 1.0F) + 0.2F));
/*     */       }
/*     */     } 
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
/*     */   public int getMaxUseTime(ItemStack stack, LivingEntity user) {
/* 225 */     return 72000;
/*     */   }
/*     */   
/*     */   public static int getPullTime(ItemStack stack, LivingEntity user) {
/* 229 */     float f = EnchantmentHelper.getCrossbowChargeTime(stack, user, 1.25F);
/* 230 */     return MathHelper.floor(f * 20.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public UseAction getUseAction(ItemStack stack) {
/* 235 */     return UseAction.CROSSBOW;
/*     */   }
/*     */   
/*     */   LoadingSounds getLoadingSounds(ItemStack stack) {
/* 239 */     return EnchantmentHelper.getEffect(stack, EnchantmentEffectComponentTypes.CROSSBOW_CHARGING_SOUNDS).orElse(DEFAULT_LOADING_SOUNDS);
/*     */   }
/*     */ 
/*     */   
/*     */   private static float getPullProgress(int useTicks, ItemStack stack, LivingEntity user) {
/* 244 */     float f = useTicks / getPullTime(stack, user);
/* 245 */     if (f > 1.0F) {
/* 246 */       f = 1.0F;
/*     */     }
/*     */     
/* 249 */     return f;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isUsedOnRelease(ItemStack stack) {
/* 254 */     return stack.isOf(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getRange() {
/* 259 */     return 8;
/*     */   }
/*     */   
/*     */   public enum ChargeType
/*     */     implements StringIdentifiable {
/*     */     NONE("none"),
/*     */     ARROW("arrow"),
/*     */     ROCKET("rocket");
/*     */     public static final Codec<ChargeType> CODEC = (Codec<ChargeType>)StringIdentifiable.createCodec(ChargeType::values);
/*     */     private final String name;
/*     */     
/*     */     ChargeType(String name) {
/* 271 */       this.name = name;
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
/*     */     public String asString() {
/* 287 */       return this.name;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class LoadingSounds extends Record {
/*     */     private final Optional<RegistryEntry<SoundEvent>> start;
/*     */     private final Optional<RegistryEntry<SoundEvent>> mid;
/*     */     private final Optional<RegistryEntry<SoundEvent>> end;
/*     */     public static final Codec<LoadingSounds> CODEC;
/*     */     
/*     */     public LoadingSounds(Optional<RegistryEntry<SoundEvent>> optional, Optional<RegistryEntry<SoundEvent>> optional2, Optional<RegistryEntry<SoundEvent>> optional3) {
/*     */       this.start = optional;
/*     */       this.mid = optional2;
/*     */       this.end = optional3;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/item/CrossbowItem$LoadingSounds;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/item/CrossbowItem$LoadingSounds;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/CrossbowItem$LoadingSounds;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/item/CrossbowItem$LoadingSounds;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/item/CrossbowItem$LoadingSounds;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/item/CrossbowItem$LoadingSounds;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Optional<RegistryEntry<SoundEvent>> start() {
/*     */       return this.start;
/*     */     }
/*     */     
/*     */     public Optional<RegistryEntry<SoundEvent>> mid() {
/*     */       return this.mid;
/*     */     }
/*     */     
/*     */     public Optional<RegistryEntry<SoundEvent>> end() {
/*     */       return this.end;
/*     */     }
/*     */     
/*     */     static {
/*     */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)SoundEvent.ENTRY_CODEC.optionalFieldOf("start").forGetter(LoadingSounds::start), (App)SoundEvent.ENTRY_CODEC.optionalFieldOf("mid").forGetter(LoadingSounds::mid), (App)SoundEvent.ENTRY_CODEC.optionalFieldOf("end").forGetter(LoadingSounds::end)).apply((Applicative)instance, LoadingSounds::new));
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\CrossbowItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */