/*     */ package net.minecraft.block.entity;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.StructureBlock;
/*     */ import net.minecraft.block.enums.StructureBlockMode;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.structure.StructurePlacementData;
/*     */ import net.minecraft.structure.StructureTemplate;
/*     */ import net.minecraft.structure.StructureTemplateManager;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.InvalidIdentifierException;
/*     */ import net.minecraft.util.StringHelper;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class StructureBlockBlockEntity extends BlockEntity implements StructureBoxRendering {
/*     */   private static final int field_31367 = 5;
/*     */   public static final int field_31364 = 48;
/*     */   public static final int field_31365 = 48;
/*     */   public static final String AUTHOR_KEY = "author";
/*     */   private static final String DEFAULT_AUTHOR = "";
/*     */   private static final String DEFAULT_METADATA = "";
/*     */   private static final BlockPos DEFAULT_OFFSET = new BlockPos(0, 1, 0);
/*     */   private static final Vec3i DEFAULT_SIZE = Vec3i.ZERO;
/*     */   private static final BlockRotation DEFAULT_ROTATION = BlockRotation.NONE;
/*     */   private static final BlockMirror DEFAULT_MIRROR = BlockMirror.NONE;
/*     */   private static final boolean DEFAULT_IGNORE_ENTITIES = true;
/*     */   private static final boolean DEFAULT_STRICT = false;
/*     */   private static final boolean DEFAULT_POWERED = false;
/*     */   private static final boolean DEFAULT_SHOW_AIR = false;
/*     */   private static final boolean DEFAULT_SHOW_BOUNDING_BOX = true;
/*     */   private static final float DEFAULT_INTEGRITY = 1.0F;
/*     */   private static final long DEFAULT_SEED = 0L;
/*     */   @Nullable
/*     */   private Identifier templateName;
/*     */   private String author;
/*     */   private String metadata;
/*     */   private BlockPos offset;
/*     */   private Vec3i size;
/*     */   private BlockMirror mirror;
/*     */   private BlockRotation rotation;
/*     */   private StructureBlockMode mode;
/*     */   private boolean ignoreEntities;
/*     */   private boolean strict;
/*     */   private boolean powered;
/*     */   private boolean showAir;
/*     */   private boolean showBoundingBox;
/*     */   private float integrity;
/*     */   private long seed;
/*     */   
/*     */   public StructureBlockBlockEntity(BlockPos pos, BlockState state) {
/*  74 */     super(BlockEntityType.STRUCTURE_BLOCK, pos, state); this.author = ""; this.metadata = ""; this.offset = DEFAULT_OFFSET; this.size = DEFAULT_SIZE; this.mirror = BlockMirror.NONE; this.rotation = BlockRotation.NONE; this.ignoreEntities = true; this.strict = false; this.powered = false; this.showAir = false; this.showBoundingBox = true; this.integrity = 1.0F; this.seed = 0L;
/*  75 */     this.mode = (StructureBlockMode)state.get((Property)StructureBlock.MODE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/*  80 */     super.writeData(view);
/*  81 */     view.putString("name", getTemplateName());
/*  82 */     view.putString("author", this.author);
/*  83 */     view.putString("metadata", this.metadata);
/*  84 */     view.putInt("posX", this.offset.getX());
/*  85 */     view.putInt("posY", this.offset.getY());
/*  86 */     view.putInt("posZ", this.offset.getZ());
/*  87 */     view.putInt("sizeX", this.size.getX());
/*  88 */     view.putInt("sizeY", this.size.getY());
/*  89 */     view.putInt("sizeZ", this.size.getZ());
/*  90 */     view.put("rotation", BlockRotation.ENUM_NAME_CODEC, this.rotation);
/*  91 */     view.put("mirror", BlockMirror.ENUM_NAME_CODEC, this.mirror);
/*  92 */     view.put("mode", StructureBlockMode.CODEC, this.mode);
/*  93 */     view.putBoolean("ignoreEntities", this.ignoreEntities);
/*  94 */     view.putBoolean("strict", this.strict);
/*  95 */     view.putBoolean("powered", this.powered);
/*  96 */     view.putBoolean("showair", this.showAir);
/*  97 */     view.putBoolean("showboundingbox", this.showBoundingBox);
/*  98 */     view.putFloat("integrity", this.integrity);
/*  99 */     view.putLong("seed", this.seed);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/* 104 */     super.readData(view);
/* 105 */     setTemplateName(view.getString("name", ""));
/* 106 */     this.author = view.getString("author", "");
/* 107 */     this.metadata = view.getString("metadata", "");
/* 108 */     int i = MathHelper.clamp(view.getInt("posX", DEFAULT_OFFSET.getX()), -48, 48);
/* 109 */     int j = MathHelper.clamp(view.getInt("posY", DEFAULT_OFFSET.getY()), -48, 48);
/* 110 */     int k = MathHelper.clamp(view.getInt("posZ", DEFAULT_OFFSET.getZ()), -48, 48);
/* 111 */     this.offset = new BlockPos(i, j, k);
/* 112 */     int l = MathHelper.clamp(view.getInt("sizeX", DEFAULT_SIZE.getX()), 0, 48);
/* 113 */     int m = MathHelper.clamp(view.getInt("sizeY", DEFAULT_SIZE.getY()), 0, 48);
/* 114 */     int n = MathHelper.clamp(view.getInt("sizeZ", DEFAULT_SIZE.getZ()), 0, 48);
/* 115 */     this.size = new Vec3i(l, m, n);
/* 116 */     this.rotation = view.read("rotation", BlockRotation.ENUM_NAME_CODEC).orElse(DEFAULT_ROTATION);
/* 117 */     this.mirror = view.read("mirror", BlockMirror.ENUM_NAME_CODEC).orElse(DEFAULT_MIRROR);
/* 118 */     this.mode = view.read("mode", StructureBlockMode.CODEC).orElse(StructureBlockMode.DATA);
/* 119 */     this.ignoreEntities = view.getBoolean("ignoreEntities", true);
/* 120 */     this.strict = view.getBoolean("strict", false);
/* 121 */     this.powered = view.getBoolean("powered", false);
/* 122 */     this.showAir = view.getBoolean("showair", false);
/* 123 */     this.showBoundingBox = view.getBoolean("showboundingbox", true);
/* 124 */     this.integrity = view.getFloat("integrity", 1.0F);
/* 125 */     this.seed = view.getLong("seed", 0L);
/* 126 */     updateBlockMode();
/*     */   }
/*     */   
/*     */   private void updateBlockMode() {
/* 130 */     if (this.world == null)
/* 131 */       return;  BlockPos blockPos = getPos();
/* 132 */     BlockState blockState = this.world.getBlockState(blockPos);
/* 133 */     if (blockState.isOf(Blocks.STRUCTURE_BLOCK)) {
/* 134 */       this.world.setBlockState(blockPos, (BlockState)blockState.with((Property)StructureBlock.MODE, (Comparable)this.mode), 2);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntityUpdateS2CPacket toUpdatePacket() {
/* 140 */     return BlockEntityUpdateS2CPacket.create(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
/* 145 */     return createComponentlessNbt(registries);
/*     */   }
/*     */   
/*     */   public boolean openScreen(PlayerEntity player) {
/* 149 */     if (!player.isCreativeLevelTwoOp()) {
/* 150 */       return false;
/*     */     }
/* 152 */     if ((player.getWorld()).isClient) {
/* 153 */       player.openStructureBlockScreen(this);
/*     */     }
/*     */     
/* 156 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTemplateName() {
/* 161 */     return (this.templateName == null) ? "" : this.templateName.toString();
/*     */   }
/*     */   
/*     */   public boolean hasStructureName() {
/* 165 */     return (this.templateName != null);
/*     */   }
/*     */   
/*     */   public void setTemplateName(@Nullable String templateName) {
/* 169 */     setTemplateName(StringHelper.isEmpty(templateName) ? null : Identifier.tryParse(templateName));
/*     */   }
/*     */   
/*     */   public void setTemplateName(@Nullable Identifier templateName) {
/* 173 */     this.templateName = templateName;
/*     */   }
/*     */   
/*     */   public void setAuthor(LivingEntity entity) {
/* 177 */     this.author = entity.getName().getString();
/*     */   }
/*     */   
/*     */   public BlockPos getOffset() {
/* 181 */     return this.offset;
/*     */   }
/*     */   
/*     */   public void setOffset(BlockPos offset) {
/* 185 */     this.offset = offset;
/*     */   }
/*     */   
/*     */   public Vec3i getSize() {
/* 189 */     return this.size;
/*     */   }
/*     */   
/*     */   public void setSize(Vec3i size) {
/* 193 */     this.size = size;
/*     */   }
/*     */   
/*     */   public BlockMirror getMirror() {
/* 197 */     return this.mirror;
/*     */   }
/*     */   
/*     */   public void setMirror(BlockMirror mirror) {
/* 201 */     this.mirror = mirror;
/*     */   }
/*     */   
/*     */   public BlockRotation getRotation() {
/* 205 */     return this.rotation;
/*     */   }
/*     */   
/*     */   public void setRotation(BlockRotation rotation) {
/* 209 */     this.rotation = rotation;
/*     */   }
/*     */   
/*     */   public String getMetadata() {
/* 213 */     return this.metadata;
/*     */   }
/*     */   
/*     */   public void setMetadata(String metadata) {
/* 217 */     this.metadata = metadata;
/*     */   }
/*     */   
/*     */   public StructureBlockMode getMode() {
/* 221 */     return this.mode;
/*     */   }
/*     */   
/*     */   public void setMode(StructureBlockMode mode) {
/* 225 */     this.mode = mode;
/* 226 */     BlockState blockState = this.world.getBlockState(getPos());
/* 227 */     if (blockState.isOf(Blocks.STRUCTURE_BLOCK)) {
/* 228 */       this.world.setBlockState(getPos(), (BlockState)blockState.with((Property)StructureBlock.MODE, (Comparable)mode), 2);
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean shouldIgnoreEntities() {
/* 233 */     return this.ignoreEntities;
/*     */   }
/*     */   
/*     */   public boolean isStrict() {
/* 237 */     return this.strict;
/*     */   }
/*     */   
/*     */   public void setIgnoreEntities(boolean ignoreEntities) {
/* 241 */     this.ignoreEntities = ignoreEntities;
/*     */   }
/*     */   
/*     */   public void setStrict(boolean bl) {
/* 245 */     this.strict = bl;
/*     */   }
/*     */   
/*     */   public float getIntegrity() {
/* 249 */     return this.integrity;
/*     */   }
/*     */   
/*     */   public void setIntegrity(float integrity) {
/* 253 */     this.integrity = integrity;
/*     */   }
/*     */   
/*     */   public long getSeed() {
/* 257 */     return this.seed;
/*     */   }
/*     */   
/*     */   public void setSeed(long seed) {
/* 261 */     this.seed = seed;
/*     */   }
/*     */   
/*     */   public boolean detectStructureSize() {
/* 265 */     if (this.mode != StructureBlockMode.SAVE) {
/* 266 */       return false;
/*     */     }
/* 268 */     BlockPos blockPos = getPos();
/* 269 */     int i = 80;
/* 270 */     BlockPos blockPos2 = new BlockPos(blockPos.getX() - 80, this.world.getBottomY(), blockPos.getZ() - 80);
/* 271 */     BlockPos blockPos3 = new BlockPos(blockPos.getX() + 80, this.world.getTopYInclusive(), blockPos.getZ() + 80);
/* 272 */     Stream<BlockPos> stream = streamCornerPos(blockPos2, blockPos3);
/* 273 */     return getStructureBox(blockPos, stream).filter(box -> {
/*     */           int i = box.getMaxX() - box.getMinX();
/*     */           
/*     */           int j = box.getMaxY() - box.getMinY();
/*     */           int k = box.getMaxZ() - box.getMinZ();
/*     */           if (i > 1 && j > 1 && k > 1) {
/*     */             this.offset = new BlockPos(box.getMinX() - blockPos.getX() + 1, box.getMinY() - blockPos.getY() + 1, box.getMinZ() - blockPos.getZ() + 1);
/*     */             this.size = new Vec3i(i - 1, j - 1, k - 1);
/*     */             markDirty();
/*     */             BlockState blockState = this.world.getBlockState(blockPos);
/*     */             this.world.updateListeners(blockPos, blockState, blockState, 3);
/*     */             return true;
/*     */           } 
/*     */           return false;
/* 287 */         }).isPresent();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Stream<BlockPos> streamCornerPos(BlockPos start, BlockPos end) {
/* 297 */     Objects.requireNonNull(this.world); return BlockPos.stream(start, end).filter(pos -> this.world.getBlockState(pos).isOf(Blocks.STRUCTURE_BLOCK)).map(this.world::getBlockEntity)
/* 298 */       .filter(blockEntity -> blockEntity instanceof StructureBlockBlockEntity)
/* 299 */       .map(blockEntity -> (StructureBlockBlockEntity)blockEntity)
/* 300 */       .filter(blockEntity -> (blockEntity.mode == StructureBlockMode.CORNER && Objects.equals(this.templateName, blockEntity.templateName)))
/* 301 */       .map(BlockEntity::getPos);
/*     */   }
/*     */   
/*     */   private static Optional<BlockBox> getStructureBox(BlockPos pos, Stream<BlockPos> corners) {
/* 305 */     Iterator<BlockPos> iterator = corners.iterator();
/* 306 */     if (!iterator.hasNext()) {
/* 307 */       return Optional.empty();
/*     */     }
/* 309 */     BlockPos blockPos = iterator.next();
/* 310 */     BlockBox blockBox = new BlockBox(blockPos);
/* 311 */     if (iterator.hasNext()) {
/* 312 */       Objects.requireNonNull(blockBox); iterator.forEachRemaining(blockBox::encompass);
/*     */     } else {
/* 314 */       blockBox.encompass(pos);
/*     */     } 
/*     */     
/* 317 */     return Optional.of(blockBox);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean saveStructure() {
/* 322 */     return (this.mode != StructureBlockMode.SAVE) ? false : saveStructure(true);
/*     */   }
/*     */   public boolean saveStructure(boolean toDisk) {
/*     */     ServerWorld serverWorld;
/* 326 */     if (this.templateName != null) { World world = this.world; if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; }
/*     */       
/*     */       else
/*     */       
/* 330 */       { return false; }  } else { return false; }
/*     */     
/*     */     BlockPos blockPos = getPos().add((Vec3i)this.offset);
/*     */     return saveStructure(serverWorld, this.templateName, blockPos, this.size, this.ignoreEntities, this.author, toDisk, List.of());
/*     */   }
/*     */   public static boolean saveStructure(ServerWorld world, Identifier templateId, BlockPos start, Vec3i size, boolean ignoreEntities, String author, boolean toDisk, List<Block> list) {
/*     */     StructureTemplate structureTemplate;
/* 337 */     StructureTemplateManager structureTemplateManager = world.getStructureTemplateManager();
/*     */ 
/*     */     
/*     */     try {
/* 341 */       structureTemplate = structureTemplateManager.getTemplateOrBlank(templateId);
/* 342 */     } catch (InvalidIdentifierException invalidIdentifierException) {
/* 343 */       return false;
/*     */     } 
/*     */     
/* 346 */     structureTemplate.saveFromWorld((World)world, start, size, !ignoreEntities, Stream.concat(list.stream(), Stream.of(Blocks.STRUCTURE_VOID)).toList());
/* 347 */     structureTemplate.setAuthor(author);
/* 348 */     if (toDisk) {
/*     */       try {
/* 350 */         return structureTemplateManager.saveTemplate(templateId);
/* 351 */       } catch (InvalidIdentifierException invalidIdentifierException) {
/* 352 */         return false;
/*     */       } 
/*     */     }
/* 355 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Random createRandom(long seed) {
/* 360 */     return (seed == 0L) ? Random.create(Util.getMeasuringTimeMs()) : Random.create(seed);
/*     */   }
/*     */   
/*     */   public boolean loadAndTryPlaceStructure(ServerWorld world) {
/* 364 */     if (this.mode != StructureBlockMode.LOAD || this.templateName == null)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 376 */       return false; }  StructureTemplate structureTemplate = world.getStructureTemplateManager().getTemplate(this.templateName).orElse(null); if (structureTemplate == null)
/*     */       return false;  if (structureTemplate.getSize().equals(this.size)) {
/*     */       loadAndPlaceStructure(world, structureTemplate); return true;
/*     */     } 
/*     */     loadStructure(structureTemplate);
/* 381 */     return false; } public boolean loadStructure(ServerWorld world) { StructureTemplate structureTemplate = getStructureTemplate(world);
/* 382 */     if (structureTemplate == null) {
/* 383 */       return false;
/*     */     }
/* 385 */     loadStructure(structureTemplate);
/* 386 */     return true; }
/*     */ 
/*     */ 
/*     */   
/*     */   private void loadStructure(StructureTemplate template) {
/* 391 */     this.author = !StringHelper.isEmpty(template.getAuthor()) ? template.getAuthor() : "";
/* 392 */     this.size = template.getSize();
/* 393 */     markDirty();
/*     */   }
/*     */   
/*     */   public void loadAndPlaceStructure(ServerWorld world) {
/* 397 */     StructureTemplate structureTemplate = getStructureTemplate(world);
/* 398 */     if (structureTemplate != null) {
/* 399 */       loadAndPlaceStructure(world, structureTemplate);
/*     */     }
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private StructureTemplate getStructureTemplate(ServerWorld world) {
/* 405 */     return (this.templateName == null) ? null : world.getStructureTemplateManager().getTemplate(this.templateName).orElse(null);
/*     */   }
/*     */   
/*     */   private void loadAndPlaceStructure(ServerWorld world, StructureTemplate template) {
/* 409 */     loadStructure(template);
/*     */     
/* 411 */     StructurePlacementData structurePlacementData = (new StructurePlacementData()).setMirror(this.mirror).setRotation(this.rotation).setIgnoreEntities(this.ignoreEntities).setUpdateNeighbors(this.strict);
/*     */ 
/*     */ 
/*     */     
/* 415 */     if (this.integrity < 1.0F) {
/* 416 */       structurePlacementData.clearProcessors().addProcessor((StructureProcessor)new BlockRotStructureProcessor(MathHelper.clamp(this.integrity, 0.0F, 1.0F))).setRandom(createRandom(this.seed));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 421 */     BlockPos blockPos = getPos().add((Vec3i)this.offset);
/* 422 */     template.place((ServerWorldAccess)world, blockPos, blockPos, structurePlacementData, createRandom(this.seed), 0x2 | (this.strict ? 816 : 0));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unloadStructure() {
/* 433 */     if (this.templateName == null)
/* 434 */       return;  ServerWorld serverWorld = (ServerWorld)this.world;
/* 435 */     StructureTemplateManager structureTemplateManager = serverWorld.getStructureTemplateManager();
/* 436 */     structureTemplateManager.unloadTemplate(this.templateName);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isStructureAvailable() {
/* 441 */     if (this.mode != StructureBlockMode.LOAD || this.world.isClient || this.templateName == null)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 451 */       return false; }  ServerWorld serverWorld = (ServerWorld)this.world; StructureTemplateManager structureTemplateManager = serverWorld.getStructureTemplateManager();
/*     */     try {
/*     */       return structureTemplateManager.getTemplate(this.templateName).isPresent();
/*     */     } catch (InvalidIdentifierException invalidIdentifierException) {
/*     */       return false;
/* 456 */     }  } public boolean isPowered() { return this.powered; }
/*     */ 
/*     */   
/*     */   public void setPowered(boolean powered) {
/* 460 */     this.powered = powered;
/*     */   }
/*     */   
/*     */   public boolean shouldShowAir() {
/* 464 */     return this.showAir;
/*     */   }
/*     */   
/*     */   public void setShowAir(boolean showAir) {
/* 468 */     this.showAir = showAir;
/*     */   }
/*     */   
/*     */   public boolean shouldShowBoundingBox() {
/* 472 */     return this.showBoundingBox;
/*     */   }
/*     */   
/*     */   public void setShowBoundingBox(boolean showBoundingBox) {
/* 476 */     this.showBoundingBox = showBoundingBox;
/*     */   }
/*     */ 
/*     */   
/*     */   public StructureBoxRendering.RenderMode getRenderMode() {
/* 481 */     if (this.mode != StructureBlockMode.SAVE && this.mode != StructureBlockMode.LOAD)
/* 482 */       return StructureBoxRendering.RenderMode.NONE; 
/* 483 */     if (this.mode == StructureBlockMode.SAVE && this.showAir) {
/* 484 */       return StructureBoxRendering.RenderMode.BOX_AND_INVISIBLE_BLOCKS;
/*     */     }
/* 486 */     return (this.mode == StructureBlockMode.SAVE || this.showBoundingBox) ? StructureBoxRendering.RenderMode.BOX : StructureBoxRendering.RenderMode.NONE;
/*     */   }
/*     */ 
/*     */   
/*     */   public StructureBoxRendering.StructureBox getStructureBox() {
/*     */     int m, n;
/* 492 */     BlockPos blockPos = getOffset();
/* 493 */     Vec3i vec3i = getSize();
/* 494 */     int i = blockPos.getX();
/* 495 */     int j = blockPos.getZ();
/* 496 */     int k = blockPos.getY();
/* 497 */     int l = k + vec3i.getY();
/*     */ 
/*     */     
/* 500 */     switch (null.field_4402[this.mirror.ordinal()]) {
/*     */       case 1:
/* 502 */         m = vec3i.getX();
/* 503 */         n = -vec3i.getZ();
/*     */         break;
/*     */       case 2:
/* 506 */         m = -vec3i.getX();
/* 507 */         n = vec3i.getZ();
/*     */         break;
/*     */       default:
/* 510 */         m = vec3i.getX();
/* 511 */         n = vec3i.getZ();
/*     */         break;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 518 */     switch (null.field_4401[this.rotation.ordinal()])
/*     */     { case 1:
/* 520 */         o = (n < 0) ? i : (i + 1);
/* 521 */         p = (m < 0) ? (j + 1) : j;
/* 522 */         q = o - n;
/* 523 */         r = p + m;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 544 */         return StructureBoxRendering.StructureBox.create(o, k, p, q, l, r);case 2: o = (m < 0) ? i : (i + 1); p = (n < 0) ? j : (j + 1); q = o - m; r = p - n; return StructureBoxRendering.StructureBox.create(o, k, p, q, l, r);case 3: o = (n < 0) ? (i + 1) : i; p = (m < 0) ? j : (j + 1); q = o + n; r = p - m; return StructureBoxRendering.StructureBox.create(o, k, p, q, l, r); }  int o = (m < 0) ? (i + 1) : i; int p = (n < 0) ? (j + 1) : j; int q = o + m; int r = p + n; return StructureBoxRendering.StructureBox.create(o, k, p, q, l, r); } public enum Action { UPDATE_DATA, SAVE_AREA, LOAD_AREA, SCAN_AREA; }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\StructureBlockBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */