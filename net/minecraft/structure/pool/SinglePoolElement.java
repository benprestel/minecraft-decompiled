/*     */ package net.minecraft.structure.pool;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.enums.StructureBlockMode;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.structure.StructureLiquidSettings;
/*     */ import net.minecraft.structure.StructurePlacementData;
/*     */ import net.minecraft.structure.StructureTemplate;
/*     */ import net.minecraft.structure.StructureTemplateManager;
/*     */ import net.minecraft.structure.processor.BlockIgnoreStructureProcessor;
/*     */ import net.minecraft.structure.processor.JigsawReplacementStructureProcessor;
/*     */ import net.minecraft.structure.processor.StructureProcessor;
/*     */ import net.minecraft.structure.processor.StructureProcessorList;
/*     */ import net.minecraft.structure.processor.StructureProcessorType;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ 
/*     */ public class SinglePoolElement
/*     */   extends StructurePoolElement {
/*  48 */   private static final Comparator<StructureTemplate.JigsawBlockInfo> JIGSAW_BLOCK_INFO_COMPARATOR = Comparator.<StructureTemplate.JigsawBlockInfo>comparingInt(StructureTemplate.JigsawBlockInfo::selectionPriority).reversed(); private static final Codec<Either<Identifier, StructureTemplate>> LOCATION_CODEC = Codec.of(SinglePoolElement::encodeLocation, Identifier.CODEC.map(Either::left)); public static final MapCodec<SinglePoolElement> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)locationGetter(), (App)processorsGetter(), (App)projectionGetter(), (App)overrideLiquidSettingsGetter()).apply((Applicative)instance, SinglePoolElement::new)); }
/*     */   
/*     */   protected final Either<Identifier, StructureTemplate> location;
/*     */   protected final RegistryEntry<StructureProcessorList> processors;
/*     */   protected final Optional<StructureLiquidSettings> overrideLiquidSettings;
/*     */   
/*     */   private static <T> DataResult<T> encodeLocation(Either<Identifier, StructureTemplate> location, DynamicOps<T> ops, T prefix) {
/*  55 */     Optional<Identifier> optional = location.left();
/*  56 */     if (optional.isEmpty())
/*  57 */       return DataResult.error(() -> "Can not serialize a runtime pool element"); 
/*  58 */     return Identifier.CODEC.encode(optional.get(), ops, prefix);
/*     */   }
/*     */   
/*     */   protected static <E extends SinglePoolElement> RecordCodecBuilder<E, RegistryEntry<StructureProcessorList>> processorsGetter() {
/*  62 */     return StructureProcessorType.REGISTRY_CODEC.fieldOf("processors").forGetter(pool -> pool.processors);
/*     */   }
/*     */   
/*     */   protected static <E extends SinglePoolElement> RecordCodecBuilder<E, Optional<StructureLiquidSettings>> overrideLiquidSettingsGetter() {
/*  66 */     return StructureLiquidSettings.codec.optionalFieldOf("override_liquid_settings").forGetter(pool -> pool.overrideLiquidSettings);
/*     */   }
/*     */   
/*     */   protected static <E extends SinglePoolElement> RecordCodecBuilder<E, Either<Identifier, StructureTemplate>> locationGetter() {
/*  70 */     return LOCATION_CODEC.fieldOf("location").forGetter(pool -> pool.location);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected SinglePoolElement(Either<Identifier, StructureTemplate> location, RegistryEntry<StructureProcessorList> processors, StructurePool.Projection projection, Optional<StructureLiquidSettings> overrideLiquidSettings) {
/*  79 */     super(projection);
/*  80 */     this.location = location;
/*  81 */     this.processors = processors;
/*  82 */     this.overrideLiquidSettings = overrideLiquidSettings;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3i getStart(StructureTemplateManager structureTemplateManager, BlockRotation rotation) {
/*  87 */     StructureTemplate structureTemplate = getStructure(structureTemplateManager);
/*  88 */     return structureTemplate.getRotatedSize(rotation);
/*     */   }
/*     */   
/*     */   private StructureTemplate getStructure(StructureTemplateManager structureTemplateManager) {
/*  92 */     Objects.requireNonNull(structureTemplateManager); return (StructureTemplate)this.location.map(structureTemplateManager::getTemplateOrBlank, Function.identity());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<StructureTemplate.StructureBlockInfo> getDataStructureBlocks(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation, boolean mirroredAndRotated) {
/*  98 */     StructureTemplate structureTemplate = getStructure(structureTemplateManager);
/*  99 */     ObjectArrayList objectArrayList = structureTemplate.getInfosForBlock(pos, (new StructurePlacementData()).setRotation(rotation), Blocks.STRUCTURE_BLOCK, mirroredAndRotated);
/*     */ 
/*     */     
/* 102 */     List<StructureTemplate.StructureBlockInfo> list2 = Lists.newArrayList();
/*     */     
/* 104 */     for (StructureTemplate.StructureBlockInfo structureBlockInfo : objectArrayList) {
/* 105 */       NbtCompound nbtCompound = structureBlockInfo.nbt();
/* 106 */       if (nbtCompound == null)
/* 107 */         continue;  StructureBlockMode structureBlockMode = nbtCompound.get("mode", StructureBlockMode.CODEC).orElseThrow();
/* 108 */       if (structureBlockMode != StructureBlockMode.DATA)
/* 109 */         continue;  list2.add(structureBlockInfo);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 114 */     return list2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<StructureTemplate.JigsawBlockInfo> getStructureBlockInfos(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation, Random random) {
/* 121 */     List<StructureTemplate.JigsawBlockInfo> list = getStructure(structureTemplateManager).getJigsawInfos(pos, rotation);
/* 122 */     Util.shuffle(list, random);
/* 123 */     sort(list);
/* 124 */     return list;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   static void sort(List<StructureTemplate.JigsawBlockInfo> blocks) {
/* 129 */     blocks.sort(JIGSAW_BLOCK_INFO_COMPARATOR);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockBox getBoundingBox(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation) {
/* 134 */     StructureTemplate structureTemplate = getStructure(structureTemplateManager);
/* 135 */     return structureTemplate.calculateBoundingBox((new StructurePlacementData()).setRotation(rotation), pos);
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
/*     */   public boolean generate(StructureTemplateManager structureTemplateManager, StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, BlockPos pos, BlockPos pivot, BlockRotation rotation, BlockBox box, Random random, StructureLiquidSettings liquidSettings, boolean keepJigsaws) {
/* 152 */     StructureTemplate structureTemplate = getStructure(structureTemplateManager);
/* 153 */     StructurePlacementData structurePlacementData = createPlacementData(rotation, box, liquidSettings, keepJigsaws);
/* 154 */     if (structureTemplate.place((ServerWorldAccess)world, pos, pivot, structurePlacementData, random, 18)) {
/*     */ 
/*     */       
/* 157 */       List<StructureTemplate.StructureBlockInfo> list = StructureTemplate.process((ServerWorldAccess)world, pos, pivot, structurePlacementData, getDataStructureBlocks(structureTemplateManager, pos, rotation, false)); for (StructureTemplate.StructureBlockInfo structureBlockInfo : list)
/*     */       {
/*     */         
/* 160 */         method_16756((WorldAccess)world, structureBlockInfo, pos, rotation, random, box);
/*     */       }
/*     */       
/* 163 */       return true;
/*     */     } 
/*     */     return false;
/*     */   }
/*     */   protected StructurePlacementData createPlacementData(BlockRotation rotation, BlockBox box, StructureLiquidSettings liquidSettings, boolean keepJigsaws) {
/* 168 */     StructurePlacementData structurePlacementData = new StructurePlacementData();
/* 169 */     structurePlacementData.setBoundingBox(box);
/* 170 */     structurePlacementData.setRotation(rotation);
/* 171 */     structurePlacementData.setUpdateNeighbors(true);
/* 172 */     structurePlacementData.setIgnoreEntities(false);
/* 173 */     structurePlacementData.addProcessor((StructureProcessor)BlockIgnoreStructureProcessor.IGNORE_STRUCTURE_BLOCKS);
/* 174 */     structurePlacementData.setInitializeMobs(true);
/* 175 */     structurePlacementData.setLiquidSettings(this.overrideLiquidSettings.orElse(liquidSettings));
/* 176 */     if (!keepJigsaws) {
/* 177 */       structurePlacementData.addProcessor((StructureProcessor)JigsawReplacementStructureProcessor.INSTANCE);
/*     */     }
/*     */     
/* 180 */     Objects.requireNonNull(structurePlacementData); ((StructureProcessorList)this.processors.value()).getList().forEach(structurePlacementData::addProcessor);
/* 181 */     Objects.requireNonNull(structurePlacementData); getProjection().getProcessors().forEach(structurePlacementData::addProcessor);
/* 182 */     return structurePlacementData;
/*     */   }
/*     */ 
/*     */   
/*     */   public StructurePoolElementType<?> getType() {
/* 187 */     return StructurePoolElementType.SINGLE_POOL_ELEMENT;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 191 */     return "Single[" + String.valueOf(this.location) + "]";
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public Identifier getIdOrThrow() {
/* 196 */     return (Identifier)this.location.orThrow();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\pool\SinglePoolElement.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */