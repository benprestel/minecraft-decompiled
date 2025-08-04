/*     */ package net.minecraft.server.network;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Streams;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.Leashable;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.TrackedPosition;
/*     */ import net.minecraft.entity.attribute.EntityAttributeInstance;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.vehicle.ExperimentalMinecartController;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntitiesDestroyS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntityAttachS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntityAttributesS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntityEquipmentUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntityPassengersSetS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntityTrackerUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.MoveMinecartAlongTrackS2CPacket;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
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
/*     */ public class EntityTrackerEntry
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int field_29767 = 1;
/*     */   private static final double field_44988 = 7.62939453125E-6D;
/*     */   public static final int field_44987 = 60;
/*     */   private static final int field_44989 = 400;
/*     */   private final ServerWorld world;
/*     */   private final Entity entity;
/*     */   private final int tickInterval;
/*     */   private final boolean alwaysUpdateVelocity;
/*     */   private final Consumer<Packet<?>> watchingSender;
/*     */   private final BiConsumer<Packet<?>, List<UUID>> filteredWatchingSender;
/*     */   private final TrackedPosition trackedPos;
/*     */   private byte lastYaw;
/*     */   private byte lastPitch;
/*     */   private byte lastHeadYaw;
/*     */   private Vec3d velocity;
/*     */   private int trackingTick;
/*     */   private int updatesWithoutVehicle;
/*     */   private List<Entity> lastPassengers;
/*     */   private boolean hadVehicle;
/*     */   private boolean lastOnGround;
/*     */   @Nullable
/*     */   private List<DataTracker.SerializedEntry<?>> changedEntries;
/*     */   
/*     */   public EntityTrackerEntry(ServerWorld world, Entity entity, int tickInterval, boolean alwaysUpdateVelocity, Consumer<Packet<?>> watchingSender, BiConsumer<Packet<?>, List<UUID>> filteredWatchingSender) {
/*  87 */     this.trackedPos = new TrackedPosition(); this.lastPassengers = Collections.emptyList(); this.world = world;
/*  88 */     this.watchingSender = watchingSender;
/*  89 */     this.entity = entity;
/*  90 */     this.tickInterval = tickInterval;
/*  91 */     this.alwaysUpdateVelocity = alwaysUpdateVelocity;
/*  92 */     this.filteredWatchingSender = filteredWatchingSender;
/*  93 */     this.trackedPos.setPos(entity.getSyncedPos());
/*  94 */     this.velocity = entity.getVelocity();
/*  95 */     this.lastYaw = MathHelper.packDegrees(entity.getYaw());
/*  96 */     this.lastPitch = MathHelper.packDegrees(entity.getPitch());
/*  97 */     this.lastHeadYaw = MathHelper.packDegrees(entity.getHeadYaw());
/*  98 */     this.lastOnGround = entity.isOnGround();
/*  99 */     this.changedEntries = entity.getDataTracker().getChangedEntries();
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
/*     */   public void tick() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   4: invokevirtual getPassengerList : ()Ljava/util/List;
/*     */     //   7: astore_1
/*     */     //   8: aload_1
/*     */     //   9: aload_0
/*     */     //   10: getfield lastPassengers : Ljava/util/List;
/*     */     //   13: invokeinterface equals : (Ljava/lang/Object;)Z
/*     */     //   18: ifne -> 68
/*     */     //   21: aload_0
/*     */     //   22: aload_1
/*     */     //   23: invokevirtual streamChangedPassengers : (Ljava/util/List;)Ljava/util/stream/Stream;
/*     */     //   26: <illegal opcode> apply : ()Ljava/util/function/Function;
/*     */     //   31: invokeinterface map : (Ljava/util/function/Function;)Ljava/util/stream/Stream;
/*     */     //   36: invokeinterface toList : ()Ljava/util/List;
/*     */     //   41: astore_2
/*     */     //   42: aload_0
/*     */     //   43: getfield filteredWatchingSender : Ljava/util/function/BiConsumer;
/*     */     //   46: new net/minecraft/network/packet/s2c/play/EntityPassengersSetS2CPacket
/*     */     //   49: dup
/*     */     //   50: aload_0
/*     */     //   51: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   54: invokespecial <init> : (Lnet/minecraft/entity/Entity;)V
/*     */     //   57: aload_2
/*     */     //   58: invokeinterface accept : (Ljava/lang/Object;Ljava/lang/Object;)V
/*     */     //   63: aload_0
/*     */     //   64: aload_1
/*     */     //   65: putfield lastPassengers : Ljava/util/List;
/*     */     //   68: aload_0
/*     */     //   69: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   72: astore_3
/*     */     //   73: aload_3
/*     */     //   74: instanceof net/minecraft/entity/decoration/ItemFrameEntity
/*     */     //   77: ifeq -> 215
/*     */     //   80: aload_3
/*     */     //   81: checkcast net/minecraft/entity/decoration/ItemFrameEntity
/*     */     //   84: astore_2
/*     */     //   85: aload_0
/*     */     //   86: getfield trackingTick : I
/*     */     //   89: bipush #10
/*     */     //   91: irem
/*     */     //   92: ifne -> 215
/*     */     //   95: aload_2
/*     */     //   96: invokevirtual getHeldItemStack : ()Lnet/minecraft/item/ItemStack;
/*     */     //   99: astore_3
/*     */     //   100: aload_3
/*     */     //   101: invokevirtual getItem : ()Lnet/minecraft/item/Item;
/*     */     //   104: instanceof net/minecraft/item/FilledMapItem
/*     */     //   107: ifeq -> 211
/*     */     //   110: aload_3
/*     */     //   111: getstatic net/minecraft/component/DataComponentTypes.MAP_ID : Lnet/minecraft/component/ComponentType;
/*     */     //   114: invokevirtual get : (Lnet/minecraft/component/ComponentType;)Ljava/lang/Object;
/*     */     //   117: checkcast net/minecraft/component/type/MapIdComponent
/*     */     //   120: astore #4
/*     */     //   122: aload #4
/*     */     //   124: aload_0
/*     */     //   125: getfield world : Lnet/minecraft/server/world/ServerWorld;
/*     */     //   128: invokestatic getMapState : (Lnet/minecraft/component/type/MapIdComponent;Lnet/minecraft/world/World;)Lnet/minecraft/item/map/MapState;
/*     */     //   131: astore #5
/*     */     //   133: aload #5
/*     */     //   135: ifnull -> 211
/*     */     //   138: aload_0
/*     */     //   139: getfield world : Lnet/minecraft/server/world/ServerWorld;
/*     */     //   142: invokevirtual getPlayers : ()Ljava/util/List;
/*     */     //   145: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   150: astore #6
/*     */     //   152: aload #6
/*     */     //   154: invokeinterface hasNext : ()Z
/*     */     //   159: ifeq -> 211
/*     */     //   162: aload #6
/*     */     //   164: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   169: checkcast net/minecraft/server/network/ServerPlayerEntity
/*     */     //   172: astore #7
/*     */     //   174: aload #5
/*     */     //   176: aload #7
/*     */     //   178: aload_3
/*     */     //   179: invokevirtual update : (Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/item/ItemStack;)V
/*     */     //   182: aload #5
/*     */     //   184: aload #4
/*     */     //   186: aload #7
/*     */     //   188: invokevirtual getPlayerMarkerPacket : (Lnet/minecraft/component/type/MapIdComponent;Lnet/minecraft/entity/player/PlayerEntity;)Lnet/minecraft/network/packet/Packet;
/*     */     //   191: astore #8
/*     */     //   193: aload #8
/*     */     //   195: ifnull -> 208
/*     */     //   198: aload #7
/*     */     //   200: getfield networkHandler : Lnet/minecraft/server/network/ServerPlayNetworkHandler;
/*     */     //   203: aload #8
/*     */     //   205: invokevirtual sendPacket : (Lnet/minecraft/network/packet/Packet;)V
/*     */     //   208: goto -> 152
/*     */     //   211: aload_0
/*     */     //   212: invokevirtual syncEntityData : ()V
/*     */     //   215: aload_0
/*     */     //   216: getfield trackingTick : I
/*     */     //   219: aload_0
/*     */     //   220: getfield tickInterval : I
/*     */     //   223: irem
/*     */     //   224: ifeq -> 250
/*     */     //   227: aload_0
/*     */     //   228: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   231: getfield velocityDirty : Z
/*     */     //   234: ifne -> 250
/*     */     //   237: aload_0
/*     */     //   238: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   241: invokevirtual getDataTracker : ()Lnet/minecraft/entity/data/DataTracker;
/*     */     //   244: invokevirtual isDirty : ()Z
/*     */     //   247: ifeq -> 1152
/*     */     //   250: aload_0
/*     */     //   251: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   254: invokevirtual getYaw : ()F
/*     */     //   257: invokestatic packDegrees : (F)B
/*     */     //   260: istore_2
/*     */     //   261: aload_0
/*     */     //   262: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   265: invokevirtual getPitch : ()F
/*     */     //   268: invokestatic packDegrees : (F)B
/*     */     //   271: istore_3
/*     */     //   272: iload_2
/*     */     //   273: aload_0
/*     */     //   274: getfield lastYaw : B
/*     */     //   277: isub
/*     */     //   278: invokestatic abs : (I)I
/*     */     //   281: iconst_1
/*     */     //   282: if_icmpge -> 298
/*     */     //   285: iload_3
/*     */     //   286: aload_0
/*     */     //   287: getfield lastPitch : B
/*     */     //   290: isub
/*     */     //   291: invokestatic abs : (I)I
/*     */     //   294: iconst_1
/*     */     //   295: if_icmplt -> 302
/*     */     //   298: iconst_1
/*     */     //   299: goto -> 303
/*     */     //   302: iconst_0
/*     */     //   303: istore #4
/*     */     //   305: aload_0
/*     */     //   306: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   309: invokevirtual hasVehicle : ()Z
/*     */     //   312: ifeq -> 388
/*     */     //   315: iload #4
/*     */     //   317: ifeq -> 362
/*     */     //   320: aload_0
/*     */     //   321: getfield watchingSender : Ljava/util/function/Consumer;
/*     */     //   324: new net/minecraft/network/packet/s2c/play/EntityS2CPacket$Rotate
/*     */     //   327: dup
/*     */     //   328: aload_0
/*     */     //   329: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   332: invokevirtual getId : ()I
/*     */     //   335: iload_2
/*     */     //   336: iload_3
/*     */     //   337: aload_0
/*     */     //   338: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   341: invokevirtual isOnGround : ()Z
/*     */     //   344: invokespecial <init> : (IBBZ)V
/*     */     //   347: invokeinterface accept : (Ljava/lang/Object;)V
/*     */     //   352: aload_0
/*     */     //   353: iload_2
/*     */     //   354: putfield lastYaw : B
/*     */     //   357: aload_0
/*     */     //   358: iload_3
/*     */     //   359: putfield lastPitch : B
/*     */     //   362: aload_0
/*     */     //   363: getfield trackedPos : Lnet/minecraft/entity/TrackedPosition;
/*     */     //   366: aload_0
/*     */     //   367: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   370: invokevirtual getSyncedPos : ()Lnet/minecraft/util/math/Vec3d;
/*     */     //   373: invokevirtual setPos : (Lnet/minecraft/util/math/Vec3d;)V
/*     */     //   376: aload_0
/*     */     //   377: invokevirtual syncEntityData : ()V
/*     */     //   380: aload_0
/*     */     //   381: iconst_1
/*     */     //   382: putfield hadVehicle : Z
/*     */     //   385: goto -> 1090
/*     */     //   388: aload_0
/*     */     //   389: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   392: astore #7
/*     */     //   394: aload #7
/*     */     //   396: instanceof net/minecraft/entity/vehicle/AbstractMinecartEntity
/*     */     //   399: ifeq -> 444
/*     */     //   402: aload #7
/*     */     //   404: checkcast net/minecraft/entity/vehicle/AbstractMinecartEntity
/*     */     //   407: astore #5
/*     */     //   409: aload #5
/*     */     //   411: invokevirtual getController : ()Lnet/minecraft/entity/vehicle/MinecartController;
/*     */     //   414: astore #7
/*     */     //   416: aload #7
/*     */     //   418: instanceof net/minecraft/entity/vehicle/ExperimentalMinecartController
/*     */     //   421: ifeq -> 444
/*     */     //   424: aload #7
/*     */     //   426: checkcast net/minecraft/entity/vehicle/ExperimentalMinecartController
/*     */     //   429: astore #6
/*     */     //   431: aload_0
/*     */     //   432: aload #6
/*     */     //   434: iload_2
/*     */     //   435: iload_3
/*     */     //   436: iload #4
/*     */     //   438: invokevirtual tickExperimentalMinecart : (Lnet/minecraft/entity/vehicle/ExperimentalMinecartController;BBZ)V
/*     */     //   441: goto -> 1090
/*     */     //   444: aload_0
/*     */     //   445: dup
/*     */     //   446: getfield updatesWithoutVehicle : I
/*     */     //   449: iconst_1
/*     */     //   450: iadd
/*     */     //   451: putfield updatesWithoutVehicle : I
/*     */     //   454: aload_0
/*     */     //   455: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   458: invokevirtual getSyncedPos : ()Lnet/minecraft/util/math/Vec3d;
/*     */     //   461: astore #7
/*     */     //   463: aload_0
/*     */     //   464: getfield trackedPos : Lnet/minecraft/entity/TrackedPosition;
/*     */     //   467: aload #7
/*     */     //   469: invokevirtual subtract : (Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/Vec3d;
/*     */     //   472: invokevirtual lengthSquared : ()D
/*     */     //   475: ldc2_w 7.62939453125E-6
/*     */     //   478: dcmpl
/*     */     //   479: iflt -> 486
/*     */     //   482: iconst_1
/*     */     //   483: goto -> 487
/*     */     //   486: iconst_0
/*     */     //   487: istore #8
/*     */     //   489: aconst_null
/*     */     //   490: astore #9
/*     */     //   492: iload #8
/*     */     //   494: ifne -> 507
/*     */     //   497: aload_0
/*     */     //   498: getfield trackingTick : I
/*     */     //   501: bipush #60
/*     */     //   503: irem
/*     */     //   504: ifne -> 511
/*     */     //   507: iconst_1
/*     */     //   508: goto -> 512
/*     */     //   511: iconst_0
/*     */     //   512: istore #10
/*     */     //   514: iconst_0
/*     */     //   515: istore #11
/*     */     //   517: iconst_0
/*     */     //   518: istore #12
/*     */     //   520: aload_0
/*     */     //   521: getfield trackedPos : Lnet/minecraft/entity/TrackedPosition;
/*     */     //   524: aload #7
/*     */     //   526: invokevirtual getDeltaX : (Lnet/minecraft/util/math/Vec3d;)J
/*     */     //   529: lstore #13
/*     */     //   531: aload_0
/*     */     //   532: getfield trackedPos : Lnet/minecraft/entity/TrackedPosition;
/*     */     //   535: aload #7
/*     */     //   537: invokevirtual getDeltaY : (Lnet/minecraft/util/math/Vec3d;)J
/*     */     //   540: lstore #15
/*     */     //   542: aload_0
/*     */     //   543: getfield trackedPos : Lnet/minecraft/entity/TrackedPosition;
/*     */     //   546: aload #7
/*     */     //   548: invokevirtual getDeltaZ : (Lnet/minecraft/util/math/Vec3d;)J
/*     */     //   551: lstore #17
/*     */     //   553: lload #13
/*     */     //   555: ldc2_w -32768
/*     */     //   558: lcmp
/*     */     //   559: iflt -> 607
/*     */     //   562: lload #13
/*     */     //   564: ldc2_w 32767
/*     */     //   567: lcmp
/*     */     //   568: ifgt -> 607
/*     */     //   571: lload #15
/*     */     //   573: ldc2_w -32768
/*     */     //   576: lcmp
/*     */     //   577: iflt -> 607
/*     */     //   580: lload #15
/*     */     //   582: ldc2_w 32767
/*     */     //   585: lcmp
/*     */     //   586: ifgt -> 607
/*     */     //   589: lload #17
/*     */     //   591: ldc2_w -32768
/*     */     //   594: lcmp
/*     */     //   595: iflt -> 607
/*     */     //   598: lload #17
/*     */     //   600: ldc2_w 32767
/*     */     //   603: lcmp
/*     */     //   604: ifle -> 611
/*     */     //   607: iconst_1
/*     */     //   608: goto -> 612
/*     */     //   611: iconst_0
/*     */     //   612: istore #19
/*     */     //   614: aload_0
/*     */     //   615: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   618: invokevirtual shouldAlwaysSyncAbsolute : ()Z
/*     */     //   621: ifne -> 660
/*     */     //   624: iload #19
/*     */     //   626: ifne -> 660
/*     */     //   629: aload_0
/*     */     //   630: getfield updatesWithoutVehicle : I
/*     */     //   633: sipush #400
/*     */     //   636: if_icmpgt -> 660
/*     */     //   639: aload_0
/*     */     //   640: getfield hadVehicle : Z
/*     */     //   643: ifne -> 660
/*     */     //   646: aload_0
/*     */     //   647: getfield lastOnGround : Z
/*     */     //   650: aload_0
/*     */     //   651: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   654: invokevirtual isOnGround : ()Z
/*     */     //   657: if_icmpeq -> 694
/*     */     //   660: aload_0
/*     */     //   661: aload_0
/*     */     //   662: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   665: invokevirtual isOnGround : ()Z
/*     */     //   668: putfield lastOnGround : Z
/*     */     //   671: aload_0
/*     */     //   672: iconst_0
/*     */     //   673: putfield updatesWithoutVehicle : I
/*     */     //   676: aload_0
/*     */     //   677: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   680: invokestatic create : (Lnet/minecraft/entity/Entity;)Lnet/minecraft/network/packet/s2c/play/EntityPositionSyncS2CPacket;
/*     */     //   683: astore #9
/*     */     //   685: iconst_1
/*     */     //   686: istore #11
/*     */     //   688: iconst_1
/*     */     //   689: istore #12
/*     */     //   691: goto -> 839
/*     */     //   694: iload #10
/*     */     //   696: ifeq -> 704
/*     */     //   699: iload #4
/*     */     //   701: ifne -> 714
/*     */     //   704: aload_0
/*     */     //   705: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   708: instanceof net/minecraft/entity/projectile/PersistentProjectileEntity
/*     */     //   711: ifeq -> 760
/*     */     //   714: new net/minecraft/network/packet/s2c/play/EntityS2CPacket$RotateAndMoveRelative
/*     */     //   717: dup
/*     */     //   718: aload_0
/*     */     //   719: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   722: invokevirtual getId : ()I
/*     */     //   725: lload #13
/*     */     //   727: l2i
/*     */     //   728: i2s
/*     */     //   729: lload #15
/*     */     //   731: l2i
/*     */     //   732: i2s
/*     */     //   733: lload #17
/*     */     //   735: l2i
/*     */     //   736: i2s
/*     */     //   737: iload_2
/*     */     //   738: iload_3
/*     */     //   739: aload_0
/*     */     //   740: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   743: invokevirtual isOnGround : ()Z
/*     */     //   746: invokespecial <init> : (ISSSBBZ)V
/*     */     //   749: astore #9
/*     */     //   751: iconst_1
/*     */     //   752: istore #11
/*     */     //   754: iconst_1
/*     */     //   755: istore #12
/*     */     //   757: goto -> 839
/*     */     //   760: iload #10
/*     */     //   762: ifeq -> 806
/*     */     //   765: new net/minecraft/network/packet/s2c/play/EntityS2CPacket$MoveRelative
/*     */     //   768: dup
/*     */     //   769: aload_0
/*     */     //   770: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   773: invokevirtual getId : ()I
/*     */     //   776: lload #13
/*     */     //   778: l2i
/*     */     //   779: i2s
/*     */     //   780: lload #15
/*     */     //   782: l2i
/*     */     //   783: i2s
/*     */     //   784: lload #17
/*     */     //   786: l2i
/*     */     //   787: i2s
/*     */     //   788: aload_0
/*     */     //   789: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   792: invokevirtual isOnGround : ()Z
/*     */     //   795: invokespecial <init> : (ISSSZ)V
/*     */     //   798: astore #9
/*     */     //   800: iconst_1
/*     */     //   801: istore #11
/*     */     //   803: goto -> 839
/*     */     //   806: iload #4
/*     */     //   808: ifeq -> 839
/*     */     //   811: new net/minecraft/network/packet/s2c/play/EntityS2CPacket$Rotate
/*     */     //   814: dup
/*     */     //   815: aload_0
/*     */     //   816: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   819: invokevirtual getId : ()I
/*     */     //   822: iload_2
/*     */     //   823: iload_3
/*     */     //   824: aload_0
/*     */     //   825: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   828: invokevirtual isOnGround : ()Z
/*     */     //   831: invokespecial <init> : (IBBZ)V
/*     */     //   834: astore #9
/*     */     //   836: iconst_1
/*     */     //   837: istore #12
/*     */     //   839: aload_0
/*     */     //   840: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   843: getfield velocityDirty : Z
/*     */     //   846: ifne -> 879
/*     */     //   849: aload_0
/*     */     //   850: getfield alwaysUpdateVelocity : Z
/*     */     //   853: ifne -> 879
/*     */     //   856: aload_0
/*     */     //   857: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   860: instanceof net/minecraft/entity/LivingEntity
/*     */     //   863: ifeq -> 1036
/*     */     //   866: aload_0
/*     */     //   867: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   870: checkcast net/minecraft/entity/LivingEntity
/*     */     //   873: invokevirtual isGliding : ()Z
/*     */     //   876: ifeq -> 1036
/*     */     //   879: aload_0
/*     */     //   880: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   883: invokevirtual getVelocity : ()Lnet/minecraft/util/math/Vec3d;
/*     */     //   886: astore #20
/*     */     //   888: aload #20
/*     */     //   890: aload_0
/*     */     //   891: getfield velocity : Lnet/minecraft/util/math/Vec3d;
/*     */     //   894: invokevirtual squaredDistanceTo : (Lnet/minecraft/util/math/Vec3d;)D
/*     */     //   897: dstore #21
/*     */     //   899: dload #21
/*     */     //   901: ldc2_w 1.0E-7
/*     */     //   904: dcmpl
/*     */     //   905: ifgt -> 925
/*     */     //   908: dload #21
/*     */     //   910: dconst_0
/*     */     //   911: dcmpl
/*     */     //   912: ifle -> 1036
/*     */     //   915: aload #20
/*     */     //   917: invokevirtual lengthSquared : ()D
/*     */     //   920: dconst_0
/*     */     //   921: dcmpl
/*     */     //   922: ifne -> 1036
/*     */     //   925: aload_0
/*     */     //   926: aload #20
/*     */     //   928: putfield velocity : Lnet/minecraft/util/math/Vec3d;
/*     */     //   931: aload_0
/*     */     //   932: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   935: astore #24
/*     */     //   937: aload #24
/*     */     //   939: instanceof net/minecraft/entity/projectile/ExplosiveProjectileEntity
/*     */     //   942: ifeq -> 1009
/*     */     //   945: aload #24
/*     */     //   947: checkcast net/minecraft/entity/projectile/ExplosiveProjectileEntity
/*     */     //   950: astore #23
/*     */     //   952: aload_0
/*     */     //   953: getfield watchingSender : Ljava/util/function/Consumer;
/*     */     //   956: new net/minecraft/network/packet/s2c/play/BundleS2CPacket
/*     */     //   959: dup
/*     */     //   960: new net/minecraft/network/packet/s2c/play/EntityVelocityUpdateS2CPacket
/*     */     //   963: dup
/*     */     //   964: aload_0
/*     */     //   965: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   968: invokevirtual getId : ()I
/*     */     //   971: aload_0
/*     */     //   972: getfield velocity : Lnet/minecraft/util/math/Vec3d;
/*     */     //   975: invokespecial <init> : (ILnet/minecraft/util/math/Vec3d;)V
/*     */     //   978: new net/minecraft/network/packet/s2c/play/ProjectilePowerS2CPacket
/*     */     //   981: dup
/*     */     //   982: aload #23
/*     */     //   984: invokevirtual getId : ()I
/*     */     //   987: aload #23
/*     */     //   989: getfield accelerationPower : D
/*     */     //   992: invokespecial <init> : (ID)V
/*     */     //   995: invokestatic of : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
/*     */     //   998: invokespecial <init> : (Ljava/lang/Iterable;)V
/*     */     //   1001: invokeinterface accept : (Ljava/lang/Object;)V
/*     */     //   1006: goto -> 1036
/*     */     //   1009: aload_0
/*     */     //   1010: getfield watchingSender : Ljava/util/function/Consumer;
/*     */     //   1013: new net/minecraft/network/packet/s2c/play/EntityVelocityUpdateS2CPacket
/*     */     //   1016: dup
/*     */     //   1017: aload_0
/*     */     //   1018: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   1021: invokevirtual getId : ()I
/*     */     //   1024: aload_0
/*     */     //   1025: getfield velocity : Lnet/minecraft/util/math/Vec3d;
/*     */     //   1028: invokespecial <init> : (ILnet/minecraft/util/math/Vec3d;)V
/*     */     //   1031: invokeinterface accept : (Ljava/lang/Object;)V
/*     */     //   1036: aload #9
/*     */     //   1038: ifnull -> 1052
/*     */     //   1041: aload_0
/*     */     //   1042: getfield watchingSender : Ljava/util/function/Consumer;
/*     */     //   1045: aload #9
/*     */     //   1047: invokeinterface accept : (Ljava/lang/Object;)V
/*     */     //   1052: aload_0
/*     */     //   1053: invokevirtual syncEntityData : ()V
/*     */     //   1056: iload #11
/*     */     //   1058: ifeq -> 1070
/*     */     //   1061: aload_0
/*     */     //   1062: getfield trackedPos : Lnet/minecraft/entity/TrackedPosition;
/*     */     //   1065: aload #7
/*     */     //   1067: invokevirtual setPos : (Lnet/minecraft/util/math/Vec3d;)V
/*     */     //   1070: iload #12
/*     */     //   1072: ifeq -> 1085
/*     */     //   1075: aload_0
/*     */     //   1076: iload_2
/*     */     //   1077: putfield lastYaw : B
/*     */     //   1080: aload_0
/*     */     //   1081: iload_3
/*     */     //   1082: putfield lastPitch : B
/*     */     //   1085: aload_0
/*     */     //   1086: iconst_0
/*     */     //   1087: putfield hadVehicle : Z
/*     */     //   1090: aload_0
/*     */     //   1091: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   1094: invokevirtual getHeadYaw : ()F
/*     */     //   1097: invokestatic packDegrees : (F)B
/*     */     //   1100: istore #5
/*     */     //   1102: iload #5
/*     */     //   1104: aload_0
/*     */     //   1105: getfield lastHeadYaw : B
/*     */     //   1108: isub
/*     */     //   1109: invokestatic abs : (I)I
/*     */     //   1112: iconst_1
/*     */     //   1113: if_icmplt -> 1144
/*     */     //   1116: aload_0
/*     */     //   1117: getfield watchingSender : Ljava/util/function/Consumer;
/*     */     //   1120: new net/minecraft/network/packet/s2c/play/EntitySetHeadYawS2CPacket
/*     */     //   1123: dup
/*     */     //   1124: aload_0
/*     */     //   1125: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   1128: iload #5
/*     */     //   1130: invokespecial <init> : (Lnet/minecraft/entity/Entity;B)V
/*     */     //   1133: invokeinterface accept : (Ljava/lang/Object;)V
/*     */     //   1138: aload_0
/*     */     //   1139: iload #5
/*     */     //   1141: putfield lastHeadYaw : B
/*     */     //   1144: aload_0
/*     */     //   1145: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   1148: iconst_0
/*     */     //   1149: putfield velocityDirty : Z
/*     */     //   1152: aload_0
/*     */     //   1153: dup
/*     */     //   1154: getfield trackingTick : I
/*     */     //   1157: iconst_1
/*     */     //   1158: iadd
/*     */     //   1159: putfield trackingTick : I
/*     */     //   1162: aload_0
/*     */     //   1163: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   1166: getfield velocityModified : Z
/*     */     //   1169: ifeq -> 1195
/*     */     //   1172: aload_0
/*     */     //   1173: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   1176: iconst_0
/*     */     //   1177: putfield velocityModified : Z
/*     */     //   1180: aload_0
/*     */     //   1181: new net/minecraft/network/packet/s2c/play/EntityVelocityUpdateS2CPacket
/*     */     //   1184: dup
/*     */     //   1185: aload_0
/*     */     //   1186: getfield entity : Lnet/minecraft/entity/Entity;
/*     */     //   1189: invokespecial <init> : (Lnet/minecraft/entity/Entity;)V
/*     */     //   1192: invokevirtual sendSyncPacket : (Lnet/minecraft/network/packet/Packet;)V
/*     */     //   1195: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #103	-> 0
/*     */     //   #104	-> 8
/*     */     //   #105	-> 21
/*     */     //   #105	-> 31
/*     */     //   #106	-> 42
/*     */     //   #107	-> 63
/*     */     //   #110	-> 68
/*     */     //   #111	-> 95
/*     */     //   #112	-> 100
/*     */     //   #113	-> 110
/*     */     //   #114	-> 122
/*     */     //   #115	-> 133
/*     */     //   #116	-> 138
/*     */     //   #117	-> 174
/*     */     //   #118	-> 182
/*     */     //   #119	-> 193
/*     */     //   #120	-> 198
/*     */     //   #126	-> 211
/*     */     //   #129	-> 215
/*     */     //   #130	-> 250
/*     */     //   #131	-> 261
/*     */     //   #132	-> 272
/*     */     //   #133	-> 305
/*     */     //   #134	-> 315
/*     */     //   #135	-> 320
/*     */     //   #136	-> 352
/*     */     //   #137	-> 357
/*     */     //   #140	-> 362
/*     */     //   #141	-> 376
/*     */     //   #142	-> 380
/*     */     //   #143	-> 388
/*     */     //   #145	-> 431
/*     */     //   #147	-> 444
/*     */     //   #148	-> 454
/*     */     //   #149	-> 463
/*     */     //   #150	-> 489
/*     */     //   #151	-> 492
/*     */     //   #152	-> 514
/*     */     //   #153	-> 517
/*     */     //   #154	-> 520
/*     */     //   #155	-> 531
/*     */     //   #156	-> 542
/*     */     //   #157	-> 553
/*     */     //   #158	-> 614
/*     */     //   #159	-> 660
/*     */     //   #160	-> 671
/*     */     //   #161	-> 676
/*     */     //   #162	-> 685
/*     */     //   #163	-> 688
/*     */     //   #164	-> 694
/*     */     //   #173	-> 714
/*     */     //   #174	-> 751
/*     */     //   #175	-> 754
/*     */     //   #165	-> 760
/*     */     //   #166	-> 765
/*     */     //   #167	-> 800
/*     */     //   #168	-> 806
/*     */     //   #169	-> 811
/*     */     //   #170	-> 836
/*     */     //   #178	-> 839
/*     */     //   #179	-> 879
/*     */     //   #180	-> 888
/*     */     //   #181	-> 899
/*     */     //   #182	-> 925
/*     */     //   #183	-> 931
/*     */     //   #187	-> 952
/*     */     //   #188	-> 968
/*     */     //   #189	-> 984
/*     */     //   #187	-> 995
/*     */     //   #194	-> 1009
/*     */     //   #199	-> 1036
/*     */     //   #200	-> 1041
/*     */     //   #203	-> 1052
/*     */     //   #204	-> 1056
/*     */     //   #205	-> 1061
/*     */     //   #208	-> 1070
/*     */     //   #209	-> 1075
/*     */     //   #210	-> 1080
/*     */     //   #213	-> 1085
/*     */     //   #216	-> 1090
/*     */     //   #217	-> 1102
/*     */     //   #218	-> 1116
/*     */     //   #219	-> 1138
/*     */     //   #222	-> 1144
/*     */     //   #225	-> 1152
/*     */     //   #226	-> 1162
/*     */     //   #227	-> 1172
/*     */     //   #228	-> 1180
/*     */     //   #230	-> 1195
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	1196	0	this	Lnet/minecraft/server/network/EntityTrackerEntry;
/*     */     //   8	1188	1	list	Ljava/util/List;
/*     */     //   42	26	2	list2	Ljava/util/List;
/*     */     //   85	130	2	itemFrameEntity	Lnet/minecraft/entity/decoration/ItemFrameEntity;
/*     */     //   100	115	3	itemStack	Lnet/minecraft/item/ItemStack;
/*     */     //   122	89	4	mapIdComponent	Lnet/minecraft/component/type/MapIdComponent;
/*     */     //   133	78	5	mapState	Lnet/minecraft/item/map/MapState;
/*     */     //   174	34	7	serverPlayerEntity	Lnet/minecraft/server/network/ServerPlayerEntity;
/*     */     //   193	15	8	packet	Lnet/minecraft/network/packet/Packet;
/*     */     //   261	891	2	b	B
/*     */     //   272	880	3	c	B
/*     */     //   305	847	4	bl	Z
/*     */     //   409	35	5	abstractMinecartEntity	Lnet/minecraft/entity/vehicle/AbstractMinecartEntity;
/*     */     //   431	13	6	experimentalMinecartController	Lnet/minecraft/entity/vehicle/ExperimentalMinecartController;
/*     */     //   463	627	7	vec3d	Lnet/minecraft/util/math/Vec3d;
/*     */     //   489	601	8	bl2	Z
/*     */     //   492	598	9	packet2	Lnet/minecraft/network/packet/Packet;
/*     */     //   514	576	10	bl3	Z
/*     */     //   517	573	11	bl4	Z
/*     */     //   520	570	12	bl5	Z
/*     */     //   531	559	13	l	J
/*     */     //   542	548	15	m	J
/*     */     //   553	537	17	n	J
/*     */     //   614	476	19	bl6	Z
/*     */     //   888	148	20	vec3d2	Lnet/minecraft/util/math/Vec3d;
/*     */     //   899	137	21	d	D
/*     */     //   952	57	23	explosiveProjectileEntity	Lnet/minecraft/entity/projectile/ExplosiveProjectileEntity;
/*     */     //   1102	50	5	e	B
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   8	1188	1	list	Ljava/util/List<Lnet/minecraft/entity/Entity;>;
/*     */     //   42	26	2	list2	Ljava/util/List<Ljava/util/UUID;>;
/*     */     //   193	15	8	packet	Lnet/minecraft/network/packet/Packet<*>;
/*     */     //   492	598	9	packet2	Lnet/minecraft/network/packet/Packet<*>;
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
/*     */   private Stream<Entity> streamChangedPassengers(List<Entity> newPassengers) {
/* 233 */     return Streams.concat(new Stream[] { this.lastPassengers
/* 234 */           .stream().filter(passenger -> !list.contains(passenger)), newPassengers
/* 235 */           .stream().filter(passenger -> !this.lastPassengers.contains(passenger)) });
/*     */   }
/*     */ 
/*     */   
/*     */   private void tickExperimentalMinecart(ExperimentalMinecartController controller, byte yaw, byte pitch, boolean changedAngles) {
/* 240 */     syncEntityData();
/* 241 */     if (controller.stagingLerpSteps.isEmpty()) {
/* 242 */       Vec3d vec3d = this.entity.getVelocity();
/* 243 */       double d = vec3d.squaredDistanceTo(this.velocity);
/* 244 */       Vec3d vec3d2 = this.entity.getSyncedPos();
/* 245 */       boolean bl = (this.trackedPos.subtract(vec3d2).lengthSquared() >= 7.62939453125E-6D);
/* 246 */       boolean bl2 = (bl || this.trackingTick % 60 == 0);
/* 247 */       if (bl2 || changedAngles || d > 1.0E-7D) {
/* 248 */         this.watchingSender.accept(new MoveMinecartAlongTrackS2CPacket(this.entity.getId(), List.of(new ExperimentalMinecartController.Step(this.entity.getPos(), this.entity.getVelocity(), this.entity.getYaw(), this.entity.getPitch(), 1.0F))));
/*     */ 
/*     */       
/*     */       }
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */       
/* 257 */       this.watchingSender.accept(new MoveMinecartAlongTrackS2CPacket(this.entity.getId(), List.copyOf(controller.stagingLerpSteps)));
/* 258 */       controller.stagingLerpSteps.clear();
/*     */     } 
/*     */     
/* 261 */     this.lastYaw = yaw;
/* 262 */     this.lastPitch = pitch;
/* 263 */     this.trackedPos.setPos(this.entity.getPos());
/*     */   }
/*     */   
/*     */   public void stopTracking(ServerPlayerEntity player) {
/* 267 */     this.entity.onStoppedTrackingBy(player);
/* 268 */     player.networkHandler.sendPacket((Packet<?>)new EntitiesDestroyS2CPacket(new int[] { this.entity.getId() }));
/*     */   }
/*     */   
/*     */   public void startTracking(ServerPlayerEntity player) {
/* 272 */     List<Packet<? super ClientPlayPacketListener>> list = new ArrayList<>();
/* 273 */     Objects.requireNonNull(list); sendPackets(player, list::add);
/* 274 */     player.networkHandler.sendPacket((Packet<?>)new BundleS2CPacket(list));
/* 275 */     this.entity.onStartedTrackingBy(player);
/*     */   }
/*     */   
/*     */   public void sendPackets(ServerPlayerEntity player, Consumer<Packet<ClientPlayPacketListener>> sender) {
/* 279 */     if (this.entity.isRemoved()) {
/* 280 */       LOGGER.warn("Fetching packet for removed entity {}", this.entity);
/*     */     }
/*     */     
/* 283 */     Packet<ClientPlayPacketListener> packet = this.entity.createSpawnPacket(this);
/* 284 */     sender.accept(packet);
/* 285 */     if (this.changedEntries != null) {
/* 286 */       sender.accept(new EntityTrackerUpdateS2CPacket(this.entity.getId(), this.changedEntries));
/*     */     }
/*     */     
/* 289 */     Entity entity = this.entity; if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/* 290 */       Collection<EntityAttributeInstance> collection = livingEntity.getAttributes().getAttributesToSend();
/* 291 */       if (!collection.isEmpty()) {
/* 292 */         sender.accept(new EntityAttributesS2CPacket(this.entity.getId(), collection));
/*     */       } }
/*     */ 
/*     */     
/* 296 */     entity = this.entity; if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/* 297 */       List<Pair<EquipmentSlot, ItemStack>> list = Lists.newArrayList();
/*     */       
/* 299 */       for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
/* 300 */         ItemStack itemStack = livingEntity.getEquippedStack(equipmentSlot);
/* 301 */         if (!itemStack.isEmpty()) {
/* 302 */           list.add(Pair.of(equipmentSlot, itemStack.copy()));
/*     */         }
/*     */       } 
/*     */       
/* 306 */       if (!list.isEmpty()) {
/* 307 */         sender.accept(new EntityEquipmentUpdateS2CPacket(this.entity.getId(), list));
/*     */       } }
/*     */ 
/*     */     
/* 311 */     if (!this.entity.getPassengerList().isEmpty()) {
/* 312 */       sender.accept(new EntityPassengersSetS2CPacket(this.entity));
/*     */     }
/*     */     
/* 315 */     if (this.entity.hasVehicle()) {
/* 316 */       sender.accept(new EntityPassengersSetS2CPacket(this.entity.getVehicle()));
/*     */     }
/*     */     
/* 319 */     entity = this.entity; if (entity instanceof Leashable) { Leashable leashable = (Leashable)entity; if (leashable.isLeashed())
/* 320 */         sender.accept(new EntityAttachS2CPacket(this.entity, leashable.getLeashHolder()));  }
/*     */   
/*     */   }
/*     */   
/*     */   public Vec3d getPos() {
/* 325 */     return this.trackedPos.getPos();
/*     */   }
/*     */   
/*     */   public Vec3d getVelocity() {
/* 329 */     return this.velocity;
/*     */   }
/*     */   
/*     */   public float getPitch() {
/* 333 */     return MathHelper.unpackDegrees(this.lastPitch);
/*     */   }
/*     */   
/*     */   public float getYaw() {
/* 337 */     return MathHelper.unpackDegrees(this.lastYaw);
/*     */   }
/*     */   
/*     */   public float getHeadYaw() {
/* 341 */     return MathHelper.unpackDegrees(this.lastHeadYaw);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void syncEntityData() {
/* 348 */     DataTracker dataTracker = this.entity.getDataTracker();
/* 349 */     List<DataTracker.SerializedEntry<?>> list = dataTracker.getDirtyEntries();
/* 350 */     if (list != null) {
/* 351 */       this.changedEntries = dataTracker.getChangedEntries();
/* 352 */       sendSyncPacket((Packet<?>)new EntityTrackerUpdateS2CPacket(this.entity.getId(), list));
/*     */     } 
/*     */     
/* 355 */     if (this.entity instanceof LivingEntity) {
/* 356 */       Set<EntityAttributeInstance> set = ((LivingEntity)this.entity).getAttributes().getTracked();
/* 357 */       if (!set.isEmpty()) {
/* 358 */         sendSyncPacket((Packet<?>)new EntityAttributesS2CPacket(this.entity.getId(), set));
/*     */       }
/*     */       
/* 361 */       set.clear();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void sendSyncPacket(Packet<?> packet) {
/* 369 */     this.watchingSender.accept(packet);
/* 370 */     if (this.entity instanceof ServerPlayerEntity)
/* 371 */       ((ServerPlayerEntity)this.entity).networkHandler.sendPacket(packet); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\EntityTrackerEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */