/*     */ package net.minecraft.block.spawner;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.collection.Pool;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class MobSpawnerLogic
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final String SPAWN_DATA_KEY = "SpawnData";
/*     */   private static final int field_30951 = 1;
/*     */   private static final int field_57757 = 20;
/*     */   private static final int DEFAULT_MIN_SPAWN_DELAY = 200;
/*     */   private static final int DEFAULT_MAX_SPAWN_DELAY = 800;
/*     */   private static final int DEFAULT_SPAWN_COUNT = 4;
/*     */   private static final int DEFAULT_MAX_NEARBY_ENTITIES = 6;
/*     */   private static final int DEFAULT_REQUIRED_PLAYER_RANGE = 16;
/*     */   private static final int DEFAULT_SPAWN_RANGE = 4;
/*     */   private int spawnDelay = 20;
/*     */   private Pool<MobSpawnerEntry> spawnPotentials = Pool.empty();
/*     */   @Nullable
/*     */   private MobSpawnerEntry spawnEntry;
/*     */   private double rotation;
/*     */   private double lastRotation;
/*     */   private int minSpawnDelay = 200;
/*     */   private int maxSpawnDelay = 800;
/*     */   private int spawnCount = 4;
/*     */   @Nullable
/*     */   private Entity renderedEntity;
/*     */   private int maxNearbyEntities = 6;
/*     */   private int requiredPlayerRange = 16;
/*     */   private int spawnRange = 4;
/*     */   
/*     */   public void setEntityId(EntityType<?> type, @Nullable World world, Random random, BlockPos pos) {
/*  60 */     getSpawnEntry(world, random, pos).getNbt().putString("id", Registries.ENTITY_TYPE.getId(type).toString());
/*     */   }
/*     */   
/*     */   private boolean isPlayerInRange(World world, BlockPos pos) {
/*  64 */     return world.isPlayerInRange(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, this.requiredPlayerRange);
/*     */   }
/*     */   
/*     */   public void clientTick(World world, BlockPos pos) {
/*  68 */     if (!isPlayerInRange(world, pos)) {
/*  69 */       this.lastRotation = this.rotation;
/*  70 */     } else if (this.renderedEntity != null) {
/*  71 */       Random random = world.getRandom();
/*  72 */       double d = pos.getX() + random.nextDouble();
/*  73 */       double e = pos.getY() + random.nextDouble();
/*  74 */       double f = pos.getZ() + random.nextDouble();
/*  75 */       world.addParticleClient((ParticleEffect)ParticleTypes.SMOKE, d, e, f, 0.0D, 0.0D, 0.0D);
/*  76 */       world.addParticleClient((ParticleEffect)ParticleTypes.FLAME, d, e, f, 0.0D, 0.0D, 0.0D);
/*  77 */       if (this.spawnDelay > 0) {
/*  78 */         this.spawnDelay--;
/*     */       }
/*     */       
/*  81 */       this.lastRotation = this.rotation;
/*  82 */       this.rotation = (this.rotation + (1000.0F / (this.spawnDelay + 200.0F))) % 360.0D;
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
/*     */   public void serverTick(ServerWorld world, BlockPos pos) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: aload_2
/*     */     //   3: invokevirtual isPlayerInRange : (Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z
/*     */     //   6: ifne -> 10
/*     */     //   9: return
/*     */     //   10: aload_0
/*     */     //   11: getfield spawnDelay : I
/*     */     //   14: iconst_m1
/*     */     //   15: if_icmpne -> 24
/*     */     //   18: aload_0
/*     */     //   19: aload_1
/*     */     //   20: aload_2
/*     */     //   21: invokevirtual updateSpawns : (Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)V
/*     */     //   24: aload_0
/*     */     //   25: getfield spawnDelay : I
/*     */     //   28: ifle -> 42
/*     */     //   31: aload_0
/*     */     //   32: dup
/*     */     //   33: getfield spawnDelay : I
/*     */     //   36: iconst_1
/*     */     //   37: isub
/*     */     //   38: putfield spawnDelay : I
/*     */     //   41: return
/*     */     //   42: iconst_0
/*     */     //   43: istore_3
/*     */     //   44: aload_1
/*     */     //   45: invokevirtual getRandom : ()Lnet/minecraft/util/math/random/Random;
/*     */     //   48: astore #4
/*     */     //   50: aload_0
/*     */     //   51: aload_1
/*     */     //   52: aload #4
/*     */     //   54: aload_2
/*     */     //   55: invokevirtual getSpawnEntry : (Lnet/minecraft/world/World;Lnet/minecraft/util/math/random/Random;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/spawner/MobSpawnerEntry;
/*     */     //   58: astore #5
/*     */     //   60: iconst_0
/*     */     //   61: istore #6
/*     */     //   63: iload #6
/*     */     //   65: aload_0
/*     */     //   66: getfield spawnCount : I
/*     */     //   69: if_icmpge -> 726
/*     */     //   72: new net/minecraft/util/ErrorReporter$Logging
/*     */     //   75: dup
/*     */     //   76: aload_0
/*     */     //   77: <illegal opcode> getName : (Lnet/minecraft/block/spawner/MobSpawnerLogic;)Lnet/minecraft/util/ErrorReporter$Context;
/*     */     //   82: getstatic net/minecraft/block/spawner/MobSpawnerLogic.LOGGER : Lorg/slf4j/Logger;
/*     */     //   85: invokespecial <init> : (Lnet/minecraft/util/ErrorReporter$Context;Lorg/slf4j/Logger;)V
/*     */     //   88: astore #7
/*     */     //   90: aload #7
/*     */     //   92: aload_1
/*     */     //   93: invokevirtual getRegistryManager : ()Lnet/minecraft/registry/DynamicRegistryManager;
/*     */     //   96: aload #5
/*     */     //   98: invokevirtual getNbt : ()Lnet/minecraft/nbt/NbtCompound;
/*     */     //   101: invokestatic create : (Lnet/minecraft/util/ErrorReporter;Lnet/minecraft/registry/RegistryWrapper$WrapperLookup;Lnet/minecraft/nbt/NbtCompound;)Lnet/minecraft/storage/ReadView;
/*     */     //   104: astore #8
/*     */     //   106: aload #8
/*     */     //   108: invokestatic fromData : (Lnet/minecraft/storage/ReadView;)Ljava/util/Optional;
/*     */     //   111: astore #9
/*     */     //   113: aload #9
/*     */     //   115: invokevirtual isEmpty : ()Z
/*     */     //   118: ifeq -> 133
/*     */     //   121: aload_0
/*     */     //   122: aload_1
/*     */     //   123: aload_2
/*     */     //   124: invokevirtual updateSpawns : (Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)V
/*     */     //   127: aload #7
/*     */     //   129: invokevirtual close : ()V
/*     */     //   132: return
/*     */     //   133: aload #8
/*     */     //   135: ldc_w 'Pos'
/*     */     //   138: getstatic net/minecraft/util/math/Vec3d.CODEC : Lcom/mojang/serialization/Codec;
/*     */     //   141: invokeinterface read : (Ljava/lang/String;Lcom/mojang/serialization/Codec;)Ljava/util/Optional;
/*     */     //   146: aload_0
/*     */     //   147: aload_2
/*     */     //   148: aload #4
/*     */     //   150: <illegal opcode> get : (Lnet/minecraft/block/spawner/MobSpawnerLogic;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/random/Random;)Ljava/util/function/Supplier;
/*     */     //   155: invokevirtual orElseGet : (Ljava/util/function/Supplier;)Ljava/lang/Object;
/*     */     //   158: checkcast net/minecraft/util/math/Vec3d
/*     */     //   161: astore #10
/*     */     //   163: aload_1
/*     */     //   164: aload #9
/*     */     //   166: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   169: checkcast net/minecraft/entity/EntityType
/*     */     //   172: aload #10
/*     */     //   174: getfield x : D
/*     */     //   177: aload #10
/*     */     //   179: getfield y : D
/*     */     //   182: aload #10
/*     */     //   184: getfield z : D
/*     */     //   187: invokevirtual getSpawnBox : (DDD)Lnet/minecraft/util/math/Box;
/*     */     //   190: invokevirtual isSpaceEmpty : (Lnet/minecraft/util/math/Box;)Z
/*     */     //   193: ifne -> 204
/*     */     //   196: aload #7
/*     */     //   198: invokevirtual close : ()V
/*     */     //   201: goto -> 720
/*     */     //   204: aload #10
/*     */     //   206: invokestatic ofFloored : (Lnet/minecraft/util/math/Position;)Lnet/minecraft/util/math/BlockPos;
/*     */     //   209: astore #11
/*     */     //   211: aload #5
/*     */     //   213: invokevirtual getCustomSpawnRules : ()Ljava/util/Optional;
/*     */     //   216: invokevirtual isPresent : ()Z
/*     */     //   219: ifeq -> 292
/*     */     //   222: aload #9
/*     */     //   224: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   227: checkcast net/minecraft/entity/EntityType
/*     */     //   230: invokevirtual getSpawnGroup : ()Lnet/minecraft/entity/SpawnGroup;
/*     */     //   233: invokevirtual isPeaceful : ()Z
/*     */     //   236: ifne -> 257
/*     */     //   239: aload_1
/*     */     //   240: invokevirtual getDifficulty : ()Lnet/minecraft/world/Difficulty;
/*     */     //   243: getstatic net/minecraft/world/Difficulty.PEACEFUL : Lnet/minecraft/world/Difficulty;
/*     */     //   246: if_acmpne -> 257
/*     */     //   249: aload #7
/*     */     //   251: invokevirtual close : ()V
/*     */     //   254: goto -> 720
/*     */     //   257: aload #5
/*     */     //   259: invokevirtual getCustomSpawnRules : ()Ljava/util/Optional;
/*     */     //   262: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   265: checkcast net/minecraft/block/spawner/MobSpawnerEntry$CustomSpawnRules
/*     */     //   268: astore #12
/*     */     //   270: aload #12
/*     */     //   272: aload #11
/*     */     //   274: aload_1
/*     */     //   275: invokevirtual canSpawn : (Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/server/world/ServerWorld;)Z
/*     */     //   278: ifne -> 289
/*     */     //   281: aload #7
/*     */     //   283: invokevirtual close : ()V
/*     */     //   286: goto -> 720
/*     */     //   289: goto -> 324
/*     */     //   292: aload #9
/*     */     //   294: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   297: checkcast net/minecraft/entity/EntityType
/*     */     //   300: aload_1
/*     */     //   301: getstatic net/minecraft/entity/SpawnReason.SPAWNER : Lnet/minecraft/entity/SpawnReason;
/*     */     //   304: aload #11
/*     */     //   306: aload_1
/*     */     //   307: invokevirtual getRandom : ()Lnet/minecraft/util/math/random/Random;
/*     */     //   310: invokestatic canSpawn : (Lnet/minecraft/entity/EntityType;Lnet/minecraft/world/ServerWorldAccess;Lnet/minecraft/entity/SpawnReason;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/random/Random;)Z
/*     */     //   313: ifne -> 324
/*     */     //   316: aload #7
/*     */     //   318: invokevirtual close : ()V
/*     */     //   321: goto -> 720
/*     */     //   324: aload #8
/*     */     //   326: aload_1
/*     */     //   327: getstatic net/minecraft/entity/SpawnReason.SPAWNER : Lnet/minecraft/entity/SpawnReason;
/*     */     //   330: aload #10
/*     */     //   332: <illegal opcode> apply : (Lnet/minecraft/util/math/Vec3d;)Ljava/util/function/Function;
/*     */     //   337: invokestatic loadEntityWithPassengers : (Lnet/minecraft/storage/ReadView;Lnet/minecraft/world/World;Lnet/minecraft/entity/SpawnReason;Ljava/util/function/Function;)Lnet/minecraft/entity/Entity;
/*     */     //   340: astore #12
/*     */     //   342: aload #12
/*     */     //   344: ifnonnull -> 359
/*     */     //   347: aload_0
/*     */     //   348: aload_1
/*     */     //   349: aload_2
/*     */     //   350: invokevirtual updateSpawns : (Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)V
/*     */     //   353: aload #7
/*     */     //   355: invokevirtual close : ()V
/*     */     //   358: return
/*     */     //   359: aload_1
/*     */     //   360: aload #12
/*     */     //   362: invokevirtual getClass : ()Ljava/lang/Class;
/*     */     //   365: invokestatic equals : (Ljava/lang/Class;)Lnet/minecraft/util/TypeFilter;
/*     */     //   368: new net/minecraft/util/math/Box
/*     */     //   371: dup
/*     */     //   372: aload_2
/*     */     //   373: invokevirtual getX : ()I
/*     */     //   376: i2d
/*     */     //   377: aload_2
/*     */     //   378: invokevirtual getY : ()I
/*     */     //   381: i2d
/*     */     //   382: aload_2
/*     */     //   383: invokevirtual getZ : ()I
/*     */     //   386: i2d
/*     */     //   387: aload_2
/*     */     //   388: invokevirtual getX : ()I
/*     */     //   391: iconst_1
/*     */     //   392: iadd
/*     */     //   393: i2d
/*     */     //   394: aload_2
/*     */     //   395: invokevirtual getY : ()I
/*     */     //   398: iconst_1
/*     */     //   399: iadd
/*     */     //   400: i2d
/*     */     //   401: aload_2
/*     */     //   402: invokevirtual getZ : ()I
/*     */     //   405: iconst_1
/*     */     //   406: iadd
/*     */     //   407: i2d
/*     */     //   408: invokespecial <init> : (DDDDDD)V
/*     */     //   411: aload_0
/*     */     //   412: getfield spawnRange : I
/*     */     //   415: i2d
/*     */     //   416: invokevirtual expand : (D)Lnet/minecraft/util/math/Box;
/*     */     //   419: getstatic net/minecraft/predicate/entity/EntityPredicates.EXCEPT_SPECTATOR : Ljava/util/function/Predicate;
/*     */     //   422: invokevirtual getEntitiesByType : (Lnet/minecraft/util/TypeFilter;Lnet/minecraft/util/math/Box;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   425: invokeinterface size : ()I
/*     */     //   430: istore #13
/*     */     //   432: iload #13
/*     */     //   434: aload_0
/*     */     //   435: getfield maxNearbyEntities : I
/*     */     //   438: if_icmplt -> 453
/*     */     //   441: aload_0
/*     */     //   442: aload_1
/*     */     //   443: aload_2
/*     */     //   444: invokevirtual updateSpawns : (Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)V
/*     */     //   447: aload #7
/*     */     //   449: invokevirtual close : ()V
/*     */     //   452: return
/*     */     //   453: aload #12
/*     */     //   455: aload #12
/*     */     //   457: invokevirtual getX : ()D
/*     */     //   460: aload #12
/*     */     //   462: invokevirtual getY : ()D
/*     */     //   465: aload #12
/*     */     //   467: invokevirtual getZ : ()D
/*     */     //   470: aload #4
/*     */     //   472: invokeinterface nextFloat : ()F
/*     */     //   477: ldc_w 360.0
/*     */     //   480: fmul
/*     */     //   481: fconst_0
/*     */     //   482: invokevirtual refreshPositionAndAngles : (DDDFF)V
/*     */     //   485: aload #12
/*     */     //   487: instanceof net/minecraft/entity/mob/MobEntity
/*     */     //   490: ifeq -> 631
/*     */     //   493: aload #12
/*     */     //   495: checkcast net/minecraft/entity/mob/MobEntity
/*     */     //   498: astore #14
/*     */     //   500: aload #5
/*     */     //   502: invokevirtual getCustomSpawnRules : ()Ljava/util/Optional;
/*     */     //   505: invokevirtual isEmpty : ()Z
/*     */     //   508: ifeq -> 531
/*     */     //   511: aload #14
/*     */     //   513: aload_1
/*     */     //   514: getstatic net/minecraft/entity/SpawnReason.SPAWNER : Lnet/minecraft/entity/SpawnReason;
/*     */     //   517: invokevirtual canSpawn : (Lnet/minecraft/world/WorldAccess;Lnet/minecraft/entity/SpawnReason;)Z
/*     */     //   520: ifne -> 531
/*     */     //   523: aload #7
/*     */     //   525: invokevirtual close : ()V
/*     */     //   528: goto -> 720
/*     */     //   531: aload #14
/*     */     //   533: aload_1
/*     */     //   534: invokevirtual canSpawn : (Lnet/minecraft/world/WorldView;)Z
/*     */     //   537: ifne -> 548
/*     */     //   540: aload #7
/*     */     //   542: invokevirtual close : ()V
/*     */     //   545: goto -> 720
/*     */     //   548: aload #5
/*     */     //   550: invokevirtual getNbt : ()Lnet/minecraft/nbt/NbtCompound;
/*     */     //   553: invokevirtual getSize : ()I
/*     */     //   556: iconst_1
/*     */     //   557: if_icmpne -> 580
/*     */     //   560: aload #5
/*     */     //   562: invokevirtual getNbt : ()Lnet/minecraft/nbt/NbtCompound;
/*     */     //   565: ldc 'id'
/*     */     //   567: invokevirtual getString : (Ljava/lang/String;)Ljava/util/Optional;
/*     */     //   570: invokevirtual isPresent : ()Z
/*     */     //   573: ifeq -> 580
/*     */     //   576: iconst_1
/*     */     //   577: goto -> 581
/*     */     //   580: iconst_0
/*     */     //   581: istore #15
/*     */     //   583: iload #15
/*     */     //   585: ifeq -> 611
/*     */     //   588: aload #12
/*     */     //   590: checkcast net/minecraft/entity/mob/MobEntity
/*     */     //   593: aload_1
/*     */     //   594: aload_1
/*     */     //   595: aload #12
/*     */     //   597: invokevirtual getBlockPos : ()Lnet/minecraft/util/math/BlockPos;
/*     */     //   600: invokevirtual getLocalDifficulty : (Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/world/LocalDifficulty;
/*     */     //   603: getstatic net/minecraft/entity/SpawnReason.SPAWNER : Lnet/minecraft/entity/SpawnReason;
/*     */     //   606: aconst_null
/*     */     //   607: invokevirtual initialize : (Lnet/minecraft/world/ServerWorldAccess;Lnet/minecraft/world/LocalDifficulty;Lnet/minecraft/entity/SpawnReason;Lnet/minecraft/entity/EntityData;)Lnet/minecraft/entity/EntityData;
/*     */     //   610: pop
/*     */     //   611: aload #5
/*     */     //   613: invokevirtual getEquipment : ()Ljava/util/Optional;
/*     */     //   616: aload #14
/*     */     //   618: dup
/*     */     //   619: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   622: pop
/*     */     //   623: <illegal opcode> accept : (Lnet/minecraft/entity/mob/MobEntity;)Ljava/util/function/Consumer;
/*     */     //   628: invokevirtual ifPresent : (Ljava/util/function/Consumer;)V
/*     */     //   631: aload_1
/*     */     //   632: aload #12
/*     */     //   634: invokevirtual spawnNewEntityAndPassengers : (Lnet/minecraft/entity/Entity;)Z
/*     */     //   637: ifne -> 652
/*     */     //   640: aload_0
/*     */     //   641: aload_1
/*     */     //   642: aload_2
/*     */     //   643: invokevirtual updateSpawns : (Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)V
/*     */     //   646: aload #7
/*     */     //   648: invokevirtual close : ()V
/*     */     //   651: return
/*     */     //   652: aload_1
/*     */     //   653: sipush #2004
/*     */     //   656: aload_2
/*     */     //   657: iconst_0
/*     */     //   658: invokevirtual syncWorldEvent : (ILnet/minecraft/util/math/BlockPos;I)V
/*     */     //   661: aload_1
/*     */     //   662: aload #12
/*     */     //   664: getstatic net/minecraft/world/event/GameEvent.ENTITY_PLACE : Lnet/minecraft/registry/entry/RegistryEntry$Reference;
/*     */     //   667: aload #11
/*     */     //   669: invokevirtual emitGameEvent : (Lnet/minecraft/entity/Entity;Lnet/minecraft/registry/entry/RegistryEntry;Lnet/minecraft/util/math/BlockPos;)V
/*     */     //   672: aload #12
/*     */     //   674: instanceof net/minecraft/entity/mob/MobEntity
/*     */     //   677: ifeq -> 688
/*     */     //   680: aload #12
/*     */     //   682: checkcast net/minecraft/entity/mob/MobEntity
/*     */     //   685: invokevirtual playSpawnEffects : ()V
/*     */     //   688: iconst_1
/*     */     //   689: istore_3
/*     */     //   690: aload #7
/*     */     //   692: invokevirtual close : ()V
/*     */     //   695: goto -> 720
/*     */     //   698: astore #8
/*     */     //   700: aload #7
/*     */     //   702: invokevirtual close : ()V
/*     */     //   705: goto -> 717
/*     */     //   708: astore #9
/*     */     //   710: aload #8
/*     */     //   712: aload #9
/*     */     //   714: invokevirtual addSuppressed : (Ljava/lang/Throwable;)V
/*     */     //   717: aload #8
/*     */     //   719: athrow
/*     */     //   720: iinc #6, 1
/*     */     //   723: goto -> 63
/*     */     //   726: iload_3
/*     */     //   727: ifeq -> 736
/*     */     //   730: aload_0
/*     */     //   731: aload_1
/*     */     //   732: aload_2
/*     */     //   733: invokevirtual updateSpawns : (Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)V
/*     */     //   736: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #87	-> 0
/*     */     //   #188	-> 9
/*     */     //   #88	-> 10
/*     */     //   #89	-> 18
/*     */     //   #92	-> 24
/*     */     //   #93	-> 31
/*     */     //   #188	-> 41
/*     */     //   #95	-> 42
/*     */     //   #96	-> 44
/*     */     //   #97	-> 50
/*     */     //   #99	-> 60
/*     */     //   #100	-> 72
/*     */     //   #101	-> 90
/*     */     //   #102	-> 106
/*     */     //   #103	-> 113
/*     */     //   #104	-> 121
/*     */     //   #105	-> 132
/*     */     //   #109	-> 133
/*     */     //   #116	-> 163
/*     */     //   #117	-> 204
/*     */     //   #118	-> 211
/*     */     //   #119	-> 222
/*     */     //   #123	-> 257
/*     */     //   #124	-> 270
/*     */     //   #127	-> 292
/*     */     //   #131	-> 324
/*     */     //   #135	-> 342
/*     */     //   #136	-> 347
/*     */     //   #137	-> 358
/*     */     //   #140	-> 359
/*     */     //   #146	-> 432
/*     */     //   #147	-> 441
/*     */     //   #148	-> 452
/*     */     //   #151	-> 453
/*     */     //   #152	-> 485
/*     */     //   #153	-> 500
/*     */     //   #153	-> 531
/*     */     //   #157	-> 548
/*     */     //   #158	-> 583
/*     */     //   #159	-> 588
/*     */     //   #162	-> 611
/*     */     //   #165	-> 631
/*     */     //   #166	-> 640
/*     */     //   #167	-> 651
/*     */     //   #170	-> 652
/*     */     //   #171	-> 661
/*     */     //   #172	-> 672
/*     */     //   #173	-> 680
/*     */     //   #176	-> 688
/*     */     //   #100	-> 698
/*     */     //   #99	-> 720
/*     */     //   #181	-> 726
/*     */     //   #182	-> 730
/*     */     //   #185	-> 736
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	737	0	this	Lnet/minecraft/block/spawner/MobSpawnerLogic;
/*     */     //   0	737	1	world	Lnet/minecraft/server/world/ServerWorld;
/*     */     //   0	737	2	pos	Lnet/minecraft/util/math/BlockPos;
/*     */     //   44	693	3	bl	Z
/*     */     //   50	687	4	random	Lnet/minecraft/util/math/random/Random;
/*     */     //   60	677	5	mobSpawnerEntry	Lnet/minecraft/block/spawner/MobSpawnerEntry;
/*     */     //   63	663	6	i	I
/*     */     //   90	630	7	logging	Lnet/minecraft/util/ErrorReporter$Logging;
/*     */     //   106	584	8	readView	Lnet/minecraft/storage/ReadView;
/*     */     //   113	577	9	optional	Ljava/util/Optional;
/*     */     //   163	527	10	vec3d	Lnet/minecraft/util/math/Vec3d;
/*     */     //   211	479	11	blockPos	Lnet/minecraft/util/math/BlockPos;
/*     */     //   270	19	12	customSpawnRules	Lnet/minecraft/block/spawner/MobSpawnerEntry$CustomSpawnRules;
/*     */     //   342	348	12	entity	Lnet/minecraft/entity/Entity;
/*     */     //   432	258	13	j	I
/*     */     //   500	131	14	mobEntity	Lnet/minecraft/entity/mob/MobEntity;
/*     */     //   583	48	15	bl2	Z
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   113	577	9	optional	Ljava/util/Optional<Lnet/minecraft/entity/EntityType<*>;>;
/*     */     // Exception table:
/*     */     //   from	to	target	type
/*     */     //   90	127	698	java/lang/Throwable
/*     */     //   133	196	698	java/lang/Throwable
/*     */     //   204	249	698	java/lang/Throwable
/*     */     //   257	281	698	java/lang/Throwable
/*     */     //   289	316	698	java/lang/Throwable
/*     */     //   324	353	698	java/lang/Throwable
/*     */     //   359	447	698	java/lang/Throwable
/*     */     //   453	523	698	java/lang/Throwable
/*     */     //   531	540	698	java/lang/Throwable
/*     */     //   548	646	698	java/lang/Throwable
/*     */     //   652	690	698	java/lang/Throwable
/*     */     //   700	705	708	java/lang/Throwable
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
/*     */   private void updateSpawns(World world, BlockPos pos) {
/* 191 */     Random random = world.random;
/* 192 */     if (this.maxSpawnDelay <= this.minSpawnDelay) {
/* 193 */       this.spawnDelay = this.minSpawnDelay;
/*     */     } else {
/* 195 */       this.spawnDelay = this.minSpawnDelay + random.nextInt(this.maxSpawnDelay - this.minSpawnDelay);
/*     */     } 
/*     */     
/* 198 */     this.spawnPotentials.getOrEmpty(random).ifPresent(spawnPotential -> setSpawnEntry(world, blockPos, spawnPotential));
/* 199 */     sendStatus(world, pos, 1);
/*     */   }
/*     */   
/*     */   public void readData(@Nullable World world, BlockPos pos, ReadView view) {
/* 203 */     this.spawnDelay = view.getShort("Delay", (short)20);
/* 204 */     view.read("SpawnData", MobSpawnerEntry.CODEC).ifPresent(mobSpawnerEntry -> setSpawnEntry(world, blockPos, mobSpawnerEntry));
/* 205 */     this
/* 206 */       .spawnPotentials = view.read("SpawnPotentials", MobSpawnerEntry.DATA_POOL_CODEC).orElseGet(() -> Pool.of((this.spawnEntry != null) ? this.spawnEntry : new MobSpawnerEntry()));
/* 207 */     this.minSpawnDelay = view.getInt("MinSpawnDelay", 200);
/* 208 */     this.maxSpawnDelay = view.getInt("MaxSpawnDelay", 800);
/* 209 */     this.spawnCount = view.getInt("SpawnCount", 4);
/* 210 */     this.maxNearbyEntities = view.getInt("MaxNearbyEntities", 6);
/* 211 */     this.requiredPlayerRange = view.getInt("RequiredPlayerRange", 16);
/* 212 */     this.spawnRange = view.getInt("SpawnRange", 4);
/* 213 */     this.renderedEntity = null;
/*     */   }
/*     */   
/*     */   public void writeData(WriteView view) {
/* 217 */     view.putShort("Delay", (short)this.spawnDelay);
/* 218 */     view.putShort("MinSpawnDelay", (short)this.minSpawnDelay);
/* 219 */     view.putShort("MaxSpawnDelay", (short)this.maxSpawnDelay);
/* 220 */     view.putShort("SpawnCount", (short)this.spawnCount);
/* 221 */     view.putShort("MaxNearbyEntities", (short)this.maxNearbyEntities);
/* 222 */     view.putShort("RequiredPlayerRange", (short)this.requiredPlayerRange);
/* 223 */     view.putShort("SpawnRange", (short)this.spawnRange);
/* 224 */     view.putNullable("SpawnData", MobSpawnerEntry.CODEC, this.spawnEntry);
/* 225 */     view.put("SpawnPotentials", MobSpawnerEntry.DATA_POOL_CODEC, this.spawnPotentials);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Entity getRenderedEntity(World world, BlockPos pos) {
/* 230 */     if (this.renderedEntity == null) {
/* 231 */       NbtCompound nbtCompound = getSpawnEntry(world, world.getRandom(), pos).getNbt();
/* 232 */       if (nbtCompound.getString("id").isEmpty()) {
/* 233 */         return null;
/*     */       }
/*     */       
/* 236 */       this.renderedEntity = EntityType.loadEntityWithPassengers(nbtCompound, world, SpawnReason.SPAWNER, Function.identity());
/* 237 */       if (nbtCompound.getSize() != 1 || this.renderedEntity instanceof net.minecraft.entity.mob.MobEntity);
/*     */     } 
/*     */ 
/*     */     
/* 241 */     return this.renderedEntity;
/*     */   }
/*     */   
/*     */   public boolean handleStatus(World world, int status) {
/* 245 */     if (status == 1) {
/* 246 */       if (world.isClient) {
/* 247 */         this.spawnDelay = this.minSpawnDelay;
/*     */       }
/*     */       
/* 250 */       return true;
/*     */     } 
/* 252 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setSpawnEntry(@Nullable World world, BlockPos pos, MobSpawnerEntry spawnEntry) {
/* 257 */     this.spawnEntry = spawnEntry;
/*     */   }
/*     */   
/*     */   private MobSpawnerEntry getSpawnEntry(@Nullable World world, Random random, BlockPos pos) {
/* 261 */     if (this.spawnEntry != null) {
/* 262 */       return this.spawnEntry;
/*     */     }
/* 264 */     setSpawnEntry(world, pos, this.spawnPotentials.getOrEmpty(random).orElseGet(MobSpawnerEntry::new));
/* 265 */     return this.spawnEntry;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double getRotation() {
/* 272 */     return this.rotation;
/*     */   }
/*     */   
/*     */   public double getLastRotation() {
/* 276 */     return this.lastRotation;
/*     */   }
/*     */   
/*     */   public abstract void sendStatus(World paramWorld, BlockPos paramBlockPos, int paramInt);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\spawner\MobSpawnerLogic.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */