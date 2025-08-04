/*     */ package net.minecraft.item;
/*     */ import com.google.common.collect.Iterables;
/*     */ import com.google.common.collect.LinkedHashMultiset;
/*     */ import com.google.common.collect.Multiset;
/*     */ import com.google.common.collect.Multisets;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.MapColor;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.MapIdComponent;
/*     */ import net.minecraft.component.type.MapPostProcessingComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.item.map.MapState;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BiomeTags;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.chunk.WorldChunk;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class FilledMapItem extends Item {
/*     */   public static final int field_30907 = 128;
/*     */   
/*     */   public FilledMapItem(Item.Settings settings) {
/*  39 */     super(settings);
/*     */   }
/*     */   public static final int field_30908 = 128;
/*     */   public static ItemStack createMap(ServerWorld world, int x, int z, byte scale, boolean showIcons, boolean unlimitedTracking) {
/*  43 */     ItemStack itemStack = new ItemStack(Items.FILLED_MAP);
/*  44 */     MapIdComponent mapIdComponent = allocateMapId(world, x, z, scale, showIcons, unlimitedTracking, world.getRegistryKey());
/*  45 */     itemStack.set(DataComponentTypes.MAP_ID, mapIdComponent);
/*  46 */     return itemStack;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static MapState getMapState(@Nullable MapIdComponent id, World world) {
/*  51 */     return (id == null) ? null : world.getMapState(id);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static MapState getMapState(ItemStack map, World world) {
/*  56 */     MapIdComponent mapIdComponent = (MapIdComponent)map.get(DataComponentTypes.MAP_ID);
/*  57 */     return getMapState(mapIdComponent, world);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static MapIdComponent allocateMapId(ServerWorld world, int x, int z, int scale, boolean showIcons, boolean unlimitedTracking, RegistryKey<World> dimension) {
/*  63 */     MapState mapState = MapState.of(x, z, (byte)scale, showIcons, unlimitedTracking, dimension);
/*  64 */     MapIdComponent mapIdComponent = world.increaseAndGetMapId();
/*  65 */     world.putMapState(mapIdComponent, mapState);
/*  66 */     return mapIdComponent;
/*     */   }
/*     */   
/*     */   public void updateColors(World world, Entity entity, MapState state) {
/*  70 */     if (world.getRegistryKey() != state.dimension || !(entity instanceof PlayerEntity))
/*  71 */       return;  int i = 1 << state.scale;
/*  72 */     int j = state.centerX;
/*  73 */     int k = state.centerZ;
/*  74 */     int l = MathHelper.floor(entity.getX() - j) / i + 64;
/*  75 */     int m = MathHelper.floor(entity.getZ() - k) / i + 64;
/*  76 */     int n = 128 / i;
/*  77 */     if (world.getDimension().hasCeiling()) {
/*  78 */       n /= 2;
/*     */     }
/*     */     
/*  81 */     MapState.PlayerUpdateTracker playerUpdateTracker = state.getPlayerSyncData((PlayerEntity)entity);
/*  82 */     playerUpdateTracker.field_131++;
/*  83 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*  84 */     BlockPos.Mutable mutable2 = new BlockPos.Mutable();
/*  85 */     boolean bl = false;
/*     */     
/*  87 */     for (int o = l - n + 1; o < l + n; o++) {
/*  88 */       if ((o & 0xF) == (playerUpdateTracker.field_131 & 0xF) || bl) {
/*  89 */         bl = false;
/*  90 */         double d = 0.0D;
/*     */         
/*  92 */         for (int p = m - n - 1; p < m + n; p++) {
/*  93 */           if (o >= 0 && p >= -1 && o < 128 && p < 128) {
/*  94 */             int q = MathHelper.square(o - l) + MathHelper.square(p - m);
/*  95 */             boolean bl2 = (q > (n - 2) * (n - 2));
/*  96 */             int r = (j / i + o - 64) * i;
/*  97 */             int s = (k / i + p - 64) * i;
/*  98 */             LinkedHashMultiset linkedHashMultiset = LinkedHashMultiset.create();
/*  99 */             WorldChunk worldChunk = world.getChunk(ChunkSectionPos.getSectionCoord(r), ChunkSectionPos.getSectionCoord(s));
/* 100 */             if (!worldChunk.isEmpty()) {
/* 101 */               MapColor.Brightness brightness; int t = 0;
/* 102 */               double e = 0.0D;
/* 103 */               if (world.getDimension().hasCeiling()) {
/* 104 */                 int u = r + s * 231871;
/* 105 */                 u = u * u * 31287121 + u * 11;
/* 106 */                 if ((u >> 20 & 0x1) == 0) {
/* 107 */                   linkedHashMultiset.add(Blocks.DIRT.getDefaultState().getMapColor((BlockView)world, BlockPos.ORIGIN), 10);
/*     */                 } else {
/* 109 */                   linkedHashMultiset.add(Blocks.STONE.getDefaultState().getMapColor((BlockView)world, BlockPos.ORIGIN), 100);
/*     */                 } 
/*     */                 
/* 112 */                 e = 100.0D;
/*     */               } else {
/* 114 */                 for (int u = 0; u < i; u++) {
/* 115 */                   for (int v = 0; v < i; v++) {
/* 116 */                     BlockState blockState; mutable.set(r + u, 0, s + v);
/* 117 */                     int w = worldChunk.sampleHeightmap(Heightmap.Type.WORLD_SURFACE, mutable.getX(), mutable.getZ()) + 1;
/*     */                     
/* 119 */                     if (w > world.getBottomY()) {
/*     */ 
/*     */                       
/*     */                       do {
/* 123 */                         mutable.setY(--w);
/* 124 */                         blockState = worldChunk.getBlockState((BlockPos)mutable);
/* 125 */                       } while (blockState.getMapColor((BlockView)world, (BlockPos)mutable) == MapColor.CLEAR && w > world.getBottomY());
/*     */                       
/* 127 */                       if (w > world.getBottomY() && !blockState.getFluidState().isEmpty()) {
/* 128 */                         BlockState blockState2; int x = w - 1;
/* 129 */                         mutable2.set((Vec3i)mutable);
/*     */ 
/*     */                         
/*     */                         do {
/* 133 */                           mutable2.setY(x--);
/* 134 */                           blockState2 = worldChunk.getBlockState((BlockPos)mutable2);
/* 135 */                           t++;
/* 136 */                         } while (x > world.getBottomY() && !blockState2.getFluidState().isEmpty());
/*     */                         
/* 138 */                         blockState = getFluidStateIfVisible(world, blockState, (BlockPos)mutable);
/*     */                       } 
/*     */                     } else {
/*     */                       blockState = Blocks.BEDROCK.getDefaultState();
/* 142 */                     }  state.removeBanner((BlockView)world, mutable.getX(), mutable.getZ());
/* 143 */                     e += w / (i * i);
/* 144 */                     linkedHashMultiset.add(blockState.getMapColor((BlockView)world, (BlockPos)mutable));
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */               
/* 149 */               t /= i * i;
/* 150 */               MapColor mapColor = (MapColor)Iterables.getFirst((Iterable)Multisets.copyHighestCountFirst((Multiset)linkedHashMultiset), MapColor.CLEAR);
/*     */               
/* 152 */               if (mapColor == MapColor.WATER_BLUE) {
/* 153 */                 double f = t * 0.1D + (o + p & 0x1) * 0.2D;
/* 154 */                 if (f < 0.5D) {
/* 155 */                   brightness = MapColor.Brightness.HIGH;
/* 156 */                 } else if (f > 0.9D) {
/* 157 */                   brightness = MapColor.Brightness.LOW;
/*     */                 } else {
/* 159 */                   brightness = MapColor.Brightness.NORMAL;
/*     */                 } 
/*     */               } else {
/* 162 */                 double f = (e - d) * 4.0D / (i + 4) + ((o + p & 0x1) - 0.5D) * 0.4D;
/* 163 */                 if (f > 0.6D) {
/* 164 */                   brightness = MapColor.Brightness.HIGH;
/* 165 */                 } else if (f < -0.6D) {
/* 166 */                   brightness = MapColor.Brightness.LOW;
/*     */                 } else {
/* 168 */                   brightness = MapColor.Brightness.NORMAL;
/*     */                 } 
/*     */               } 
/*     */               
/* 172 */               d = e;
/* 173 */               if (p >= 0 && q < n * n && (!bl2 || (o + p & 0x1) != 0)) {
/* 174 */                 bl |= state.putColor(o, p, mapColor.getRenderColorByte(brightness));
/*     */               }
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private BlockState getFluidStateIfVisible(World world, BlockState state, BlockPos pos) {
/* 185 */     FluidState fluidState = state.getFluidState();
/* 186 */     return (!fluidState.isEmpty() && !state.isSideSolidFullSquare((BlockView)world, pos, Direction.UP)) ? fluidState.getBlockState() : state;
/*     */   }
/*     */   
/*     */   private static boolean isAquaticBiome(boolean[] biomes, int x, int z) {
/* 190 */     return biomes[z * 128 + x];
/*     */   }
/*     */   
/*     */   public static void fillExplorationMap(ServerWorld world, ItemStack map) {
/* 194 */     MapState mapState = getMapState(map, (World)world);
/* 195 */     if (mapState == null)
/* 196 */       return;  if (world.getRegistryKey() != mapState.dimension)
/* 197 */       return;  int i = 1 << mapState.scale;
/* 198 */     int j = mapState.centerX;
/* 199 */     int k = mapState.centerZ;
/* 200 */     boolean[] bls = new boolean[16384];
/* 201 */     int l = j / i - 64;
/* 202 */     int m = k / i - 64;
/* 203 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     int n;
/* 205 */     for (n = 0; n < 128; n++) {
/* 206 */       for (int o = 0; o < 128; o++) {
/* 207 */         RegistryEntry<Biome> registryEntry = world.getBiome((BlockPos)mutable.set((l + o) * i, 0, (m + n) * i));
/* 208 */         bls[n * 128 + o] = registryEntry.isIn(BiomeTags.WATER_ON_MAP_OUTLINES);
/*     */       } 
/*     */     } 
/*     */     
/* 212 */     for (n = 1; n < 127; n++) {
/* 213 */       for (int o = 1; o < 127; o++) {
/* 214 */         int p = 0;
/*     */         
/* 216 */         for (int q = -1; q < 2; q++) {
/* 217 */           for (int r = -1; r < 2; r++) {
/* 218 */             if ((q != 0 || r != 0) && isAquaticBiome(bls, n + q, o + r)) {
/* 219 */               p++;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 224 */         MapColor.Brightness brightness = MapColor.Brightness.LOWEST;
/* 225 */         MapColor mapColor = MapColor.CLEAR;
/* 226 */         if (isAquaticBiome(bls, n, o)) {
/* 227 */           mapColor = MapColor.ORANGE;
/* 228 */           if (p > 7 && o % 2 == 0) {
/* 229 */             switch ((n + (int)(MathHelper.sin(o + 0.0F) * 7.0F)) / 8 % 5) {
/*     */               case 0:
/*     */               case 4:
/* 232 */                 brightness = MapColor.Brightness.LOW;
/*     */                 break;
/*     */               case 1:
/*     */               case 3:
/* 236 */                 brightness = MapColor.Brightness.NORMAL;
/*     */                 break;
/*     */               case 2:
/* 239 */                 brightness = MapColor.Brightness.HIGH; break;
/*     */             } 
/* 241 */           } else if (p > 7) {
/* 242 */             mapColor = MapColor.CLEAR;
/* 243 */           } else if (p > 5) {
/* 244 */             brightness = MapColor.Brightness.NORMAL;
/* 245 */           } else if (p > 3) {
/* 246 */             brightness = MapColor.Brightness.LOW;
/* 247 */           } else if (p > 1) {
/* 248 */             brightness = MapColor.Brightness.LOW;
/*     */           } 
/* 250 */         } else if (p > 0) {
/* 251 */           mapColor = MapColor.BROWN;
/* 252 */           if (p > 3) {
/* 253 */             brightness = MapColor.Brightness.NORMAL;
/*     */           } else {
/* 255 */             brightness = MapColor.Brightness.LOWEST;
/*     */           } 
/*     */         } 
/*     */         
/* 259 */         if (mapColor != MapColor.CLEAR) {
/* 260 */           mapState.setColor(n, o, mapColor.getRenderColorByte(brightness));
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, @Nullable EquipmentSlot slot) {
/* 270 */     MapState mapState = getMapState(stack, (World)world);
/* 271 */     if (mapState == null)
/* 272 */       return;  if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity;
/* 273 */       mapState.update(playerEntity, stack); }
/*     */ 
/*     */     
/* 276 */     if (!mapState.locked && slot != null && slot.getType() == EquipmentSlot.Type.HAND) {
/* 277 */       updateColors((World)world, entity, mapState);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onCraft(ItemStack stack, World world) {
/* 284 */     MapPostProcessingComponent mapPostProcessingComponent = stack.<MapPostProcessingComponent>remove(DataComponentTypes.MAP_POST_PROCESSING);
/* 285 */     if (mapPostProcessingComponent == null)
/* 286 */       return;  if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 287 */       switch (null.field_49271[mapPostProcessingComponent.ordinal()]) {
/*     */         case 1:
/* 289 */           copyMap(stack, serverWorld);
/*     */           break;
/*     */         case 2:
/* 292 */           scale(stack, serverWorld);
/*     */           break;
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   private static void scale(ItemStack map, ServerWorld world) {
/* 299 */     MapState mapState = getMapState(map, (World)world);
/* 300 */     if (mapState != null) {
/* 301 */       MapIdComponent mapIdComponent = world.increaseAndGetMapId();
/* 302 */       world.putMapState(mapIdComponent, mapState.zoomOut());
/* 303 */       map.set(DataComponentTypes.MAP_ID, mapIdComponent);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void copyMap(ItemStack stack, ServerWorld world) {
/* 308 */     MapState mapState = getMapState(stack, (World)world);
/* 309 */     if (mapState != null) {
/* 310 */       MapIdComponent mapIdComponent = world.increaseAndGetMapId();
/* 311 */       MapState mapState2 = mapState.copy();
/* 312 */       world.putMapState(mapIdComponent, mapState2);
/* 313 */       stack.set(DataComponentTypes.MAP_ID, mapIdComponent);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult useOnBlock(ItemUsageContext context) {
/* 319 */     BlockState blockState = context.getWorld().getBlockState(context.getBlockPos());
/* 320 */     if (blockState.isIn(BlockTags.BANNERS)) {
/* 321 */       if (!(context.getWorld()).isClient) {
/* 322 */         MapState mapState = getMapState(context.getStack(), context.getWorld());
/* 323 */         if (mapState != null && !mapState.addBanner((WorldAccess)context.getWorld(), context.getBlockPos())) {
/* 324 */           return (ActionResult)ActionResult.FAIL;
/*     */         }
/*     */       } 
/*     */       
/* 328 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 330 */     return super.useOnBlock(context);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\FilledMapItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */