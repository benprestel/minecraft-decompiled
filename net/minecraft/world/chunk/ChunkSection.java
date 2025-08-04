/*     */ package net.minecraft.world.chunk;
/*     */ 
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.collection.IndexedIterable;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.BiomeKeys;
/*     */ import net.minecraft.world.biome.source.BiomeSupplier;
/*     */ import net.minecraft.world.biome.source.util.MultiNoiseUtil;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ChunkSection
/*     */ {
/*     */   public static final int field_31406 = 16;
/*     */   public static final int field_31407 = 16;
/*     */   public static final int field_31408 = 4096;
/*     */   public static final int field_34555 = 2;
/*     */   
/*     */   private ChunkSection(ChunkSection section) {
/*  28 */     this.nonEmptyBlockCount = section.nonEmptyBlockCount;
/*  29 */     this.randomTickableBlockCount = section.randomTickableBlockCount;
/*  30 */     this.nonEmptyFluidCount = section.nonEmptyFluidCount;
/*  31 */     this.blockStateContainer = section.blockStateContainer.copy();
/*  32 */     this.biomeContainer = section.biomeContainer.copy();
/*     */   }
/*     */   private short nonEmptyBlockCount; private short randomTickableBlockCount; private short nonEmptyFluidCount; private final PalettedContainer<BlockState> blockStateContainer; private ReadableContainer<RegistryEntry<Biome>> biomeContainer;
/*     */   public ChunkSection(PalettedContainer<BlockState> blockStateContainer, ReadableContainer<RegistryEntry<Biome>> biomeContainer) {
/*  36 */     this.blockStateContainer = blockStateContainer;
/*  37 */     this.biomeContainer = biomeContainer;
/*  38 */     calculateCounts();
/*     */   }
/*     */   
/*     */   public ChunkSection(Registry<Biome> biomeRegistry) {
/*  42 */     this.blockStateContainer = new PalettedContainer<>((IndexedIterable<BlockState>)Block.STATE_IDS, Blocks.AIR.getDefaultState(), PalettedContainer.PaletteProvider.BLOCK_STATE);
/*  43 */     this.biomeContainer = new PalettedContainer(biomeRegistry.getIndexedEntries(), biomeRegistry.getOrThrow(BiomeKeys.PLAINS), PalettedContainer.PaletteProvider.BIOME);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockState getBlockState(int x, int y, int z) {
/*  49 */     return this.blockStateContainer.get(x, y, z);
/*     */   }
/*     */   
/*     */   public FluidState getFluidState(int x, int y, int z) {
/*  53 */     return ((BlockState)this.blockStateContainer.get(x, y, z)).getFluidState();
/*     */   }
/*     */   
/*     */   public void lock() {
/*  57 */     this.blockStateContainer.lock();
/*     */   }
/*     */   
/*     */   public void unlock() {
/*  61 */     this.blockStateContainer.unlock();
/*     */   }
/*     */   
/*     */   public BlockState setBlockState(int x, int y, int z, BlockState state) {
/*  65 */     return setBlockState(x, y, z, state, true);
/*     */   }
/*     */   
/*     */   public BlockState setBlockState(int x, int y, int z, BlockState state, boolean lock) {
/*     */     BlockState blockState;
/*  70 */     if (lock) {
/*  71 */       blockState = this.blockStateContainer.swap(x, y, z, state);
/*     */     } else {
/*  73 */       blockState = this.blockStateContainer.swapUnsafe(x, y, z, state);
/*     */     } 
/*     */     
/*  76 */     FluidState fluidState = blockState.getFluidState();
/*  77 */     FluidState fluidState2 = state.getFluidState();
/*  78 */     if (!blockState.isAir()) {
/*  79 */       this.nonEmptyBlockCount = (short)(this.nonEmptyBlockCount - 1);
/*  80 */       if (blockState.hasRandomTicks()) {
/*  81 */         this.randomTickableBlockCount = (short)(this.randomTickableBlockCount - 1);
/*     */       }
/*     */     } 
/*     */     
/*  85 */     if (!fluidState.isEmpty()) {
/*  86 */       this.nonEmptyFluidCount = (short)(this.nonEmptyFluidCount - 1);
/*     */     }
/*     */     
/*  89 */     if (!state.isAir()) {
/*  90 */       this.nonEmptyBlockCount = (short)(this.nonEmptyBlockCount + 1);
/*  91 */       if (state.hasRandomTicks()) {
/*  92 */         this.randomTickableBlockCount = (short)(this.randomTickableBlockCount + 1);
/*     */       }
/*     */     } 
/*     */     
/*  96 */     if (!fluidState2.isEmpty()) {
/*  97 */       this.nonEmptyFluidCount = (short)(this.nonEmptyFluidCount + 1);
/*     */     }
/*     */     
/* 100 */     return blockState;
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/* 104 */     return (this.nonEmptyBlockCount == 0);
/*     */   }
/*     */   
/*     */   public boolean hasRandomTicks() {
/* 108 */     return (hasRandomBlockTicks() || hasRandomFluidTicks());
/*     */   }
/*     */   
/*     */   public boolean hasRandomBlockTicks() {
/* 112 */     return (this.randomTickableBlockCount > 0);
/*     */   }
/*     */   
/*     */   public boolean hasRandomFluidTicks() {
/* 116 */     return (this.nonEmptyFluidCount > 0);
/*     */   }
/*     */   
/*     */   class BlockStateCounter implements PalettedContainer.Counter<BlockState> { public int nonEmptyBlockCount;
/*     */     public int randomTickableBlockCount;
/*     */     public int nonEmptyFluidCount;
/*     */     
/*     */     BlockStateCounter(ChunkSection chunkSection) {}
/*     */     
/*     */     public void accept(BlockState blockState, int i) {
/* 126 */       FluidState fluidState = blockState.getFluidState();
/* 127 */       if (!blockState.isAir()) {
/* 128 */         this.nonEmptyBlockCount += i;
/* 129 */         if (blockState.hasRandomTicks()) {
/* 130 */           this.randomTickableBlockCount += i;
/*     */         }
/*     */       } 
/*     */       
/* 134 */       if (!fluidState.isEmpty()) {
/* 135 */         this.nonEmptyBlockCount += i;
/* 136 */         if (fluidState.hasRandomTicks())
/* 137 */           this.nonEmptyFluidCount += i; 
/*     */       } 
/*     */     } }
/*     */ 
/*     */   
/*     */   public void calculateCounts() {
/* 143 */     BlockStateCounter blockStateCounter = new BlockStateCounter(this);
/* 144 */     this.blockStateContainer.count(blockStateCounter);
/* 145 */     this.nonEmptyBlockCount = (short)blockStateCounter.nonEmptyBlockCount;
/* 146 */     this.randomTickableBlockCount = (short)blockStateCounter.randomTickableBlockCount;
/* 147 */     this.nonEmptyFluidCount = (short)blockStateCounter.nonEmptyFluidCount;
/*     */   }
/*     */   
/*     */   public PalettedContainer<BlockState> getBlockStateContainer() {
/* 151 */     return this.blockStateContainer;
/*     */   }
/*     */   
/*     */   public ReadableContainer<RegistryEntry<Biome>> getBiomeContainer() {
/* 155 */     return this.biomeContainer;
/*     */   }
/*     */   
/*     */   public void readDataPacket(PacketByteBuf buf) {
/* 159 */     this.nonEmptyBlockCount = buf.readShort();
/* 160 */     this.blockStateContainer.readPacket(buf);
/* 161 */     PalettedContainer<RegistryEntry<Biome>> palettedContainer = this.biomeContainer.slice();
/* 162 */     palettedContainer.readPacket(buf);
/* 163 */     this.biomeContainer = palettedContainer;
/*     */   }
/*     */   
/*     */   public void readBiomePacket(PacketByteBuf buf) {
/* 167 */     PalettedContainer<RegistryEntry<Biome>> palettedContainer = this.biomeContainer.slice();
/* 168 */     palettedContainer.readPacket(buf);
/* 169 */     this.biomeContainer = palettedContainer;
/*     */   }
/*     */   
/*     */   public void toPacket(PacketByteBuf buf) {
/* 173 */     buf.writeShort(this.nonEmptyBlockCount);
/* 174 */     this.blockStateContainer.writePacket(buf);
/* 175 */     this.biomeContainer.writePacket(buf);
/*     */   }
/*     */   
/*     */   public int getPacketSize() {
/* 179 */     return 2 + this.blockStateContainer.getPacketSize() + this.biomeContainer.getPacketSize();
/*     */   }
/*     */   
/*     */   public boolean hasAny(Predicate<BlockState> predicate) {
/* 183 */     return this.blockStateContainer.hasAny(predicate);
/*     */   }
/*     */   
/*     */   public RegistryEntry<Biome> getBiome(int x, int y, int z) {
/* 187 */     return this.biomeContainer.get(x, y, z);
/*     */   }
/*     */   
/*     */   public void populateBiomes(BiomeSupplier biomeSupplier, MultiNoiseUtil.MultiNoiseSampler sampler, int x, int y, int z) {
/* 191 */     PalettedContainer<RegistryEntry<Biome>> palettedContainer = this.biomeContainer.slice();
/* 192 */     int i = 4;
/*     */     
/* 194 */     for (int j = 0; j < 4; j++) {
/* 195 */       for (int k = 0; k < 4; k++) {
/* 196 */         for (int l = 0; l < 4; l++) {
/* 197 */           palettedContainer.swapUnsafe(j, k, l, biomeSupplier.getBiome(x + j, y + k, z + l, sampler));
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 202 */     this.biomeContainer = palettedContainer;
/*     */   }
/*     */   
/*     */   public ChunkSection copy() {
/* 206 */     return new ChunkSection(this);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\ChunkSection.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */