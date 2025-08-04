/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import net.minecraft.nbt.NbtOps;
/*     */ import net.minecraft.registry.RegistryOps;
/*     */ import net.minecraft.structure.pool.StructurePoolElement;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.gen.structure.JigsawStructure;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PoolStructurePiece
/*     */   extends StructurePiece
/*     */ {
/*     */   protected final StructurePoolElement poolElement;
/*     */   protected BlockPos pos;
/*     */   private final int groundLevelDelta;
/*     */   protected final BlockRotation rotation;
/*     */   private final List<JigsawJunction> junctions;
/*     */   private final StructureTemplateManager structureTemplateManager;
/*     */   private final StructureLiquidSettings liquidSettings;
/*     */   
/*     */   public PoolStructurePiece(StructureTemplateManager structureTemplateManager, StructurePoolElement poolElement, BlockPos pos, int groundLevelDelta, BlockRotation rotation, BlockBox boundingBox, StructureLiquidSettings liquidSettings) {
/*  41 */     super(StructurePieceType.JIGSAW, 0, boundingBox); this.junctions = Lists.newArrayList();
/*  42 */     this.structureTemplateManager = structureTemplateManager;
/*  43 */     this.poolElement = poolElement;
/*  44 */     this.pos = pos;
/*  45 */     this.groundLevelDelta = groundLevelDelta;
/*  46 */     this.rotation = rotation;
/*  47 */     this.liquidSettings = liquidSettings;
/*     */   }
/*     */   
/*     */   public PoolStructurePiece(StructureContext context, NbtCompound nbt) {
/*  51 */     super(StructurePieceType.JIGSAW, nbt); this.junctions = Lists.newArrayList();
/*  52 */     this.structureTemplateManager = context.structureTemplateManager();
/*  53 */     this.pos = new BlockPos(nbt.getInt("PosX", 0), nbt.getInt("PosY", 0), nbt.getInt("PosZ", 0));
/*  54 */     this.groundLevelDelta = nbt.getInt("ground_level_delta", 0);
/*  55 */     RegistryOps registryOps = context.registryManager().getOps((DynamicOps)NbtOps.INSTANCE);
/*     */     
/*  57 */     this.poolElement = (StructurePoolElement)nbt.get("pool_element", StructurePoolElement.CODEC, (DynamicOps)registryOps).orElseThrow(() -> new IllegalStateException("Invalid pool element found"));
/*  58 */     this.rotation = nbt.get("rotation", BlockRotation.ENUM_NAME_CODEC).orElseThrow();
/*  59 */     this.boundingBox = this.poolElement.getBoundingBox(this.structureTemplateManager, this.pos, this.rotation);
/*  60 */     NbtList nbtList = nbt.getListOrEmpty("junctions");
/*  61 */     this.junctions.clear();
/*  62 */     nbtList.forEach(junctionTag -> this.junctions.add(JigsawJunction.deserialize(new Dynamic(dynamicOps, junctionTag))));
/*  63 */     this.liquidSettings = nbt.get("liquid_settings", StructureLiquidSettings.codec).orElse(JigsawStructure.DEFAULT_LIQUID_SETTINGS);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  68 */     nbt.putInt("PosX", this.pos.getX());
/*  69 */     nbt.putInt("PosY", this.pos.getY());
/*  70 */     nbt.putInt("PosZ", this.pos.getZ());
/*  71 */     nbt.putInt("ground_level_delta", this.groundLevelDelta);
/*  72 */     RegistryOps registryOps = context.registryManager().getOps((DynamicOps)NbtOps.INSTANCE);
/*  73 */     nbt.put("pool_element", StructurePoolElement.CODEC, (DynamicOps)registryOps, this.poolElement);
/*  74 */     nbt.put("rotation", BlockRotation.ENUM_NAME_CODEC, this.rotation);
/*  75 */     NbtList nbtList = new NbtList();
/*     */     
/*  77 */     for (JigsawJunction jigsawJunction : this.junctions) {
/*  78 */       nbtList.add(jigsawJunction.<T>serialize((DynamicOps<T>)registryOps).getValue());
/*     */     }
/*     */     
/*  81 */     nbt.put("junctions", (NbtElement)nbtList);
/*  82 */     if (this.liquidSettings != JigsawStructure.DEFAULT_LIQUID_SETTINGS) {
/*  83 */       nbt.put("liquid_settings", StructureLiquidSettings.codec, (DynamicOps)registryOps, this.liquidSettings);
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
/*     */   public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/*  97 */     generate(world, structureAccessor, chunkGenerator, random, chunkBox, pivot, false);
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
/*     */   public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox boundingBox, BlockPos pivot, boolean keepJigsaws) {
/* 109 */     this.poolElement.generate(this.structureTemplateManager, world, structureAccessor, chunkGenerator, this.pos, pivot, this.rotation, boundingBox, random, this.liquidSettings, keepJigsaws);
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
/*     */   public void translate(int x, int y, int z) {
/* 127 */     super.translate(x, y, z);
/* 128 */     this.pos = this.pos.add(x, y, z);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockRotation getRotation() {
/* 133 */     return this.rotation;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 137 */     return String.format(Locale.ROOT, "<%s | %s | %s | %s>", new Object[] { getClass().getSimpleName(), this.pos, this.rotation, this.poolElement });
/*     */   }
/*     */   
/*     */   public StructurePoolElement getPoolElement() {
/* 141 */     return this.poolElement;
/*     */   }
/*     */   
/*     */   public BlockPos getPos() {
/* 145 */     return this.pos;
/*     */   }
/*     */   
/*     */   public int getGroundLevelDelta() {
/* 149 */     return this.groundLevelDelta;
/*     */   }
/*     */   
/*     */   public void addJunction(JigsawJunction junction) {
/* 153 */     this.junctions.add(junction);
/*     */   }
/*     */   
/*     */   public List<JigsawJunction> getJunctions() {
/* 157 */     return this.junctions;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\PoolStructurePiece.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */