/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.List;
/*     */ import net.minecraft.structure.processor.StructureProcessor;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StructurePlacementData
/*     */ {
/*     */   private BlockMirror mirror = BlockMirror.NONE;
/*     */   private BlockRotation rotation = BlockRotation.NONE;
/*     */   private BlockPos position = BlockPos.ORIGIN;
/*     */   private boolean ignoreEntities;
/*     */   @Nullable
/*     */   private BlockBox boundingBox;
/*     */   
/*     */   public StructurePlacementData copy() {
/*  31 */     StructurePlacementData structurePlacementData = new StructurePlacementData();
/*  32 */     structurePlacementData.mirror = this.mirror;
/*  33 */     structurePlacementData.rotation = this.rotation;
/*  34 */     structurePlacementData.position = this.position;
/*  35 */     structurePlacementData.ignoreEntities = this.ignoreEntities;
/*  36 */     structurePlacementData.boundingBox = this.boundingBox;
/*  37 */     structurePlacementData.liquidSettings = this.liquidSettings;
/*  38 */     structurePlacementData.random = this.random;
/*  39 */     structurePlacementData.field_15575 = this.field_15575;
/*  40 */     structurePlacementData.processors.addAll(this.processors);
/*  41 */     structurePlacementData.updateNeighbors = this.updateNeighbors;
/*  42 */     structurePlacementData.initializeMobs = this.initializeMobs;
/*  43 */     return structurePlacementData;
/*     */   } private StructureLiquidSettings liquidSettings = StructureLiquidSettings.APPLY_WATERLOGGING; @Nullable
/*     */   private Random random; private int field_15575; private final List<StructureProcessor> processors = Lists.newArrayList(); private boolean updateNeighbors; private boolean initializeMobs;
/*     */   public StructurePlacementData setMirror(BlockMirror mirror) {
/*  47 */     this.mirror = mirror;
/*  48 */     return this;
/*     */   }
/*     */   
/*     */   public StructurePlacementData setRotation(BlockRotation rotation) {
/*  52 */     this.rotation = rotation;
/*  53 */     return this;
/*     */   }
/*     */   
/*     */   public StructurePlacementData setPosition(BlockPos position) {
/*  57 */     this.position = position;
/*  58 */     return this;
/*     */   }
/*     */   
/*     */   public StructurePlacementData setIgnoreEntities(boolean ignoreEntities) {
/*  62 */     this.ignoreEntities = ignoreEntities;
/*  63 */     return this;
/*     */   }
/*     */   
/*     */   public StructurePlacementData setBoundingBox(BlockBox boundingBox) {
/*  67 */     this.boundingBox = boundingBox;
/*  68 */     return this;
/*     */   }
/*     */   
/*     */   public StructurePlacementData setRandom(@Nullable Random random) {
/*  72 */     this.random = random;
/*  73 */     return this;
/*     */   }
/*     */   
/*     */   public StructurePlacementData setLiquidSettings(StructureLiquidSettings liquidSettings) {
/*  77 */     this.liquidSettings = liquidSettings;
/*  78 */     return this;
/*     */   }
/*     */   
/*     */   public StructurePlacementData setUpdateNeighbors(boolean updateNeighbors) {
/*  82 */     this.updateNeighbors = updateNeighbors;
/*  83 */     return this;
/*     */   }
/*     */   
/*     */   public StructurePlacementData clearProcessors() {
/*  87 */     this.processors.clear();
/*  88 */     return this;
/*     */   }
/*     */   
/*     */   public StructurePlacementData addProcessor(StructureProcessor processor) {
/*  92 */     this.processors.add(processor);
/*  93 */     return this;
/*     */   }
/*     */   
/*     */   public StructurePlacementData removeProcessor(StructureProcessor processor) {
/*  97 */     this.processors.remove(processor);
/*  98 */     return this;
/*     */   }
/*     */   
/*     */   public BlockMirror getMirror() {
/* 102 */     return this.mirror;
/*     */   }
/*     */   
/*     */   public BlockRotation getRotation() {
/* 106 */     return this.rotation;
/*     */   }
/*     */   
/*     */   public BlockPos getPosition() {
/* 110 */     return this.position;
/*     */   }
/*     */   
/*     */   public Random getRandom(@Nullable BlockPos pos) {
/* 114 */     if (this.random != null) {
/* 115 */       return this.random;
/*     */     }
/* 117 */     return (pos == null) ? Random.create(Util.getMeasuringTimeMs()) : Random.create(MathHelper.hashCode((Vec3i)pos));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldIgnoreEntities() {
/* 122 */     return this.ignoreEntities;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public BlockBox getBoundingBox() {
/* 127 */     return this.boundingBox;
/*     */   }
/*     */   
/*     */   public boolean shouldUpdateNeighbors() {
/* 131 */     return this.updateNeighbors;
/*     */   }
/*     */   
/*     */   public List<StructureProcessor> getProcessors() {
/* 135 */     return this.processors;
/*     */   }
/*     */   
/*     */   public boolean shouldApplyWaterlogging() {
/* 139 */     return (this.liquidSettings == StructureLiquidSettings.APPLY_WATERLOGGING);
/*     */   }
/*     */   
/*     */   public StructureTemplate.PalettedBlockInfoList getRandomBlockInfos(List<StructureTemplate.PalettedBlockInfoList> infoLists, @Nullable BlockPos pos) {
/* 143 */     int i = infoLists.size();
/* 144 */     if (i == 0) {
/* 145 */       throw new IllegalStateException("No palettes");
/*     */     }
/* 147 */     return infoLists.get(getRandom(pos).nextInt(i));
/*     */   }
/*     */ 
/*     */   
/*     */   public StructurePlacementData setInitializeMobs(boolean initializeMobs) {
/* 152 */     this.initializeMobs = initializeMobs;
/* 153 */     return this;
/*     */   }
/*     */   
/*     */   public boolean shouldInitializeMobs() {
/* 157 */     return this.initializeMobs;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StructurePlacementData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */