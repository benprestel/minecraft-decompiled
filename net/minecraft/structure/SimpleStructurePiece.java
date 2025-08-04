/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.List;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.enums.StructureBlockMode;
/*     */ import net.minecraft.command.argument.BlockArgumentParser;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class SimpleStructurePiece
/*     */   extends StructurePiece
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   protected final String templateIdString;
/*     */   protected StructureTemplate template;
/*     */   protected StructurePlacementData placementData;
/*     */   protected BlockPos pos;
/*     */   
/*     */   public SimpleStructurePiece(StructurePieceType type, int length, StructureTemplateManager structureTemplateManager, Identifier id, String template, StructurePlacementData placementData, BlockPos pos) {
/*  42 */     super(type, length, structureTemplateManager.getTemplateOrBlank(id).calculateBoundingBox(placementData, pos));
/*  43 */     setOrientation(Direction.NORTH);
/*  44 */     this.templateIdString = template;
/*  45 */     this.pos = pos;
/*  46 */     this.template = structureTemplateManager.getTemplateOrBlank(id);
/*  47 */     this.placementData = placementData;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SimpleStructurePiece(StructurePieceType type, NbtCompound nbt, StructureTemplateManager structureTemplateManager, Function<Identifier, StructurePlacementData> placementDataGetter) {
/*  53 */     super(type, nbt);
/*  54 */     setOrientation(Direction.NORTH);
/*  55 */     this.templateIdString = nbt.getString("Template", "");
/*  56 */     this.pos = new BlockPos(nbt.getInt("TPX", 0), nbt.getInt("TPY", 0), nbt.getInt("TPZ", 0));
/*  57 */     Identifier identifier = getId();
/*  58 */     this.template = structureTemplateManager.getTemplateOrBlank(identifier);
/*  59 */     this.placementData = placementDataGetter.apply(identifier);
/*  60 */     this.boundingBox = this.template.calculateBoundingBox(this.placementData, this.pos);
/*     */   }
/*     */   
/*     */   protected Identifier getId() {
/*  64 */     return Identifier.of(this.templateIdString);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  69 */     nbt.putInt("TPX", this.pos.getX());
/*  70 */     nbt.putInt("TPY", this.pos.getY());
/*  71 */     nbt.putInt("TPZ", this.pos.getZ());
/*  72 */     nbt.putString("Template", this.templateIdString);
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
/*  85 */     this.placementData.setBoundingBox(chunkBox);
/*  86 */     this.boundingBox = this.template.calculateBoundingBox(this.placementData, this.pos);
/*  87 */     if (this.template.place((ServerWorldAccess)world, this.pos, pivot, this.placementData, random, 2)) {
/*  88 */       List<StructureTemplate.StructureBlockInfo> list = this.template.getInfosForBlock(this.pos, this.placementData, Blocks.STRUCTURE_BLOCK); for (StructureTemplate.StructureBlockInfo structureBlockInfo : list) {
/*  89 */         if (structureBlockInfo.nbt() == null)
/*  90 */           continue;  StructureBlockMode structureBlockMode = structureBlockInfo.nbt().get("mode", StructureBlockMode.CODEC).orElseThrow();
/*  91 */         if (structureBlockMode != StructureBlockMode.DATA)
/*  92 */           continue;  handleMetadata(structureBlockInfo.nbt().getString("metadata", ""), structureBlockInfo.pos(), (ServerWorldAccess)world, random, chunkBox);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/*  97 */       List<StructureTemplate.StructureBlockInfo> list2 = this.template.getInfosForBlock(this.pos, this.placementData, Blocks.JIGSAW); for (StructureTemplate.StructureBlockInfo structureBlockInfo2 : list2) {
/*  98 */         if (structureBlockInfo2.nbt() == null)
/*  99 */           continue;  String string = structureBlockInfo2.nbt().getString("final_state", "minecraft:air");
/* 100 */         BlockState blockState = Blocks.AIR.getDefaultState();
/*     */         
/*     */         try {
/* 103 */           blockState = BlockArgumentParser.block(world.createCommandRegistryWrapper(RegistryKeys.BLOCK), string, true).blockState();
/* 104 */         } catch (CommandSyntaxException commandSyntaxException) {
/* 105 */           LOGGER.error("Error while parsing blockstate {} in jigsaw block @ {}", string, structureBlockInfo2.pos());
/*     */         } 
/*     */         
/* 108 */         world.setBlockState(structureBlockInfo2.pos(), blockState, 3);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected abstract void handleMetadata(String paramString, BlockPos paramBlockPos, ServerWorldAccess paramServerWorldAccess, Random paramRandom, BlockBox paramBlockBox);
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public void translate(int x, int y, int z) {
/* 119 */     super.translate(x, y, z);
/* 120 */     this.pos = this.pos.add(x, y, z);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockRotation getRotation() {
/* 125 */     return this.placementData.getRotation();
/*     */   }
/*     */   
/*     */   public StructureTemplate getTemplate() {
/* 129 */     return this.template;
/*     */   }
/*     */   
/*     */   public BlockPos getPos() {
/* 133 */     return this.pos;
/*     */   }
/*     */   
/*     */   public StructurePlacementData getPlacementData() {
/* 137 */     return this.placementData;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\SimpleStructurePiece.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */