/*     */ package net.minecraft.item;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.component.type.AttributeModifierSlot;
/*     */ import net.minecraft.component.type.AttributeModifiersComponent;
/*     */ import net.minecraft.component.type.ToolComponent;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class MaceItem
/*     */   extends Item
/*     */ {
/*     */   private static final int ATTACK_DAMAGE_MODIFIER_VALUE = 5;
/*     */   private static final float ATTACK_SPEED_MODIFIER_VALUE = -3.4F;
/*     */   public static final float MINING_SPEED_MULTIPLIER = 1.5F;
/*     */   private static final float HEAVY_SMASH_SOUND_FALL_DISTANCE_THRESHOLD = 5.0F;
/*     */   public static final float KNOCKBACK_RANGE = 3.5F;
/*     */   private static final float KNOCKBACK_POWER = 0.7F;
/*     */   
/*     */   public MaceItem(Item.Settings settings) {
/*  36 */     super(settings);
/*     */   }
/*     */   
/*     */   public static AttributeModifiersComponent createAttributeModifiers() {
/*  40 */     return AttributeModifiersComponent.builder()
/*  41 */       .add(EntityAttributes.ATTACK_DAMAGE, new EntityAttributeModifier(BASE_ATTACK_DAMAGE_MODIFIER_ID, 5.0D, EntityAttributeModifier.Operation.ADD_VALUE), AttributeModifierSlot.MAINHAND)
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  46 */       .add(EntityAttributes.ATTACK_SPEED, new EntityAttributeModifier(BASE_ATTACK_SPEED_MODIFIER_ID, -3.4000000953674316D, EntityAttributeModifier.Operation.ADD_VALUE), AttributeModifierSlot.MAINHAND)
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  51 */       .build();
/*     */   }
/*     */   
/*     */   public static ToolComponent createToolComponent() {
/*  55 */     return new ToolComponent(List.of(), 1.0F, 2, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
/*  60 */     if (shouldDealAdditionalDamage(attacker)) {
/*  61 */       ServerWorld serverWorld = (ServerWorld)attacker.getWorld();
/*  62 */       attacker.setVelocity(attacker.getVelocity().withAxis(Direction.Axis.Y, 0.009999999776482582D));
/*  63 */       if (attacker instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)attacker;
/*  64 */         serverPlayerEntity.currentExplosionImpactPos = getCurrentExplosionImpactPos(serverPlayerEntity);
/*  65 */         serverPlayerEntity.setIgnoreFallDamageFromCurrentExplosion(true);
/*  66 */         serverPlayerEntity.networkHandler.sendPacket((Packet)new EntityVelocityUpdateS2CPacket((Entity)serverPlayerEntity)); }
/*     */ 
/*     */       
/*  69 */       if (target.isOnGround()) {
/*  70 */         if (attacker instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)attacker;
/*  71 */           serverPlayerEntity.setSpawnExtraParticlesOnFall(true); }
/*     */ 
/*     */         
/*  74 */         SoundEvent soundEvent = (attacker.fallDistance > 5.0D) ? SoundEvents.ITEM_MACE_SMASH_GROUND_HEAVY : SoundEvents.ITEM_MACE_SMASH_GROUND;
/*  75 */         serverWorld.playSound(null, attacker.getX(), attacker.getY(), attacker.getZ(), soundEvent, attacker.getSoundCategory(), 1.0F, 1.0F);
/*     */       } else {
/*  77 */         serverWorld.playSound(null, attacker.getX(), attacker.getY(), attacker.getZ(), SoundEvents.ITEM_MACE_SMASH_AIR, attacker.getSoundCategory(), 1.0F, 1.0F);
/*     */       } 
/*     */       
/*  80 */       knockbackNearbyEntities((World)serverWorld, (Entity)attacker, (Entity)target);
/*     */     } 
/*     */   }
/*     */   
/*     */   private Vec3d getCurrentExplosionImpactPos(ServerPlayerEntity player) {
/*  85 */     if (player.shouldIgnoreFallDamageFromCurrentExplosion() && player.currentExplosionImpactPos != null && player.currentExplosionImpactPos.y <= 
/*     */       
/*  87 */       (player.getPos()).y)
/*  88 */       return player.currentExplosionImpactPos; 
/*  89 */     return player.getPos();
/*     */   }
/*     */ 
/*     */   
/*     */   public void postDamageEntity(ItemStack stack, LivingEntity target, LivingEntity attacker) {
/*  94 */     if (shouldDealAdditionalDamage(attacker))
/*  95 */       attacker.onLanding(); 
/*     */   }
/*     */   
/*     */   public float getBonusAttackDamage(Entity target, float baseAttackDamage, DamageSource damageSource) {
/*     */     LivingEntity livingEntity;
/*     */     double g;
/* 101 */     Entity entity = damageSource.getSource(); if (entity instanceof LivingEntity) { livingEntity = (LivingEntity)entity;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */        }
/*     */     
/*     */     else
/*     */     
/*     */     { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 122 */       return 0.0F; }  if (!shouldDealAdditionalDamage(livingEntity))
/*     */       return 0.0F;  double d = 3.0D; double e = 8.0D; double f = livingEntity.fallDistance; if (f <= 3.0D) { g = 4.0D * f; }
/*     */     else if (f <= 8.0D) { g = 12.0D + 2.0D * (f - 3.0D); }
/*     */     else { g = 22.0D + f - 8.0D; }
/*     */      World world = livingEntity.getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; return (float)(g + EnchantmentHelper.getSmashDamagePerFallenBlock(serverWorld, livingEntity.getWeaponStack(), target, damageSource, 0.0F) * f); }
/* 127 */      return (float)g; } private static void knockbackNearbyEntities(World world, Entity attacker, Entity attacked) { world.syncWorldEvent(2013, attacked.getSteppingPos(), 750);
/* 128 */     world.getEntitiesByClass(LivingEntity.class, attacked.getBoundingBox().expand(3.5D), getKnockbackPredicate(attacker, attacked)).forEach(entity -> {
/*     */           Vec3d vec3d = entity.getPos().subtract(entity2.getPos());
/*     */           double d = getKnockback(entity3, entity, vec3d);
/*     */           Vec3d vec3d2 = vec3d.normalize().multiply(d);
/*     */           if (d > 0.0D) {
/*     */             entity.addVelocity(vec3d2.x, 0.699999988079071D, vec3d2.z);
/*     */             if (entity instanceof ServerPlayerEntity) {
/*     */               ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/*     */               serverPlayerEntity.networkHandler.sendPacket((Packet)new EntityVelocityUpdateS2CPacket((Entity)serverPlayerEntity));
/*     */             } 
/*     */           } 
/*     */         }); }
/*     */   
/*     */   private static Predicate<LivingEntity> getKnockbackPredicate(Entity attacker, Entity attacked) {
/* 142 */     return entity -> {
/*     */         // Byte code:
/*     */         //   0: aload_2
/*     */         //   1: invokevirtual isSpectator : ()Z
/*     */         //   4: ifne -> 11
/*     */         //   7: iconst_1
/*     */         //   8: goto -> 12
/*     */         //   11: iconst_0
/*     */         //   12: istore_3
/*     */         //   13: aload_2
/*     */         //   14: aload_0
/*     */         //   15: if_acmpeq -> 27
/*     */         //   18: aload_2
/*     */         //   19: aload_1
/*     */         //   20: if_acmpeq -> 27
/*     */         //   23: iconst_1
/*     */         //   24: goto -> 28
/*     */         //   27: iconst_0
/*     */         //   28: istore #4
/*     */         //   30: aload_0
/*     */         //   31: aload_2
/*     */         //   32: invokevirtual isTeammate : (Lnet/minecraft/entity/Entity;)Z
/*     */         //   35: ifne -> 42
/*     */         //   38: iconst_1
/*     */         //   39: goto -> 43
/*     */         //   42: iconst_0
/*     */         //   43: istore #5
/*     */         //   45: aload_2
/*     */         //   46: instanceof net/minecraft/entity/passive/TameableEntity
/*     */         //   49: ifeq -> 93
/*     */         //   52: aload_2
/*     */         //   53: checkcast net/minecraft/entity/passive/TameableEntity
/*     */         //   56: astore #8
/*     */         //   58: aload_1
/*     */         //   59: instanceof net/minecraft/entity/LivingEntity
/*     */         //   62: ifeq -> 93
/*     */         //   65: aload_1
/*     */         //   66: checkcast net/minecraft/entity/LivingEntity
/*     */         //   69: astore #7
/*     */         //   71: aload #8
/*     */         //   73: invokevirtual isTamed : ()Z
/*     */         //   76: ifeq -> 93
/*     */         //   79: aload #8
/*     */         //   81: aload #7
/*     */         //   83: invokevirtual isOwner : (Lnet/minecraft/entity/LivingEntity;)Z
/*     */         //   86: ifeq -> 93
/*     */         //   89: iconst_1
/*     */         //   90: goto -> 94
/*     */         //   93: iconst_0
/*     */         //   94: ifne -> 101
/*     */         //   97: iconst_1
/*     */         //   98: goto -> 102
/*     */         //   101: iconst_0
/*     */         //   102: istore #6
/*     */         //   104: aload_2
/*     */         //   105: instanceof net/minecraft/entity/decoration/ArmorStandEntity
/*     */         //   108: ifeq -> 125
/*     */         //   111: aload_2
/*     */         //   112: checkcast net/minecraft/entity/decoration/ArmorStandEntity
/*     */         //   115: astore #8
/*     */         //   117: aload #8
/*     */         //   119: invokevirtual isMarker : ()Z
/*     */         //   122: ifne -> 129
/*     */         //   125: iconst_1
/*     */         //   126: goto -> 130
/*     */         //   129: iconst_0
/*     */         //   130: istore #7
/*     */         //   132: aload_1
/*     */         //   133: aload_2
/*     */         //   134: invokevirtual squaredDistanceTo : (Lnet/minecraft/entity/Entity;)D
/*     */         //   137: ldc2_w 3.5
/*     */         //   140: ldc2_w 2.0
/*     */         //   143: invokestatic pow : (DD)D
/*     */         //   146: dcmpg
/*     */         //   147: ifgt -> 154
/*     */         //   150: iconst_1
/*     */         //   151: goto -> 155
/*     */         //   154: iconst_0
/*     */         //   155: istore #8
/*     */         //   157: iload_3
/*     */         //   158: ifeq -> 190
/*     */         //   161: iload #4
/*     */         //   163: ifeq -> 190
/*     */         //   166: iload #5
/*     */         //   168: ifeq -> 190
/*     */         //   171: iload #6
/*     */         //   173: ifeq -> 190
/*     */         //   176: iload #7
/*     */         //   178: ifeq -> 190
/*     */         //   181: iload #8
/*     */         //   183: ifeq -> 190
/*     */         //   186: iconst_1
/*     */         //   187: goto -> 191
/*     */         //   190: iconst_0
/*     */         //   191: ireturn
/*     */         // Line number table:
/*     */         //   Java source line number -> byte code offset
/*     */         //   #143	-> 0
/*     */         //   #144	-> 13
/*     */         //   #145	-> 30
/*     */         //   #147	-> 45
/*     */         //   #152	-> 104
/*     */         //   #153	-> 132
/*     */         //   #154	-> 157
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	192	0	entity2	Lnet/minecraft/entity/Entity;
/*     */         //   0	192	1	entity3	Lnet/minecraft/entity/Entity;
/*     */         //   0	192	2	entity	Lnet/minecraft/entity/LivingEntity;
/*     */         //   13	179	3	bl	Z
/*     */         //   30	162	4	bl2	Z
/*     */         //   45	147	5	bl3	Z
/*     */         //   58	35	8	tameableEntity	Lnet/minecraft/entity/passive/TameableEntity;
/*     */         //   71	22	7	livingEntity	Lnet/minecraft/entity/LivingEntity;
/*     */         //   104	88	6	bl4	Z
/*     */         //   117	8	8	armorStandEntity	Lnet/minecraft/entity/decoration/ArmorStandEntity;
/*     */         //   129	1	8	armorStandEntity	Lnet/minecraft/entity/decoration/ArmorStandEntity;
/*     */         //   132	60	7	bl5	Z
/*     */         //   157	35	8	bl6	Z
/*     */       };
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
/*     */   private static double getKnockback(Entity attacker, LivingEntity attacked, Vec3d distance) {
/* 159 */     return (3.5D - distance.length()) * 0.699999988079071D * ((attacker.fallDistance > 5.0D) ? 2 : true) * (1.0D - attacked.getAttributeValue(EntityAttributes.KNOCKBACK_RESISTANCE));
/*     */   }
/*     */   
/*     */   public static boolean shouldDealAdditionalDamage(LivingEntity attacker) {
/* 163 */     return (attacker.fallDistance > 1.5D && !attacker.isGliding());
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public DamageSource getDamageSource(LivingEntity user) {
/* 169 */     return shouldDealAdditionalDamage(user) ? user.getDamageSources().maceSmash((Entity)user) : super.getDamageSource(user);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\MaceItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */