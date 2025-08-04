/*     */ package net.minecraft.command.argument;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.Set;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.pattern.CachedBlockPosition;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtHelper;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.NbtReadView;
/*     */ import net.minecraft.storage.NbtWriteView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class BlockStateArgument implements Predicate<CachedBlockPosition> {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final BlockState state;
/*     */   
/*     */   public BlockStateArgument(BlockState state, Set<Property<?>> properties, @Nullable NbtCompound data) {
/*  30 */     this.state = state;
/*  31 */     this.properties = properties;
/*  32 */     this.data = data;
/*     */   } private final Set<Property<?>> properties; @Nullable
/*     */   private final NbtCompound data;
/*     */   public BlockState getBlockState() {
/*  36 */     return this.state;
/*     */   }
/*     */   
/*     */   public Set<Property<?>> getProperties() {
/*  40 */     return this.properties;
/*     */   }
/*     */   
/*     */   public boolean test(CachedBlockPosition cachedBlockPosition) {
/*  44 */     BlockState blockState = cachedBlockPosition.getBlockState();
/*  45 */     if (!blockState.isOf(this.state.getBlock())) {
/*  46 */       return false;
/*     */     }
/*  48 */     for (Property<?> property : this.properties) {
/*  49 */       if (blockState.get(property) != this.state.get(property)) {
/*  50 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  54 */     if (this.data != null) {
/*     */ 
/*     */       
/*  57 */       BlockEntity blockEntity = cachedBlockPosition.getBlockEntity();
/*  58 */       return (blockEntity != null && NbtHelper.matches((NbtElement)this.data, (NbtElement)blockEntity.createNbtWithIdentifyingData((RegistryWrapper.WrapperLookup)cachedBlockPosition.getWorld().getRegistryManager()), true));
/*     */     } 
/*     */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean test(ServerWorld world, BlockPos pos) {
/*  65 */     return test(new CachedBlockPosition((WorldView)world, pos, false));
/*     */   }
/*     */   
/*     */   public boolean setBlockState(ServerWorld world, BlockPos pos, int flags) {
/*  69 */     BlockState blockState = ((flags & 0x10) != 0) ? this.state : Block.postProcessState(this.state, (WorldAccess)world, pos);
/*  70 */     if (blockState.isAir()) {
/*  71 */       blockState = this.state;
/*     */     }
/*     */     
/*  74 */     blockState = copyPropertiesTo(blockState);
/*  75 */     boolean bl = false;
/*  76 */     if (world.setBlockState(pos, blockState, flags)) {
/*  77 */       bl = true;
/*     */     }
/*     */     
/*  80 */     if (this.data != null) {
/*  81 */       BlockEntity blockEntity = world.getBlockEntity(pos);
/*  82 */       if (blockEntity != null) {
/*  83 */         ErrorReporter.Logging logging = new ErrorReporter.Logging(LOGGER); 
/*  84 */         try { DynamicRegistryManager dynamicRegistryManager = world.getRegistryManager();
/*  85 */           ErrorReporter errorReporter = logging.makeChild(blockEntity.getReporterContext());
/*  86 */           NbtWriteView nbtWriteView = NbtWriteView.create(errorReporter.makeChild(() -> "(before)"), (RegistryWrapper.WrapperLookup)dynamicRegistryManager);
/*  87 */           blockEntity.writeDataWithoutId((WriteView)nbtWriteView);
/*  88 */           NbtCompound nbtCompound = nbtWriteView.getNbt();
/*  89 */           blockEntity.read(NbtReadView.create((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)dynamicRegistryManager, this.data));
/*  90 */           NbtWriteView nbtWriteView2 = NbtWriteView.create(errorReporter.makeChild(() -> "(after)"), (RegistryWrapper.WrapperLookup)dynamicRegistryManager);
/*  91 */           blockEntity.writeDataWithoutId((WriteView)nbtWriteView2);
/*  92 */           NbtCompound nbtCompound2 = nbtWriteView2.getNbt();
/*  93 */           if (!nbtCompound2.equals(nbtCompound))
/*  94 */           { bl = true;
/*  95 */             blockEntity.markDirty();
/*  96 */             world.getChunkManager().markForUpdate(pos); }  logging.close(); }
/*     */         catch (Throwable throwable) { try { logging.close(); }
/*     */           catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */            throw throwable; }
/*     */       
/*     */       } 
/* 102 */     }  return bl;
/*     */   }
/*     */   
/*     */   private BlockState copyPropertiesTo(BlockState state) {
/* 106 */     if (state == this.state) {
/* 107 */       return state;
/*     */     }
/* 109 */     for (Property<?> property : this.properties) {
/* 110 */       state = copyProperty(state, this.state, property);
/*     */     }
/*     */     
/* 113 */     return state;
/*     */   }
/*     */ 
/*     */   
/*     */   private static <T extends Comparable<T>> BlockState copyProperty(BlockState to, BlockState from, Property<T> property) {
/* 118 */     return (BlockState)to.withIfExists(property, from.get(property));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\BlockStateArgument.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */