/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.HashSet;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import net.fabricmc.fabric.api.attachment.v1.AttachmentTarget;
/*     */ import net.fabricmc.fabric.api.blockview.v2.RenderDataBlockEntity;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.component.ComponentChanges;
/*     */ import net.minecraft.component.ComponentMap;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.MergedComponentMap;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.storage.NbtReadView;
/*     */ import net.minecraft.storage.NbtWriteView;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.ItemScatterer;
/*     */ import net.minecraft.util.crash.CrashReportSection;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.world.HeightLimitView;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class BlockEntity
/*     */   implements RenderDataBlockEntity, AttachmentTarget
/*     */ {
/*     */   private static final Codec<BlockEntityType<?>> TYPE_CODEC = Registries.BLOCK_ENTITY_TYPE.getCodec();
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final BlockEntityType<?> type;
/*     */   @Nullable
/*     */   protected World world;
/*     */   protected final BlockPos pos;
/*     */   protected boolean removed;
/*     */   private BlockState cachedState;
/*     */   private ComponentMap components;
/*     */   
/*     */   public BlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
/*  90 */     this.components = ComponentMap.EMPTY; this.type = type;
/*  91 */     this.pos = pos.toImmutable();
/*  92 */     validateSupports(state);
/*  93 */     this.cachedState = state;
/*     */   }
/*     */   
/*     */   private void validateSupports(BlockState state) {
/*  97 */     if (!supports(state)) {
/*  98 */       throw new IllegalStateException("Invalid block entity " + getNameForReport() + " state at " + String.valueOf(this.pos) + ", got " + String.valueOf(state));
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean supports(BlockState state) {
/* 103 */     return this.type.supports(state);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static BlockPos posFromNbt(ChunkPos chunkPos, NbtCompound nbt) {
/* 114 */     int i = nbt.getInt("x", 0);
/* 115 */     int j = nbt.getInt("y", 0);
/* 116 */     int k = nbt.getInt("z", 0);
/* 117 */     int l = ChunkSectionPos.getSectionCoord(i);
/* 118 */     int m = ChunkSectionPos.getSectionCoord(k);
/* 119 */     if (l != chunkPos.x || m != chunkPos.z) {
/* 120 */       LOGGER.warn("Block entity {} found in a wrong chunk, expected position from chunk {}", nbt, chunkPos);
/* 121 */       i = chunkPos.getOffsetX(ChunkSectionPos.getLocalCoord(i));
/* 122 */       k = chunkPos.getOffsetZ(ChunkSectionPos.getLocalCoord(k));
/*     */     } 
/*     */     
/* 125 */     return new BlockPos(i, j, k);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public World getWorld() {
/* 135 */     return this.world;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWorld(World world) {
/* 145 */     this.world = world;
/*     */   }
/*     */   
/*     */   public boolean hasWorld() {
/* 149 */     return (this.world != null);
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
/*     */   protected void readData(ReadView view) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void read(ReadView view) {
/* 171 */     readData(view);
/* 172 */     this.components = view.read("components", ComponentMap.CODEC).orElse(ComponentMap.EMPTY);
/*     */   }
/*     */   
/*     */   public final void readComponentlessData(ReadView view) {
/* 176 */     readData(view);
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
/*     */   protected void writeData(WriteView view) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final NbtCompound createNbtWithIdentifyingData(RegistryWrapper.WrapperLookup registries)
/*     */   {
/* 204 */     ErrorReporter.Logging logging = new ErrorReporter.Logging(getReporterContext(), LOGGER); 
/* 205 */     try { NbtWriteView nbtWriteView = NbtWriteView.create((ErrorReporter)logging, registries);
/* 206 */       writeFullData((WriteView)nbtWriteView);
/*     */ 
/*     */ 
/*     */       
/* 210 */       NbtCompound nbtCompound = nbtWriteView.getNbt(); logging.close(); return nbtCompound; }
/*     */     catch (Throwable throwable) { try { logging.close(); }
/*     */       catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */        throw throwable; }
/* 214 */      } public void writeFullData(WriteView view) { writeDataWithoutId(view);
/* 215 */     writeIdentifyingData(view); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void writeDataWithId(WriteView view) {
/* 228 */     writeDataWithoutId(view);
/* 229 */     writeId(view);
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
/*     */   public final NbtCompound createNbt(RegistryWrapper.WrapperLookup registries)
/*     */   {
/* 244 */     ErrorReporter.Logging logging = new ErrorReporter.Logging(getReporterContext(), LOGGER); 
/* 245 */     try { NbtWriteView nbtWriteView = NbtWriteView.create((ErrorReporter)logging, registries);
/* 246 */       writeDataWithoutId((WriteView)nbtWriteView);
/*     */ 
/*     */ 
/*     */       
/* 250 */       NbtCompound nbtCompound = nbtWriteView.getNbt(); logging.close(); return nbtCompound; }
/*     */     catch (Throwable throwable) { try { logging.close(); }
/*     */       catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */        throw throwable; }
/* 254 */      } public void writeDataWithoutId(WriteView data) { writeData(data);
/* 255 */     data.put("components", ComponentMap.CODEC, this.components); }
/*     */ 
/*     */   
/*     */   public final NbtCompound createComponentlessNbt(RegistryWrapper.WrapperLookup registries)
/*     */   {
/* 260 */     ErrorReporter.Logging logging = new ErrorReporter.Logging(getReporterContext(), LOGGER); 
/* 261 */     try { NbtWriteView nbtWriteView = NbtWriteView.create((ErrorReporter)logging, registries);
/* 262 */       writeComponentlessData((WriteView)nbtWriteView);
/*     */ 
/*     */ 
/*     */       
/* 266 */       NbtCompound nbtCompound = nbtWriteView.getNbt(); logging.close(); return nbtCompound; }
/*     */     catch (Throwable throwable) { try { logging.close(); }
/*     */       catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */        throw throwable; }
/* 270 */      } public void writeComponentlessData(WriteView view) { writeData(view); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void writeId(WriteView view) {
/* 280 */     writeId(view, getType());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void writeId(WriteView view, BlockEntityType<?> type) {
/* 287 */     view.put("id", TYPE_CODEC, type);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void writeIdentifyingData(WriteView view) {
/* 298 */     writeId(view);
/* 299 */     view.putInt("x", this.pos.getX());
/* 300 */     view.putInt("y", this.pos.getY());
/* 301 */     view.putInt("z", this.pos.getZ());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static BlockEntity createFromNbt(BlockPos pos, BlockState state, NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
/*     */     BlockEntity blockEntity;
/* 313 */     BlockEntityType<?> blockEntityType = nbt.get("id", TYPE_CODEC).orElse(null);
/* 314 */     if (blockEntityType == null) {
/* 315 */       LOGGER.error("Skipping block entity with invalid type: {}", nbt.get("id"));
/* 316 */       return null;
/*     */     } 
/*     */     
/*     */     try {
/* 320 */       blockEntity = (BlockEntity)blockEntityType.instantiate(pos, state);
/* 321 */     } catch (Throwable throwable) {
/* 322 */       LOGGER.error("Failed to create block entity {} for block {} at position {} ", new Object[] { blockEntityType, pos, state, throwable });
/* 323 */       return null;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 328 */     try { ErrorReporter.Logging logging = new ErrorReporter.Logging(blockEntity.getReporterContext(), LOGGER); 
/* 329 */       try { blockEntity.read(NbtReadView.create((ErrorReporter)logging, registries, nbt));
/*     */ 
/*     */ 
/*     */         
/* 333 */         BlockEntity blockEntity1 = blockEntity;
/* 334 */         logging.close(); return blockEntity1; } catch (Throwable throwable) { try { logging.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (Throwable throwable)
/* 335 */     { LOGGER.error("Failed to load data for block entity {} for block {} at position {}", new Object[] { blockEntityType, pos, state, throwable });
/* 336 */       return null; }
/*     */   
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
/*     */   public void markDirty() {
/* 349 */     if (this.world != null) {
/* 350 */       markDirty(this.world, this.pos, this.cachedState);
/*     */     }
/*     */   }
/*     */   
/*     */   protected static void markDirty(World world, BlockPos pos, BlockState state) {
/* 355 */     world.markDirty(pos);
/* 356 */     if (!state.isAir()) {
/* 357 */       world.updateComparators(pos, state.getBlock());
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockPos getPos() {
/* 365 */     return this.pos;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockState getCachedState() {
/* 374 */     return this.cachedState;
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
/*     */   @Nullable
/*     */   public Packet<ClientPlayPacketListener> toUpdatePacket() {
/* 398 */     return null;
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
/*     */   public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
/* 418 */     return new NbtCompound();
/*     */   }
/*     */   
/*     */   public boolean isRemoved() {
/* 422 */     return this.removed;
/*     */   }
/*     */   
/*     */   public void markRemoved() {
/* 426 */     this.removed = true;
/*     */   }
/*     */   
/*     */   public void cancelRemoval() {
/* 430 */     this.removed = false;
/*     */   }
/*     */   
/*     */   public void onBlockReplaced(BlockPos pos, BlockState oldState) {
/* 434 */     BlockEntity blockEntity = this; if (blockEntity instanceof Inventory) { Inventory inventory = (Inventory)blockEntity; if (this.world != null) {
/* 435 */         ItemScatterer.spawn(this.world, pos, inventory);
/*     */       } }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean onSyncedBlockEvent(int type, int data) {
/* 446 */     return false;
/*     */   }
/*     */   
/*     */   public void populateCrashReport(CrashReportSection crashReportSection) {
/* 450 */     crashReportSection.add("Name", this::getNameForReport);
/* 451 */     Objects.requireNonNull(getCachedState()); crashReportSection.add("Cached block", getCachedState()::toString);
/* 452 */     if (this.world == null) {
/* 453 */       crashReportSection.add("Block location", () -> String.valueOf(this.pos) + " (world missing)");
/*     */     } else {
/* 455 */       Objects.requireNonNull(this.world.getBlockState(this.pos)); crashReportSection.add("Actual block", this.world.getBlockState(this.pos)::toString);
/* 456 */       CrashReportSection.addBlockLocation(crashReportSection, (HeightLimitView)this.world, this.pos);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getNameForReport() {
/* 461 */     return String.valueOf(Registries.BLOCK_ENTITY_TYPE.getId(getType())) + " // " + String.valueOf(Registries.BLOCK_ENTITY_TYPE.getId(getType()));
/*     */   }
/*     */   
/*     */   public BlockEntityType<?> getType() {
/* 465 */     return this.type;
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public void setCachedState(BlockState state) {
/* 470 */     validateSupports(state);
/* 471 */     this.cachedState = state;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readComponents(ComponentsAccess components) {}
/*     */   
/*     */   public final void readComponents(ItemStack stack) {
/* 478 */     readComponents(stack.getDefaultComponents(), stack.getComponentChanges());
/*     */   }
/*     */   
/*     */   public final void readComponents(ComponentMap defaultComponents, ComponentChanges components) {
/* 482 */     Set<ComponentType<?>> set = new HashSet<>();
/* 483 */     set.add(DataComponentTypes.BLOCK_ENTITY_DATA);
/* 484 */     set.add(DataComponentTypes.BLOCK_STATE);
/* 485 */     MergedComponentMap mergedComponentMap = MergedComponentMap.create(defaultComponents, components);
/* 486 */     readComponents(new ComponentsAccess(this, set, (ComponentMap)mergedComponentMap)
/*     */         {
/*     */           @Nullable
/*     */           public <T> T get(ComponentType<? extends T> type) {
/* 490 */             this.field_50173.add(type);
/* 491 */             return (T)this.field_50174.get(type);
/*     */           }
/*     */ 
/*     */           
/*     */           public <T> T getOrDefault(ComponentType<? extends T> type, T fallback) {
/* 496 */             this.field_50173.add(type);
/* 497 */             return (T)this.field_50174.getOrDefault(type, fallback);
/*     */           }
/*     */         });
/* 500 */     Objects.requireNonNull(set); ComponentChanges componentChanges = components.withRemovedIf(set::contains);
/* 501 */     this.components = componentChanges.toAddedRemovedPair().added();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addComponents(ComponentMap.Builder builder) {}
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public void removeFromCopiedStackData(WriteView view) {}
/*     */   
/*     */   public final ComponentMap createComponentMap() {
/* 512 */     ComponentMap.Builder builder = ComponentMap.builder();
/* 513 */     builder.addAll(this.components);
/* 514 */     addComponents(builder);
/* 515 */     return builder.build();
/*     */   }
/*     */   
/*     */   public ComponentMap getComponents() {
/* 519 */     return this.components;
/*     */   }
/*     */   
/*     */   public void setComponents(ComponentMap components) {
/* 523 */     this.components = components;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static Text tryParseCustomName(ReadView view, String key) {
/* 528 */     return view.read(key, TextCodecs.CODEC).orElse(null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ErrorReporter.Context getReporterContext()
/*     */   {
/* 538 */     return new ReporterContext(this); } private static final class ReporterContext extends Record implements ErrorReporter.Context { private final BlockEntity blockEntity; public String getName() { return this.blockEntity.getNameForReport() + "@" + this.blockEntity.getNameForReport(); }
/*     */ 
/*     */     
/*     */     ReporterContext(BlockEntity blockEntity) {
/*     */       this.blockEntity = blockEntity;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/block/entity/BlockEntity$ReporterContext;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/block/entity/BlockEntity$ReporterContext;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/entity/BlockEntity$ReporterContext;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/block/entity/BlockEntity$ReporterContext;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/block/entity/BlockEntity$ReporterContext;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/block/entity/BlockEntity$ReporterContext;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public BlockEntity blockEntity() {
/*     */       return this.blockEntity;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\BlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */