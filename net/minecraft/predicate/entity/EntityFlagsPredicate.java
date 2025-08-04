/*     */ package net.minecraft.predicate.entity;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function7;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ 
/*     */ public final class EntityFlagsPredicate extends Record {
/*     */   private final Optional<Boolean> isOnGround;
/*     */   private final Optional<Boolean> isOnFire;
/*     */   private final Optional<Boolean> isSneaking;
/*     */   private final Optional<Boolean> isSprinting;
/*     */   private final Optional<Boolean> isSwimming;
/*     */   private final Optional<Boolean> isFlying;
/*     */   private final Optional<Boolean> isBaby;
/*     */   public static final Codec<EntityFlagsPredicate> CODEC;
/*     */   
/*     */   static {
/*  20 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.BOOL.optionalFieldOf("is_on_ground").forGetter(EntityFlagsPredicate::isOnGround), (App)Codec.BOOL.optionalFieldOf("is_on_fire").forGetter(EntityFlagsPredicate::isOnFire), (App)Codec.BOOL.optionalFieldOf("is_sneaking").forGetter(EntityFlagsPredicate::isSneaking), (App)Codec.BOOL.optionalFieldOf("is_sprinting").forGetter(EntityFlagsPredicate::isSprinting), (App)Codec.BOOL.optionalFieldOf("is_swimming").forGetter(EntityFlagsPredicate::isSwimming), (App)Codec.BOOL.optionalFieldOf("is_flying").forGetter(EntityFlagsPredicate::isFlying), (App)Codec.BOOL.optionalFieldOf("is_baby").forGetter(EntityFlagsPredicate::isBaby)).apply((Applicative)instance, EntityFlagsPredicate::new));
/*     */   }
/*     */   public Optional<Boolean> isBaby() {
/*     */     return this.isBaby;
/*     */   }
/*     */   public Optional<Boolean> isFlying() {
/*     */     return this.isFlying;
/*     */   }
/*     */   public Optional<Boolean> isSwimming() {
/*     */     return this.isSwimming;
/*     */   }
/*     */   public Optional<Boolean> isSprinting() {
/*     */     return this.isSprinting;
/*     */   }
/*     */   public Optional<Boolean> isSneaking() {
/*     */     return this.isSneaking;
/*     */   }
/*     */   public Optional<Boolean> isOnFire() {
/*     */     return this.isOnFire;
/*     */   }
/*     */   public Optional<Boolean> isOnGround() {
/*     */     return this.isOnGround;
/*     */   }
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/EntityFlagsPredicate;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/predicate/entity/EntityFlagsPredicate;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/EntityFlagsPredicate;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/entity/EntityFlagsPredicate;
/*     */   }
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/EntityFlagsPredicate;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/entity/EntityFlagsPredicate;
/*     */   }
/*     */   public boolean test(Entity entity) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: getfield isOnGround : Ljava/util/Optional;
/*     */     //   4: invokevirtual isPresent : ()Z
/*     */     //   7: ifeq -> 32
/*     */     //   10: aload_1
/*     */     //   11: invokevirtual isOnGround : ()Z
/*     */     //   14: aload_0
/*     */     //   15: getfield isOnGround : Ljava/util/Optional;
/*     */     //   18: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   21: checkcast java/lang/Boolean
/*     */     //   24: invokevirtual booleanValue : ()Z
/*     */     //   27: if_icmpeq -> 32
/*     */     //   30: iconst_0
/*     */     //   31: ireturn
/*     */     //   32: aload_0
/*     */     //   33: getfield isOnFire : Ljava/util/Optional;
/*     */     //   36: invokevirtual isPresent : ()Z
/*     */     //   39: ifeq -> 64
/*     */     //   42: aload_1
/*     */     //   43: invokevirtual isOnFire : ()Z
/*     */     //   46: aload_0
/*     */     //   47: getfield isOnFire : Ljava/util/Optional;
/*     */     //   50: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   53: checkcast java/lang/Boolean
/*     */     //   56: invokevirtual booleanValue : ()Z
/*     */     //   59: if_icmpeq -> 64
/*     */     //   62: iconst_0
/*     */     //   63: ireturn
/*     */     //   64: aload_0
/*     */     //   65: getfield isSneaking : Ljava/util/Optional;
/*     */     //   68: invokevirtual isPresent : ()Z
/*     */     //   71: ifeq -> 96
/*     */     //   74: aload_1
/*     */     //   75: invokevirtual isInSneakingPose : ()Z
/*     */     //   78: aload_0
/*     */     //   79: getfield isSneaking : Ljava/util/Optional;
/*     */     //   82: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   85: checkcast java/lang/Boolean
/*     */     //   88: invokevirtual booleanValue : ()Z
/*     */     //   91: if_icmpeq -> 96
/*     */     //   94: iconst_0
/*     */     //   95: ireturn
/*     */     //   96: aload_0
/*     */     //   97: getfield isSprinting : Ljava/util/Optional;
/*     */     //   100: invokevirtual isPresent : ()Z
/*     */     //   103: ifeq -> 128
/*     */     //   106: aload_1
/*     */     //   107: invokevirtual isSprinting : ()Z
/*     */     //   110: aload_0
/*     */     //   111: getfield isSprinting : Ljava/util/Optional;
/*     */     //   114: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   117: checkcast java/lang/Boolean
/*     */     //   120: invokevirtual booleanValue : ()Z
/*     */     //   123: if_icmpeq -> 128
/*     */     //   126: iconst_0
/*     */     //   127: ireturn
/*     */     //   128: aload_0
/*     */     //   129: getfield isSwimming : Ljava/util/Optional;
/*     */     //   132: invokevirtual isPresent : ()Z
/*     */     //   135: ifeq -> 160
/*     */     //   138: aload_1
/*     */     //   139: invokevirtual isSwimming : ()Z
/*     */     //   142: aload_0
/*     */     //   143: getfield isSwimming : Ljava/util/Optional;
/*     */     //   146: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   149: checkcast java/lang/Boolean
/*     */     //   152: invokevirtual booleanValue : ()Z
/*     */     //   155: if_icmpeq -> 160
/*     */     //   158: iconst_0
/*     */     //   159: ireturn
/*     */     //   160: aload_0
/*     */     //   161: getfield isFlying : Ljava/util/Optional;
/*     */     //   164: invokevirtual isPresent : ()Z
/*     */     //   167: ifeq -> 240
/*     */     //   170: aload_1
/*     */     //   171: instanceof net/minecraft/entity/LivingEntity
/*     */     //   174: ifeq -> 219
/*     */     //   177: aload_1
/*     */     //   178: checkcast net/minecraft/entity/LivingEntity
/*     */     //   181: astore #4
/*     */     //   183: aload #4
/*     */     //   185: invokevirtual isGliding : ()Z
/*     */     //   188: ifne -> 215
/*     */     //   191: aload #4
/*     */     //   193: instanceof net/minecraft/entity/player/PlayerEntity
/*     */     //   196: ifeq -> 219
/*     */     //   199: aload #4
/*     */     //   201: checkcast net/minecraft/entity/player/PlayerEntity
/*     */     //   204: astore_3
/*     */     //   205: aload_3
/*     */     //   206: invokevirtual getAbilities : ()Lnet/minecraft/entity/player/PlayerAbilities;
/*     */     //   209: getfield flying : Z
/*     */     //   212: ifeq -> 219
/*     */     //   215: iconst_1
/*     */     //   216: goto -> 220
/*     */     //   219: iconst_0
/*     */     //   220: istore_2
/*     */     //   221: iload_2
/*     */     //   222: aload_0
/*     */     //   223: getfield isFlying : Ljava/util/Optional;
/*     */     //   226: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   229: checkcast java/lang/Boolean
/*     */     //   232: invokevirtual booleanValue : ()Z
/*     */     //   235: if_icmpeq -> 240
/*     */     //   238: iconst_0
/*     */     //   239: ireturn
/*     */     //   240: aload_0
/*     */     //   241: getfield isBaby : Ljava/util/Optional;
/*     */     //   244: invokevirtual isPresent : ()Z
/*     */     //   247: ifeq -> 284
/*     */     //   250: aload_1
/*     */     //   251: instanceof net/minecraft/entity/LivingEntity
/*     */     //   254: ifeq -> 284
/*     */     //   257: aload_1
/*     */     //   258: checkcast net/minecraft/entity/LivingEntity
/*     */     //   261: astore_2
/*     */     //   262: aload_2
/*     */     //   263: invokevirtual isBaby : ()Z
/*     */     //   266: aload_0
/*     */     //   267: getfield isBaby : Ljava/util/Optional;
/*     */     //   270: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   273: checkcast java/lang/Boolean
/*     */     //   276: invokevirtual booleanValue : ()Z
/*     */     //   279: if_icmpeq -> 284
/*     */     //   282: iconst_0
/*     */     //   283: ireturn
/*     */     //   284: iconst_1
/*     */     //   285: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #33	-> 0
/*     */     //   #34	-> 30
/*     */     //   #35	-> 32
/*     */     //   #36	-> 62
/*     */     //   #37	-> 64
/*     */     //   #38	-> 94
/*     */     //   #39	-> 96
/*     */     //   #40	-> 126
/*     */     //   #41	-> 128
/*     */     //   #42	-> 158
/*     */     //   #44	-> 160
/*     */     //   #45	-> 170
/*     */     //   #47	-> 221
/*     */     //   #48	-> 238
/*     */     //   #52	-> 240
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	286	0	this	Lnet/minecraft/predicate/entity/EntityFlagsPredicate;
/*     */     //   0	286	1	entity	Lnet/minecraft/entity/Entity;
/*     */     //   183	36	4	livingEntity	Lnet/minecraft/entity/LivingEntity;
/*     */     //   205	10	3	playerEntity	Lnet/minecraft/entity/player/PlayerEntity;
/*     */     //   221	19	2	bl	Z
/*     */     //   262	22	2	livingEntity2	Lnet/minecraft/entity/LivingEntity;
/*     */   }
/*     */   public EntityFlagsPredicate(Optional<Boolean> optional, Optional<Boolean> optional2, Optional<Boolean> optional3, Optional<Boolean> optional4, Optional<Boolean> optional5, Optional<Boolean> optional6, Optional<Boolean> optional7) {
/*     */     this.isOnGround = optional;
/*     */     this.isOnFire = optional2;
/*     */     this.isSneaking = optional3;
/*     */     this.isSprinting = optional4;
/*     */     this.isSwimming = optional5;
/*     */     this.isFlying = optional6;
/*     */     this.isBaby = optional7;
/*     */   }
/*     */   public static class Builder { private Optional<Boolean> isOnGround = Optional.empty(); private Optional<Boolean> isOnFire = Optional.empty(); private Optional<Boolean> isSneaking = Optional.empty();
/*     */     public static Builder create() {
/*  66 */       return new Builder();
/*     */     }
/*     */     private Optional<Boolean> isSprinting = Optional.empty(); private Optional<Boolean> isSwimming = Optional.empty(); private Optional<Boolean> isFlying = Optional.empty(); private Optional<Boolean> isBaby = Optional.empty();
/*     */     public Builder onGround(Boolean onGround) {
/*  70 */       this.isOnGround = Optional.of(onGround);
/*  71 */       return this;
/*     */     }
/*     */     
/*     */     public Builder onFire(Boolean onFire) {
/*  75 */       this.isOnFire = Optional.of(onFire);
/*  76 */       return this;
/*     */     }
/*     */     
/*     */     public Builder sneaking(Boolean sneaking) {
/*  80 */       this.isSneaking = Optional.of(sneaking);
/*  81 */       return this;
/*     */     }
/*     */     
/*     */     public Builder sprinting(Boolean sprinting) {
/*  85 */       this.isSprinting = Optional.of(sprinting);
/*  86 */       return this;
/*     */     }
/*     */     
/*     */     public Builder swimming(Boolean swimming) {
/*  90 */       this.isSwimming = Optional.of(swimming);
/*  91 */       return this;
/*     */     }
/*     */     
/*     */     public Builder flying(Boolean flying) {
/*  95 */       this.isFlying = Optional.of(flying);
/*  96 */       return this;
/*     */     }
/*     */     
/*     */     public Builder isBaby(Boolean isBaby) {
/* 100 */       this.isBaby = Optional.of(isBaby);
/* 101 */       return this;
/*     */     }
/*     */     
/*     */     public EntityFlagsPredicate build() {
/* 105 */       return new EntityFlagsPredicate(this.isOnGround, this.isOnFire, this.isSneaking, this.isSprinting, this.isSwimming, this.isFlying, this.isBaby);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\EntityFlagsPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */