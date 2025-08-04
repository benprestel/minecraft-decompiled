/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import net.minecraft.inventory.LootableInventory;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.structure.processor.BlockIgnoreStructureProcessor;
/*     */ import net.minecraft.structure.processor.StructureProcessor;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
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
/*     */ public class Piece
/*     */   extends SimpleStructurePiece
/*     */ {
/*     */   private final boolean grounded;
/*     */   
/*     */   public Piece(StructureTemplateManager manager, Identifier identifier, BlockPos pos, BlockRotation rotation, boolean grounded) {
/*  80 */     super(StructurePieceType.SHIPWRECK, 0, manager, identifier, identifier.toString(), createPlacementData(rotation), pos);
/*  81 */     this.grounded = grounded;
/*     */   }
/*     */   
/*     */   public Piece(StructureTemplateManager manager, NbtCompound nbt) {
/*  85 */     super(StructurePieceType.SHIPWRECK, nbt, manager, id -> createPlacementData(nbtCompound.get("Rot", BlockRotation.ENUM_NAME_CODEC).orElseThrow()));
/*  86 */     this.grounded = nbt.getBoolean("isBeached", false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  91 */     super.writeNbt(context, nbt);
/*  92 */     nbt.putBoolean("isBeached", this.grounded);
/*  93 */     nbt.put("Rot", BlockRotation.ENUM_NAME_CODEC, this.placementData.getRotation());
/*     */   }
/*     */ 
/*     */   
/*     */   private static StructurePlacementData createPlacementData(BlockRotation rotation) {
/*  98 */     return (new StructurePlacementData()).setRotation(rotation).setMirror(BlockMirror.NONE).setPosition(ShipwreckGenerator.DEFAULT_POSITION).addProcessor((StructureProcessor)BlockIgnoreStructureProcessor.IGNORE_AIR_AND_STRUCTURE_BLOCKS);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void handleMetadata(String metadata, BlockPos pos, ServerWorldAccess world, Random random, BlockBox boundingBox) {
/* 106 */     RegistryKey<LootTable> registryKey = ShipwreckGenerator.LOOT_TABLES.get(metadata);
/* 107 */     if (registryKey != null) {
/* 108 */       LootableInventory.setLootTable((BlockView)world, random, pos.down(), registryKey);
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
/* 122 */     if (isTooLargeForNormalGeneration()) {
/* 123 */       super.generate(world, structureAccessor, chunkGenerator, random, chunkBox, chunkPos, pivot); return;
/*     */     } 
/* 125 */     int i = world.getTopYInclusive() + 1;
/* 126 */     int j = 0;
/* 127 */     Vec3i vec3i = this.template.getSize();
/* 128 */     Heightmap.Type type = this.grounded ? Heightmap.Type.WORLD_SURFACE_WG : Heightmap.Type.OCEAN_FLOOR_WG;
/* 129 */     int k = vec3i.getX() * vec3i.getZ();
/* 130 */     if (k == 0) {
/* 131 */       j = world.getTopY(type, this.pos.getX(), this.pos.getZ());
/*     */     } else {
/* 133 */       BlockPos blockPos = this.pos.add(vec3i.getX() - 1, 0, vec3i.getZ() - 1);
/*     */       
/* 135 */       for (BlockPos blockPos2 : BlockPos.iterate(this.pos, blockPos)) {
/* 136 */         int l = world.getTopY(type, blockPos2.getX(), blockPos2.getZ());
/* 137 */         j += l;
/* 138 */         i = Math.min(i, l);
/*     */       } 
/*     */       
/* 141 */       j /= k;
/*     */     } 
/*     */     
/* 144 */     setY(this.grounded ? findGroundedY(i, random) : j);
/* 145 */     super.generate(world, structureAccessor, chunkGenerator, random, chunkBox, chunkPos, pivot);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isTooLargeForNormalGeneration() {
/* 150 */     Vec3i vec3i = this.template.getSize();
/* 151 */     return (vec3i.getX() > 32 || vec3i.getY() > 32);
/*     */   }
/*     */   
/*     */   public int findGroundedY(int y, Random random) {
/* 155 */     return y - this.template.getSize().getY() / 2 - random.nextInt(3);
/*     */   }
/*     */   
/*     */   public void setY(int y) {
/* 159 */     this.pos = new BlockPos(this.pos.getX(), y, this.pos.getZ());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\ShipwreckGenerator$Piece.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */