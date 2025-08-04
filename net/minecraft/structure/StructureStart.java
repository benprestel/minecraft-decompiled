/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.List;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.gen.structure.OceanMonumentStructure;
/*     */ import net.minecraft.world.gen.structure.Structure;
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
/*     */ public final class StructureStart
/*     */ {
/*     */   public static final String INVALID = "INVALID";
/*     */   public static final StructureStart DEFAULT = new StructureStart(null, new ChunkPos(0, 0), 0, new StructurePiecesList(List.of()));
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final Structure structure;
/*     */   private final StructurePiecesList children;
/*     */   private final ChunkPos pos;
/*     */   private int references;
/*     */   @Nullable
/*     */   private volatile BlockBox boundingBox;
/*     */   
/*     */   public StructureStart(Structure structure, ChunkPos pos, int references, StructurePiecesList children) {
/*  48 */     this.structure = structure;
/*  49 */     this.pos = pos;
/*  50 */     this.references = references;
/*  51 */     this.children = children;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static StructureStart fromNbt(StructureContext context, NbtCompound nbt, long seed) {
/*  56 */     String string = nbt.getString("id", "");
/*  57 */     if ("INVALID".equals(string)) {
/*  58 */       return DEFAULT;
/*     */     }
/*  60 */     Registry<Structure> registry = context.registryManager().getOrThrow(RegistryKeys.STRUCTURE);
/*  61 */     Structure structure = (Structure)registry.get(Identifier.of(string));
/*  62 */     if (structure == null) {
/*  63 */       LOGGER.error("Unknown stucture id: {}", string);
/*  64 */       return null;
/*     */     } 
/*  66 */     ChunkPos chunkPos = new ChunkPos(nbt.getInt("ChunkX", 0), nbt.getInt("ChunkZ", 0));
/*  67 */     int i = nbt.getInt("references", 0);
/*  68 */     NbtList nbtList = nbt.getListOrEmpty("Children");
/*     */     
/*     */     try {
/*  71 */       StructurePiecesList structurePiecesList = StructurePiecesList.fromNbt(nbtList, context);
/*  72 */       if (structure instanceof OceanMonumentStructure) {
/*  73 */         structurePiecesList = OceanMonumentStructure.modifyPiecesOnRead(chunkPos, seed, structurePiecesList);
/*     */       }
/*     */       
/*  76 */       return new StructureStart(structure, chunkPos, i, structurePiecesList);
/*  77 */     } catch (Exception exception) {
/*  78 */       LOGGER.error("Failed Start with id {}", string, exception);
/*  79 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockBox getBoundingBox() {
/*  86 */     BlockBox blockBox = this.boundingBox;
/*  87 */     if (blockBox == null) {
/*  88 */       blockBox = this.structure.expandBoxIfShouldAdaptNoise(this.children.getBoundingBox());
/*  89 */       this.boundingBox = blockBox;
/*     */     } 
/*     */     
/*  92 */     return blockBox;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void place(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos) {
/*  98 */     List<StructurePiece> list = this.children.pieces();
/*  99 */     if (list.isEmpty())
/* 100 */       return;  BlockBox blockBox = ((StructurePiece)list.get(0)).boundingBox;
/* 101 */     BlockPos blockPos = blockBox.getCenter();
/* 102 */     BlockPos blockPos2 = new BlockPos(blockPos.getX(), blockBox.getMinY(), blockPos.getZ());
/*     */     
/* 104 */     for (StructurePiece structurePiece : list) {
/* 105 */       if (structurePiece.getBoundingBox().intersects(chunkBox)) {
/* 106 */         structurePiece.generate(world, structureAccessor, chunkGenerator, random, chunkBox, chunkPos, blockPos2);
/*     */       }
/*     */     } 
/*     */     
/* 110 */     this.structure.postPlace(world, structureAccessor, chunkGenerator, random, chunkBox, chunkPos, this.children);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtCompound toNbt(StructureContext context, ChunkPos chunkPos) {
/* 115 */     NbtCompound nbtCompound = new NbtCompound();
/* 116 */     if (hasChildren()) {
/* 117 */       nbtCompound.putString("id", context.registryManager().getOrThrow(RegistryKeys.STRUCTURE).getId(this.structure).toString());
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */       
/* 124 */       nbtCompound.putString("id", "INVALID");
/* 125 */       return nbtCompound;
/*     */     }  nbtCompound.putInt("ChunkX", chunkPos.x);
/*     */     nbtCompound.putInt("ChunkZ", chunkPos.z);
/*     */     nbtCompound.putInt("references", this.references);
/*     */     nbtCompound.put("Children", this.children.toNbt(context));
/* 130 */     return nbtCompound; } public boolean hasChildren() { return !this.children.isEmpty(); }
/*     */ 
/*     */   
/*     */   public ChunkPos getPos() {
/* 134 */     return this.pos;
/*     */   }
/*     */   
/*     */   public boolean isNeverReferenced() {
/* 138 */     return (this.references < getMinReferencedStructureReferenceCount());
/*     */   }
/*     */   
/*     */   public void incrementReferences() {
/* 142 */     this.references++;
/*     */   }
/*     */   
/*     */   public int getReferences() {
/* 146 */     return this.references;
/*     */   }
/*     */   
/*     */   protected int getMinReferencedStructureReferenceCount() {
/* 150 */     return 1;
/*     */   }
/*     */   
/*     */   public Structure getStructure() {
/* 154 */     return this.structure;
/*     */   }
/*     */   
/*     */   public List<StructurePiece> getChildren() {
/* 158 */     return this.children.pieces();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StructureStart.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */