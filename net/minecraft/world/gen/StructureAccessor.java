/*     */ package net.minecraft.world.gen;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import it.unimi.dsi.fastutil.longs.LongIterator;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.structure.StructurePiece;
/*     */ import net.minecraft.structure.StructureStart;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.ChunkRegion;
/*     */ import net.minecraft.world.StructureHolder;
/*     */ import net.minecraft.world.StructureLocator;
/*     */ import net.minecraft.world.StructurePresence;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.chunk.ChunkStatus;
/*     */ import net.minecraft.world.gen.chunk.placement.StructurePlacement;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class StructureAccessor {
/*     */   private final WorldAccess world;
/*     */   private final GeneratorOptions options;
/*     */   private final StructureLocator locator;
/*     */   
/*     */   public StructureAccessor(WorldAccess world, GeneratorOptions options, StructureLocator locator) {
/*  39 */     this.world = world;
/*  40 */     this.options = options;
/*  41 */     this.locator = locator;
/*     */   }
/*     */   
/*     */   public StructureAccessor forRegion(ChunkRegion region) {
/*  45 */     if (region.toServerWorld() != this.world) {
/*  46 */       throw new IllegalStateException("Using invalid structure manager (source level: " + String.valueOf(region.toServerWorld()) + ", region: " + String.valueOf(region));
/*     */     }
/*  48 */     return new StructureAccessor((WorldAccess)region, this.options, this.locator);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<StructureStart> getStructureStarts(ChunkPos pos, Predicate<Structure> predicate) {
/*  53 */     Map<Structure, LongSet> map = this.world.getChunk(pos.x, pos.z, ChunkStatus.STRUCTURE_REFERENCES).getStructureReferences();
/*  54 */     ImmutableList.Builder<StructureStart> builder = ImmutableList.builder();
/*     */     
/*  56 */     for (Map.Entry<Structure, LongSet> entry : map.entrySet()) {
/*  57 */       Structure structure = entry.getKey();
/*  58 */       if (predicate.test(structure)) {
/*  59 */         Objects.requireNonNull(builder); acceptStructureStarts(structure, entry.getValue(), builder::add);
/*     */       } 
/*     */     } 
/*     */     
/*  63 */     return (List<StructureStart>)builder.build();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<StructureStart> getStructureStarts(ChunkSectionPos sectionPos, Structure structure) {
/*  71 */     LongSet longSet = this.world.getChunk(sectionPos.getSectionX(), sectionPos.getSectionZ(), ChunkStatus.STRUCTURE_REFERENCES).getStructureReferences(structure);
/*  72 */     ImmutableList.Builder<StructureStart> builder = ImmutableList.builder();
/*  73 */     Objects.requireNonNull(builder); acceptStructureStarts(structure, longSet, builder::add);
/*  74 */     return (List<StructureStart>)builder.build();
/*     */   }
/*     */   
/*     */   public void acceptStructureStarts(Structure structure, LongSet structureStartPositions, Consumer<StructureStart> consumer) {
/*  78 */     for (LongIterator<Long> longIterator = structureStartPositions.iterator(); longIterator.hasNext(); ) { long l = ((Long)longIterator.next()).longValue();
/*     */ 
/*     */ 
/*     */       
/*  82 */       ChunkSectionPos chunkSectionPos = ChunkSectionPos.from(new ChunkPos(l), this.world.getBottomSectionCoord());
/*  83 */       StructureStart structureStart = getStructureStart(chunkSectionPos, structure, (StructureHolder)this.world.getChunk(chunkSectionPos.getSectionX(), chunkSectionPos.getSectionZ(), ChunkStatus.STRUCTURE_STARTS));
/*     */ 
/*     */       
/*  86 */       if (structureStart != null && structureStart.hasChildren()) {
/*  87 */         consumer.accept(structureStart);
/*     */       } }
/*     */   
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public StructureStart getStructureStart(ChunkSectionPos pos, Structure structure, StructureHolder holder) {
/*  94 */     return holder.getStructureStart(structure);
/*     */   }
/*     */   
/*     */   public void setStructureStart(ChunkSectionPos pos, Structure structure, StructureStart structureStart, StructureHolder holder) {
/*  98 */     holder.setStructureStart(structure, structureStart);
/*     */   }
/*     */   
/*     */   public void addStructureReference(ChunkSectionPos pos, Structure structure, long reference, StructureHolder holder) {
/* 102 */     holder.addStructureReference(structure, reference);
/*     */   }
/*     */   
/*     */   public boolean shouldGenerateStructures() {
/* 106 */     return this.options.shouldGenerateStructures();
/*     */   }
/*     */   
/*     */   public StructureStart getStructureAt(BlockPos pos, Structure structure) {
/* 110 */     for (StructureStart structureStart : getStructureStarts(ChunkSectionPos.from(pos), structure)) {
/* 111 */       if (structureStart.getBoundingBox().contains((Vec3i)pos)) {
/* 112 */         return structureStart;
/*     */       }
/*     */     } 
/*     */     
/* 116 */     return StructureStart.DEFAULT;
/*     */   }
/*     */   
/*     */   public StructureStart getStructureContaining(BlockPos pos, TagKey<Structure> tag) {
/* 120 */     return getStructureContaining(pos, structure -> structure.isIn(tagKey));
/*     */   }
/*     */   
/*     */   public StructureStart getStructureContaining(BlockPos pos, RegistryEntryList<Structure> structures) {
/* 124 */     Objects.requireNonNull(structures); return getStructureContaining(pos, structures::contains);
/*     */   }
/*     */   
/*     */   public StructureStart getStructureContaining(BlockPos pos, Predicate<RegistryEntry<Structure>> predicate) {
/* 128 */     Registry<Structure> registry = getRegistryManager().getOrThrow(RegistryKeys.STRUCTURE);
/*     */ 
/*     */     
/* 131 */     for (StructureStart structureStart : getStructureStarts(new ChunkPos(pos), structure -> { Objects.requireNonNull(predicate); return ((Boolean)registry.getEntry(registry.getRawId(structure)).map(predicate::test).orElse(Boolean.valueOf(false))).booleanValue();
/*     */         })) {
/* 133 */       if (structureContains(pos, structureStart)) {
/* 134 */         return structureStart;
/*     */       }
/*     */     } 
/*     */     
/* 138 */     return StructureStart.DEFAULT;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public StructureStart getStructureContaining(BlockPos pos, Structure structure) {
/* 148 */     for (StructureStart structureStart : getStructureStarts(ChunkSectionPos.from(pos), structure)) {
/* 149 */       if (structureContains(pos, structureStart)) {
/* 150 */         return structureStart;
/*     */       }
/*     */     } 
/*     */     
/* 154 */     return StructureStart.DEFAULT;
/*     */   }
/*     */   
/*     */   public boolean structureContains(BlockPos pos, StructureStart structureStart) {
/* 158 */     for (StructurePiece structurePiece : structureStart.getChildren()) {
/* 159 */       if (structurePiece.getBoundingBox().contains((Vec3i)pos)) {
/* 160 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 164 */     return false;
/*     */   }
/*     */   
/*     */   public boolean hasStructureReferences(BlockPos pos) {
/* 168 */     ChunkSectionPos chunkSectionPos = ChunkSectionPos.from(pos);
/* 169 */     return this.world.getChunk(chunkSectionPos.getSectionX(), chunkSectionPos.getSectionZ(), ChunkStatus.STRUCTURE_REFERENCES).hasStructureReferences();
/*     */   }
/*     */   
/*     */   public Map<Structure, LongSet> getStructureReferences(BlockPos pos) {
/* 173 */     ChunkSectionPos chunkSectionPos = ChunkSectionPos.from(pos);
/* 174 */     return this.world.getChunk(chunkSectionPos.getSectionX(), chunkSectionPos.getSectionZ(), ChunkStatus.STRUCTURE_REFERENCES).getStructureReferences();
/*     */   }
/*     */   
/*     */   public StructurePresence getStructurePresence(ChunkPos chunkPos, Structure structure, StructurePlacement placement, boolean skipReferencedStructures) {
/* 178 */     return this.locator.getStructurePresence(chunkPos, structure, placement, skipReferencedStructures);
/*     */   }
/*     */   
/*     */   public void incrementReferences(StructureStart structureStart) {
/* 182 */     structureStart.incrementReferences();
/* 183 */     this.locator.incrementReferences(structureStart.getPos(), structureStart.getStructure());
/*     */   }
/*     */   
/*     */   public DynamicRegistryManager getRegistryManager() {
/* 187 */     return this.world.getRegistryManager();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\StructureAccessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */