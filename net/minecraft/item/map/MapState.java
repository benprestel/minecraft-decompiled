/*     */ package net.minecraft.item.map;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function10;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.Collection;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.MapColorComponent;
/*     */ import net.minecraft.component.type.MapDecorationsComponent;
/*     */ import net.minecraft.component.type.MapIdComponent;
/*     */ import net.minecraft.datafixer.DataFixTypes;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.decoration.ItemFrameEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.MapUpdateS2CPacket;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.PersistentState;
/*     */ import net.minecraft.world.PersistentStateType;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MapState
/*     */   extends PersistentState
/*     */ {
/*  53 */   private static final Logger LOGGER = LogUtils.getLogger(); private static final int SIZE = 128; private static final int SIZE_HALF = 64; public static final int MAX_SCALE = 4; public static final int MAX_DECORATIONS = 256; private static final String FRAME_PREFIX = "frame-"; public static final Codec<MapState> CODEC; public final int centerX; public final int centerZ; public final RegistryKey<World> dimension; private final boolean showDecorations; private final boolean unlimitedTracking; public final byte scale; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)World.CODEC.fieldOf("dimension").forGetter(()), (App)Codec.INT.fieldOf("xCenter").forGetter(()), (App)Codec.INT.fieldOf("zCenter").forGetter(()), (App)Codec.BYTE.optionalFieldOf("scale", Byte.valueOf((byte)0)).forGetter(()), (App)Codec.BYTE_BUFFER.fieldOf("colors").forGetter(()), (App)Codec.BOOL.optionalFieldOf("trackingPosition", Boolean.valueOf(true)).forGetter(()), (App)Codec.BOOL.optionalFieldOf("unlimitedTracking", Boolean.valueOf(false)).forGetter(()), (App)Codec.BOOL.optionalFieldOf("locked", Boolean.valueOf(false)).forGetter(()), (App)MapBannerMarker.CODEC.listOf().optionalFieldOf("banners", List.of()).forGetter(()), (App)MapFrameMarker.CODEC.listOf().optionalFieldOf("frames", List.of()).forGetter(())).apply((Applicative)instance, MapState::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static PersistentStateType<MapState> createStateType(MapIdComponent mapId) {
/*  98 */     return new PersistentStateType(mapId.asString(), () -> { throw new IllegalStateException("Should never create an empty map saved data"); }CODEC, DataFixTypes.SAVED_DATA_MAP_DATA);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 104 */   public byte[] colors = new byte[16384]; public final boolean locked; private final List<PlayerUpdateTracker> updateTrackers = Lists.newArrayList(); private final Map<PlayerEntity, PlayerUpdateTracker> updateTrackersByPlayer = Maps.newHashMap(); private final Map<String, MapBannerMarker> banners = Maps.newHashMap(); final Map<String, MapDecoration> decorations = Maps.newLinkedHashMap(); private final Map<String, MapFrameMarker> frames = Maps.newHashMap(); private int decorationCount; private MapState(int centerX, int centerZ, byte scale, boolean showDecorations, boolean unlimitedTracking, boolean locked, RegistryKey<World> dimension) { this.scale = scale;
/* 105 */     this.centerX = centerX;
/* 106 */     this.centerZ = centerZ;
/* 107 */     this.dimension = dimension;
/* 108 */     this.showDecorations = showDecorations;
/* 109 */     this.unlimitedTracking = unlimitedTracking;
/* 110 */     this.locked = locked; }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private MapState(RegistryKey<World> dimension, int centerX, int centerZ, byte scale, ByteBuffer colors, boolean showDecorations, boolean unlimitedTracking, boolean locked, List<MapBannerMarker> banners, List<MapFrameMarker> frames) {
/* 125 */     this(centerX, centerZ, (byte)MathHelper.clamp(scale, 0, 4), showDecorations, unlimitedTracking, locked, dimension);
/* 126 */     if ((colors.array()).length == 16384) {
/* 127 */       this.colors = colors.array();
/*     */     }
/*     */     
/* 130 */     for (MapBannerMarker mapBannerMarker : banners) {
/* 131 */       this.banners.put(mapBannerMarker.getKey(), mapBannerMarker);
/* 132 */       addDecoration(mapBannerMarker.getDecorationType(), null, mapBannerMarker.getKey(), mapBannerMarker.pos().getX(), mapBannerMarker.pos().getZ(), 180.0D, mapBannerMarker.name().orElse(null));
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
/* 143 */     for (MapFrameMarker mapFrameMarker : frames) {
/* 144 */       this.frames.put(mapFrameMarker.getKey(), mapFrameMarker);
/* 145 */       addDecoration(MapDecorationTypes.FRAME, null, getFrameDecorationKey(mapFrameMarker.entityId()), mapFrameMarker.pos().getX(), mapFrameMarker.pos().getZ(), mapFrameMarker.rotation(), null);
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
/*     */   public static MapState of(double centerX, double centerZ, byte scale, boolean showDecorations, boolean unlimitedTracking, RegistryKey<World> dimension) {
/* 164 */     int i = 128 * (1 << scale);
/* 165 */     int j = MathHelper.floor((centerX + 64.0D) / i);
/* 166 */     int k = MathHelper.floor((centerZ + 64.0D) / i);
/* 167 */     int l = j * i + i / 2 - 64;
/* 168 */     int m = k * i + i / 2 - 64;
/* 169 */     return new MapState(l, m, scale, showDecorations, unlimitedTracking, false, dimension);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MapState of(byte scale, boolean locked, RegistryKey<World> dimension) {
/* 178 */     return new MapState(0, 0, scale, false, false, locked, dimension);
/*     */   }
/*     */   
/*     */   public MapState copy() {
/* 182 */     MapState mapState = new MapState(this.centerX, this.centerZ, this.scale, this.showDecorations, this.unlimitedTracking, true, this.dimension);
/* 183 */     mapState.banners.putAll(this.banners);
/* 184 */     mapState.decorations.putAll(this.decorations);
/* 185 */     mapState.decorationCount = this.decorationCount;
/* 186 */     System.arraycopy(this.colors, 0, mapState.colors, 0, this.colors.length);
/* 187 */     return mapState;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapState zoomOut() {
/* 198 */     return of(this.centerX, this.centerZ, (byte)MathHelper.clamp(this.scale + 1, 0, 4), this.showDecorations, this.unlimitedTracking, this.dimension);
/*     */   }
/*     */   
/*     */   private static Predicate<ItemStack> getEqualPredicate(ItemStack stack) {
/* 202 */     MapIdComponent mapIdComponent = (MapIdComponent)stack.get(DataComponentTypes.MAP_ID);
/* 203 */     return other -> (other == itemStack) ? true : ((other.isOf(itemStack.getItem()) && Objects.equals(mapIdComponent, other.get(DataComponentTypes.MAP_ID))));
/*     */   }
/*     */   
/*     */   public void update(PlayerEntity player, ItemStack stack) {
/* 207 */     if (!this.updateTrackersByPlayer.containsKey(player)) {
/* 208 */       PlayerUpdateTracker playerUpdateTracker = new PlayerUpdateTracker(this, player);
/* 209 */       this.updateTrackersByPlayer.put(player, playerUpdateTracker);
/* 210 */       this.updateTrackers.add(playerUpdateTracker);
/*     */     } 
/*     */     
/* 213 */     Predicate<ItemStack> predicate = getEqualPredicate(stack);
/* 214 */     if (!player.getInventory().contains(predicate)) {
/* 215 */       removeDecoration(player.getName().getString());
/*     */     }
/*     */     
/* 218 */     for (int i = 0; i < this.updateTrackers.size(); i++) {
/* 219 */       PlayerUpdateTracker playerUpdateTracker2 = this.updateTrackers.get(i);
/* 220 */       PlayerEntity playerEntity = playerUpdateTracker2.player;
/* 221 */       String string = playerEntity.getName().getString();
/* 222 */       if (playerEntity.isRemoved() || (!playerEntity.getInventory().contains(predicate) && !stack.isInFrame())) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 227 */         this.updateTrackersByPlayer.remove(playerEntity);
/* 228 */         this.updateTrackers.remove(playerUpdateTracker2);
/* 229 */         removeDecoration(string);
/*     */       } else if (!stack.isInFrame() && playerEntity.getWorld().getRegistryKey() == this.dimension && this.showDecorations) {
/*     */         addDecoration(MapDecorationTypes.PLAYER, (WorldAccess)playerEntity.getWorld(), string, playerEntity.getX(), playerEntity.getZ(), playerEntity.getYaw(), null);
/* 232 */       }  if (!playerEntity.equals(player) && hasMapInvisibilityEquipment(playerEntity)) {
/* 233 */         removeDecoration(string);
/*     */       }
/*     */     } 
/*     */     
/* 237 */     if (stack.isInFrame() && this.showDecorations) {
/* 238 */       ItemFrameEntity itemFrameEntity = stack.getFrame();
/* 239 */       BlockPos blockPos = itemFrameEntity.getAttachedBlockPos();
/* 240 */       MapFrameMarker mapFrameMarker = this.frames.get(MapFrameMarker.getKey(blockPos));
/* 241 */       if (mapFrameMarker != null && itemFrameEntity.getId() != mapFrameMarker.entityId() && this.frames.containsKey(mapFrameMarker.getKey())) {
/* 242 */         removeDecoration(getFrameDecorationKey(mapFrameMarker.entityId()));
/*     */       }
/*     */ 
/*     */       
/* 246 */       MapFrameMarker mapFrameMarker2 = new MapFrameMarker(blockPos, itemFrameEntity.getHorizontalFacing().getHorizontalQuarterTurns() * 90, itemFrameEntity.getId());
/*     */       
/* 248 */       addDecoration(MapDecorationTypes.FRAME, (WorldAccess)player.getWorld(), getFrameDecorationKey(itemFrameEntity.getId()), blockPos.getX(), blockPos.getZ(), (itemFrameEntity.getHorizontalFacing().getHorizontalQuarterTurns() * 90), null);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 257 */       MapFrameMarker mapFrameMarker3 = this.frames.put(mapFrameMarker2.getKey(), mapFrameMarker2);
/* 258 */       if (!mapFrameMarker2.equals(mapFrameMarker3)) {
/* 259 */         markDirty();
/*     */       }
/*     */     } 
/*     */     
/* 263 */     MapDecorationsComponent mapDecorationsComponent = (MapDecorationsComponent)stack.getOrDefault(DataComponentTypes.MAP_DECORATIONS, MapDecorationsComponent.DEFAULT);
/* 264 */     if (!this.decorations.keySet().containsAll(mapDecorationsComponent.decorations().keySet())) {
/* 265 */       mapDecorationsComponent.decorations().forEach((id, decoration) -> {
/*     */             if (!this.decorations.containsKey(id)) {
/*     */               addDecoration(decoration.type(), (WorldAccess)playerEntity.getWorld(), id, decoration.x(), decoration.z(), decoration.rotation(), null);
/*     */             }
/*     */           });
/*     */     }
/*     */   }
/*     */   
/*     */   private static boolean hasMapInvisibilityEquipment(PlayerEntity player) {
/* 274 */     for (EquipmentSlot equipmentSlot : EquipmentSlot.values()) {
/* 275 */       if (equipmentSlot != EquipmentSlot.MAINHAND && equipmentSlot != EquipmentSlot.OFFHAND)
/*     */       {
/* 277 */         if (player.getEquippedStack(equipmentSlot).isIn(ItemTags.MAP_INVISIBILITY_EQUIPMENT)) {
/* 278 */           return true;
/*     */         }
/*     */       }
/*     */     } 
/* 282 */     return false;
/*     */   }
/*     */   
/*     */   private void removeDecoration(String id) {
/* 286 */     MapDecoration mapDecoration = this.decorations.remove(id);
/* 287 */     if (mapDecoration != null && ((MapDecorationType)mapDecoration.type().value()).trackCount()) {
/* 288 */       this.decorationCount--;
/*     */     }
/*     */     
/* 291 */     markDecorationsDirty();
/*     */   }
/*     */   
/*     */   public static void addDecorationsNbt(ItemStack stack, BlockPos pos, String id, RegistryEntry<MapDecorationType> decorationType) {
/* 295 */     MapDecorationsComponent.Decoration decoration = new MapDecorationsComponent.Decoration(decorationType, pos.getX(), pos.getZ(), 180.0F);
/* 296 */     stack.apply(DataComponentTypes.MAP_DECORATIONS, MapDecorationsComponent.DEFAULT, decorations -> decorations.with(string, decoration));
/* 297 */     if (((MapDecorationType)decorationType.value()).hasMapColor()) {
/* 298 */       stack.set(DataComponentTypes.MAP_COLOR, new MapColorComponent(((MapDecorationType)decorationType.value()).mapColor()));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void addDecoration(RegistryEntry<MapDecorationType> type, @Nullable WorldAccess world, String key, double x, double z, double rotation, @Nullable Text text) {
/* 305 */     int i = 1 << this.scale;
/* 306 */     float f = (float)(x - this.centerX) / i;
/* 307 */     float g = (float)(z - this.centerZ) / i;
/* 308 */     Marker marker = getMarker(type, world, rotation, f, g);
/* 309 */     if (marker == null) {
/* 310 */       removeDecoration(key); return;
/*     */     } 
/* 312 */     MapDecoration mapDecoration = new MapDecoration(marker.type(), marker.x(), marker.y(), marker.rot(), Optional.ofNullable(text));
/* 313 */     MapDecoration mapDecoration2 = this.decorations.put(key, mapDecoration);
/* 314 */     if (!mapDecoration.equals(mapDecoration2)) {
/* 315 */       if (mapDecoration2 != null && ((MapDecorationType)mapDecoration2.type().value()).trackCount()) {
/* 316 */         this.decorationCount--;
/*     */       }
/*     */       
/* 319 */       if (((MapDecorationType)marker.type().value()).trackCount()) {
/* 320 */         this.decorationCount++;
/*     */       }
/*     */       
/* 323 */       markDecorationsDirty();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private Marker getMarker(RegistryEntry<MapDecorationType> type, @Nullable WorldAccess world, double rotation, float dx, float dz) {
/* 330 */     byte b = offsetToMarkerPosition(dx);
/* 331 */     byte c = offsetToMarkerPosition(dz);
/* 332 */     if (type.matches(MapDecorationTypes.PLAYER)) {
/* 333 */       Pair<RegistryEntry<MapDecorationType>, Byte> pair = getPlayerMarkerAndRotation(type, world, rotation, dx, dz);
/* 334 */       return (pair == null) ? null : new Marker((RegistryEntry<MapDecorationType>)pair.getFirst(), b, c, ((Byte)pair.getSecond()).byteValue());
/*     */     } 
/* 336 */     return (isInBounds(dx, dz) || this.unlimitedTracking) ? new Marker(type, b, c, getPlayerMarkerRotation(world, rotation)) : null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private Pair<RegistryEntry<MapDecorationType>, Byte> getPlayerMarkerAndRotation(RegistryEntry<MapDecorationType> type, @Nullable WorldAccess world, double rotation, float dx, float dz) {
/* 344 */     if (isInBounds(dx, dz)) {
/* 345 */       return Pair.of(type, Byte.valueOf(getPlayerMarkerRotation(world, rotation)));
/*     */     }
/* 347 */     RegistryEntry<MapDecorationType> registryEntry = getPlayerMarker(dx, dz);
/* 348 */     return (registryEntry == null) ? null : Pair.of(registryEntry, Byte.valueOf((byte)0));
/*     */   }
/*     */ 
/*     */   
/*     */   private byte getPlayerMarkerRotation(@Nullable WorldAccess world, double rotation) {
/* 353 */     if (this.dimension == World.NETHER && world != null) {
/* 354 */       int i = (int)(world.getLevelProperties().getTimeOfDay() / 10L);
/* 355 */       return (byte)(i * i * 34187121 + i * 121 >> 15 & 0xF);
/*     */     } 
/* 357 */     double d = (rotation < 0.0D) ? (rotation - 8.0D) : (rotation + 8.0D);
/* 358 */     return (byte)(int)(d * 16.0D / 360.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isInBounds(float dx, float dz) {
/* 363 */     int i = 63;
/* 364 */     return (dx >= -63.0F && dz >= -63.0F && dx <= 63.0F && dz <= 63.0F);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private RegistryEntry<MapDecorationType> getPlayerMarker(float dx, float dz) {
/* 369 */     int i = 320;
/* 370 */     boolean bl = (Math.abs(dx) < 320.0F && Math.abs(dz) < 320.0F);
/* 371 */     if (bl) {
/* 372 */       return MapDecorationTypes.PLAYER_OFF_MAP;
/*     */     }
/* 374 */     return this.unlimitedTracking ? MapDecorationTypes.PLAYER_OFF_LIMITS : null;
/*     */   }
/*     */ 
/*     */   
/*     */   private static byte offsetToMarkerPosition(float d) {
/* 379 */     int i = 63;
/* 380 */     if (d <= -63.0F) {
/* 381 */       return Byte.MIN_VALUE;
/*     */     }
/* 383 */     return (d >= 63.0F) ? Byte.MAX_VALUE : (byte)(int)((d * 2.0F) + 0.5D);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Packet<?> getPlayerMarkerPacket(MapIdComponent mapId, PlayerEntity player) {
/* 389 */     PlayerUpdateTracker playerUpdateTracker = this.updateTrackersByPlayer.get(player);
/* 390 */     return (playerUpdateTracker == null) ? null : playerUpdateTracker.getPacket(mapId);
/*     */   }
/*     */   
/*     */   private void markDirty(int x, int z) {
/* 394 */     markDirty();
/*     */     
/* 396 */     for (PlayerUpdateTracker playerUpdateTracker : this.updateTrackers) {
/* 397 */       playerUpdateTracker.markDirty(x, z);
/*     */     }
/*     */   }
/*     */   
/*     */   private void markDecorationsDirty() {
/* 402 */     this.updateTrackers.forEach(PlayerUpdateTracker::markDecorationsDirty);
/*     */   }
/*     */   
/*     */   public PlayerUpdateTracker getPlayerSyncData(PlayerEntity player) {
/* 406 */     PlayerUpdateTracker playerUpdateTracker = this.updateTrackersByPlayer.get(player);
/* 407 */     if (playerUpdateTracker == null) {
/* 408 */       playerUpdateTracker = new PlayerUpdateTracker(this, player);
/* 409 */       this.updateTrackersByPlayer.put(player, playerUpdateTracker);
/* 410 */       this.updateTrackers.add(playerUpdateTracker);
/*     */     } 
/*     */     
/* 413 */     return playerUpdateTracker;
/*     */   }
/*     */   
/*     */   public boolean addBanner(WorldAccess world, BlockPos pos) {
/* 417 */     double d = pos.getX() + 0.5D;
/* 418 */     double e = pos.getZ() + 0.5D;
/* 419 */     int i = 1 << this.scale;
/* 420 */     double f = (d - this.centerX) / i;
/* 421 */     double g = (e - this.centerZ) / i;
/* 422 */     int j = 63;
/* 423 */     if (f >= -63.0D && g >= -63.0D && f <= 63.0D && g <= 63.0D) {
/* 424 */       MapBannerMarker mapBannerMarker = MapBannerMarker.fromWorldBlock((BlockView)world, pos);
/* 425 */       if (mapBannerMarker == null) {
/* 426 */         return false;
/*     */       }
/*     */       
/* 429 */       if (this.banners.remove(mapBannerMarker.getKey(), mapBannerMarker)) {
/* 430 */         removeDecoration(mapBannerMarker.getKey());
/* 431 */         markDirty();
/* 432 */         return true;
/*     */       } 
/*     */       
/* 435 */       if (!decorationCountNotLessThan(256)) {
/* 436 */         this.banners.put(mapBannerMarker.getKey(), mapBannerMarker);
/* 437 */         addDecoration(mapBannerMarker.getDecorationType(), world, mapBannerMarker.getKey(), d, e, 180.0D, mapBannerMarker.name().orElse(null));
/* 438 */         markDirty();
/* 439 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 443 */     return false;
/*     */   }
/*     */   
/*     */   public void removeBanner(BlockView world, int x, int z) {
/* 447 */     for (Iterator<MapBannerMarker> iterator = this.banners.values().iterator(); iterator.hasNext(); ) {
/*     */ 
/*     */       
/* 450 */       MapBannerMarker mapBannerMarker = iterator.next();
/* 451 */       if (mapBannerMarker.pos().getX() == x && mapBannerMarker.pos().getZ() == z) {
/* 452 */         MapBannerMarker mapBannerMarker2 = MapBannerMarker.fromWorldBlock(world, mapBannerMarker.pos());
/* 453 */         if (!mapBannerMarker.equals(mapBannerMarker2)) {
/* 454 */           iterator.remove();
/* 455 */           removeDecoration(mapBannerMarker.getKey());
/* 456 */           markDirty();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public Collection<MapBannerMarker> getBanners() {
/* 463 */     return this.banners.values();
/*     */   }
/*     */   
/*     */   public void removeFrame(BlockPos pos, int id) {
/* 467 */     removeDecoration(getFrameDecorationKey(id));
/* 468 */     this.frames.remove(MapFrameMarker.getKey(pos));
/* 469 */     markDirty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean putColor(int x, int z, byte color) {
/* 478 */     byte b = this.colors[x + z * 128];
/* 479 */     if (b != color) {
/* 480 */       setColor(x, z, color);
/* 481 */       return true;
/*     */     } 
/* 483 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setColor(int x, int z, byte color) {
/* 488 */     this.colors[x + z * 128] = color;
/* 489 */     markDirty(x, z);
/*     */   }
/*     */   
/*     */   public boolean hasExplorationMapDecoration() {
/* 493 */     for (MapDecoration mapDecoration : this.decorations.values()) {
/* 494 */       if (((MapDecorationType)mapDecoration.type().value()).explorationMapElement()) {
/* 495 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 499 */     return false;
/*     */   }
/*     */   
/*     */   public void replaceDecorations(List<MapDecoration> decorations) {
/* 503 */     this.decorations.clear();
/* 504 */     this.decorationCount = 0;
/*     */     
/* 506 */     for (int i = 0; i < decorations.size(); i++) {
/* 507 */       MapDecoration mapDecoration = decorations.get(i);
/* 508 */       this.decorations.put("icon-" + i, mapDecoration);
/* 509 */       if (((MapDecorationType)mapDecoration.type().value()).trackCount()) {
/* 510 */         this.decorationCount++;
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public Iterable<MapDecoration> getDecorations() {
/* 516 */     return this.decorations.values();
/*     */   }
/*     */   
/*     */   public boolean decorationCountNotLessThan(int decorationCount) {
/* 520 */     return (this.decorationCount >= decorationCount);
/*     */   }
/*     */ 
/*     */   
/*     */   public class PlayerUpdateTracker
/*     */   {
/*     */     public final PlayerEntity player;
/*     */     
/*     */     private boolean dirty;
/*     */     
/*     */     private int startX;
/*     */     
/*     */     private int startZ;
/*     */     
/*     */     private int endX;
/*     */     
/*     */     private int endZ;
/*     */     private boolean decorationsDirty;
/*     */     private int emptyPacketsRequested;
/*     */     public int field_131;
/*     */     
/*     */     PlayerUpdateTracker(MapState mapState, PlayerEntity player) {
/* 542 */       this.dirty = true; this.endX = 127; this.endZ = 127; this.decorationsDirty = true; this.player = player;
/*     */     }
/*     */     
/*     */     private MapState.UpdateData getMapUpdateData() {
/* 546 */       int i = this.startX;
/* 547 */       int j = this.startZ;
/* 548 */       int k = this.endX + 1 - this.startX;
/* 549 */       int l = this.endZ + 1 - this.startZ;
/* 550 */       byte[] bs = new byte[k * l];
/*     */       
/* 552 */       for (int m = 0; m < k; m++) {
/* 553 */         for (int n = 0; n < l; n++) {
/* 554 */           bs[m + n * k] = this.field_132.colors[i + m + (j + n) * 128];
/*     */         }
/*     */       } 
/*     */       
/* 558 */       return new MapState.UpdateData(i, j, k, l, bs);
/*     */     }
/*     */     @Nullable
/*     */     Packet<?> getPacket(MapIdComponent mapId) {
/*     */       MapState.UpdateData updateData;
/*     */       Collection<MapDecoration> collection;
/* 564 */       if (this.dirty) {
/* 565 */         this.dirty = false;
/* 566 */         updateData = getMapUpdateData();
/*     */       } else {
/* 568 */         updateData = null;
/*     */       } 
/*     */ 
/*     */       
/* 572 */       if (this.decorationsDirty && this.emptyPacketsRequested++ % 5 == 0) {
/* 573 */         this.decorationsDirty = false;
/* 574 */         collection = this.field_132.decorations.values();
/*     */       } else {
/* 576 */         collection = null;
/*     */       } 
/*     */       
/* 579 */       return (Packet<?>)((collection != null || updateData != null) ? new MapUpdateS2CPacket(mapId, this.field_132.scale, this.field_132.locked, collection, updateData) : null);
/*     */     }
/*     */     
/*     */     void markDirty(int startX, int startZ) {
/* 583 */       if (this.dirty) {
/* 584 */         this.startX = Math.min(this.startX, startX);
/* 585 */         this.startZ = Math.min(this.startZ, startZ);
/* 586 */         this.endX = Math.max(this.endX, startX);
/* 587 */         this.endZ = Math.max(this.endZ, startZ);
/*     */       } else {
/* 589 */         this.dirty = true;
/* 590 */         this.startX = startX;
/* 591 */         this.startZ = startZ;
/* 592 */         this.endX = startX;
/* 593 */         this.endZ = startZ;
/*     */       } 
/*     */     }
/*     */     
/*     */     private void markDecorationsDirty() {
/* 598 */       this.decorationsDirty = true;
/*     */     }
/*     */   }
/*     */   private static final class Marker extends Record {
/*     */     private final RegistryEntry<MapDecorationType> type;
/*     */     private final byte x;
/*     */     private final byte y; private final byte rot; Marker(RegistryEntry<MapDecorationType> registryEntry, byte b, byte c, byte d) { this.type = registryEntry; this.x = b; this.y = c; this.rot = d; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/item/map/MapState$Marker;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/item/map/MapState$Marker; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/map/MapState$Marker;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/item/map/MapState$Marker; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/item/map/MapState$Marker;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/item/map/MapState$Marker;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public RegistryEntry<MapDecorationType> type() { return this.type; } public byte x() { return this.x; } public byte y() { return this.y; } public byte rot() { return this.rot; }
/*     */   } public static final class UpdateData extends Record {
/* 606 */     private final int startX; private static void encode(ByteBuf buf, Optional<UpdateData> updateData) { if (updateData.isPresent()) {
/* 607 */         UpdateData updateData2 = updateData.get();
/* 608 */         buf.writeByte(updateData2.width);
/* 609 */         buf.writeByte(updateData2.height);
/* 610 */         buf.writeByte(updateData2.startX);
/* 611 */         buf.writeByte(updateData2.startZ);
/* 612 */         PacketByteBuf.writeByteArray(buf, updateData2.colors);
/*     */       } else {
/* 614 */         buf.writeByte(0);
/*     */       }  }
/*     */     private final int startZ; private final int width; private final int height; private final byte[] colors; public static final PacketCodec<ByteBuf, Optional<UpdateData>> CODEC = PacketCodec.ofStatic(UpdateData::encode, UpdateData::decode); public UpdateData(int startX, int startZ, int width, int height, byte[] colors) { this.startX = startX; this.startZ = startZ;
/*     */       this.width = width;
/*     */       this.height = height;
/* 619 */       this.colors = colors; } private static Optional<UpdateData> decode(ByteBuf buf) { int i = buf.readUnsignedByte();
/* 620 */       if (i > 0) {
/* 621 */         int j = buf.readUnsignedByte();
/* 622 */         int k = buf.readUnsignedByte();
/* 623 */         int l = buf.readUnsignedByte();
/* 624 */         byte[] bs = PacketByteBuf.readByteArray(buf);
/* 625 */         return Optional.of(new UpdateData(k, l, i, j, bs));
/*     */       } 
/* 627 */       return Optional.empty(); }
/*     */ 
/*     */     
/*     */     public void setColorsTo(MapState mapState)
/*     */     {
/* 632 */       for (int i = 0; i < this.width; i++)
/* 633 */       { for (int j = 0; j < this.height; j++)
/* 634 */           mapState.setColor(this.startX + i, this.startZ + j, this.colors[i + j * this.width]);  } 
/*     */     } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/item/map/MapState$UpdateData;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/item/map/MapState$UpdateData; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/map/MapState$UpdateData;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/item/map/MapState$UpdateData; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/item/map/MapState$UpdateData;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/item/map/MapState$UpdateData;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public int startX() { return this.startX; } public int startZ() { return this.startZ; } public int width() { return this.width; } public int height() { return this.height; }
/*     */     public byte[] colors() { return this.colors; } }
/* 637 */   private static String getFrameDecorationKey(int id) { return "frame-" + id; }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\map\MapState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */