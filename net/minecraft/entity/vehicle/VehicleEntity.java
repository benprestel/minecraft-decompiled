/*     */ package net.minecraft.entity.vehicle;
/*     */ 
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ 
/*     */ public abstract class VehicleEntity
/*     */   extends Entity
/*     */ {
/*     */   protected static final TrackedData<Integer> DAMAGE_WOBBLE_TICKS = DataTracker.registerData(VehicleEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   protected static final TrackedData<Integer> DAMAGE_WOBBLE_SIDE = DataTracker.registerData(VehicleEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   protected static final TrackedData<Float> DAMAGE_WOBBLE_STRENGTH = DataTracker.registerData(VehicleEntity.class, TrackedDataHandlerRegistry.FLOAT);
/*     */   
/*     */   public VehicleEntity(EntityType<?> entityType, World world) {
/*  26 */     super(entityType, world);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean clientDamage(DamageSource source) {
/*  31 */     return true;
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
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: invokevirtual isRemoved : ()Z
/*     */     //   4: ifeq -> 9
/*     */     //   7: iconst_1
/*     */     //   8: ireturn
/*     */     //   9: aload_0
/*     */     //   10: aload_2
/*     */     //   11: invokevirtual isAlwaysInvulnerableTo : (Lnet/minecraft/entity/damage/DamageSource;)Z
/*     */     //   14: ifeq -> 19
/*     */     //   17: iconst_0
/*     */     //   18: ireturn
/*     */     //   19: aload_0
/*     */     //   20: aload_0
/*     */     //   21: invokevirtual getDamageWobbleSide : ()I
/*     */     //   24: ineg
/*     */     //   25: invokevirtual setDamageWobbleSide : (I)V
/*     */     //   28: aload_0
/*     */     //   29: bipush #10
/*     */     //   31: invokevirtual setDamageWobbleTicks : (I)V
/*     */     //   34: aload_0
/*     */     //   35: invokevirtual scheduleVelocityUpdate : ()V
/*     */     //   38: aload_0
/*     */     //   39: aload_0
/*     */     //   40: invokevirtual getDamageWobbleStrength : ()F
/*     */     //   43: fload_3
/*     */     //   44: ldc 10.0
/*     */     //   46: fmul
/*     */     //   47: fadd
/*     */     //   48: invokevirtual setDamageWobbleStrength : (F)V
/*     */     //   51: aload_0
/*     */     //   52: getstatic net/minecraft/world/event/GameEvent.ENTITY_DAMAGE : Lnet/minecraft/registry/entry/RegistryEntry$Reference;
/*     */     //   55: aload_2
/*     */     //   56: invokevirtual getAttacker : ()Lnet/minecraft/entity/Entity;
/*     */     //   59: invokevirtual emitGameEvent : (Lnet/minecraft/registry/entry/RegistryEntry;Lnet/minecraft/entity/Entity;)V
/*     */     //   62: aload_2
/*     */     //   63: invokevirtual getAttacker : ()Lnet/minecraft/entity/Entity;
/*     */     //   66: astore #6
/*     */     //   68: aload #6
/*     */     //   70: instanceof net/minecraft/entity/player/PlayerEntity
/*     */     //   73: ifeq -> 98
/*     */     //   76: aload #6
/*     */     //   78: checkcast net/minecraft/entity/player/PlayerEntity
/*     */     //   81: astore #5
/*     */     //   83: aload #5
/*     */     //   85: invokevirtual getAbilities : ()Lnet/minecraft/entity/player/PlayerAbilities;
/*     */     //   88: getfield creativeMode : Z
/*     */     //   91: ifeq -> 98
/*     */     //   94: iconst_1
/*     */     //   95: goto -> 99
/*     */     //   98: iconst_0
/*     */     //   99: istore #4
/*     */     //   101: iload #4
/*     */     //   103: ifne -> 116
/*     */     //   106: aload_0
/*     */     //   107: invokevirtual getDamageWobbleStrength : ()F
/*     */     //   110: ldc 40.0
/*     */     //   112: fcmpl
/*     */     //   113: ifgt -> 124
/*     */     //   116: aload_0
/*     */     //   117: aload_2
/*     */     //   118: invokevirtual shouldAlwaysKill : (Lnet/minecraft/entity/damage/DamageSource;)Z
/*     */     //   121: ifeq -> 133
/*     */     //   124: aload_0
/*     */     //   125: aload_1
/*     */     //   126: aload_2
/*     */     //   127: invokevirtual killAndDropSelf : (Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/entity/damage/DamageSource;)V
/*     */     //   130: goto -> 142
/*     */     //   133: iload #4
/*     */     //   135: ifeq -> 142
/*     */     //   138: aload_0
/*     */     //   139: invokevirtual discard : ()V
/*     */     //   142: iconst_1
/*     */     //   143: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #36	-> 0
/*     */     //   #37	-> 7
/*     */     //   #38	-> 9
/*     */     //   #39	-> 17
/*     */     //   #41	-> 19
/*     */     //   #42	-> 28
/*     */     //   #43	-> 34
/*     */     //   #44	-> 38
/*     */     //   #45	-> 51
/*     */     //   #46	-> 62
/*     */     //   #47	-> 101
/*     */     //   #52	-> 124
/*     */     //   #48	-> 133
/*     */     //   #49	-> 138
/*     */     //   #55	-> 142
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	144	0	this	Lnet/minecraft/entity/vehicle/VehicleEntity;
/*     */     //   0	144	1	world	Lnet/minecraft/server/world/ServerWorld;
/*     */     //   0	144	2	source	Lnet/minecraft/entity/damage/DamageSource;
/*     */     //   0	144	3	amount	F
/*     */     //   83	15	5	playerEntity	Lnet/minecraft/entity/player/PlayerEntity;
/*     */     //   101	43	4	bl	Z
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
/*     */   boolean shouldAlwaysKill(DamageSource source) {
/*  60 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isImmuneToExplosion(Explosion explosion) {
/*  65 */     return (explosion.getCausingEntity() instanceof net.minecraft.entity.mob.MobEntity && !explosion.getWorld().getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING));
/*     */   }
/*     */   
/*     */   public void killAndDropItem(ServerWorld world, Item item) {
/*  69 */     kill(world);
/*  70 */     if (!world.getGameRules().getBoolean(GameRules.DO_ENTITY_DROPS))
/*  71 */       return;  ItemStack itemStack = new ItemStack((ItemConvertible)item);
/*  72 */     itemStack.set(DataComponentTypes.CUSTOM_NAME, getCustomName());
/*  73 */     dropStack(world, itemStack);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  79 */     builder.add(DAMAGE_WOBBLE_TICKS, Integer.valueOf(0));
/*  80 */     builder.add(DAMAGE_WOBBLE_SIDE, Integer.valueOf(1));
/*  81 */     builder.add(DAMAGE_WOBBLE_STRENGTH, Float.valueOf(0.0F));
/*     */   }
/*     */   
/*     */   public void setDamageWobbleTicks(int damageWobbleTicks) {
/*  85 */     this.dataTracker.set(DAMAGE_WOBBLE_TICKS, Integer.valueOf(damageWobbleTicks));
/*     */   }
/*     */   
/*     */   public void setDamageWobbleSide(int damageWobbleSide) {
/*  89 */     this.dataTracker.set(DAMAGE_WOBBLE_SIDE, Integer.valueOf(damageWobbleSide));
/*     */   }
/*     */   
/*     */   public void setDamageWobbleStrength(float damageWobbleStrength) {
/*  93 */     this.dataTracker.set(DAMAGE_WOBBLE_STRENGTH, Float.valueOf(damageWobbleStrength));
/*     */   }
/*     */   
/*     */   public float getDamageWobbleStrength() {
/*  97 */     return ((Float)this.dataTracker.get(DAMAGE_WOBBLE_STRENGTH)).floatValue();
/*     */   }
/*     */   
/*     */   public int getDamageWobbleTicks() {
/* 101 */     return ((Integer)this.dataTracker.get(DAMAGE_WOBBLE_TICKS)).intValue();
/*     */   }
/*     */   
/*     */   public int getDamageWobbleSide() {
/* 105 */     return ((Integer)this.dataTracker.get(DAMAGE_WOBBLE_SIDE)).intValue();
/*     */   }
/*     */   
/*     */   protected void killAndDropSelf(ServerWorld world, DamageSource damageSource) {
/* 109 */     killAndDropItem(world, asItem());
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDefaultPortalCooldown() {
/* 114 */     return 10;
/*     */   }
/*     */   
/*     */   protected abstract Item asItem();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\VehicleEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */